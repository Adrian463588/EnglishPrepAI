"""TOEFL ITP Level 2 full pack builder (95 items / 70 minutes: 30 L + 25 S + 40 R)."""

import re
from pack_schema_helpers import make_q, rotated_mcq

_L2_PART_A = [
    ("Should I bring my lab coat for Tuesday's safety briefing?", [("M", "No need yet—we're only touring the hallway closets first."), ("W", "Wait, don't we weigh glass beakers tomorrow?"), ("N", "What will students do during Tuesday's briefing?")], ["Tour the safety equipment storage hallway", "Run chemical heating trials all afternoon", "Wash dirty laboratory coats outdoors", "Take a two-hour written physics test"], 0, "ITP2-MOD-01"),
    ("Has the campus bike repair stand opened behind the gym?", [("W", "They mounted the air pump yesterday, though wrenches won't arrive until Friday."), ("M", "Good—at least I can fill my flat front tire today."), ("N", "What can the man do at the repair stand today?")], ["Pump air into his flat bicycle tire", "Replace worn steel brake cables", "Buy a brand-new helmet inside the gym", "Wait until Friday just to inflate a tire"], 0, "ITP2-MOD-01"),
    ("Are we still reading Chapter Four before Monday's study club?", [("M", "Didn't you see Hannah's text? She moved Chapter Four to Thursday so we can finish math homework."), ("W", "What a relief! My algebra sheet still needs three pages."), ("N", "What does the woman mean?")], ["She is glad the reading chapter was delayed until Thursday.", "She already read Chapters Four through Seven.", "Hannah canceled the math study club permanently.", "Both students prefer finishing algebra on Sunday night."], 0, "ITP2-MOD-01"),
    ("Why is the library photocopy printer flashing an amber light?", [("W", "Wait until the clerk refills the paper tray under drawer two."), ("M", "Got it—I thought the toner cartridge died."), ("N", "Why did the printer stop working?")], ["Its lower tray ran out of paper.", "The ink toner cartridge ran dry.", "Students unplugged its power cord.", "Drawers one and two jammed completely."], 0, "ITP2-MOD-01"),
    ("Do you prefer studying vocabulary flashcards alone or in pairs?", [("M", "Pairs help me check spoken pronunciation faster, though quiet morning cards work too."), ("W", "Let's test twenty irregular verbs together after lunch then."), ("N", "What will the speakers probably do after lunch?")], ["Quiz each other aloud on irregular verbs", "Skip lunch to sleep inside the dorm", "Trade broken audio headsets at the desk", "Buy new Spanish grammar workbooks"], 0, "ITP2-MOD-01"),
    ("Did the geography bus already pull away from North Gate?", [("W", "Hurry—you can still catch it while passengers load backpacks!"), ("M", "Great, let me grab my compass clipboard!"), ("N", "What does the woman imply?")], ["The bus has not left North Gate yet.", "The geography trip left fifteen minutes ago.", "Passengers must carry backpacks across campus.", "North Gate buses closed for repairs."], 0, "ITP2-MOD-01"),
    ("Could you lend me an extra dry-erase marker for our group board?", [("M", "My green one ran dry, so take my blue marker instead."), ("W", "Blue shows up clearly anyway—thanks!"), ("N", "What does the man offer the woman?")], ["A working blue whiteboard marker", "A brand-new green marker pack", "An electronic presentation pointer", "White chalk from another classroom"], 0, "ITP2-MOD-01"),
    ("Why did our botany field notebook stay locked inside Room 105?", [("W", "Because Mr. Chen locked the cabinet right after the bell rang."), ("M", "Right, let's catch him before he leaves for lunch."), ("N", "Why can't the students open the cabinet yet?")], ["Mr. Chen already locked the room after class ended.", "Notebooks were shipped to a printing facility.", "Room 105 keys broke inside the door lock.", "No students turned in notebooks today."], 0, "ITP2-MOD-01"),
    ("Is the afternoon choir rehearsal inside Music Hall 2?", [("M", "Actually, piano tuners are using Hall 2, so choir shifted next door to Room 4."), ("W", "Thanks for catching me before I climbed the wrong stairs!"), ("N", "Where should the woman go for choir rehearsal?")], ["Room 4 next door", "Music Hall 2 upstairs", "The main gymnasium balcony", "Outdoor courtyard steps"], 0, "ITP2-MOD-01"),
    ("How did your short grammar quiz go this morning?", [("W", "A piece of cake once I ignored prepositional clutter between subject and verb."), ("M", "Smart habit—I nearly tripped on Question Six myself."), ("N", "What does the woman mean?")], ["Finding subjects cleanly made the quiz feel easy.", "She brought baked cake for her classmates.", "Question Six forced everyone to retake the quiz.", "Prepositions ruined her quiz performance."], 0, "ITP2-MOD-01"),
    ("Should we buy the paperback dictionary or check one out upstairs?", [("M", "Why spend money when the third-floor reference shelf holds ten fresh copies?"), ("W", "True—let's borrow a reference desk copy right now."), ("N", "What will the speakers probably do?")], ["Use a free library copy upstairs", "Order hardcover editions online", "Sell old dictionaries at the bookstore", "Ask classmates for loose change"], 0, "ITP2-MOD-01"),
    ("Why didn't Leo join today's track warm-up?", [("W", "He pulled a muscle jogging yesterday, so the coach told him to rest indoors."), ("M", "I'll bring him our physics handouts after practice."), ("N", "Why is Leo absent from practice?")], ["He is resting due to a mild leg injury.", "He transferred to another athletic team.", "The coach moved practice indoors permanently.", "He missed his physics handout earlier."], 0, "ITP2-MOD-01"),
    ("Can we keep the greenhouse skylight propped open overnight?", [("M", "Better close it—evening forecasts call for sudden spring frost."), ("W", "Good catch! Cold wind would nip the tomato seedlings."), ("N", "Why should the skylight be closed tonight?")], ["Cold overnight frost could harm young plants.", "Heavy snow is already blocking skylights.", "Spring breezes help dry greenhouse shelves.", "Tomato plants need complete midnight darkness."], 0, "ITP2-MOD-01"),
    ("Do you know if cafeteria soup lines close at one-thirty?", [("W", "Lines shut at two sharp on weekdays, though sandwiches stay out till four."), ("M", "Plenty of time to grab lunch after lab cleanup then."), ("N", "What does the woman explain about cafeteria hours?")], ["Hot soup stays available until two o'clock.", "Cafeteria doors lock completely at one-thirty.", "Sandwiches sell out before noon daily.", "Students may not eat after laboratory class."], 0, "ITP2-MOD-01"),
    ("How long does our geology slide presentation need to last?", [("M", "Five minutes flat—Mr. Adams sets a sand timer right on the podium."), ("W", "Let's rehearse twice so we don't cut our conclusion short."), ("N", "What rule applies to the presentation?")], ["Groups must keep within a five-minute time limit.", "Presentations should last fifteen minutes minimum.", "Mr. Adams forbids podium slides.", "Each speaker must skip the conclusion."], 0, "ITP2-MOD-01"),
    ("Did Maya pick up her graded history map from Desk B?", [("W", "Not yet—she left right after class for her dentist checkup."), ("M", "Let's tell Mr. Brooks to hold it safely until Monday."), ("N", "Why is Maya's map still at Desk B?")], ["She went directly to a medical appointment.", "Mr. Brooks misplaced her graded assignment.", "She dropped her history class yesterday.", "Desk B locks immediately before noon."], 0, "ITP2-MOD-01"),
    ("Could we turn the study lounge fan down a notch?", [("M", "Sorry! Does this breeze scatter your flashcard stack?"), ("W", "Only the loose notes near the window edge."), ("N", "What is bothering the woman?")], ["Strong airflow is blowing her paper notes.", "The study lounge feels overly warm.", "The ceiling fan makes deafening noises.", "She lost her flashcards outside the window."], 0, "ITP2-MOD-01"),
    ("When does summer museum volunteer registration close?", [("W", "Forms are due Friday at noon, along with one teacher signature."), ("M", "Great, I'll ask Ms. Rivera to sign mine right after homeroom."), ("N", "What does the man need before Friday noon?")], ["A teacher's signature on his volunteer form", "Three letters from museum directors", "Fifty dollars for uniform fees", "Weekend bus tickets downtown"], 0, "ITP2-MOD-01"),
]

_L2_TALK_1 = [
    ("N", "Attention morning library visitors. Starting next Monday, ground-floor computer desks beside the front lobby will receive silent mechanical keyboards."),
    ("N", "During installation between eight and ten in the morning, please use backup terminals inside Study Room C upstairs."),
    ("N", "Regular quiet study booths and book checkout counters will stay open normally throughout the morning."),
]
_L2_TALK_2 = [
    ("N", "Hello outdoor biology club members. Saturday's wetland bird walk will depart from East Gate promptly at six-thirty to spot herons before midday heat."),
    ("N", "Bring waterproof boots or sturdy sneakers, since yesterday's rain left grassy footpaths muddy near the wooden boardwalk."),
    ("N", "Binoculars and laminated identification cards will be distributed cleanly aboard the school minibus."),
]
_L2_TALK_3 = [
    ("N", "Today's short study skill tip focuses on checking reading vocabulary in context. Before grabbing a dictionary whenever a tough adjective appears, read the sentence right after it carefully."),
    ("N", "Textbook authors frequently restate hard terms inside parentheses or offer contrast clues using words such as 'however' and 'unlike'."),
    ("N", "Practicing this fifteen-second pause builds reading confidence smoothly during timed sections."),
]


def _build_l2_listening() -> list[dict]:
    items = []
    for idx, (qtext, turns, opts, cidx, mod) in enumerate(_L2_PART_A, start=1):
        items.append(
            rotated_mcq(f"ITP-L2-01-Q{idx:03d}", "LISTENING", f"ITP L2 Listening Part A Q{idx}: {qtext}",
                        opts, cidx, "Simak maksud nyata dan rincian praktis pembicara kedua.", mod, "A2-B1",
                        seed=100 + idx, audio_id=f"ITP2-01-A{idx:02d}", audio_turns=turns)
        )
    talks = [
        ("T1", _L2_TALK_1, [
            ("Where are new quiet keyboards being installed next Monday?", ["Ground-floor computer desks near the front lobby", "Study Room C upstairs", "Outdoor picnic benches", "Music practice studios"], 0, "ITP2-MOD-02"),
            ("Between what morning hours will lobby computers be temporarily closed?", ["From eight until ten o'clock", "From noon until five", "Only on Sunday nights", "All week long"], 0, "ITP2-MOD-02"),
            ("Which library services remain open during keyboard installation?", ["Quiet study booths and book checkout counters", "Audio recording studios only", "Basement snack counters", "Cafeteria soup lines"], 0, "ITP2-MOD-02"),
            ("Where can visitors use computers while installation happens?", ["In Study Room C upstairs", "Inside the front bike shed", "At the downtown post office", "In Room 105 science lab"], 0, "ITP2-MOD-02"),
        ]),
        ("T2", _L2_TALK_2, [
            ("What time does Saturday's bird-watching bus leave East Gate?", ["At 6:30 a.m.", "At noon", "At 4:00 p.m.", "At 8:15 a.m."], 0, "ITP2-MOD-02"),
            ("Why should students wear waterproof boots or sturdy shoes?", ["Recent rain left wetland grass paths muddy.", "Sand dunes get extremely hot before six.", "The boardwalk requires steel-toed hiking plates.", "River water floods the parking lot completely."], 0, "ITP2-MOD-02"),
            ("Where will binoculars and bird guide cards be handed out?", ["Onboard the school minibus", "Inside the East Gate office Tuesday", "At the campus library desk", "Near the gym lockers"], 0, "ITP2-MOD-02"),
            ("Why do club members depart early in the morning?", ["To observe wading herons before midday heat rises", "To avoid heavy evening highway concerts", "Because boardwalk gates lock at eight", "Because rain resumes at nine sharp"], 0, "ITP2-MOD-02"),
        ]),
        ("T3", _L2_TALK_3, [
            ("What study technique does the speaker recommend before opening a dictionary?", ["Read the immediate surrounding sentences for definition or contrast cues", "Skip the entire reading passage calmly", "Look up every preposition first", "Guess based purely on word length"], 0, "ITP2-MOD-05"),
            ("Which words signal useful contrast clues according to the talk?", ["Words such as 'however' and 'unlike'", "Page header numbers", "Only capital city names", "Pronouns like 'everyone'"], 0, "ITP2-MOD-05"),
            ("How long should readers pause to test surrounding context first?", ["About fifteen seconds", "At least ten minutes", "Only one-tenth of a second", "Half an hour"], 0, "ITP2-MOD-05"),
            ("What benefit comes from practicing contextual word guessing?", ["Steadier reading pacing and confidence during timed sections", "Higher printing fees in libraries", "Replacing grammar study completely", "Shorter audio playback speeds"], 0, "ITP2-MOD-05"),
        ]),
    ]
    qnum = 19
    for tag, turns, qs in talks:
        aid = f"ITP2-01-{tag}"
        for sub_i, (qtext, opts, cidx, mod) in enumerate(qs):
            items.append(
                rotated_mcq(f"ITP-L2-01-Q{qnum:03d}", "LISTENING", f"ITP L2 Listening Talk ({tag} Q{qnum}): {qtext}",
                            opts, cidx, "Fokus pada rincian tempat, waktu, alasan, dan saran utama.", mod, "B1",
                            seed=200 + qnum, audio_id=aid, audio_turns=(turns if sub_i == 0 else None))
            )
            qnum += 1
    assert len(items) == 30
    return items


# ---- Structure & Written Expression (25 items: 12 Part A + 13 Part B) ----
_L2_S_A = [
    ("Last Wednesday, our astronomy club ___ five crisp photographs of lunar craters.", ["captured", "capture", "capturing", "were capture"], 0, "ITP2-MOD-03", "Penanda waktu 'Last Wednesday' memakai Simple Past ('captured')."),
    ("Every wooden desk inside Reading Room B ___ equipped with an individual reading lamp.", ["is", "are", "have", "were"], 0, "ITP2-MOD-03", "Subjek 'Every + singular noun' memakai kata kerja tunggal ('is')."),
    ("Community volunteers meet ___ Saturday mornings ___ eight o'clock to clean park trails.", ["on / at", "in / on", "at / in", "during / of"], 0, "ITP2-MOD-04", "Hari menggunakan 'on'; jam spesifik menggunakan 'at'."),
    ("This recycled paper feels noticeably ___ than standard bleached printer sheets.", ["thicker", "more thicker", "thickest", "most thick"], 0, "ITP2-MOD-04", "Comparative 'thick' dibentuk dengan '-er' ('thicker'), tanpa 'more'."),
    ("You can ___ healthy orchard soil slowly by adding composted oak leaves.", ["build", "builds", "building", "to build"], 0, "ITP2-MOD-04", "Sesudah modal 'can', gunakan verb dasar V1 ('build')."),
    ("Because the library elevator stopped working, visitors ___ climb two flights of stairs.", ["had to", "musted", "having", "ought"], 0, "ITP2-MOD-03", "Bentuk lampau keharusan untuk 'must' adalah 'had to'."),
    ("Neither Jason nor his younger brothers ___ missing yesterday's afternoon shuttle.", ["were", "was", "is", "has"], 0, "ITP2-MOD-03", "Pada 'Neither A nor B', kata benda terdekat jamak ('brothers') memakai 'were'."),
    ("Coastal fog cooled the bay breeze, ___ hikers walked comfortably until noon.", ["so", "because of", "although", "despite"], 0, "ITP2-MOD-04", "Menghubungkan sebab + akibat dua klausa lengkap membutuhkan 'so'."),
    ("The campus bookstore sells ___ inexpensive spiral notebooks for geometry class.", ["several", "much", "a little", "an"], 0, "ITP2-MOD-03", "'Notebooks' adalah nomina jamak terhitung sehingga memakai 'several'."),
    ("Before leaving the workshop, technicians must wipe down all steel ___ cleanly.", ["tools", "tooling", "a tool", "tool's"], 0, "ITP2-MOD-03", "Sesudah 'all', nomina terhitung 'tools' berbentuk jamak."),
    ("Ms. Rivera spoke ___ enough for every student in the back row to follow easily.", ["clearly", "clear", "clearness", "clearing"], 0, "ITP2-MOD-04", "Verb aksi 'spoke' diterangkan oleh adverb 'clearly'."),
    ("While ___ across the wooden footbridge, visitors often spot bright orange carp below.", ["walking", "walked it", "to walk", "walk"], 0, "ITP2-MOD-03", "Participle aktif reduksi sesudah 'While' memakai 'walking'."),
]

_L2_S_B = [
    ("[A] Every biology bench [B] along the north window [C] have two brass microscopes [D] stored neatly.", 2, "ITP2-MOD-03", "'Every biology bench' tunggal -> pakai 'has', bukan 'have'."),
    ("[A] Yesterday afternoon, [B] forty incoming freshmen [C] visit the city aquarium [D] with guides.", 2, "ITP2-MOD-03", "Penanda lampau 'Yesterday afternoon' mewajibkan Simple Past 'visited'."),
    ("[A] The east library wing [B] looks much more quieter [C] after acoustic ceiling panels [D] were hung.", 1, "ITP2-MOD-04", "Comparative ganda 'more quieter' keliru -> ganti 'quieter'."),
    ("[A] Our school robotics showcase [B] starts in Friday afternoon [C] inside [D] the main gymnasium.", 1, "ITP2-MOD-04", "Hari 'Friday' memakai preposisi 'on', bukan 'in'."),
    ("[A] Each marathon volunteer [B] brought their own reusable bottle [C] to [D] the morning tent.", 1, "ITP2-MOD-03", "Rujukan subjek tunggal 'Each...' adalah 'his or her', bukan 'their'."),
    ("[A] Before locking the shed, [B] gardeners must carefully [C] to hang every rake [D] along the wall.", 2, "ITP2-MOD-04", "Modal 'must' tidak diikuti 'to' -> 'hang'."),
    ("[A] Maya asked her brother [B] to hand the wrench [C] directly to she [D] on the ladder.", 2, "ITP2-MOD-04", "Objek preposisi 'to' memakai object pronoun 'her', bukan 'she'."),
    ("[A] Although dense coastal rain fell overnight, [B] but afternoon sunlight [C] dried every courtyard bench [D] swiftly.", 1, "ITP2-MOD-03", "Jangan menyandingkan 'Although' dan 'but' pada kalimat yang sama."),
    ("[A] The solar water heater [B] worked reliable [C] throughout three cloudy winter weeks [D] without leaks.", 1, "ITP2-MOD-04", "Memodifikasi kata kerja aksi 'worked' butuh adverb 'reliably'."),
    ("[A] Neither the math teacher [B] nor her afternoon class [C] were ready for [D] the sudden fire drill.", 2, "ITP2-MOD-03", "Nomina terdekat 'her afternoon class' tunggal -> gunakan 'was'."),
    ("[A] During summer camp, [B] campers should not left wet jackets [C] piled inside sleeping bags [D] overnight.", 1, "ITP2-MOD-04", "Setelah 'should not', gunakan V1 'leave', bukan V2 'left'."),
    ("[A] Many fresh equipments [B] arrived at the art studio [C] ahead of [D] Monday's pottery unit.", 0, "ITP2-MOD-03", "'Equipment' adalah uncountable noun -> ganti 'Much fresh equipment'."),
    ("[A] This blue wooden bench [B] is identical with [C] the seats placed beside [D] the stone fountain.", 1, "ITP2-MOD-04", "Pasangan baku preposisi: 'identical to', bukan 'identical with'."),
]


def _build_l2_structure() -> list[dict]:
    items = []
    for idx, (prompt, opts, cidx, mod, exp) in enumerate(_L2_S_A, start=31):
        items.append(rotated_mcq(f"ITP-L2-01-Q{idx:03d}", "STRUCTURE", f"ITP L2 Structure Q{idx}: {prompt}", opts, cidx, exp, mod, "B1", seed=300 + idx))
    for off, (raw_s, err_i, mod, exp) in enumerate(_L2_S_B):
        qnum = 43 + off
        m = re.findall(r"\[([A-D])\]\s+([^\[.;?!]+)", raw_s)
        opts = [f"[{t}] {sp.strip()}" for t, sp in m]
        items.append(make_q(
            qid=f"ITP-L2-01-Q{qnum:03d}", section="STRUCTURE", task_type="ERROR_IDENTIFICATION",
            prompt=raw_s, options=opts, answer=opts[err_i], explanation=exp, rationale_source=mod, difficulty="B1",
        ))
    assert len(items) == 25
    return items


# ---- Reading & Vocabulary (5 accessible passages x 8 Qs = 40 items) ----
_L2_PASSAGES = [
    ("P1", "Urban Pocket Gardens and Pollinators",
     "Across crowded downtown neighborhoods, even tiny plots beside bus shelters or sunny rooftop corners can transform into flourishing pocket gardens. "
     "When residents plant native nectar flowers such as coneflowers, milkweed, and lavender instead of manicured sterile turfgrass, wandering bees and butterflies swiftly find reliable food corridors between larger city parks. "
     "Unlike ornamental exotic blooms bred purely for bright petals, regional native blossoms require minimal watering once roots establish during mild spring rains. "
     "Furthermore, small wooden bee hotels drilled cleanly into sunny fence posts shelter solitary native mason bees, which pollinate orchard fruit blossoms efficiently without forming defensive hives.",
     [
         ("What is the main topic of this passage?", ["How small urban native-flower gardens support beneficial city pollinators.", "Why downtown residents replace stone sidewalks with deep lakes.", "Ways honeybees destroy concrete rooftops inside large towns.", "Comparing European lavender prices with tropical orchids."], 0, "ITP2-MOD-05"),
         ("In the passage, the word 'flourishing' is closest in meaning to:", ["thriving strongly", "freezing quietly", "withering early", "vanishing quickly"], 0, "ITP2-MOD-05"),
         ("Why do native wildflowers demand less watering than exotic blooms?", ["They are already suited to local climate and soil cycles once established.", "City buses spray rainwater automatically over sidewalks.", "Exotic plants dislike sunlight altogether.", "Wildflowers grow completely without soil moisture."], 0, "ITP2-MOD-05"),
         ("What purpose do small drilled wooden blocks serve inside pocket gardens?", ["Provide safe nesting holes for peaceful solitary mason bees", "Measure daily rainfall depth cleanly", "Collect dry lawn turf clippings", "Decorate dark winter bus benches"], 0, "ITP2-MOD-05"),
         ("In Sentence 2, the word 'which' in 'which pollinate...' refers to:", ["solitary native mason bees", "bright fence posts", "defensive hives", "turfgrass lawns"], 0, "ITP2-MOD-05"),
         ("Why are solitary mason bees welcomed near family neighborhoods?", ["They pollinate effectively without guarding aggressive hives.", "They produce twenty pounds of honey weekly.", "They chew away noisy traffic tires.", "They live strictly indoors during autumn."], 0, "ITP2-MOD-05"),
         ("The word 'sterile' in Sentence 2 most nearly means:", ["providing little biological value", "soaked in boiling salt", "deeply forested", "colorfully painted"], 0, "ITP2-MOD-05"),
         ("All of the following appear in the passage EXCEPT:", ["Pocket gardens require five acres of fenced pastureland.", "Native blooms feed migrating butterflies.", "Bus shelter margins can hold small plantings.", "Spring rain helps initial root setup."], 0, "ITP2-MOD-06"),
     ]),
    ("P2", "How Library Bookmobiles Serve Rural Towns",
     "For more than a century, traveling libraries—first drawn on horse-pulled wagons and later built inside sturdy diesel or electric vans—have carried printed books toward isolated farms and mountain hamlets. "
     "Known warmly as bookmobiles, these mobile shelves visit rural schools, village squares, and senior centers on predictable biweekly loops so families without long transit routes borrow storybooks and reference guides easily. "
     "Drivers often haul small boxes of large-print novels, audiobooks, and seed-lending packets alongside children's picture titles, tailoring inventory directly to resident requests logged during prior stops. "
     "Even where high-speed internet reaches rural valleys today, busy neighbors gather gladly beside parked vans to swap recommendations and collect printed handbooks.",
     [
         ("What is the central focus of this passage?", ["How traveling libraries expand practical book access across rural communities.", "Mechanical blueprints for electric cargo van batteries.", "Comparing printing press speeds between 1850 and 1910.", "Why rural schools close library doors during rainy winters."], 0, "ITP2-MOD-05"),
         ("How did the earliest bookmobiles travel from farm to farm?", ["Pulled along roads aboard horse-drawn wagons", "Sailing aboard coastal steam ferries", "Carried exclusively inside airmail balloons", "Delivered by electric subways"], 0, "ITP2-MOD-05"),
         ("In Sentence 2, the word 'predictable' is closest in meaning to:", ["regular and expected", "sudden and rare", "noisy and crowded", "expensive and private"], 0, "ITP2-MOD-05"),
         ("How do bookmobile drivers decide which items to carry on return trips?", ["By matching items against requests noted from residents on earlier stops", "By picking titles randomly off basement tables", "By carrying solely thick physics textbooks", "By shipping newspapers older than ten years"], 0, "ITP2-MOD-05"),
         ("Which items besides novels does the passage mention bookmobiles carrying?", ["Large-print editions, audiobooks, and seed packets", "Agricultural tractors and steel plows", "Fresh bakery bread and milk jugs", "Musical pianos and folding drums"], 0, "ITP2-MOD-05"),
         ("The word 'swap' in the final sentence is closest in meaning to:", ["exchange", "conceal", "discard", "weigh"], 0, "ITP2-MOD-05"),
         ("Why do bookmobiles stay popular even after rural internet expands?", ["Neighbors enjoy meeting in person to discuss and borrow physical books.", "Internet cables erase digital novels after midnight.", "Rural schools ban reading electronic files altogether.", "Vans distribute free winter boots monthly."], 0, "ITP2-MOD-05"),
         ("Where does the author note special accessible materials for older readers?", ["Sentence 3 ('large-print novels, audiobooks')", "Sentence 1", "Sentence 4", "Not mentioned"], 0, "ITP2-MOD-06"),
     ]),
    ("P3", "The Science of Maple Leaf Color in Autumn",
     "Throughout bright summer months, broad deciduous tree leaves stay vividly green because abundant chlorophyll molecules absorb red and blue sunlight cleanly to synthesize plant sugars. "
     "Chlorophyll breaks down steadily under bright rays, yet warm summer days allow maples and oaks to replace lost green pigment just as quickly. "
     "When cooler autumn nights lengthen and dry soil slows sap transport, leaf veins seal shut at the stem base, halting chlorophyll renewal completely. "
     "As lingering green fades away, golden-yellow and orange pigments—carotenoids that stayed quietly hidden inside leaves all summer—shine through clearly, while trapped sugars react on sunny crisp afternoons to paint crimson reds.",
     [
         ("What phenomenon does this passage explain?", ["Why maple and oak leaves shift from green to yellow, orange, and red in autumn.", "How gardeners paint dried leaves to sell autumn crafts.", "Why pine needles drop to the ground every June.", "Mineral mining methods underneath green forest soils."], 0, "ITP2-MOD-05"),
         ("Why do leaves appear green during summer?", ["Plentiful chlorophyll absorbs red and blue light while reflecting green.", "Cool night breezes paint tree stems green.", "Yellow carotenoids vanish completely during May.", "Sap veins remain sealed shut until August."], 0, "ITP2-MOD-05"),
         ("In Sentence 3, the word 'halting' is closest in meaning to:", ["stopping", "accelerating", "measuring", "hiding"], 0, "ITP2-MOD-05"),
         ("Where were golden carotenoid pigments during summer months?", ["Present inside the leaves but masked by abundant green chlorophyll", "Frozen inside mountain snowpacks until September", "Created abruptly during the first winter frost", "Stored exclusively below underground roots"], 0, "ITP2-MOD-05"),
         ("What triggers crimson red shades specifically on sunny cool autumn days?", ["Sugars trapped inside sealed leaves reacting to bright sunlight", "Cold rainwater washing off yellow paint", "Insects chewing holes across leaf stems", "Wind lifting soil iron toward treetops"], 0, "ITP2-MOD-05"),
         ("The word 'vividly' in Sentence 1 most nearly means:", ["brightly", "faintly", "slowly", "rarely"], 0, "ITP2-MOD-05"),
         ("What prevents trees from making fresh chlorophyll once autumn settles in?", ["Sealing leaf veins near the stem base combined with cool short days", "Excessive midday rainfall drowning dry wood", "Birds removing green seeds from branches", "Root systems shrinking completely over October"], 0, "ITP2-MOD-05"),
         ("Which detail is NOT mentioned in the passage?", ["Evergreen needles change to bright crimson every October.", "Chlorophyll breaks down naturally in summer sunlight.", "Soil sap slows in drier cool autumn weeks.", "Golden pigments were hidden beneath chlorophyll."], 0, "ITP2-MOD-06"),
     ]),
    ("P4", "Why Bicycle Gears Make Hill Climbs Easier",
     "Riding a single-speed bicycle up a steep cobblestone street feels exhausting because each full turn of the pedals drives the heavy rear wheel swiftly across many meters simultaneously. "
     "Multi-gear drivetrains solve that mechanical hurdle through simple gear ratios linking front crank chainrings with rear cassette sprockets. "
     "Shifting onto a smaller front ring and a larger rear cog lets riders spin their legs comfortably in easier circles while transferring greater rotational torque to the rear tire at a gentler climbing speed. "
     "Conversely, tall gears matching big front chainrings against tiny rear sprockets let cyclists cruise swiftly along flat river trails without spinning knees rapidly.",
     [
         ("What mechanical topic does the passage describe?", ["How bicycle gear ratios trade speed for easier pedaling force on slopes.", "Best methods for patching torn rubber bicycle inner tubes.", "Urban zoning laws governing downtown bike-lane paint.", "History of solid iron wheels before spoked rims existed."], 0, "ITP2-MOD-05"),
         ("Why are steep uphill climbs harder on single-speed bikes?", ["Each pedal stroke forces the rear wheel too far per turn.", "Single-speed pedals spin backwards automatically uphill.", "Tires lose friction exclusively when hills face north.", "Multi-gear bikes weigh less than plastic frames."], 0, "ITP2-MOD-05"),
         ("To climb a steep grade comfortably, which gear combination helps most?", ["Smaller front chainring paired with a larger rear sprocket", "Largest front ring paired with the smallest rear cog", "Removing the metal chain completely", "Inflating front tires twice as hard"], 0, "ITP2-MOD-05"),
         ("The word 'hurdle' in Sentence 2 is closest in meaning to:", ["obstacle", "decoration", "handle", "destination"], 0, "ITP2-MOD-05"),
         ("When are tall gears (large front ring + tiny rear cog) most beneficial?", ["Cruising fast along level flat roads with smooth leg rhythm", "Climbing wet steep gravel switchbacks", "Standing still at red neighborhood signals", "Carrying heavy crates up wooden stairs"], 0, "ITP2-MOD-05"),
         ("The word 'conversely' in Sentence 4 signals:", ["an opposite situation", "a chronological sequence", "an identical example", "a sudden ending"], 0, "ITP2-MOD-05"),
         ("What physical benefit does a gentler climbing gear give the rear tire?", ["Higher rotational turning torque at slower speed", "Zero air drag across narrow spokes", "Automatic brake cooling on declines", "Twice the tire tread thickness"], 0, "ITP2-MOD-05"),
         ("Which statement agrees with the passage?", ["Proper shifting spares rider knees across both steep hills and flats.", "Flat trails require ultra-small front rings for slow speed.", "Gear ratios ignore front chainring tooth counts.", "Cobblestone paths eliminate mechanical friction."], 0, "ITP2-MOD-06"),
     ]),
    ("P5", "Simple Sun Dials and Seasonal Shadow Lengths",
     "Long before mechanical pendulums clicked inside brass tower clocks, village squares measured passing daylight using simple vertical pointers called gnomons mounted across flat stone dials. "
     "As sunrise climbs smoothly eastward toward afternoon, the pointer's crisp shadow sweeps clockwise across carved stone hour lines, marking steady solar fractions throughout cloudless days. "
     "Careful observers soon noticed that even at true noon, winter shadows stretch far longer across paving tiles than crisp midday summer shadows because our tilted Earth holds the winter sun low above southern skies. "
     "To prevent slanted pointers from drifting seasonally out of step, skilled dial makers angled the metal rod parallel to Earth's rotational axis, ensuring reliable hourly markings year-round.",
     [
         ("What is the main subject of the passage?", ["How sundials track solar time and adjust for tilted Earth seasons.", "Why brass tower pendulums rust swiftly near sea spray.", "Carving granite street tiles during Roman winters.", "Using moonlight exclusively to calculate noon."], 0, "ITP2-MOD-05"),
         ("What role does a gnomon serve on a traditional stone sundial?", ["It casts the directional sunlight shadow across carved hour markers.", "It chimes softly every sixty minutes indoors.", "It reflects midnight stars downward onto water.", "It protects stone faces from autumn leaves."], 0, "ITP2-MOD-05"),
         ("Why do noon shadows measure longer in winter than in summer?", ["Earth's axial tilt positions the winter sun lower above the horizon.", "Winter daylight runs five hours faster than July.", "Brass rods expand sideways during cold mornings.", "Summer stones slide slightly southward yearly."], 0, "ITP2-MOD-05"),
         ("The word 'steadiest' does not appear; 'steady' in Sentence 2 most nearly means:", ["regular and consistent", "unpredictable", "dim", "whispered"], 0, "ITP2-MOD-05"),
         ("How did skilled craftsmen fix seasonal hour drift on fixed dials?", ["By tilting the shadow pointer parallel to Earth's spin axis", "By painting two conflicting sets of winter numerals", "By moving stone blocks twenty feet daily", "By heating bronze rods over open fires"], 0, "ITP2-MOD-05"),
         ("When does a traditional stone sundial operate effectively?", ["On sunny daylight hours without heavy overcast cloud", "During foggy midnight storms reliably", "Inside windowless basement hallways", "Throughout twenty-four continuous dark hours"], 0, "ITP2-MOD-05"),
         ("The word 'crisp' in Sentence 2 is closest in meaning to:", ["sharp and clearly defined", "soggy", "broken", "invisible"], 0, "ITP2-MOD-05"),
         ("What broader quality did axial-aligned sundials achieve according to Sentence 4?", ["Consistent year-round hourly accuracy despite changing seasons", "Eliminating Earth's seasonal tilt completely", "Measuring underwater harbor tide depths", "Replacing winter coats across northern towns"], 0, "ITP2-MOD-06"),
     ]),
]


def _build_l2_reading() -> tuple[list[dict], list[dict]]:
    passages = []
    questions = []
    q_idx = 56
    for p_ord, (sfx, title, body, qlist) in enumerate(_L2_PASSAGES, start=1):
        pid = f"ITP2-01-{sfx}"
        assert len(qlist) == 8
        passages.append({"id": pid, "title": title, "body": body, "readingOrder": p_ord})
        for sub_i, (qtext, opts, cidx, mod) in enumerate(qlist, start=1):
            questions.append(
                rotated_mcq(f"ITP-L2-01-Q{q_idx:03d}", "READING",
                            f"ITP L2 Passage {p_ord} ('{title}') — Q{sub_i}/8: {qtext}",
                            opts, cidx, "Cocokkan kata kunci pertanyaan langsung pada kalimat terkait di bacaan.", mod, "B1",
                            seed=400 + q_idx, passage_id=pid)
            )
            q_idx += 1
    assert len(questions) == 40
    return passages, questions


def _build_pack() -> dict:
    p_read, q_read = _build_l2_reading()
    questions = _build_l2_listening() + _build_l2_structure() + q_read
    assert len(questions) == 95
    return {
        "packId": "ITP-L2-01",
        "examId": "ITP_L2",
        "edition": "2026.2",
        "title": "ITP Level 2 Paket 1 — Core Academic Foundations",
        "theme": "Full 95-item / 70-min TOEFL ITP Level 2 simulation (30 Listening, 25 Structure/WE, 40 Reading & Vocabulary).",
        "status": "READY",
        "blueprintCount": 95,
        "durationMinutes": 70,
        "blueprintDurationMinutes": 70,
        "license": "Original",
        "provenance": "EnglishPrepAI-Original-2026",
        "passages": p_read,
        "questions": questions,
    }


ITP2_PACKS = [_build_pack()]
