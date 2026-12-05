#!/usr/bin/env python3
"""Generate the pastel editorial repository banner at docs/screenshots/repo-banner.png."""

from __future__ import annotations

import base64
from pathlib import Path
from playwright.sync_api import sync_playwright

ROOT = Path(__file__).resolve().parent.parent
ICON_PATH = ROOT / "docs" / "screenshots" / "app-icon-512.png"
OUT_PATH = ROOT / "docs" / "screenshots" / "repo-banner.png"


def build_html(icon_b64: str) -> str:
    return f"""<!doctype html>
<html>
<head>
<meta charset="utf-8" />
<style>
  * {{ box-sizing: border-box; margin: 0; padding: 0; }}
  body {{
    width: 1280px;
    height: 640px;
    overflow: hidden;
    font-family: "Segoe UI", -apple-system, BlinkMacSystemFont, "Inter", sans-serif;
    background: linear-gradient(128deg, #FAF6EE 0%, #E7F5EE 48%, #ECE9F9 100%);
    position: relative;
    color: #16302B;
  }}
  .blob {{
    position: absolute;
    border-radius: 9999px;
  }}
  .blob-mint {{ width: 640px; height: 640px; background: radial-gradient(circle, rgba(176, 229, 209, 0.72) 0%, rgba(176, 229, 209, 0) 70%); top: -200px; right: 60px; }}
  .blob-peach {{ width: 520px; height: 520px; background: radial-gradient(circle, rgba(251, 212, 188, 0.72) 0%, rgba(251, 212, 188, 0) 70%); bottom: -210px; left: -120px; }}
  .blob-lavender {{ width: 560px; height: 560px; background: radial-gradient(circle, rgba(220, 211, 248, 0.76) 0%, rgba(220, 211, 248, 0) 70%); bottom: -170px; right: -110px; }}
  .blob-cream {{ width: 420px; height: 420px; background: radial-gradient(circle, rgba(249, 232, 180, 0.62) 0%, rgba(249, 232, 180, 0) 70%); top: -40px; left: 340px; }}

  .frame {{
    position: relative;
    z-index: 2;
    width: 100%;
    height: 100%;
    padding: 58px 66px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 44px;
  }}

  .left {{
    width: 650px;
    display: flex;
    flex-direction: column;
    gap: 20px;
  }}

  .eyebrow {{
    display: inline-flex;
    align-items: center;
    gap: 10px;
    align-self: flex-start;
    padding: 8px 16px;
    border-radius: 999px;
    background: rgba(255, 255, 255, 0.86);
    border: 1.5px solid #BFE3D5;
    color: #146C5B;
    font-size: 13px;
    font-weight: 700;
    letter-spacing: 0.08em;
  }}
  .dot {{
    width: 8px; height: 8px; border-radius: 999px; background: #2D937B;
  }}

  .brand-row {{
    display: flex;
    align-items: center;
    gap: 20px;
    margin-top: 2px;
  }}
  .app-icon {{
    width: 84px;
    height: 84px;
    border-radius: 22px;
    box-shadow: 0 12px 28px rgba(20, 108, 91, 0.16);
    border: 2px solid rgba(255, 255, 255, 0.92);
  }}
  h1 {{
    font-size: 54px;
    line-height: 1.06;
    font-weight: 800;
    letter-spacing: -0.025em;
    color: #13312A;
  }}
  .sub {{
    font-size: 21px;
    line-height: 1.48;
    color: #3D5952;
    font-weight: 500;
    max-width: 615px;
  }}

  .pills {{
    display: grid;
    grid-template-columns: max-content max-content;
    gap: 12px;
    margin-top: 6px;
  }}
  .pill {{
    padding: 10px 16px;
    border-radius: 14px;
    font-size: 15px;
    font-weight: 700;
    border: 1.5px solid rgba(255, 255, 255, 0.90);
    box-shadow: 0 4px 12px rgba(22, 48, 43, 0.05);
  }}
  .p-mint {{ background: #D8F1E6; color: #125849; }}
  .p-cream {{ background: #FBF0CD; color: #674D12; }}
  .p-lav {{ background: #E9E4FA; color: #433470; }}
  .p-peach {{ background: #FCE3D5; color: #753B21; }}

  .right {{
    width: 440px;
    height: 492px;
    position: relative;
    display: flex;
    align-items: center;
    justify-content: center;
  }}

  .canvas-card {{
    width: 420px;
    background: rgba(255, 255, 255, 0.86);
    border: 1.5px solid rgba(255, 255, 255, 0.96);
    border-radius: 28px;
    padding: 26px;
    box-shadow: 0 22px 48px rgba(20, 82, 68, 0.10);
    display: flex;
    flex-direction: column;
    gap: 16px;
  }}

  .card-top {{
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding-bottom: 14px;
    border-bottom: 1.5px solid #E8EFEA;
  }}
  .track-tag {{
    background: #E2F4EC;
    color: #146C5B;
    font-size: 13px;
    font-weight: 700;
    padding: 6px 12px;
    border-radius: 999px;
  }}
  .band-tag {{
    background: #FDF1CF;
    color: #705315;
    font-size: 13px;
    font-weight: 700;
    padding: 6px 12px;
    border-radius: 999px;
  }}

  .mini-grid {{
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 12px;
  }}
  .mini-tile {{
    border-radius: 18px;
    padding: 15px 16px;
  }}
  .t-mint {{ background: #E5F6EE; }}
  .t-lav {{ background: #EFEBFB; }}
  .t-peach {{ background: #FDF0E6; }}
  .t-cream {{ background: #FBF5DE; }}
  .mini-kicker {{ font-size: 12px; font-weight: 700; opacity: 0.74; margin-bottom: 4px; }}
  .mini-val {{ font-size: 24px; font-weight: 800; color: #16302B; line-height: 1.15; }}
  .mini-sub {{ font-size: 12px; color: #4C6760; margin-top: 3px; }}

  .wave-bar-card {{
    background: #F4F9F6;
    border: 1.5px solid #DCECE4;
    border-radius: 18px;
    padding: 14px 18px;
    display: flex;
    align-items: center;
    justify-content: space-between;
  }}
  .wave-title {{ font-size: 14px; font-weight: 700; color: #16302B; }}
  .wave-sub {{ font-size: 12px; color: #506C64; margin-top: 2px; }}
  .waves {{ display: flex; align-items: center; gap: 5px; height: 34px; }}
  .w {{ width: 5px; border-radius: 99px; background: #2D937B; }}

  .vocab-strip {{
    background: #F3F0FC;
    border: 1.5px solid #E1DAF6;
    border-radius: 16px;
    padding: 12px 16px;
    display: flex;
    justify-content: space-between;
    align-items: center;
  }}
  .v-word {{ font-size: 15px; font-weight: 800; color: #362961; }}
  .v-def {{ font-size: 12px; color: #5B5082; margin-top: 2px; }}
  .v-pill {{ background: #FFFFFF; color: #4A3A7E; padding: 5px 10px; border-radius: 999px; font-size: 12px; font-weight: 700; }}
</style>
</head>
<body>
  <div class="blob blob-mint"></div>
  <div class="blob blob-peach"></div>
  <div class="blob blob-lavender"></div>
  <div class="blob blob-cream"></div>
  <div class="frame">
    <div class="left">
      <div class="eyebrow"><span class="dot"></span> 100% OFFLINE ANDROID &bull; ZERO INTERNET PERMISSION</div>
      <div class="brand-row">
        <img class="app-icon" src="data:image/png;base64,{icon_b64}" />
        <h1>English Prep AI</h1>
      </div>
      <p class="sub">Offline study &amp; exam simulation companion for TOEFL ITP Level 1 &amp; 2, TOEFL iBT 2026, IELTS Academic, and IELTS General Training.</p>
      <div class="pills">
        <span class="pill p-mint">82 Interactive Modules</span>
        <span class="pill p-cream">19 Exam Packs (2,130 Qs)</span>
        <span class="pill p-lav">260 SM-2 Vocab + SLANG</span>
        <span class="pill p-peach">54 Essays &amp; Cue Cards</span>
      </div>
    </div>
    <div class="right">
      <div class="canvas-card">
        <div class="card-top">
          <span class="track-tag">5 Exam Tracks</span>
          <span class="band-tag">ITP 310-677 &bull; Band 0-9</span>
        </div>
        <div class="mini-grid">
          <div class="mini-tile t-mint">
            <div class="mini-kicker">CURRICULUM</div>
            <div class="mini-val">82</div>
            <div class="mini-sub">Bilingual lessons</div>
          </div>
          <div class="mini-tile t-cream">
            <div class="mini-kicker">FULL MOCKS</div>
            <div class="mini-val">2,130</div>
            <div class="mini-sub">Verified items</div>
          </div>
          <div class="mini-tile t-peach">
            <div class="mini-kicker">WRITING &amp; SPEAKING</div>
            <div class="mini-val">54</div>
            <div class="mini-sub">Band 8+ samples</div>
          </div>
          <div class="mini-tile t-lav">
            <div class="mini-kicker">AUDIO STUDIO</div>
            <div class="mini-val">458</div>
            <div class="mini-sub">Offline WAV tracks</div>
          </div>
        </div>
        <div class="wave-bar-card">
          <div>
            <div class="wave-title">On-Device Audio &amp; AI Tutor</div>
            <div class="wave-sub">Media3 ExoPlayer &bull; Gemma 4 &bull; Whisper SAF</div>
          </div>
          <div class="waves">
            <div class="w" style="height:14px; opacity:0.55;"></div>
            <div class="w" style="height:26px; opacity:0.8;"></div>
            <div class="w" style="height:34px;"></div>
            <div class="w" style="height:20px; opacity:0.75;"></div>
            <div class="w" style="height:28px; opacity:0.9;"></div>
            <div class="w" style="height:16px; opacity:0.6;"></div>
          </div>
        </div>
        <div class="vocab-strip">
          <div>
            <div class="v-word">SM-2 Flashcards &amp; FTS4 Search</div>
            <div class="v-def">Academic &bull; Idioms &bull; Phrasal &bull; Spoken</div>
          </div>
          <span class="v-pill">Saved Stars</span>
        </div>
      </div>
    </div>
  </div>
</body>
</html>"""


def main() -> None:
    icon_b64 = base64.b64encode(ICON_PATH.read_bytes()).decode("ascii")
    html = build_html(icon_b64)
    with sync_playwright() as p:
        browser = p.chromium.launch()
        page = browser.new_page(viewport={"width": 1280, "height": 640}, device_scale_factor=1)
        page.set_content(html, wait_until="load")
        page.screenshot(path=str(OUT_PATH), type="png")
        browser.close()
    print(f"Generated pastel banner at {OUT_PATH} ({OUT_PATH.stat().st_size} bytes)")


if __name__ == "__main__":
    main()
