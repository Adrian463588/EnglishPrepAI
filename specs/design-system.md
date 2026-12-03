# Exam Mate design system

Use the restrained editorial direction from the existing FigCraft workspace. The identifying interaction is the reading desk: passage and response have independent scroll on wide windows, and the passage remains easy to reopen on phones. A dense dashboard and a high-contrast exam console were considered. The editorial surface gives long text priority and keeps timing visible without dominating the page.

- Warm paper and ink in light mode, charcoal and pale ink in dark mode. Keep teal for selection and the primary action, amber for a flagged question, and semantic green/red in review with text labels. Compose uses Material 3 surface, surfaceContainerLow, onSurface, primary and outlineVariant roles.
- Passage type is a platform serif at 18sp/28sp and a reader column up to 560dp. UI uses Material 3 sans-serif roles. Scores and timers use tabular digits. Leave text free to wrap at 200%.
- Use 16–24dp page gutters, 12dp between choices, and minimum 48dp hit areas. Respect drawing and IME insets. Show tactile selection and announce selected options and navigator states.
- Home offers the active test edition and one primary continuation action. Exam hierarchy is stimulus/question, response/next, then timer/progress. Review leads with objective accuracy, followed by section summaries and explanations. Keep optional tools reachable via secondary actions.
- Show progress only when derived from actual work. Provide a way forward from empty and failed states. Core content is available from bundled assets while offline. Use Indonesian controls and keep exam source material in English.
- Verify light/dark, compact/expanded, 200% text, focus order, independent scrolling, and audio/recording controls. FigCraft references are reviewed before Compose parity changes.
