"""Unit tests for the reproducible TOEFL ITP pipeline."""

from __future__ import annotations

import json
import tempfile
import unittest
from pathlib import Path

from pydantic import ValidationError

from scripts.toefl_itp_pipeline.build_seed_bundle import build_verified_itp_bundle
from scripts.toefl_itp_pipeline.crawl_sources import build_sources_manifest
from scripts.toefl_itp_pipeline.extract_pdf_bank import extract_all_cleared_oer_digests
from scripts.toefl_itp_pipeline.schemas import DrillItemModel, TestItemModel, detect_duplicate_prompts


class ToeflItpPipelineTest(unittest.TestCase):
    def test_rejects_duplicate_options_and_missing_answer_key(self) -> None:
        with self.assertRaises(ValidationError):
            DrillItemModel(
                id="DRILL-BAD-1",
                taskType="CHOICE_SINGLE",
                prompt="Which sentence is correct?",
                options=["A", "A", "C", "D"],
                answer="A",
                explanation="Duplicate options must fail.",
            )

        with self.assertRaises(ValidationError):
            TestItemModel(
                id="ITEM-BAD-KEY",
                section="STRUCTURE",
                taskType="ERROR_IDENTIFICATION",
                prompt="Each of [A] the players [B] have [C] a unique [D] jersey.",
                options=["[A] the players", "[B] have", "[C] a unique", "[D] jersey"],
                answer="[Z] not in list",
                explanation="Missing answer key must fail.",
                rationaleSource="ITP-MOD-03",
                difficulty="B1",
                points=1,
                license="Original",
                reviewStatus="VERIFIED_ORIGINAL",
                sortIndex=16,
            )

    def test_rejects_disallowed_license_and_detects_duplicates(self) -> None:
        with self.assertRaises(ValidationError):
            TestItemModel(
                id="ITEM-BAD-LIC",
                section="STRUCTURE",
                taskType="CHOICE_SINGLE",
                prompt="Solar cells ___ sunlight directly into electricity.",
                options=["convert", "converts", "converting", "converted"],
                answer="convert",
                explanation="Plural subject needs plural verb.",
                rationaleSource="ITP-MOD-03",
                difficulty="B1",
                points=1,
                license="Copyrighted ETS Proprietary",
                reviewStatus="DRAFT",
                sortIndex=1,
            )

        collisions = detect_duplicate_prompts([
            ("Q1", "Although [A] the train arrived late, passengers stayed calm."),
            ("Q2", "Although the train arrived late, passengers stayed calm!"),
        ])
        self.assertEqual(len(collisions), 1)
        self.assertEqual(collisions[0][:2], ("Q1", "Q2"))

    def test_sources_manifest_and_pymupdf_oer_extraction(self) -> None:
        manifest = build_sources_manifest(check_online=False)
        self.assertGreaterEqual(manifest["approvedCount"], 11)
        self.assertGreaterEqual(manifest["excludedCount"], 1)

        digests = extract_all_cleared_oer_digests()
        self.assertGreaterEqual(len(digests), 10)
        self.assertTrue(all(d.pageNumber >= 1 and len(d.excerpt) >= 40 for d in digests))

    def test_seed_bundle_is_reproducible_byte_for_byte(self) -> None:
        with tempfile.TemporaryDirectory() as tmp1, tempfile.TemporaryDirectory() as tmp2:
            b1, m1 = build_verified_itp_bundle(out_dir=Path(tmp1))
            b2, m2 = build_verified_itp_bundle(out_dir=Path(tmp2))
            self.assertEqual(m1["bundleSha256"], m2["bundleSha256"])
            self.assertEqual(
                (Path(tmp1) / "itp_seed_bundle.json").read_bytes(),
                (Path(tmp2) / "itp_seed_bundle.json").read_bytes(),
            )
            self.assertEqual(b1["formsCount"], 5)
            self.assertEqual(b1["totalFormItems"], 700)
            self.assertEqual(m1["duplicatePromptCollisions"], 0)


if __name__ == "__main__":
    unittest.main()
