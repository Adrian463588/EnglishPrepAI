import unittest

from scripts.ingest_datasets import normalize


class IngestionTest(unittest.TestCase):
    def setUp(self):
        self.article = {
            "article_id": "123",
            "title": "The campus garden",
            "article": "The campus garden\nThe garden catches rainwater and reduces runoff.",
            "author": "Casey Patel",
            "url": "https://example.org/garden",
            "license": "Creative Commons Attribution 4.0 (CC BY 4.0)",
            "questions": [{
                "question_unique_id": "123_q1",
                "question": "What does the garden collect?",
                "options": ["Sunlight", "Rainwater", "Snow", "Leaves"],
                "gold_label": 2,
            }],
        }
        self.selection = {
            "exam": "ITP_L1",
            "article_id": "123",
            "url": self.article["url"],
            "publisher": "Campus Journal",
            "questions": {"123_q1": "The passage says it catches rainwater."},
        }

    def test_normalizes_original_question_key_and_preserves_attribution(self):
        pack = normalize([self.article], self.selection)
        self.assertEqual(pack["status"], "SAMPLE")
        self.assertEqual(pack["items"][0]["answer"], "Rainwater")
        self.assertEqual(pack["passages"][0]["body"], "The garden catches rainwater and reduces runoff.")
        self.assertEqual(pack["items"][0]["rationaleSource"], "QuALITY:123_q1")
        self.assertIn("Casey Patel", pack["provenance"])
        self.assertEqual(pack, normalize([self.article], self.selection))

    def test_rejects_unlicensed_sources_and_invalid_answer_keys(self):
        self.article["license"] = "Unknown"
        with self.assertRaisesRegex(ValueError, "license"):
            normalize([self.article], self.selection)
        self.article["license"] = "CC BY 4.0"
        self.article["questions"][0]["gold_label"] = 5
        with self.assertRaisesRegex(ValueError, "answer"):
            normalize([self.article], self.selection)

    def test_rejects_duplicate_question_ids(self):
        self.article["questions"] *= 2
        with self.assertRaisesRegex(ValueError, "duplicate"):
            normalize([self.article], self.selection)
