# Source and license register

| Source | Intended use | Rights decision |
|---|---|---|
| [QuALITY v1.0.1](https://github.com/nyu-mll/quality) | Nonfiction passage and four-choice reading practice. Full passage is needed to preserve inference context. | Publisher specifies CC BY 4.0. Record original author, article, question ID, source and modifications per selection. |
| [LibriSpeech SLR12](https://www.openslr.org/12/) | Offline speech fixture candidate for audio verification. | CC BY 4.0. A clip needs matching prompts written for that recording. Existing original, bundled audio is used for the practice forms. |
| [TOEFL-QA](https://github.com/iamyuanchung/TOEFL-QA) | Research on spoken comprehension. | Uses TOEFL listening material. Redistribution rights for the test items were not established. |
| [DREAM license](https://github.com/nlpdata/dream/blob/master/license.txt) | Dialogue-based reading research. | The authors designate the dataset for noncommercial research only. Excluded from the bundled set. |
| [RACE](https://www.cs.cmu.edu/~glai1/data/race/), [CoLA](https://nyu-mll.github.io/CoLA/), [JFLEG](https://github.com/keisks/jfleg) | Reading or grammar research. | Upstream files do not establish grant for every underlying exam, textbook or learner text in the requested redistribution context. Excluded from the bundled set. |
| [Common Voice](https://common-voice.github.io/common-voice-docs/en/datasets/), [Tatoeba](https://tatoeba.org/en/downloads) | Accent and grammar candidates. | Release-specific speech access terms and per-item licensing apply. Tatoeba standard text is CC BY 2.0 FR with separate CC0 exports. |
| Unspecified IELTS and iBT writing repositories | Task and rubric research | Existing original prompts, model answers and rubric checklists are used. Public access alone does not establish item rights or verified band ratings. |
| ETS and IELTS publications | Blueprint, timing and assessment reference | Reference only. Published test items are excluded. |

## Reproduce the supplemental pack index

Download the [pinned QuALITY dev JSONL](https://raw.githubusercontent.com/nyu-mll/quality/05e85750d4c5444d2a0a4ad299f6df5f4df06068/data/v1.0.1/QuALITY.v1.0.1.htmlstripped.dev) to a local directory. Run from the repository root.

```powershell
python -m unittest scripts.test_ingest_datasets
python scripts/ingest_datasets.py <local-jsonl> --output app/src/main/assets/packs
```

The importer uses the exact SHA-256 for the pinned input and the source decisions in `scripts/quality_shortlist.json`. It validates QuALITY's one-based answer index and stores the corresponding answer text used by the app grader. Article text, selected question items and author attribution are distributed under CC BY 4.0. Shortlist explanations are written for this practice edition. The article prose stays intact, with duplicated title lines removed. The articles are longer than a typical TOEFL short passage and are offered as supplemental Reading practice.

| Pack | Article | Author | Questions |
|---|---|---|---:|
| QUALITY-ITP_L1-99905-1 | Going off track | Christopher Beanland / The Long + Short | 4 |
| QUALITY-IBT_2026-99922-1 | Participative Pedagogy for a Literacy of Literacies | Howard Rheingold / Freesouls | 4 |
| QUALITY-IELTS_ACADEMIC-99930-1 | Open Access: Casualties | Peter Suber / MIT Press | 4 |
