"""Unit tests verifying Sprint 015 ingestion, curriculum, 18 READY packs, vocab bank, and SAF converter."""

import json
import sys
import tempfile
import unittest
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))

import ingest_toeflitp_bank  # noqa: E402
import build_vocab_bank  # noqa: E402
import build_private_toeflitp_saf_pack  # noqa: E402


class Sprint015PipelineTest(unittest.TestCase):
    def test_material_bank_inventory_reports_all_files(self):
        reg = json.loads((ROOT / "docs" / "content" / "SOURCE_REGISTRY.json").read_text(encoding="utf-8"))
        self.assertGreaterEqual(reg["totalFilesDiscovered"], 14)
        self.assertEqual(len(reg["files"]), reg["totalFilesDiscovered"])
        ids = {f["sourceId"] for f in reg["files"]}
        self.assertIn("TOEFLITP-REF-176-OCR", ids)
        self.assertIn("TOEFLITP-REF-177-OCR", ids)
        self.assertTrue((ROOT / "docs" / "content" / "MATERIAL_COVERAGE.csv").is_file())
        self.assertTrue((ROOT / "docs" / "content" / "CONTENT_LICENSE_REGISTER.md").is_file())

    def test_curriculum_modules_across_5_exams(self):
        curr = json.loads((ROOT / "app" / "src" / "main" / "assets" / "curriculum" / "curriculum.json").read_text(encoding="utf-8"))
        mods = curr["modules"]
        self.assertGreaterEqual(len(mods), 70)
        by_exam = {}
        for m in mods:
            by_exam[m["examId"]] = by_exam.get(m["examId"], 0) + 1
            self.assertGreaterEqual(len(m["drills"]), 3)
            self.assertGreaterEqual(len(m["theory"]), 100)
        self.assertEqual(by_exam["ITP_L1"], 36)
        self.assertEqual(by_exam["ITP_L2"], 6)
        self.assertEqual(by_exam["IBT_2026"], 10)
        self.assertGreaterEqual(by_exam["IELTS_ACADEMIC"], 10)
        self.assertGreaterEqual(by_exam["IELTS_GENERAL"], 8)

    def test_ready_packs_questions_and_audio_files(self):
        idx = json.loads((ROOT / "app" / "src" / "main" / "assets" / "packs" / "index.json").read_text(encoding="utf-8"))
        packs = idx["packs"]
        self.assertGreaterEqual(len(packs), 18)
        total_q = 0
        for p in packs:
            self.assertEqual(p["status"], "READY")
            pack_doc = json.loads((ROOT / "app" / "src" / "main" / "assets" / "packs" / p["fileName"]).read_text(encoding="utf-8"))
            self.assertEqual(len(pack_doc["items"]), p["blueprintCount"])
            total_q += len(pack_doc["items"])
            for asset in pack_doc.get("assets", []):
                self.assertTrue((ROOT / "app" / "src" / "main" / "assets" / asset["relativePath"]).is_file())
        self.assertGreaterEqual(total_q, 2045)

    def test_vocab_bank_categories_and_uniqueness(self):
        vocab = json.loads((ROOT / "app" / "src" / "main" / "assets" / "curriculum" / "vocab_bank.json").read_text(encoding="utf-8"))
        entries = vocab["entries"]
        self.assertGreaterEqual(len(entries), 190)
        cats = {e["category"] for e in entries}
        self.assertTrue({"ACADEMIC", "IDIOM", "PHRASAL_VERB", "IRREGULAR_VERB"}.issubset(cats))
        self.assertEqual(len({e["id"] for e in entries}), len(entries))

    def test_private_saf_pack_builder_on_local_pdf(self):
        sample_pdf = ROOT / "material_bank" / "TOEFLITP" / "90 [E-B.O.O.K] 3 PAKET SOAL ITP + Jawaban TOEFL ITP SUKSES-20240123T011731Z-001" / "SUKSES [90] [E-B.O.O.K] 3 PAKET SOAL + Jawaban TOEFL ITP SUKSES" / "PAKET SOAL 1" / "Ets-E Soal.pdf"
        if not sample_pdf.is_file():
            self.skipTest("Local confidential PDF absent in CI environment")
        with tempfile.TemporaryDirectory() as td:
            out_zip = Path(td) / "private_itp1.zip"
            build_private_toeflitp_saf_pack.build_saf_zip(sample_pdf, out_zip, "PRIV-TEST-01", "Local Test")
            self.assertTrue(out_zip.is_file())
            with zipfile.ZipFile(out_zip) as zf:
                doc = json.loads(zf.read("pack.json").decode("utf-8"))
                self.assertEqual(doc["packId"], "PRIV-TEST-01")
                self.assertGreater(len(doc["items"]), 20)


if __name__ == "__main__":
    unittest.main()
