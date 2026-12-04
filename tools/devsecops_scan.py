#!/usr/bin/env python3
"""Deterministic DevSecOps repository, secret, signing-hygiene, and R8 gate."""

from __future__ import annotations

import json
import re
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent

TEXT_SCAN_SKIP_EXTS = (".png", ".jpg", ".jpeg", ".wav", ".pdf", ".jar", ".bin", ".webp", ".figcraft")

SECRET_PATTERNS: tuple[tuple[str, re.Pattern[str]], ...] = (
    ("AWS Access Key", re.compile(r"AKIA[0-9A-Z]{16}")),
    ("GitHub Token", re.compile(r"(ghp|gho|ghu|ghs|ghr)_[A-Za-z0-9]{20,}|github_pat_[A-Za-z0-9_]{20,}")),
    ("HuggingFace Token", re.compile(r"hf_[A-Za-z0-9]{20,}")),
    ("Google API Key", re.compile(r"AIza[0-9A-Za-z\-_]{35}")),
    ("API Secret Key", re.compile(r"sk-[A-Za-z0-9]{20,}")),
    ("Private Key Block", re.compile(r"-----BEGIN [A-Z ]*PRIVATE KEY-----")),
    ("Bearer Header Secret", re.compile(r"Authorization\s*[:=]\s*[\"']?Bearer\s+[A-Za-z0-9._\-]{16,}")),
)

# Prevent hardcoded literal strings or bare password variables (e.g. `keyPassword = keyPass`)
# from returning in Gradle/Kotlin/CI configs and tripping static scanners.
SIGNING_ASSIGNMENT_RE = re.compile(
    r"(?:storePassword|keyPassword|keystorePassword|signingPassword)"
    r"\s*[:=]\s*(?:\"[^\"]+\"|'[^']+'|[A-Za-z_][A-Za-z0-9_]*)\s*(?:#|//|$)"
)
UNSAFE_PLACEHOLDER_RE = re.compile(
    r"(?:storePassword|keyPassword)=YOUR_[A-Z_]*PASSWORD"
)


def git_ls_files() -> list[str]:
    out = subprocess.check_output(
        ["git", "ls-files", "-co", "--exclude-standard"], cwd=ROOT, text=True
    )
    return sorted({line.strip() for line in out.splitlines() if line.strip()})


def check_gradlew_executable() -> list[str]:
    out = subprocess.check_output(["git", "ls-files", "--stage", "gradlew"], cwd=ROOT, text=True)
    if not out.startswith("100755 "):
        return [f"gradlew must have git mode 100755, got: {out.strip() or 'missing'}"]
    return []


def check_forbidden_tracked_paths(files: list[str]) -> list[str]:
    errors: list[str] = []
    cred_re = re.compile(r"\.(jks|keystore|p12|pem|key)$|(^|/)(keystore|local)\.properties$")
    ml_re = re.compile(r"\.(litertlm|onnx|gguf|tflite)$|^material_bank/(official_reference_pdfs/.*\.pdf|TOEFLITP/)")
    for path in files:
        if cred_re.search(path):
            errors.append(f"Tracked credential/keystore artifact forbidden in Git: {path}")
        if ml_re.search(path):
            errors.append(f"Large raw ML weight or copyrighted PDF must stay outside Git: {path}")
    return errors


def check_secrets_and_signing(files: list[str]) -> list[str]:
    errors: list[str] = []
    code_exts = (".gradle", ".kts", ".kt", ".py", ".yml", ".yaml", ".properties", ".toml")
    for rel in files:
        if rel.endswith(TEXT_SCAN_SKIP_EXTS):
            continue
        file_path = ROOT / rel
        if not file_path.is_file():
            continue
        text = file_path.read_text(encoding="utf-8", errors="ignore")
        for label, pattern in SECRET_PATTERNS:
            for match in pattern.finditer(text):
                errors.append(f"{label} detected in {rel}: {match.group(0)[:18]}...")
        if rel.endswith(code_exts) and rel != "tools/devsecops_scan.py":
            for lineno, line in enumerate(text.splitlines(), start=1):
                if SIGNING_ASSIGNMENT_RE.search(line):
                    errors.append(
                        f"Disallowed literal or bare-identifier signing assignment in {rel}:{lineno} "
                        "(use env/Gradle property lookup expression instead)"
                    )
        if UNSAFE_PLACEHOLDER_RE.search(text):
            errors.append(f"Placeholder password assignment pattern in {rel} (use angle-bracket or env documentation)")
    return errors


def check_manifest_and_r8() -> list[str]:
    errors: list[str] = []
    manifest = (ROOT / "app/src/main/AndroidManifest.xml").read_text(encoding="utf-8")
    if "android.permission.INTERNET" in manifest:
        errors.append("Unexpected android.permission.INTERNET found in AndroidManifest.xml")
    if 'android:debuggable="true"' in manifest:
        errors.append('android:debuggable="true" must never appear in AndroidManifest.xml')
    if 'android:allowBackup="false"' not in manifest:
        errors.append('Missing android:allowBackup="false" in AndroidManifest.xml')
    if 'android:usesCleartextTraffic="false"' not in manifest:
        errors.append('Missing android:usesCleartextTraffic="false" in AndroidManifest.xml')

    gradle_kts = (ROOT / "app/build.gradle.kts").read_text(encoding="utf-8")
    for required in (
        "isMinifyEnabled = true",
        "isShrinkResources = true",
        "isDebuggable = false",
        "loadReleaseSigningValues",
    ):
        if required not in gradle_kts:
            errors.append(f"Missing expected hardening directive `{required}` in app/build.gradle.kts")

    proguard = (ROOT / "app/proguard-rules.pro").read_text(encoding="utf-8")
    for required in ("-repackageclasses", "android.util.Log"):
        if required not in proguard:
            errors.append(f"Missing expected R8 rule `{required}` in app/proguard-rules.pro")
    return errors


def check_offline_packs_and_bank() -> list[str]:
    errors: list[str] = []
    idx = json.loads((ROOT / "packs/index.json").read_text(encoding="utf-8"))
    packs = idx["packs"] if isinstance(idx, dict) else idx
    if len(packs) != 19:
        errors.append(f"Expected 19 packs in packs/index.json, found {len(packs)}")
    ready = [p for p in packs if p.get("status") == "READY"]
    if len(ready) != 19:
        errors.append(f"Expected 19 READY packs, found {len(ready)}")
    bank = json.loads((ROOT / "app/src/main/assets/material_bank/material_bank.json").read_text(encoding="utf-8"))
    entries = bank["entries"] if isinstance(bank, dict) else bank
    if len(entries) < 30:
        errors.append(f"Expected >= 30 Material Bank digests, found {len(entries)}")
    vocab_path = ROOT / "app/src/main/assets/curriculum/vocab_bank.json"
    if not vocab_path.is_file():
        errors.append("Missing app/src/main/assets/curriculum/vocab_bank.json")
    else:
        vocab = json.loads(vocab_path.read_text(encoding="utf-8"))
        ventries = vocab["entries"] if isinstance(vocab, dict) else vocab
        if len(ventries) < 250:
            errors.append(f"Expected >= 250 Vocab Bank entries, found {len(ventries)}")
    sample_path = ROOT / "app/src/main/assets/curriculum/sample_bank.json"
    if not sample_path.is_file():
        errors.append("Missing app/src/main/assets/curriculum/sample_bank.json")
    else:
        samples = json.loads(sample_path.read_text(encoding="utf-8"))
        sentries = samples["entries"] if isinstance(samples, dict) else samples
        if len(sentries) < 50:
            errors.append(f"Expected >= 50 Sample Bank entries, found {len(sentries)}")
    return errors


def main() -> int:
    files = git_ls_files()
    errors: list[str] = []
    errors.extend(check_gradlew_executable())
    errors.extend(check_forbidden_tracked_paths(files))
    errors.extend(check_secrets_and_signing(files))
    errors.extend(check_manifest_and_r8())
    errors.extend(check_offline_packs_and_bank())

    if errors:
        for err in errors:
            print(f"ERROR: {err}", file=sys.stderr)
        return 1

    print(
        f"DevSecOps scan passed: {len(files)} tracked files, 0 secrets/signing hygiene issues, "
        "manifest/R8 hardened, 19 READY packs & offline Material Bank + Vocab Bank + Sample Bank intact."
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
