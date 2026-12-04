"""Sprint 016 pipeline validation tests (82 modules, 19 READY packs, 260 vocab w/ SLANG, 54 sample bank)."""

import json
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


class Sprint016PipelineTest(unittest.TestCase):
    def test_curriculum_has_82_modules_and_5_exams(self):
        curr = json.loads((ROOT / "app/src/main/assets/curriculum/curriculum.json").read_text(encoding="utf-8"))
        mods = curr["modules"]
        self.assertEqual(len(mods), 82)
        by_exam = {}
        for m in mods:
            by_exam[m["examId"]] = by_exam.get(m["examId"], 0) + 1
            self.assertGreaterEqual(len(m["drills"]), 3)
        self.assertEqual(by_exam["ITP_L1"], 36)
        self.assertEqual(by_exam["ITP_L2"], 6)
        self.assertEqual(by_exam["IBT_2026"], 10)
        self.assertEqual(by_exam["IELTS_ACADEMIC"], 16)
        self.assertEqual(by_exam["IELTS_GENERAL"], 14)

    def test_packs_index_has_19_ready_packs_and_2130_questions(self):
        idx = json.loads((ROOT / "app/src/main/assets/packs/index.json").read_text(encoding="utf-8"))
        packs = idx["packs"]
        self.assertEqual(len(packs), 19)
        self.assertEqual(sum(p["availableCount"] for p in packs), 2130)
        self.assertTrue(all(p["status"] == "READY" for p in packs))
        gt_packs = [p for p in packs if p["exam"] == "IELTS_GENERAL"]
        self.assertEqual(len(gt_packs), 2)
        self.assertTrue((ROOT / "app/src/main/assets/audio/IELTSG02-S1.wav").is_file())

    def test_vocab_bank_has_260_entries_including_slang(self):
        vocab = json.loads((ROOT / "app/src/main/assets/curriculum/vocab_bank.json").read_text(encoding="utf-8"))
        entries = vocab["entries"]
        self.assertGreaterEqual(len(entries), 260)
        cats = {e["category"] for e in entries}
        self.assertEqual(cats, {"ACADEMIC", "IDIOM", "PHRASAL_VERB", "IRREGULAR_VERB", "SLANG"})
        slang = [e for e in entries if e["category"] == "SLANG"]
        self.assertGreaterEqual(len(slang), 40)

    def test_sample_bank_has_54_clean_room_entries_across_5_categories(self):
        sample = json.loads((ROOT / "app/src/main/assets/curriculum/sample_bank.json").read_text(encoding="utf-8"))
        entries = sample["entries"]
        self.assertGreaterEqual(len(entries), 54)
        counts = {}
        for e in entries:
            counts[e["category"]] = counts.get(e["category"], 0) + 1
            self.assertTrue(e["modelAnswer"].strip())
            self.assertTrue(e["examinerNotes"].strip())
        self.assertEqual(counts["WRITING_TASK_1_ACADEMIC"], 8)
        self.assertEqual(counts["WRITING_TASK_1_GENERAL"], 8)
        self.assertEqual(counts["WRITING_TASK_2"], 12)
        self.assertEqual(counts["IELTS_IDEAS"], 8)
        self.assertEqual(counts["SPEAKING_CUE_CARD"], 18)


if __name__ == "__main__":
    unittest.main()
