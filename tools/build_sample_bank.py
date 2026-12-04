"""Generates 54 original Band 8+ IELTS Sample Bank & Speaking Cue Card entries into sample_bank.json."""

import json
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT_PATH = ROOT / "app" / "src" / "main" / "assets" / "curriculum" / "sample_bank.json"


def _entry(
    sid: str,
    category: str,
    exam_scope: str,
    title: str,
    band_target: str,
    prompt: str,
    model_answer: str,
    examiner_notes: str,
    key_vocab: list[str],
    bullets: list[str] | None = None,
    follow_ups: list[str] | None = None,
    prep_seconds: int = 0,
    speak_seconds: int = 0,
) -> dict:
    return {
        "id": sid,
        "category": category,
        "examScope": exam_scope,
        "title": title,
        "bandTarget": band_target,
        "prompt": prompt,
        "bullets": bullets or [],
        "modelAnswer": model_answer,
        "keyVocabulary": key_vocab,
        "examinerNotes": examiner_notes,
        "followUpQuestions": follow_ups or [],
        "prepSeconds": prep_seconds,
        "speakSeconds": speak_seconds,
    }


SAMPLE_ENTRIES: list[dict] = [
    # --- 8 WRITING_TASK_1_ACADEMIC ---
    _entry(
        "SMP-W1A-01", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Line Graph: Municipal Transit Ridership (2005–2025)", "Band 8.0",
        "The line graph compares annual passenger trips (in millions) on light rail, city buses, and ferry boats between 2005 and 2025.",
        "Overall, light rail trips expanded steadily over the twenty-year span to overtake buses as the primary mode of urban travel, whereas ferry usage remained modest throughout.\n\n"
        "In 2005, city buses carried roughly 84 million passengers, more than double light rail's initial 38 million. Bus ridership edged upward until peaking at 92 million in 2012 before sliding gradually to 69 million by 2025. Over the same horizon, light rail experienced uninterrupted growth—climbing past buses around 2017 and closing the period at 114 million journeys.\n\n"
        "By contrast, ferry crossings fluctuated within a narrow band between 14 and 21 million annual trips, registering only a mild uptick during summer festivals after 2020.",
        "Paragraf kedua langsung menyajikan overview tanpa angka mentah; paragraf berikutnya membandingkan titik balik (peak 2012, crossover 2017) serta rentang yang jelas.",
        ["overtook", "uninterrupted growth", "edged upward", "fluctuated within a narrow band", "mild uptick"],
    ),
    _entry(
        "SMP-W1A-02", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Bar Chart: Household Clean-Energy Adoption by Region", "Band 8.0",
        "The bar chart illustrates the percentage of households installing rooftop solar panels and heat pumps across four geographic regions in 2024.",
        "Overall, rooftop solar uptake outpaced heat-pump installation across every surveyed region, with coastal southern districts leading both technologies by a wide margin.\n\n"
        "In the Southern Coast, 46% of residences had fitted solar arrays compared with 29% using heat pumps. Western Plains showed a similar gap—34% solar versus 19% heat pumps—while Northern Uplands balanced higher winter heating demand, posting 24% heat pumps against 27% solar.\n\n"
        "Eastern Valleys recorded the lowest combined adoption at 18% for solar and just 11% for heat pumps, less than half the Southern Coast baseline.",
        "Menjaga konsistensi past tense untuk tahun tunggal 2024 serta mengelompokkan peringkat tertinggi ke terendah secara logis.",
        ["outpaced", "by a wide margin", "fitted", "similar gap", "combined adoption"],
    ),
    _entry(
        "SMP-W1A-03", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Pie Charts: University Library Budget Shift (2015 vs 2025)", "Band 8.5",
        "The two pie charts show how a public university allocated its annual library budget across five categories in 2015 and 2025.",
        "Overall, spending shifted decisively from printed books and physical binding toward digital journal subscriptions and quiet study infrastructure over the decade.\n\n"
        "In 2015, print monograph purchases represented the single largest share at 42%, followed by staff workshops and shelving at 23%. Digital licensing accounted for only 18%, while archival conservation and seating upgrades shared the remaining 17%.\n\n"
        "By 2025, digital journal licensing had surged to 47% of total expenditure, more than halving print acquisitions to 19%. Meanwhile, study-space upgrades doubled from 9% to 18%, reflecting heavier student demand for collaborative bays and charging hubs.",
        "Memakai Past Simple untuk kondisi 2015 dan Past Perfect ('had surged') untuk menandai pergeseran akumulatif hingga 2025.",
        ["shifted decisively", "monograph", "accounted for", "surged to", "more than halving"],
    ),
    _entry(
        "SMP-W1A-04", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Table: Public Museum Attendance & Revenue Summary", "Band 7.5",
        "The table compares visitor numbers, average stay length, and gift-shop income at five national museums in 2023.",
        "Overall, science and natural history venues attracted both the longest stays and highest total footfall, whereas specialized decorative arts galleries generated more revenue per visitor.\n\n"
        "The National Natural History Hall drew 3.4 million attendees averaging 165 minutes inside exhibitions, closely trailed by the Maritime Science Center at 2.9 million visitors (150 minutes). Despite hosting under 800,000 guests, the Ceramics & Textile Gallery posted $14.20 in retail spending per entrant—nearly triple the $4.90 recorded at the Science Center.",
        "Tidak mendaftar angka baris demi baris; membandingkan rasio per pengunjung melawan volume total.",
        ["footfall", "closely trailed by", "per entrant", "nearly triple", "specialized galleries"],
    ),
    _entry(
        "SMP-W1A-05", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Process Diagram: Compostable Seaweed Packaging Film", "Band 8.0",
        "The diagram outlines the seven-stage industrial process used to manufacture biodegradable food film from harvested brown kelp.",
        "Overall, transforming raw kelp into moisture-safe food wrap follows a linear sequence moving from coastal washing and alkali extraction to thermal drying and roll cutting.\n\n"
        "Initially, freshly harvested brown seaweed is rinsed in filtered freshwater tanks before being shredded into fine ribbons. Next, the wet pulp is heated gently inside a mild sodium carbonate bath so natural alginate gel dissolves cleanly. Once unwanted fiber solids are strained through a stainless mesh, food-grade glycerol is blended in as a plasticizer.\n\n"
        "In the final stages, the viscous liquid is poured onto wide heated steel belts, where moisture evaporates to leave a thin translucent sheet that is cooled, spooled onto cylinders, and trimmed for commercial packaging.",
        "Memakai passive voice + time sequencers ('Initially', 'Once... are strained', 'In the final stages') secara konsisten.",
        ["linear sequence", "alkali extraction", "strained", "viscous liquid", "spooled"],
    ),
    _entry(
        "SMP-W1A-06", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Map Comparison: Harborfront Warehouse District (1995 vs Today)", "Band 8.5",
        "The two maps illustrate how the West Pier warehouse precinct changed between 1995 and the present day.",
        "Overall, the formerly industrial shipping strip was redeveloped into a pedestrian-focused waterfront park featuring cultural venues, housing, and cycle lanes.\n\n"
        "In 1995, a heavy freight road separated three rows of brick cargo sheds along the northern quay from a timber yard to the south. Today, the freight highway has been replaced with a tree-lined promenade and dedicated bicycle path. Two cargo sheds were demolished to create a public amphitheater, while the eastern warehouse was converted into a maritime library.\n\n"
        "South of the promenade, the old timber yard gave way to mid-rise apartments facing a newly dredged ferry basin.",
        "Menggabungkan Past Simple ('were demolished'), Present Perfect Passive ('has been replaced'), dan penanda lokasi kompas yang akurat.",
        ["redeveloped into", "pedestrian-focused", "gave way to", "converted into", "newly dredged"],
    ),
    _entry(
        "SMP-W1A-07", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Mixed Charts: Commuter Modes & Morning Delay Causes", "Band 8.0",
        "The bar chart compares city commuter share by mode, while the pie chart breaks down primary causes of weekday morning delays.",
        "Overall, private cars carried just over half of morning commuters while also accounting—via road congestion and intersection collisions—for most aggregate travel delays.\n\n"
        "Drive-alone vehicles represented 52% of all trips, compared with 28% on metropolitan rail and 14% cycling or walking. In the accompanying breakdown, volume bottlenecks alone generated 44% of delayed minutes, with minor fender-benders adding 23% and signal faults contributing 19%.",
        "Menghubungkan implikasi lintas dua diagram secara ringkas tanpa berspekulasi di luar data.",
        ["accompanying breakdown", "aggregate travel delays", "bottlenecks", "representing", "contributing"],
    ),
    _entry(
        "SMP-W1A-08", "WRITING_TASK_1_ACADEMIC", "IELTS_ACADEMIC",
        "Future Projection Chart: Desalination Capacity (2025–2045)", "Band 8.0",
        "The chart shows current and projected freshwater output from brackish and seawater desalination plants across three coastal zones until 2045.",
        "Overall, seawater reverse-osmosis output is projected to expand across all three zones over the next two decades, with Zone C expected to register the steepest growth rate.\n\n"
        "In 2025, Zone A produces roughly 210 million liters daily and is forecast to climb moderately to 290 million liters by 2045. By comparison, Zone C is predicted to triple from 95 million liters in 2025 to nearly 285 million by 2045 as new solar-powered membrane facilities come online.",
        "Memakai ragam proyeksi ('is projected to', 'is forecast to', 'is predicted to') agar terhindar dari pengulangan kata 'will'.",
        ["is projected to", "steepest growth", "climb moderately", "is forecast to", "come online"],
    ),

    # --- 8 WRITING_TASK_1_GENERAL ---
    _entry(
        "SMP-W1G-01", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Formal Letter: Reporting Missing Baggage Item After Train Transfer", "Band 8.0",
        "You left a folder of signed engineering blueprints inside an overhead rack on an intercity express train yesterday.",
        "Dear Customer Relations Manager,\n\nI am writing to report a personal document case left aboard the 08:15 express service from Northgate to Harbor Terminal on Thursday, 11 June.\n\nThe item is a slim charcoal waterproof folder containing architectural site plans and my contact card inside the front sleeve. I was seated in Coach D, Seat 24, and accidentally left the folder on the upper luggage shelf when transferring platforms quickly at Central Station.\n\nBecause these signed drawings are needed for a municipal inspection on Monday morning, I would be extremely grateful if your Lost Property team could check Coach D storage bins at Harbor Terminal and notify me by telephone on 0400-112-890.\n\nYours faithfully,\nDaniel Kusuma",
        "Tiga poin prompt tuntas dalam paragraf terpisah; sapaan 'Dear ... Manager' ditutup tepat dengan 'Yours faithfully'.",
        ["overhead luggage shelf", "accidental omission", "extremely grateful", "Lost Property team", "Yours faithfully"],
        ["Describe train journey & date", "Give physical details of item", "Explain what the company should do"],
    ),
    _entry(
        "SMP-W1G-02", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Formal Letter: Requesting Evening Community Library Hours", "Band 8.0",
        "Your neighborhood public library currently closes at 17:30 on weekdays, preventing working residents from borrowing books or using quiet study desks.",
        "Dear Chief Librarian,\n\nI am writing as a long-term cardholder of the Westside Branch Library to request extending weekday closing hours from 17:30 until at least 20:30 twice weekly.\n\nSince most neighborhood clinics, shops, and offices close around 17:00, evening commuters arrive only minutes before your staff lock the reading rooms. Extending evening hours on Tuesdays and Thursdays would also help adult learners preparing for professional licensing examinations in quiet spaces.\n\nTo keep staffing costs manageable, the branch might trial late-opening access strictly on the ground floor with self-checkout kiosks. Thank you for considering this practical improvement.\n\nYours faithfully,\nSiti Rahmawati",
        "Memberi alasan jelas dan solusi biaya rendah ('trial... self-checkout kiosks') yang realistis dan persuasif.",
        ["long-term cardholder", "extending weekday hours", "preventing commuters", "self-checkout kiosks", "manageable"],
        ["State current limitation", "Explain community benefit", "Propose practical staffing solution"],
    ),
    _entry(
        "SMP-W1G-03", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Semi-Formal Letter: Requesting Paid Study Leave for Workshop", "Band 7.5",
        "Write to your team manager asking for two days of professional study leave next month to attend a data-visualization certification seminar.",
        "Dear Ms. Hartono,\n\nI am writing to ask whether I might take two days of professional development leave on Thursday and Friday, 16–17 July, to attend the Applied Data Storytelling Workshop downtown.\n\nThe curriculum covers accessible chart design and automated quarterly dashboard checks—skills that would speed up our monthly operations reporting significantly. Upon returning, I would gladly run a 30-minute lunch briefing to share all templates with our five analysts.\n\nI have already drafted July's routine inventory sheets ahead of schedule, and Ravi confirmed he can cover urgent client emails during those two mornings. Please let me know if this arrangement works.\n\nYours sincerely,\nBima Prasetyo",
        "Menggunakan nada semi-formal sopan ('Ms. Hartono' -> 'Yours sincerely'), menunjukkan manfaat tim, serta rencana backup kerja.",
        ["professional development leave", "operations reporting", "ahead of schedule", "cover urgent emails", "Yours sincerely"],
        ["Specify dates & training topic", "Explain benefit to team", "Outline workload handover"],
    ),
    _entry(
        "SMP-W1G-04", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Semi-Formal Letter: Reporting Recurring Hallway Leak to Landlord", "Band 8.0",
        "You noticed damp paint and water dripping beneath the hallway radiator in your rented apartment over the past five days.",
        "Dear Mr. Santoso,\n\nI hope your week is going well. I am contacting you regarding a persistent leak from the pipe valve beneath the entryway radiator in Apartment 4B.\n\nWater began dripping onto the wooden skirting board on Sunday evening, and despite tightening the manual knob gently and placing towels underneath, moisture continues seeping across roughly half a meter of floorboards.\n\nIf left unchecked, the dampness could warp the timber flooring and stain the ceiling of Apartment 3B below. Could you arrange for a licensed plumber to inspect the valve early this week? I work from home on Tuesday and Wednesday and can grant access anytime after 09:00.\n\nYours sincerely,\nNadia Putri",
        "Nada kooperatif (bukan emosional), menjelaskan langkah pencegahan penyewa, dampak properti, dan jendela akses jelas.",
        ["persistent leak", "seeping across", "warp the timber", "licensed plumber", "grant access"],
        ["Describe leak location & start", "Mention preventive steps taken", "Suggest inspection timing"],
    ),
    _entry(
        "SMP-W1G-05", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Informal Letter: Inviting a Former Classmate to Visit Your Coastal City", "Band 8.0",
        "Write to an old university friend inviting them to spend a long weekend in your hometown and recommending local activities.",
        "Hi Alex,\n\nIt feels like ages since we caught up after graduation! Since the autumn public holiday falls next month, I'd love for you to hop on the Friday morning train and spend a relaxed three-day weekend here at my place.\n\nNow that the waterfront promenade has finally opened, we can rent folding bikes on Saturday morning, grab grilled seafood near the old lighthouse, and hike up Cedar Ridge on Sunday before your evening train home.\n\nDon't worry about booking a hotel—my spare room is ready, though do pack a windproof jacket because sea breezes pick up after sunset. Let me know which train gets in so I can meet you on the platform!\n\nBest wishes,\nRafi",
        "Register informal hangat menggunakan kontraksi natural ('It feels like ages', 'I'd love', 'grab', 'pick up'), tetap terstruktur rapi 3 paragraf.",
        ["caught up", "hop on the train", "waterfront promenade", "windproof jacket", "pick up"],
        ["Invite friend for specific dates", "Suggest local highlights", "Give practical packing advice"],
    ),
    _entry(
        "SMP-W1G-06", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Informal Letter: Apologizing for Missing a Friend's Housewarming", "Band 7.5",
        "You missed a close friend's housewarming dinner last Saturday due to a sudden travel delay. Write to apologize and arrange another meetup.",
        "Dear Maya,\n\nI am still kicking myself for missing your housewarming dinner last Saturday night—especially after looking forward to seeing your new balcony garden for weeks!\n\nUnfortunately, a fallen signal cable halted my regional rail line outside Meadowvale for nearly three hours, and by the time replacement coaches reached town at 22:30, my phone battery had died completely.\n\nTo make up for it properly, I'd love to bring homemade lasagna and sparkling cider next Sunday afternoon—plus that trailing pothos plant I promised you for the windowsill. Tell me whether 16:00 suits you and Sam.\n\nWarmly,\nTania",
        "Permintaan maaf tulus tanpa klise kaku, alasan jelas, serta tawaran jadwal pengganti konkret.",
        ["kicking myself", "replacement coaches", "make up for it", "homemade", "suits you"],
        ["Apologize warmly", "Explain travel delay", "Propose concrete replacement visit"],
    ),
    _entry(
        "SMP-W1G-07", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Formal Letter: Applying for Weekend Museum Volunteer Docent", "Band 8.0",
        "Your local natural history museum is recruiting weekend volunteer guides. Write to the Volunteer Coordinator expressing interest.",
        "Dear Volunteer Coordinator,\n\nI am writing to apply for a weekend volunteer docent position at the Riverbend Natural History Museum, as advertised on your community noticeboard.\n\nHaving completed an undergraduate minor in coastal geology and spent two summers leading school nature walks at Pinewood Reserve, I am comfortable explaining fossil strata and tide-pool ecology to both young children and curious adults in clear everyday terms.\n\nI am available every Saturday and alternate Sundays between 09:30 and 16:30, and would welcome the chance to attend your autumn orientation briefing. Thank you for your time and consideration.\n\nYours faithfully,\nArif Hidayat",
        "Menonjolkan pengalaman relevan dan kesesuaian jadwal secara ringkas pada tiga paragraf formal.",
        ["volunteer docent", "undergraduate minor", "curious adults", "alternate Sundays", "orientation briefing"],
        ["State role sought", "Highlight relevant experience", "Confirm weekend availability"],
    ),
    _entry(
        "SMP-W1G-08", "WRITING_TASK_1_GENERAL", "IELTS_GENERAL",
        "Formal Letter: Commending Helpful Bus Driver & Suggesting Route Clarity", "Band 8.0",
        "An express bus driver returned your lost wallet intact and calmly helped passengers during a detour. Write to the Transit Authority.",
        "Dear Operations Director,\n\nI am writing both to commend Driver Badge #418 on Route 12 yesterday morning and to suggest a small improvement to detour signage at Oak Square.\n\nWhen roadworks forced an unexpected diversion at 08:20, the driver patiently guided several elderly riders to the nearest cross-street stop and even returned my transit wallet to the terminal lost-property desk intact.\n\nAt the same time, many commuters standing at Oak Square could not spot the temporary boarding flag tucked behind delivery vans. Posting a bright A-frame sign near the crosswalk would prevent confusion during next week's resurfacing works.\n\nYours faithfully,\nLestari Wijaya",
        "Menggabungkan pujian faktual dan saran perbaikan infrastruktur dengan nada konstruktif.",
        ["commend", "unexpected diversion", "intact", "temporary boarding flag", "resurfacing works"],
        ["Identify driver/route", "Describe helpful conduct", "Suggest detour signage improvement"],
    ),

    # --- 12 WRITING_TASK_2 ---
    _entry(
        "SMP-W2-01", "WRITING_TASK_2", "BOTH",
        "Opinion Essay: Free Urban Public Transit vs Targeted Subsidies", "Band 8.5",
        "Some municipalities believe making all city buses and trams completely free to ride is the most effective way to reduce car pollution. To what extent do you agree or disagree?",
        "Abolishing bus and tram fares is frequently proposed as a silver bullet for urban tailpipe emissions. While zero-fare transit can ease household budgets, I largely disagree that free rides alone curb car dependency; investing fare revenue in frequency, dedicated lanes, and targeted discounts delivers far deeper climate gains.\n\n"
        "On the surface, eliminating ticket barriers encourages occasional motorists to leave cars parked for short weekend trips. However, empirical studies across European pilot cities show that fare-free buses predominantly shift pedestrians and cyclists onto transit rather than persuading suburban drivers out of private vehicles. Busy professionals avoid buses not because a two-dollar ticket breaks the bank, but because infrequent schedules, crowded platforms, and stuck traffic make commuting unreliable.\n\n"
        "Conversely, retaining modest fares while ring-fencing revenues for high-frequency electric lines tackles the real bottleneck: service quality. Combined with zero-fare passes restricted strictly to low-income residents, students, and pensioners, cities protect social equity without bankrupting maintenance budgets or overcrowding central routes.\n\n"
        "In conclusion, affordability matters, yet reliability converts motorists into regular transit users. Prioritizing fast, punctual networks paired with means-tested concessions offers a more durable path to cleaner air than universal free fares.",
        "Tesis jelas sejak intro ('I largely disagree...'), argumen berdasar mekanisme perilaku komuter, serta solusi seimbang antara efisiensi dan keadilan sosial.",
        ["silver bullet", "tailpipe emissions", "ring-fencing revenues", "means-tested concessions", "durable path"],
    ),
    _entry(
        "SMP-W2-02", "WRITING_TASK_2", "BOTH",
        "Discussion Essay: Childhood Specialization vs Broad Play-Based Learning", "Band 8.0",
        "Some parents enroll children in intensive single-subject coding or athletic academies early, while others favor broad unstructured exploration. Discuss both views and give your opinion.",
        "Growing academic pressure has prompted many families to steer primary-school children into specialized training tracks early, whereas developmental psychologists continue championing varied, unstructured play. Both philosophies seek children's long-term confidence, yet I believe broad foundational exploration builds stronger adaptability during the primary years.\n\n"
        "Proponents of early specialization emphasize deliberate practice and clear milestones. Focusing steadily on violin scales or youth robotics can nurture focus, resilience through structured feedback, and early technical mastery that opens competitive scholarship doors later in adolescence.\n\n"
        "Nevertheless, narrowing horizons before age ten carries tangible drawbacks. Repetitive drills heighten burnout and overuse injuries, while crowding out free imaginative play undermines social negotiation, curiosity across disciplines, and intrinsic motivation. Research on elite athletes and scientists alike repeatedly finds that most peak performers sampled multiple sports or hobbies in childhood before specializing in their teens.\n\n"
        "On balance, introductory exposure to music, sport, and language need not turn childhood into a high-stakes career race. Guarding time for broad curiosity equips young learners to choose genuine strengths freely as teenagers.",
        "Membahas kedua pihak secara adil sebelum menyatakan pendapat matang pada pengujung tulisan.",
        ["deliberate practice", "tangible drawbacks", "crowding out", "intrinsic motivation", "high-stakes race"],
    ),
    _entry(
        "SMP-W2-03", "WRITING_TASK_2", "BOTH",
        "Advantages vs Disadvantages: Four-Day Compressed Workweeks", "Band 8.0",
        "More companies are trialing four-day workweeks with longer daily shifts or stable pay. Do the advantages outweigh the disadvantages?",
        "Compressed four-day schedules have moved from startup experiment to serious policy debate across hospitals, software teams, and municipal offices. Although customer-facing continuity demands careful scheduling, I contend that the productivity, retention, and commuting benefits substantially outweigh operational friction.\n\n"
        "The primary drawback lies in coverage gaps and daily fatigue. Extending shifts to nine or ten hours can strain parents managing school pickups, while five-day client desks or retail clinics risk understaffing on Fridays unless managers stagger days off.\n\n"
        "Even so, well-designed trials show compelling gains that neutralize these hurdles. Eliminating an entire weekday commute trims household fuel expenses and office electricity usage by roughly a fifth. More importantly, workers returning from a genuine three-day rest demonstrate sharper concentration, fewer sick absences, and lower turnover—saving employers far more in hiring costs than staggered Friday shifts require to coordinate.\n\n"
        "In summary, provided organizations rotate weekday coverage cleanly across teams, adopting a four-day model creates a rare alignment between employee well-being and sustainable output.",
        "Mengakui kendala nyata (school pickups & coverage) terlebih dahulu lalu menunjukkan alasan jelas mengapa keuntungan jangka panjang lebih besar.",
        ["stagger days off", "coverage gaps", "neutralize these hurdles", "lower turnover", "rare alignment"],
    ),
    _entry(
        "SMP-W2-04", "WRITING_TASK_2", "BOTH",
        "Problem & Solution: Declining Independent Local Bookshops", "Band 8.0",
        "Small independent neighborhood shops and bookshops are closing rapidly as e-commerce expands. Why is this happening, and what measures can preserve local high streets?",
        "Across mid-sized cities, family-run bookshops and corner hardware stores have steadily vanished beside vacant storefronts. While online retail speed explains much of this contraction, steep commercial rents also squeeze margins; practical civic zoning and shared community programming offer realistic lifelines.\n\n"
        "Two structural pressures drive these closures. First, warehouse giants leverage bulk logistics to undercut recommended retail prices while shipping overnight, leaving tiny shops unable to compete strictly on cost. Second, speculative commercial landlords frequently set long-lease rents that consume over half of a shop's gross monthly takings before wages or stock are paid.\n\n"
        "Reversing high-street decline requires pairing fair tax policy with distinct in-person value. Municipalities can rebalance commercial property rates so multi-acre out-of-town fulfillment hubs subsidize small-footprint independent leases downtown. Meanwhile, thriving bookshops differentiate themselves from algorithms by curating neighborhood reading groups, local-author talks, and repair or stationery workshops that cannot be shipped inside cardboard boxes.\n\n"
        "Ultimately, saving independent retail rests not on nostalgia, but on leveling property rules and rewarding human hospitality.",
        "Keseimbangan ketat antara dua sebab spesifik (price undercutting & commercial rent) dan dua solusi terukur.",
        ["vacant storefronts", "undercut", "consume gross takings", "rebalance property rates", "human hospitality"],
    ),
    _entry(
        "SMP-W2-05", "WRITING_TASK_2", "IELTS_ACADEMIC",
        "Double Question: Mandatory Civic Volunteering for University Students", "Band 8.5",
        "Some universities require every undergraduate to complete 40 hours of unpaid community volunteering before graduating. Why might colleges adopt this policy, and is it genuinely beneficial?",
        "Linking civic service to degree completion has gained momentum across technical and liberal-arts campuses alike. Universities typically enforce such mandates to bridge theoretical coursework with neighborhood realities, and—provided placements respect student schedules—the practice generates substantial mutual benefits.\n\n"
        "Two institutional aims underpin mandatory volunteering. Academically, applying statistics, translation, or environmental surveying at local clinics or river trusts anchors abstract lectures in messy real-world constraints. Socially, structured community placements counter campus isolation, encouraging students from varied regions to collaborate with elderly residents or public schools outside university walls.\n\n"
        "Admittedly, poorly administered mandates risk resentment if students juggling part-time wages must travel long distances for menial filing work. Yet when colleges partner with vetted community organizations, offer flexible weekend shifts, and recognize relevant project skills cleanly on transcripts, participation builds empathy alongside practical career confidence.\n\n"
        "Overall, mandatory civic hours succeed when treated as guided experiential learning rather than unpaid busywork, enriching both graduates and host neighborhoods.",
        "Menjawab dua pertanyaan secara eksplisit dengan paragraf dedikatif: (1) Why colleges adopt it, (2) Evaluation of genuine benefit.",
        ["bridge coursework", "abstract lectures", "menial work", "vetted organizations", "experiential learning"],
    ),
    _entry(
        "SMP-W2-06", "WRITING_TASK_2", "IELTS_ACADEMIC",
        "Opinion Essay: Public Science Funding—Basic Research vs Immediate Commercial Utility", "Band 8.0",
        "Some argue government research grants should fund only projects promising short-term medical or industrial returns. To what extent do you agree?",
        "Scrutiny of public budgets often prompts calls to channel research grants exclusively toward applied medicine and commercial engineering. While measurable clinical outcomes deserve strong backing, restricting science purely to immediate payoffs would undermine the curiosity-driven breakthroughs from which future industries emerge.\n\n"
        "Admittedly, applied grant programs help taxpayers trace clear short-term value—accelerating drought-tolerant crop trials or battery recycling pilots cleanly from lab bench to factory floor. However, history demonstrates that transformative technologies rarely grow out of narrow three-year commercial roadmaps. Basic inquiries into bacterial immune defense, marine bioluminescence, and abstract number theory appeared useless for decades until unlocking modern gene editing, cellular imaging, and digital encryption.\n\n"
        "Therefore, a resilient national science portfolio balances urgent applied engineering alongside protected baseline funding for foundational inquiry across biology, physics, and the humanities.\n\n"
        "In closing, starving basic science today guarantees fewer transformative tools tomorrow; public grants flourish best when practical targets coexist with patient basic research.",
        "Menggunakan contoh nyata sejarah sains tanpa mengarang statistik palsu; posisi sangat jernih sejak awal.",
        ["curiosity-driven breakthroughs", "short-term payoffs", "lab bench to factory floor", "foundational inquiry", "resilient portfolio"],
    ),
    _entry(
        "SMP-W2-07", "WRITING_TASK_2", "BOTH",
        "Discussion Essay: Preserving Minority Languages vs Global Lingua Franca Focus", "Band 8.0",
        "Some educators argue schools should focus primarily on widely spoken international languages, while others insist preserving regional languages merits public funds. Discuss both and give your view.",
        "Debates over school language curricula often pit global economic mobility against regional cultural continuity. Although fluency in major international languages clearly widens career horizons, I maintain that publicly funded bilingual education protects invaluable heritage without hindering global competitiveness.\n\n"
        "Supporters of concentrating on world languages point out finite classroom hours and crowded timetables. Redirecting scarce lesson blocks toward English or Mandarin equips graduates to read international technical manuals, collaborate across borders, and attract service-sector investment.\n\n"
        "Yet treating global and local tongues as mutually exclusive overlooks mounting cognitive and cultural evidence. Each regional language encodes ecological observations, oral history, and community identity impossible to translate cleanly once speakers vanish. Moreover, studies of dual-language immersion repeatedly show children comfortable in two structured scripts develop stronger executive attention and pick up a third language faster later on.\n\n"
        "In essence, vibrant schools need not sacrifice ancestral voices for international reach; balanced bilingual instruction delivers both roots and wings.",
        "Menjawab dikotomi secara elegan memakai bukti linguistik kognitif serta metafora penutup yang bersih.",
        ["economic mobility", "mutually exclusive", "encodes ecological observations", "dual-language immersion", "executive attention"],
    ),
    _entry(
        "SMP-W2-08", "WRITING_TASK_2", "BOTH",
        "Opinion Essay: Congestion Pricing to Fund Clean Buses", "Band 8.0",
        "Charging drivers a daily fee to enter crowded city centers is the fairest solution to urban air pollution. How far do you agree?",
        "Inner-city congestion charges have sparked spirited debates wherever mayors seek to clear gridlocked avenues. I largely agree that charging peak-hour motorists—when exemptions protect disability vehicles and fees directly expand electric buses—represents one of the fairest mechanisms for tackling urban pollution.\n\n"
        "Critics argue flat entry tolls burden lower-income tradespeople driving tools across town. That equity concern is real, yet the status quo imposes an even steeper hidden cost on bus riders and asthmatic children breathing exhaust generated by discretionary solo car trips.\n\n"
        "Crucially, well-structured congestion zones distinguish essential access from convenience driving. By exempting delivery windows before dawn, mobility-permit cars, and clean electric shuttles while plowing toll income straight into suburban feeder buses, cities cut particulate haze rapidly and hand commuters dependable alternatives within months.\n\n"
        "In short, road space in dense cores is scarce public commons; pricing peak access transparently makes streets cleaner and transit fairer for everyone.",
        "Fokus kuat pada aspek keadilan ('fairest') yang diminta soal, bukan sekadar efektivitas teknis.",
        ["spirited debates", "equity concern", "discretionary solo trips", "particulate haze", "public commons"],
    ),
    _entry(
        "SMP-W2-09", "WRITING_TASK_2", "BOTH",
        "Advantages vs Disadvantages: Automated AI Grading in Classrooms", "Band 8.0",
        "Schools increasingly adopt software that scores student quizzes and short paragraphs automatically. Do the benefits outweigh the risks?",
        "Automated marking software is rapidly entering secondary and language classrooms to assess multiple-choice drills and short written paragraphs. Provided human teachers retain final judgment on nuanced expression and fairness, the time savings and immediate feedback offered by digital grading outweigh its limitations.\n\n"
        "Admittedly, algorithmic scorers struggle with creative irony, unconventional reasoning, or regional idioms outside narrow training rubrics. Relying uncritically on automated scores risks training students to mimic predictable templates rather than thinking independently.\n\n"
        "Conversely, automating routine spelling checks, objective grammar drills, and baseline vocabulary quizzes relieves heavy weekend marking loads that drive teacher burnout. Equally important, learners receive immediate error diagnostics on practice drafts while concepts remain fresh, freeing teachers to spend class time coaching higher-order argumentation and live discussion.\n\n"
        "In conclusion, automated tools serve schools best as tireless teaching assistants—handling mechanical repetition so educators can focus on mentorship.",
        "Selaras erat dengan prinsip deterministik vs feedback manusia dalam sistem penilaian modern.",
        ["nuanced expression", "mimic predictable templates", "relieves marking loads", "error diagnostics", "higher-order argumentation"],
    ),
    _entry(
        "SMP-W2-10", "WRITING_TASK_2", "IELTS_GENERAL",
        "Opinion Essay: Repair-by-Design Laws for Consumer Electronics", "Band 8.0",
        "Manufacturers should be legally required to build appliances and phones with replaceable batteries and spare parts lasting at least eight years. Do you agree?",
        "Rapidly discarded smartphones and sealed kitchen mixers have turned e-waste into one of cities' fastest-growing refuse streams. I strongly agree that mandatory right-to-repair standards requiring modular batteries and accessible spare parts benefit consumers and ecosystems without stifling innovation.\n\n"
        "Some electronics firms warn that removable components thicken sleek casings and inflate upfront retail prices. While ultra-thin waterproofing takes minor redesign, glued batteries mostly serve planned obsolescence—forcing households to discard otherwise sound devices every thirty months.\n\n"
        "Requiring standardized fasteners, repair diagrams, and eight-year part availability sparks healthy competition among neighborhood repair technicians while lowering lifetime ownership expenses for families. Far from halting technical progress, modular engineering pushes designers to innovate around lasting durability rather than cosmetic annual refreshes.\n\n"
        "In brief, durable repairable electronics respect both household budgets and finite rare-earth minerals, making right-to-repair regulation overdue.",
        "Mengaitkan hak memperbaiki barang (repair-by-design) dengan topik kelestarian sumber daya dan ekonomi rumah tangga.",
        ["e-waste streams", "planned obsolescence", "standardized fasteners", "lifetime ownership expenses", "rare-earth minerals"],
    ),
    _entry(
        "SMP-W2-11", "WRITING_TASK_2", "BOTH",
        "Problem & Solution: Rising Youth Sleep Deprivation", "Band 8.0",
        "Teenagers worldwide average far fewer sleep hours than pediatric guidelines advise. Identify primary causes and practical remedies.",
        "Chronic sleep debt among secondary students has grown into a quiet public-health hurdle linked to morning exhaustion and poorer memory retention. While late-evening screen glow draws obvious blame, early high-school start times compound biological rhythms; delaying first bells and establishing device curfews offer clear relief.\n\n"
        "Two factors lock teenagers into late bedtimes and groggy mornings. Biologically, adolescent melatonin release shifts roughly ninety minutes later than adult cycles, making 06:00 bus pickups brutally mismatched against natural rest windows. Simultaneously, endless short-video feeds and group homework chats keep bedrooms brightly stimulated past midnight.\n\n"
        "Effective solutions demand action from schools and homes together. Moving high-school first periods to 08:30 aligns classes cleanly with alert morning focus, as numerous district pilots demonstrate. At home, families who dock phones in shared hallway chargers thirty minutes before lights-out help teens unwind smoothly without missing daytime communication.\n\n"
        "Ultimately, restoring adolescent sleep requires adjusting both bell schedules and evening digital habits rather than lecturing tired students.",
        "Penjelasan biologis melatonin + faktor sosial layar gadget dijawab tepat dengan solusi sekolah dan kebiasaan rumah.",
        ["sleep debt", "compound biological rhythms", "melatonin release", "mismatched", "dock phones"],
    ),
    _entry(
        "SMP-W2-12", "WRITING_TASK_2", "BOTH",
        "Discussion Essay: Historic Preservation vs High-Density Urban Housing", "Band 8.5",
        "Facing housing shortages, some planners favor replacing older low-rise neighborhoods with high-rise towers, while others urge preserving historic architecture. Discuss both and give your view.",
        "Acute urban housing shortages have sharpened tension between heritage preservationists and advocates for vertical apartment density. Although safeguarding landmark civic architecture anchors city identity, I believe selective adaptive reuse combined with taller infill near transit stations reconciles housing affordability with cultural character.\n\n"
        "Developers favoring widespread demolition rightly highlight urgent supply gaps. Replacing aging two-story blocks around rail hubs with modern mid- and high-rise flats accommodates more teachers, nurses, and young workers close to jobs while curbing suburban sprawl onto farmland.\n\n"
        "Yet erasing entire historic quarters strips neighborhoods of walkable street textures, artisan storefronts, and embodied construction carbon that steel towers rarely replicate. Encouragingly, cities need not choose rigidly between museums and concrete canyons: converting disused brick factories into loft housing while permitting six-story apartments along wide commercial avenues expands supply while keeping heritage facades alive.\n\n"
        "In conclusion, thoughtful infill and adaptive reuse allow growing populations to live affordably inside cities rich with visible history.",
        "Mengatasi dikotomi ekstrem memakai prinsip adaptive reuse dan transit-oriented infill.",
        ["vertical density", "curbing suburban sprawl", "embodied carbon", "adaptive reuse", "walkable street textures"],
    ),

    # --- 8 IELTS_IDEAS ---
    _entry(
        "SMP-IDEA-01", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Remote & Hybrid Work", "Band 8.0",
        "Core arguments, counterpoints, examples, and Band 8+ collocations for workplace flexibility topics in Writing Task 2 & Speaking Part 3.",
        "PROS: Cuts daily commute stress & tailpipe emissions; widens hiring access to rural talent & caregivers; supports deep uninterrupted focus.\n\n"
        "CONS: Slows spontaneous mentorship for junior hires; blurs boundaries between work and rest; hurts downtown cafes & transit fare revenue.\n\n"
        "BALANCED POLICY IDEA: '3-2 Hybrid Anchor Weeks' where Tuesday–Thursday prioritize collaborative workshops and Monday/Friday protect solo deep work.",
        "Gunakan satu contoh spesifik dari bank ide ini (misal dampaknya pada junior staff mentoring) ketimbang menulis daftar panjang poin dangkal.",
        ["spontaneous mentorship", "blurs work-life boundaries", "commute overhead", "asynchronous collaboration", "regional talent pool"],
    ),
    _entry(
        "SMP-IDEA-02", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Urban Green Spaces & Civic Health", "Band 8.0",
        "Balanced pros, cooling microclimate mechanisms, and municipal maintenance examples for environment & city planning prompts.",
        "BENEFITS: Pocket parks and shaded street canopies lower summer heat-island temperatures by 2–4 °C, absorb stormwater surges, encourage walking among seniors, and cut anxiety metrics.\n\n"
        "CONSTRAINTS: Competing land values for affordable housing; irrigation & pruning maintenance budgets during droughts.\n\n"
        "SOLUTION EXAMPLE: Multi-use linear greenways along flood canals and native drought-hardy shrubs replacing thirsty ornamental turf lawns.",
        "Kaitkan ruang hijau dengan fungsi ekologis ganda (peneduh panas + resapan banjir), bukan sekadar keindahan.",
        ["urban heat island", "stormwater retention", "native drought-hardy species", "linear greenways", "preventative well-being"],
    ),
    _entry(
        "SMP-IDEA-03", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Technology in Education & Literacy", "Band 8.0",
        "Nuanced trade-offs between interactive adaptive simulations, distraction risks, and socio-economic equity in classrooms.",
        "ADVANTAGES: Interactive 3D science labs bridge missing rural lab equipment; offline speech & flashcard tools adapt pacing cleanly; screen-readers empower visually impaired learners.\n\n"
        "RISKS: Notification fatigue splits deep reading comprehension; device disparities widen gaps unless schools loan hardware.\n\n"
        "POLICY RULE: Pair tactile paper note-taking for deep synthesis with focused offline digital drills.",
        "Hindari kalimat klise 'technology is a double-edged sword'; jelaskan langsung bagaimana notifikasi mengganggu memori kerja.",
        ["notification fatigue", "tactile note-taking", "hardware equity", "deep comprehension", "adaptive pacing"],
    ),
    _entry(
        "SMP-IDEA-04", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Sustainable Tourism & Cultural Heritage", "Band 8.0",
        "Managing visitor revenue against overtourism pressures on housing, coastal reefs, and historic quarters.",
        "BENEFITS: Funds restoration of crumbling monuments, sustains traditional weaving and culinary crafts, and diversifies rural income beyond seasonal crops.\n\n"
        "DRAWBACKS: Short-term holiday rentals inflate local apartment prices; cruise surges strain water tables and coral reefs.\n\n"
        "REMEDY: Timed entry caps at fragile sites plus earmarking tourist lodging levies strictly for municipal housing and trail upkeep.",
        "Bedakan pariwisata massal musiman vs pariwisata berbasis komunitas agar analisis Task 2 lebih tajam.",
        ["overtourism", "housing displacement", "seasonal income", "timed entry caps", "earmarked levies"],
    ),
    _entry(
        "SMP-IDEA-05", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Preventive Public Health vs Acute Treatment", "Band 8.0",
        "Balancing hospital emergency capacity with nutrition labeling, walkable sidewalks, and clean-air prevention.",
        "WHY PREVENTION MATTERS: Subsidizing neighborhood sports halls, front-of-pack sugar/sodium labels, and shaded cycle lanes lowers chronic diabetes and cardiac hospital admissions years ahead.\n\n"
        "WHY ACUTE FUNDING REMAINS ESSENTIAL: Genetic illness, trauma accidents, and aging demographics still depend on well-staffed clinics and diagnostic scanners.\n\n"
        "BALANCED VIEW: Treat preventive design inside schools and streets as protecting hospitals from avoidable overload.",
        "Jangan menempatkan pencegahan dan perawatan darurat sebagai hal yang saling meniadakan.",
        ["preventative infrastructure", "avoidable overload", "front-of-pack labeling", "sedentary habits", "hospital triage capacity"],
    ),
    _entry(
        "SMP-IDEA-06", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Vocational Apprenticeships vs University Degrees", "Band 8.0",
        "Arguments on youth employability, paid trades training (solar, nursing, HVAC, carpentry), and lifelong reskilling.",
        "CASE FOR APPRENTICESHIPS: Paid on-the-job training keeps young adults debt-free while meeting acute shortages in heat-pump installation, nursing support, and precision machining.\n\n"
        "CASE FOR UNIVERSITY DEGREES: Broad analytical literacy, scientific inquiry, and interdisciplinary communication remain vital for medicine, civic law, and R&D.\n\n"
        "SOLUTION: Seamless credit bridges letting skilled technicians top up applied engineering degrees later without starting over.",
        "Tekankan martabat setara dan jembatan mobilitas antara vokasi terapan dan gelar riset.",
        ["acute skill shortages", "debt-free entry", "precision trades", "credit bridges", "lifelong reskilling"],
    ),
    _entry(
        "SMP-IDEA-07", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Food Waste, Packaging & Local Supply Chains", "Band 8.0",
        "Cold-chain losses, date-label confusion ('Best Before' vs 'Use By'), and community composting solutions.",
        "ROOT CAUSES: Confusing 'best-before' quality dates lead households to discard edible produce; oversized multipacks penalize solo households; missing rural cold storage spoils harvests before market.\n\n"
        "HIGH-IMPACT SOLUTIONS: Clear two-tier date labeling, zero-packaging bulk grain dispensers, and smartphone alerts connecting bakeries with shelters before closing time.",
        "Poin label 'Best Before' (mutu rasa) vs 'Use By' (keamanan pangan) memberi contoh sangat konkret untuk Task 2.",
        ["edible produce", "date-label literacy", "cold-chain gaps", "bulk dispensers", "landfill methane"],
    ),
    _entry(
        "SMP-IDEA-08", "IELTS_IDEAS", "BOTH",
        "IELTS Idea Bank: Media Literacy & Critical Consumption", "Band 8.0",
        "Equipping citizens to verify headlines, data charts, and sponsored influencers in an attention economy.",
        "WHY CRITICAL READING MATTERS: Viral headlines strip nuanced caveats from medical studies and manufacture outrage for ad clicks.\n\n"
        "EDUCATIONAL TOOLS: Teaching teenagers lateral reading (checking primary sources and methodology notes before sharing) alongside basic chart-axis literacy (spotting truncated y-axes).",
        "Contoh 'truncated y-axes' menunjukkan pemahaman tajam atas literasi data modern.",
        ["attention economy", "lateral reading", "primary sources", "truncated axes", "nuanced caveats"],
    ),

    # --- 18 SPEAKING_CUE_CARD (60s prep, 120s speak) ---
    _entry(
        "SMP-SPK-01", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 1: A Skill You Learned Outside Formal Classes", "Band 8.5",
        "Describe a practical skill you learned on your own or from a family member outside school.",
        "One practical skill I taught myself outside university lectures was soldering and repairing small household audio cables and desk lamps. About three years ago, my favorite study headphones lost sound in one ear right before midterms, and replacing them felt wasteful.\n\n"
        "I borrowed a basic soldering iron from my uncle, watched a clear diagram guide on stripped copper joints, and practiced steadily on scrap wire from broken chargers first. My very first joint looked lumpy and snapped when I tugged it gently, which taught me immediately why clean flux and steady heat matter.\n\n"
        "Since then, fixing frayed charger sleeves or loose switches takes fifteen minutes at my desk, saves money, and makes me far less anxious whenever everyday electronics start flickering.",
        "Durasi ideal ~105–120 detik dengan cerita detail konkret (headphone sebelum UTS), satu kendala nyata ('lumpy first joint'), serta refleksi.",
        ["solder", "frayed sleeve", "scrap wire", "lumpy joint", "self-reliant"],
        ["What skill it is and when you learned it", "Who helped you or which resources you used", "What challenge you faced initially", "Why learning it remains useful today"],
        ["Do you think schools spend enough time teaching practical repair skills?", "Why do younger consumers replace broken gadgets quickly today?", "Can online video tutorials fully replace hands-on mentors?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-02", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 2: A Quiet Public Place You Enjoy Visiting", "Band 8.0",
        "Describe a peaceful public garden, library, or waterfront spot in your city where you like to unwind.",
        "A peaceful public spot I try to visit most Sunday mornings is the botanical conservatory pavilion beside our city's old canal lock. It sits roughly twenty minutes by bus from busy downtown markets, yet the moment you step past the cedar gate, street traffic drops into a gentle hush.\n\n"
        "Inside, tall glass panes filter soft morning light onto stone benches surrounded by ferns, wild ginger, and a small koi basin. I usually bring a paper novel or notebook, sit near the eastern glass wall for an hour, and jot down weekly plans away from phone notifications.\n\n"
        "I value that pavilion deeply because modern apartment living rarely offers quiet greenery without expecting you to buy overpriced coffee just to sit down.",
        "Menggambarkan suara, cahaya, jarak tempuh, serta alasan pribadi yang tulus dengan intonasi deskriptif.",
        ["gentle hush", "filtered sunlight", "stone benches", "jot down plans", "unhurried atmosphere"],
        ["Where this place is located", "What it looks and sounds like", "What you typically do there", "Why it matters for your routine"],
        ["Why are free quiet public spaces increasingly important in dense cities?", "Should municipalities limit commercial stalls inside neighborhood parks?", "How do green spaces affect community interaction across ages?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-03", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 3: An Honest Mistake That Taught You a Useful Habit", "Band 8.0",
        "Describe a minor mistake at work, school, or while traveling that taught you something lasting.",
        "An unforgettable slip-up happened during my second year of college when I confused 24-hour and 12-hour departure formats while booking an overnight bus home. I arrived confidently at the terminal at 08:15 in the morning—completely unaware my ticket had been stamped for 20:15 the night before!\n\n"
        "Naturally, the clerk couldn't refund a missed departure, so I had to pay extra for a standby seat four hours later and spent half the morning sitting beside luggage lockers reading notes. That sting cured my carelessness permanently.\n\n"
        "Ever since, I double-check arrival and departure dates in two calendar views immediately after purchasing any ticket and set a reminder twenty-four hours prior.",
        "Memakai Past Perfect ('had been stamped') alami dalam alur cerita dan menutup dengan perubahan kebiasaan konkret.",
        ["unforgettable slip-up", "standby seat", "stung", "double-check", "24-hour format"],
        ["When and where the mistake occurred", "How you realized something went wrong", "How you resolved the immediate trouble", "What lasting habit changed afterward"],
        ["Why do people sometimes hide mistakes instead of admitting them early?", "How should mentors react when trainees make honest errors?", "Has automation reduced everyday human scheduling errors?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-04", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 4: A Book or Documentary That Changed Your Perspective", "Band 8.5",
        "Describe an informative non-fiction book, article, or documentary that reshaped how you view an everyday topic.",
        "A short documentary that shifted how I view everyday street design was a forty-minute film about nocturnal urban wildlife and light pollution along suburban waterways. I stumbled across it at a local community library screening last autumn.\n\n"
        "Before watching, I had assumed bright white floodlights everywhere automatically meant safer sidewalks. Instead, marine and insect biologists demonstrated how harsh unshielded blue-white streetlamps disorient migrating moths and nocturnal pollinators, whereas warm downward-shielded amber fixtures keep paths clear for walkers while letting riverbanks stay ecologically calm.\n\n"
        "Seeing before-and-after street photos in real neighborhoods changed how I look at every lamppost on evening walks.",
        "Menunjukkan kosakata topikal akurat ('downward-shielded', 'nocturnal pollinators', 'disorient') tanpa terasa kaku.",
        ["stumbled across", "unshielded glare", "disorient pollinators", "downward-shielded", "ecologically calm"],
        ["What the book or film covered", "When and why you chose it", "Which specific detail surprised you most", "How it altered your daily perspective"],
        ["Do people learn complex science better through short films or long books?", "What makes public documentaries trustworthy rather than sensational?", "Should public broadcasters fund educational science series?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-05", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 5: Helping a Neighbor or Stranger Solve a Problem", "Band 8.0",
        "Describe an occasion when you stepped in to help someone solve a practical issue.",
        "Last rainy November afternoon, I helped an elderly neighbor carry groceries upstairs and troubleshoot her frozen water heater pilot switch. She had been standing beside the mailbox holding two soaked paper bags because the building elevator was paused for cable maintenance.\n\n"
        "Once we carried everything safely up three flights of stairs, she mentioned her kitchen tap ran freezing cold since morning. I checked the hallway fuse panel gently, spotted a tripped safety breaker switch, and reset it after confirming no water touched any outlets.\n\n"
        "Hearing the kettle and tap warm up five minutes later—and sharing warm ginger tea at her dining table—turned a dreary rainy commute into the highlight of my week.",
        "Kontras suasana hujan vs hangatnya interaksi tetangga memberi tekstur alami Speaking Band 8.",
        ["cable maintenance", "soaked bags", "tripped breaker", "dreary commute", "highlight of the week"],
        ["Who needed help and what went wrong", "How you got involved", "What steps solved the issue", "How both of you felt afterward"],
        ["Are modern apartment neighbors less likely to help one another than rural villagers?", "What small community designs encourage neighbors to look out for seniors?", "Should schools reward civic kindness formally or keep it informal?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-06", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 6: An Outdoor Walk or Cycling Route You Recommend", "Band 8.0",
        "Describe a scenic walking or cycling path you would recommend to a visitor.",
        "Whenever visiting friends ask for a two-hour walk away from crowded malls, I always take them along the old disused railway trail running west from Pine Station to Meadow Bridge. Years ago the city lifted rusted tracks and laid crushed limestone framed by wildflowers and tall sycamores.\n\n"
        "Because the gradient stays nearly flat like historic train lines, grandparents pushing strollers and weekend cyclists share the wide lane effortlessly without motor traffic. Halfway along, a wooden viewing platform overlooks wetlands where egrets wade quietly in the afternoon sun.\n\n"
        "It offers visitors a surprising slice of local birdsong and fresh air right inside city limits.",
        "Menjelaskan detail fisik ('crushed limestone', 'flat gradient', 'viewing platform') dengan lancar.",
        ["disused railway", "crushed limestone", "flat gradient", "share effortlessly", "slice of birdsong"],
        ["Where the route begins and ends", "Who typically uses it", "What scenery stands out halfway", "Why visitors enjoy it"],
        ["Why is converting disused railways into green trails popular globally?", "Should bicycles and pedestrians have separated lanes on shared paths?", "Does outdoor walking improve urban neighborhood safety?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-07", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 7: A Community Event or Street Festival You Attended", "Band 8.0",
        "Describe a lively neighborhood festival, market, or cultural gathering you enjoyed recently.",
        "Last spring our riverside district hosted an open-air night lantern and culinary market along four closed traffic blocks. Unlike huge commercial concerts with pricey entrance gates, admission was free and neighborhood bakeries, pottery stalls, and student acoustic trios lined the cobblestones.\n\n"
        "What struck me most was the intergenerational warmth: teenagers helped hang paper lanterns between oak branches while grandparents taught small children how to fold woven palm leaves around spiced rice.\n\n"
        "Sharing roasted corn on communal wooden benches reminded everyone how vibrant streets feel when cars step aside for an evening.",
        "Kaya observasi sosial ('intergenerational warmth', 'cars step aside') yang menyambung mulus ke Part 3.",
        ["open-air market", "cobblestones", "intergenerational warmth", "communal benches", "vibrant"],
        ["Where and when the event took place", "What stalls and activities stood out", "Who attended alongside you", "Why it felt memorable"],
        ["Do local street festivals preserve traditions or merely turn them into tourism products?", "Why do people enjoy crowded outdoor markets more than sterile shopping centers?", "How should cities manage noise and litter during street celebrations?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-08", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 8: A Well-Organized Colleague or Mentor You Admire", "Band 8.0",
        "Describe someone you worked or studied with whose planning habits impressed you.",
        "A colleague whose calm organization transformed our hectic lab projects is Farah, our senior coordinator during my internship. Whenever five deadlines landed in the same week, the rest of us tended to panic or overwrite shared spreadsheets.\n\n"
        "Farah introduced a crisp ten-minute Monday stand-up and color-coded checklist divided strictly into 'Blocked', 'Reviewing', and 'Done'. Whenever someone hit an equipment snag, she asked calmly what alternative test could run first instead of assigning blame.\n\n"
        "Working alongside her taught me that genuine leadership looks quieter and more systematic than dramatic speeches—it removes obstacles before frustration builds.",
        "Menggunakan rincian konkret ('color-coded checklist', 'ten-minute Monday stand-up') + refleksi kepemimpinan.",
        ["hectic", "crisp stand-up", "equipment snag", "assign blame", "systematic"],
        ["Who this person is and your connection", "Which organizing habits set them apart", "One moment those habits helped the team", "What lesson you still apply today"],
        ["Are people born organized, or is planning purely a trained habit?", "When does over-planning slow creative teamwork down?", "How can managers support overwhelmed junior employees fairly?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-09", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 9: A Device or App That Simplifies Your Study Routine", "Band 8.0",
        "Describe a piece of technology or software tool (other than a phone itself) you find genuinely useful.",
        "Beyond a laptop, the study tool I rely on most is an e-ink tablet with a matte paper-like screen that contains zero social apps or browser pop-ups. I saved up for a second-hand model two years ago while preparing dense academic reading packets.\n\n"
        "Unlike glowing backlit LCD screens that tire my eyes after nine p.m., its reflective display reads just like crisp newsprint under a desk lamp, and a single charge stretches easily across three weeks. Best of all, without message banners interrupting every paragraph, I finish twenty-page essays in half the usual time.\n\n"
        "Choosing a deliberately limited single-purpose tool restored my focus far better than any productivity app.",
        "Alasan perbandingan layar backlit vs e-ink & distraksi sangat jelas dan komunikatif.",
        ["matte screen", "backlit glare", "newsprint", "single-purpose tool", "uninterrupted focus"],
        ["What the tool is and how you got it", "Key differences from standard devices", "How you use it weekly", "Why you prefer its simplicity"],
        ["Do multi-purpose smartphones distract students more than they assist?", "Will printed textbooks disappear completely from university libraries?", "How can designers make educational apps less addictive?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-10", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 10: A Memorable Shared Meal With Family or Friends", "Band 8.0",
        "Describe a special dinner or lunch you shared with people important to you.",
        "One shared dinner I still picture vividly was a Sunday potluck celebrating my younger sister's university acceptance letter at our grandparents' wooden veranda. Instead of booking a noisy restaurant downtown, four aunts, two cousins, and close neighbors each brought one homemade dish in glass containers.\n\n"
        "My grandmother cooked spiced yellow rice with toasted coconut, while my sister baked slightly lopsided lemon tarts from scratch. We squeezed around two folding tables strung beneath warm fairy lights and swapped stories about my grandfather's first train trip fifty years ago.\n\n"
        "It reminded me that unhurried laughter over imperfect home cooking outshines any pricey five-course menu.",
        "Kosakata sensorik ('wooden veranda', 'lopsided lemon tarts', 'fairy lights') memperkaya kelancaran deskriptif.",
        ["potluck", "veranda", "from scratch", "lopsided", "unhurried laughter"],
        ["What the occasion celebrated", "Who cooked and joined", "What food stood out", "Why the atmosphere felt special"],
        ["Why do busy urban families eat shared meals together less often now?", "Are traditional family recipes worth documenting in writing?", "How do food habits shape national cultural identity?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-11", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 11: Learning a Second Language Challenge & Breakthrough", "Band 8.5",
        "Describe a challenging moment you experienced while learning another language and how you overcame it.",
        "A real hurdle in my English journey was understanding rapid natural connected speech in unscripted radio interviews, even though I scored decently on written grammar exercises. Words kept blurring together like 'gonna' or 'should've' faster than my ear could separate them.\n\n"
        "Rather than replaying whole twenty-minute podcasts passively, I started 'shadowing' short ninety-second dialogue clips—listening once without text, writing down missing prepositions, and mimicking speaker rhythm aloud while reading the transcript.\n\n"
        "Within eight weeks of ten-minute morning sessions, subtle linking sounds finally clicked cleanly into separate meanings, boosting both my listening accuracy and spoken confidence.",
        "Memakai metode konkret ('ninety-second shadowing') dengan hasil terukur.",
        ["connected speech", "blurring together", "shadowing", "mimicking rhythm", "clicked cleanly"],
        ["Which skill caused frustration", "Why textbook study wasn't enough", "Which daily technique helped", "How your confidence shifted"],
        ["Why can adults feel more self-conscious speaking a new language than children?", "Does living abroad guarantee fluency without deliberate practice?", "How might AI voice tools help or hinder real conversation readiness?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-12", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 12: A Museum, Exhibition, or Science Center Visit", "Band 8.0",
        "Describe an interesting museum or exhibition you visited and what captured your attention.",
        "Last winter I spent three fascinated hours inside a regional maritime history exhibit showcasing how nineteenth-century sailors mapped reefs using brass sextants and lead sounding lines. I visited on a quiet Wednesday morning after reading an essay about coastal cartography.\n\n"
        "The highlight wasn't a gold treasure chest, but a humble salt-stained leather logbook open to pages filled with hand-sketched headland silhouettes and wind tables drawn in brown ink by lantern light.\n\n"
        "Standing beside modern satellite screens in the next room, I felt genuine awe at the patience and observational discipline early navigators carried aboard wooden decks.",
        "Perbandingan konkret antara masa lampau ('salt-stained logbook') dan masa kini ('satellite screens').",
        ["brass sextants", "salt-stained logbook", "silhouettes", "observational discipline", "genuine awe"],
        ["Where the museum is located", "What exhibits stood out", "Why one item drew your curiosity", "How it compared with modern tools"],
        ["Should public museums stay free for residents or charge modest tickets?", "How can exhibitions engage school children without relying purely on video screens?", "What types of local history deserve better preservation today?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-13", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 13: A Long-Term Goal You Are Currently Working Toward", "Band 8.0",
        "Describe a personal academic or career goal you plan to achieve within the next two years.",
        "A central goal I am actively preparing for right now is securing a graduate research fellowship in sustainable urban water engineering next autumn. Water infrastructure fascinates me because seasonal floods and dry spells often strike the exact same river basins within months of one another.\n\n"
        "To prepare methodically, I split my evenings between sharpening IELTS academic writing and assembling a portfolio of two small stormwater modeling projects using open-source rainfall datasets. My weekly progress tracker highlights weak grammar patterns so every practice session stays targeted.\n\n"
        "Reaching this milestone would allow me to study green flood-sponge neighborhoods alongside international hydrology mentors.",
        "Terhubung autentik dengan perjalanan belajar TOEFL/IELTS pengguna saat ini.",
        ["research fellowship", "river basins", "methodically", "stormwater modeling", "flood-sponge neighborhoods"],
        ["What the goal is", "Why this field interests you", "What weekly steps you take", "How achieving it will shape your future"],
        ["Do strict deadlines motivate people more than flexible self-paced goals?", "Why do many adults abandon New Year resolutions by February?", "How should universities evaluate applicants beyond standardized test scores?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-14", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 14: A Short Trip Interrupted by Unexpected Weather", "Band 8.0",
        "Describe an outdoor trip or journey where sudden weather forced you to change plans.",
        "Two summers ago my cousins and I planned an early sunrise hike along a highland crater ridge, only for dense mountain fog and horizontal drizzle to blanket the trailhead twenty minutes after arrival. Visibility dropped below ten meters, turning steep volcanic gravel slick and unsafe.\n\n"
        "Instead of pushing stubbornly upward for a photo nobody could see, we turned back early, ducked into a small hillside tea roastery near the parking gate, and spent two cozy hours sampling roasted mountain leaves while chatting with the grower about frost seasons.\n\n"
        "Oddly enough, none of us remember missing the summit anymore—we remember drying soaked jackets beside a warm stove and learning how tea leaves get rolled.",
        "Cerita luwes, perubahan rencana adaptif, dan penutup berkesan.",
        ["horizontal drizzle", "slick gravel", "pushing stubbornly", "tea roastery", "cozy detour"],
        ["Where you intended to go", "How the weather changed suddenly", "What backup plan you chose", "Why the trip turned out enjoyable anyway"],
        ["How can local tourism boards warn hikers reliably without causing panic?", "Does unpredictable weather affect domestic travel insurance choices?", "Why do people enjoy recounting travel mishaps years later?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-15", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 15: A Small Habit That Improved Your Health or Focus", "Band 8.0",
        "Describe a modest daily routine you adopted that improved your concentration or physical well-being.",
        "A remarkably simple habit that transformed my afternoon slump is taking a screen-free twenty-minute brisk walk immediately after lunch—leaving my phone inside my backpack pocket rather than scrolling headlines on a bench.\n\n"
        "I adopted this routine six months ago when afternoon lectures started feeling foggy and heavy around 14:00. Just looping twice around the neighborhood canal path lets fresh daylight reset my alertness and digests lunch comfortably before sitting back down at a desk.\n\n"
        "It requires zero gym membership, fancy smartwatch, or strict willpower, yet keeps my evening study stamina noticeably steadier.",
        "Menggunakan perbandingan konkret dan bahasa harian yang alami ('afternoon slump', 'foggy').",
        ["afternoon slump", "brisk walk", "reset alertness", "screen-free", "stamina"],
        ["What the habit involves", "When and why you started it", "How easy it is to keep consistent", "What concrete difference you notice"],
        ["Why do modest tiny habits often outlast ambitious fitness overhauls?", "How can office buildings nudge workers to move slightly more each day?", "Is sleep quality more foundational than daytime exercise for memory?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-16", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 16: A Handcrafted Object You Own or Gave Someone", "Band 8.0",
        "Describe a handmade item—pottery, woodwork, textile, or card—that carries special meaning.",
        "One modest object sitting beside my desk lamp is a stoneware coffee mug thrown on a potter's wheel by my older brother during a weekend ceramics course. Its glaze blends muted sea-green and speckled clay around a slightly uneven thumb rest along the handle.\n\n"
        "Because factory porcelain cups look identical down to the millimeter, those subtle finger ridges actually feel warmer and more human each morning. Even a tiny kiln bubble near the rim reminds me of the pride on his face when he wrapped it in brown paper for my birthday.\n\n"
        "If anything ever chipped it, I would glue it with gold-tinted resin rather than tossing it away.",
        "Deskripsi objek material sangat jelas ('speckled clay', 'thumb rest', 'kiln bubble').",
        ["stoneware", "potter's wheel", "speckled clay", "finger ridges", "kiln bubble"],
        ["What the item is and who made it", "What materials and details make it unique", "When you use or look at it", "Why it means more than store-bought gifts"],
        ["Why are handmade crafts gaining popularity again in automated economies?", "Do young consumers appreciate traditional artisan work enough to pay fair prices?", "What makes a thoughtful gift memorable regardless of cost?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-17", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 17: An Important Civic Decision in Your Neighborhood", "Band 8.0",
        "Describe a recent local improvement—such as a bike lane, market renovation, or recycling rule—where you live.",
        "Six months ago our district council converted a cramped two-lane side street behind the primary school into a one-way road paired with a curb-protected bicycle lane and wider tree planters. Initially, several shopkeepers worried losing six curbside parking bays would scare lunchtime customers away.\n\n"
        "Wait-and-see skepticism faded quickly once families realized children could scoot or bike to school gates without dodging turning sedans, and two corner bakeries placed small sidewalk benches beside the new shade trees.\n\n"
        "Watching anxious morning drop-offs turn into calmer neighborhood walks showed me how smart local pilots win critics over through lived results.",
        "Mengangkat dinamika skeptisisme awal vs hasil teramati secara berimbang.",
        ["curb-protected lane", "curbside parking", "wait-and-see skepticism", "dodging traffic", "lived results"],
        ["What local change occurred", "Who supported or opposed it initially", "How daily street life shifted afterward", "How residents view it now"],
        ["Why do residents often oppose street changes before seeing pilot trials?", "How should town councils gather feedback from busy working renters, not just vocal retirees?", "Which urban infrastructure upgrade offers the highest safety gain per dollar?"],
        prep_seconds=60, speak_seconds=120,
    ),
    _entry(
        "SMP-SPK-18", "SPEAKING_CUE_CARD", "BOTH",
        "Cue Card 18: A Memorable Presentation or Talk You Delivered or Watched", "Band 8.5",
        "Describe a talk, seminar, or classroom presentation that kept the audience genuinely engaged.",
        "One presentation I remember effortlessly was a fifteen-minute guest talk by an urban acoustics engineer at our university auditorium. Instead of crowding twenty-five slides with tiny spreadsheets, she opened in complete silence for five seconds and then played three raw street recordings recorded fifty meters apart.\n\n"
        "We could hear immediately how one hedge row of dense evergreen shrubs softened high-frequency tire hiss far more than a bare concrete wall, which actually bounced echoes back onto balconies. Every slide carried one simple wave diagram paired with plain language.\n\n"
        "Her talk proved that great communicators respect listeners' ears with clear structure, live contrast, and zero filler jargon.",
        "Mengamati teknik retorika pembicara ('five seconds of silence', 'live audio contrast', 'zero jargon').",
        ["auditorium", "raw street recordings", "high-frequency hiss", "bounced echoes", "filler jargon"],
        ["Who gave the talk and where", "What topic it covered", "Which technique made it memorable", "What takeaway shaped how you present"],
        ["What separates an engaging technical talk from a boring lecture?", "Why do speakers often overload presentation slides with tiny paragraphs?", "Can concise storytelling coexist with rigorous scientific accuracy?"],
        prep_seconds=60, speak_seconds=120,
    ),
]


def main() -> int:
    OUT_PATH.parent.mkdir(parents=True, exist_ok=True)
    doc = {
        "schemaVersion": 1,
        "totalEntries": len(SAMPLE_ENTRIES),
        "entries": SAMPLE_ENTRIES,
    }
    OUT_PATH.write_bytes((json.dumps(doc, indent=2, ensure_ascii=False) + "\n").encode("utf-8"))
    print(f"Generated {len(SAMPLE_ENTRIES)} sample bank entries -> {OUT_PATH}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
