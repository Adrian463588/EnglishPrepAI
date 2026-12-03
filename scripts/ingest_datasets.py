"""Build deterministic offline reading packs from a reviewed QuALITY shortlist."""

import argparse
import hashlib
import json
import re
from pathlib import Path


BLUEPRINTS = {"ITP_L1": (140, 115), "IBT_2026": (120, 90), "IELTS_ACADEMIC": (85, 165)}
QUALITY_SHA256 = "99852d874994078e4b4112b71ceca4dd35aa3a24ff6d3a35c051be25295b4fef"
LICENSE = "CC BY 4.0"


def digest(data):
    return hashlib.sha256(data).hexdigest()


def serialize(value):
    return (json.dumps(value, ensure_ascii=False, indent=2, sort_keys=True) + "\n").encode("utf-8")


def require(condition, message):
    if not condition:
        raise ValueError(message)


def fingerprint(text):
    return re.sub(r"[^\w]+", " ", text.casefold()).strip()


def normalize(rows, selection):
    exam = selection["exam"]
    require(exam in BLUEPRINTS, f"unsupported exam: {exam}")
    selected = selection["questions"]
    require(bool(selected), "empty shortlist")
    article_id = selection["article_id"]
    require(re.fullmatch(r"[0-9]+", article_id), "invalid article ID")
    related = [row for row in rows if row["article_id"] == article_id]
    require(bool(related), f"missing article: {article_id}")
    article = related[0]
    for row in related:
        require(LICENSE in row["license"] and not re.search(r"BY-(NC|ND)", row["license"], re.I),
                f"article license is not approved: {article_id}")
        require(row["url"] == selection["url"] and row["url"].startswith("https://")
                and row["author"].strip() and row["author"] == article["author"]
                and row["article"] == article["article"], f"inconsistent attribution: {article_id}")
    require(article["title"].strip() and article["article"].strip()
            and selection["publisher"].strip(), "missing passage or attribution")
    passage_body = article["article"].strip()
    first_line, separator, rest = passage_body.partition("\n")
    if separator and rest.strip() and fingerprint(first_line) == fingerprint(article["title"]):
        passage_body = rest.lstrip()
    pack_id = f"QUALITY-{exam}-{article_id}-1"
    passage_id = f"{pack_id}-P1"
    questions = {}
    for row in related:
        for q in row["questions"]:
            question_id = q["question_unique_id"]
            if question_id in selected:
                require(question_id not in questions, f"duplicate question ID: {question_id}")
                questions[question_id] = q
    require(questions.keys() == selected.keys(), f"missing selected questions: {article_id}")
    items = []
    seen_prompts = set()
    for index, (question_id, explanation) in enumerate(sorted(selected.items()), 1):
        require(re.fullmatch(r"[A-Za-z0-9_-]+", question_id), "invalid question ID")
        q = questions[question_id]
        prompt = q["question"].strip()
        options = [option.strip() for option in q["options"]]
        key = q["gold_label"]
        require(type(key) is int and 1 <= key <= 4, f"invalid answer key: {question_id}")
        require(len(options) == 4 and all(options) and len(set(map(fingerprint, options))) == 4,
                f"invalid answer choices: {question_id}")
        require(bool(prompt and explanation.strip()), f"missing question or explanation: {question_id}")
        prompt_key = fingerprint(prompt)
        require(prompt_key not in seen_prompts, f"duplicate question: {question_id}")
        seen_prompts.add(prompt_key)
        items.append(dict(id=f"{pack_id}-{question_id}", section="READING", taskType="CHOICE_SINGLE",
                          prompt=prompt, options=options, answer=options[key - 1], explanation=explanation,
                          rationaleSource=f"QuALITY:{question_id}", difficulty="Unrated", sortIndex=index,
                          passageId=passage_id, license=LICENSE))
    attribution = (
        f"{article['title'].strip()} — {article['author']}, {selection['publisher']}. "
        f"{article['url']} · QuALITY v1.0.1 (Pang et al.), https://nyu-mll.github.io/quality/. "
        "Plain-text edition, repeated heading and question whitespace trimmed, explanations added. "
        "CC BY 4.0: https://creativecommons.org/licenses/by/4.0/"
    )
    count, minutes = BLUEPRINTS[exam]
    return dict(schemaVersion=1, exam=exam, edition="2026.2", packId=pack_id, title=article["title"].strip(),
                theme="Latihan Reading", status="SAMPLE", blueprintCount=count, availableCount=len(items),
                durationMinutes=18, blueprintDurationMinutes=minutes, license=LICENSE, provenance=attribution,
                passages=[dict(id=passage_id, title=article["title"].strip(), body=passage_body,
                               sourceLicense=LICENSE)], assets=[], items=items)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("quality_jsonl", type=Path)
    parser.add_argument("--shortlist", type=Path, default=Path(__file__).with_name("quality_shortlist.json"))
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    data = args.quality_jsonl.read_bytes()
    require(digest(data) == QUALITY_SHA256, "input does not match pinned QuALITY dev SHA-256")
    rows = [json.loads(line) for line in data.splitlines() if line.strip()]
    shortlist = json.loads(args.shortlist.read_text(encoding="utf-8"))
    packs = [normalize(rows, selection) for selection in shortlist]
    prompts = [fingerprint(q["prompt"]) for pack in packs for q in pack["items"]]
    require(len(set(prompts)) == len(prompts), "duplicate questions across packs")
    require(len({pack["packId"] for pack in packs}) == len(packs), "duplicate packs")
    require(len({fingerprint(pack["passages"][0]["body"]) for pack in packs}) == len(packs),
            "duplicate passages across packs")
    args.output.mkdir(parents=True, exist_ok=True)
    index = []
    for pack in sorted(packs, key=lambda item: item["packId"]):
        file_name = f"{pack['packId']}.json"
        payload = serialize(pack)
        (args.output / file_name).write_bytes(payload)
        index.append(dict(packId=pack["packId"], exam=pack["exam"], title=pack["title"],
                          fileName=file_name, status="SAMPLE", checksum=digest(payload)))
    (args.output / "supplemental.json").write_bytes(serialize(dict(schemaVersion=1, totalPacks=len(index), packs=index)))
    print(f"{len(prompts)} unique questions, {len(packs)} practice packs, {len(packs)} licensed passages")


if __name__ == "__main__":
    main()
