# Implementation plan

1. Reconcile earlier specs and report actual reference evidence. Use the existing practice route, retry-session storage, and bundled question identifiers.
2. Place the scoring request and port in a single KMP common source set with a JVM target for the current Android consumers. Keep the existing scorer in core/scoring. The Android app supplies a narrow JNI adapter via Hilt; native code accepts primitive integers, validates version and bounds, and returns a score or rejection. Test on Windows and Android arm64 and package x86_64 for emulator use.
3. In PracticeViewModel, apply a typed task filter to the selected pack before starting the existing practice session. Prefer known bundled format markers for legacy items; an unclassified imported item remains reachable via section practice.
4. Model the task selector in FigCraft using the existing tokens. Apply a compact Compose selector, keep loading/error behavior, and test actual bundled task coverage.
5. Run all automated gates and real-device QA in the existing isolated application ID. Reconcile the production release gates before tagging.
