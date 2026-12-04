"""IELTS General Training full pack builder (85 items / 165 minutes: 40 L + 40 GT R + 2 GT W + 3 S)."""

from pack_schema_helpers import make_q, rotated_mcq


def _build_gt_listening() -> list[dict]:
    sections = [
        ("S1", [
            ("W", "Good morning, Maple Community Hall bookings. How can I help today?"),
            ("M", "Hello! I'd like to reserve Room North B on Saturday the nineteenth of October for our neighborhood chess meetup."),
            ("W", "Let's check... Saturday the nineteenth is open from two until five p.m. The standard three-hour hall fee is sixty-four dollars, or forty-eight dollars for registered residents."),
            ("M", "Great, I live at 28 Cedar Lane, postal code M4R 1K2, and my mobile is 07700-900412. Let's bring folding tea flasks too—is kitchen kettle access included?"),
            ("W", "Yes, hot water urns sit beside the corridor sink. Just wipe the wooden tables afterward and drop the spare brass key inside slot four before five-fifteen."),
        ], [
            ("FILL_BLANK", "Complete the booking note (NO MORE THAN TWO WORDS AND/OR A NUMBER): Requested Hall Room: Room ___.", [], "North B", "Wanita/pria mengonfirmasi peminjaman Room North B.", ["North B"]),
            ("FILL_BLANK", "Complete the date (ONE NUMBER AND A MONTH): Meetup Date: ___.", [], "19 October", "Tanggal yang diminta ialah Saturday the nineteenth of October.", ["19 October", "19th October", "October 19"]),
            ("FILL_BLANK", "Complete the finish time: Session Ends at ___ p.m.", [], "5", "Sesi berlangsung pukul 2 hingga 5 p.m.", ["5", "5:00", "five"]),
            ("FILL_BLANK", "Complete the discounted resident fee (NUMBER ONLY): Residents pay $___.", [], "48", "Tarif warga terdaftar $48, bukan $64.", ["48"]),
            ("FILL_BLANK", "Complete the street address (NUMBER AND TWO WORDS): Caller lives at ___.", [], "28 Cedar Lane", "Alamat pembicara disebutkan 28 Cedar Lane.", ["28 Cedar Lane"]),
            ("FILL_BLANK", "Complete the postal code: Postcode: ___.", [], "M4R 1K2", "Kode pos tercatat M4R 1K2.", ["M4R 1K2"]),
            ("FILL_BLANK", "Complete the kitchen detail (NO MORE THAN TWO WORDS): Hall provides hot water ___.", [], "urns", "Tersedia 'hot water urns' di dekat sink koridor.", ["urns", "water urns"]),
            ("FILL_BLANK", "Complete the cleanup duty (ONE WORD): Visitors must wipe wooden ___.", [], "tables", "Wajib membersihkan meja kayu seusai acara.", ["tables"]),
            ("FILL_BLANK", "Complete the key drop detail (ONE NUMBER): Drop spare brass key in slot ___.", [], "4", "Kunci cadangan diletakkan di slot four.", ["4", "four"]),
            ("MCQ", "What cutoff time applies to returning the spare hall key?", ["Before 5:15 p.m.", "Before 2:00 p.m.", "At noon Sunday", "Within forty-eight hours"], 0, "Petugas meminta kunci dikembalikan sebelum 5:15."),
        ]),
        ("S2", [
            ("M", "Welcome everyone to Riverside Volunteer Trail Cleanup Orientation! Today we cover safety, tool stations, and waste sorting along three kilometer segments."),
            ("M", "Segment Alpha near the stone footbridge needs bramble pruning only, whereas Segment Bravo behind the rowing boathouse has washed plastic bottles along reeds."),
            ("M", "Every volunteer must collect heavy gardening gloves from the yellow tent, skip lifting rusted iron barrels without a supervisor, and return all loppers by three-thirty for warm cider and sandwiches beside the pier."),
        ], [
            ("MCQ", "How long are the combined trail cleanup segments covered in orientation?", ["Three kilometers total", "Ten kilometers total", "Five hundred meters", "One single mile"], 0, "Koordinator menyebut 'three kilometer segments'."),
            ("MCQ", "Which task specifically applies to Segment Alpha near the footbridge?", ["Trimming thorny brambles", "Removing washed plastic beside reeds", "Painting wooden rowing oars", "Repairing yellow tent poles"], 0, "Segment Alpha memerlukan bramble pruning."),
            ("MCQ", "Where is plastic litter concentrated according to the speaker?", ["Behind the rowing boathouse on Segment Bravo", "Inside yellow safety tents", "Underneath pier cider tables", "Across stone bridge arches"], 0, "Segment Bravo di belakang boathouse dipenuhi botol plastik."),
            ("FILL_BLANK", "Complete the safety gear pickup (ONE WORD): Collect heavy gardening ___ at the yellow tent.", [], "gloves", "Relawan wajib mengambil 'gardening gloves'.", ["gloves"]),
            ("FILL_BLANK", "Complete the tent color (ONE WORD): Check-in gear sits inside the ___ tent.", [], "yellow", "Tenda perlengkapan berwarna kuning.", ["yellow"]),
            ("MCQ", "What must volunteers NEVER do alone without a supervisor?", ["Lift heavy rusted iron barrels", "Drink warm afternoon cider", "Walk across the stone footbridge", "Count plastic bottles"], 0, "Relawan dilarang mengangkat barrel besi berkarat tanpa pengawas."),
            ("FILL_BLANK", "Complete the return time: Return all loppers by ___ p.m.", [], "3:30", "Peralatan pemangkas dikembalikan pukul three-thirty.", ["3:30", "3.30", "three-thirty"]),
            ("FILL_BLANK", "Complete the refreshment menu (TWO WORDS): Volunteers receive sandwiches and warm ___.", [], "cider", "Tersedia 'warm cider and sandwiches'.", ["cider", "warm cider"]),
            ("MCQ", "Where will refreshments be served afterward?", ["Beside the pier", "Inside Segment Alpha bushes", "At Cedar Lane bus stop", "Under the rowing boathouse"], 0, "Jamuan ditempatkan 'beside the pier'."),
            ("MCQ", "Which pair matches segment tasks correctly?", ["Alpha = pruning, Bravo = reed plastic pickup", "Alpha = barrels, Bravo = painting", "Alpha = cider, Bravo = gloves", "Both equal cutting grass"], 0, "Alpha pemangkasan, Bravo sampah plastik."),
        ]),
        ("S3", [
            ("W", "Hi Tariq, how is our workplace ergonomic survey coming along for Tuesday's management tutorial?"),
            ("M", "Quite smoothly—out of eighty warehouse packers and desk staff, sixty-four completed forms cleanly."),
            ("W", "Surprise finding? Nearly seventy percent of desk analysts requested adjustable monitor risers rather than softer chairs!"),
            ("M", "And warehouse pickers praised padded rubber floor mats above new clipboards. Let's group charts by job zone first, highlight low-cost risers as top quick wins, and trim appendix raw tables down to two summary pages."),
        ], [
            ("MCQ", "How many staff completed the workplace ergonomic survey?", ["64 out of 80 staff", "80 out of 80 staff", "46 out of 100 staff", "70 warehouse drivers"], 0, "Tariq menyebut 64 dari 80 pegawai mengisi lengkap."),
            ("MCQ", "Which workplace improvement did most desk analysts prioritize?", ["Adjustable monitor risers", "Softer leather armrests", "Brighter neon ceiling strips", "Metal folding stools"], 0, "Hampir 70% analis meja meminta 'adjustable monitor risers'."),
            ("MCQ", "What item did warehouse pickers appreciate most strongly?", ["Cushioned rubber floor mats", "Extra plastic clipboards", "Monitor glare filters", "Two-page summary sheets"], 0, "Pekerja gudang memuji alas lantai karet empuk."),
            ("MCQ", "How do the students decide to structure their presentation charts?", ["Grouped by specific workplace job zones first", "Ordered alphabetically by worker surname", "Sorted by chair color preferences", "Submitted without charts or graphs"], 0, "Grafik dikelompokkan berdasarkan zona kerja lebih dulu."),
            ("MCQ", "Why do they highlight monitor risers first in recommendations?", ["High staff demand paired with relatively low budget cost", "Warehouses forbid wooden desks altogether", "Softer chairs vanished from stores", "Clipboards broke all rubber floor mats"], 0, "Monitor riser dinilai sebagai solusi cepat berbiaya rendah."),
            ("FILL_BLANK", "Complete editing decision (ONE NUMBER): Trim raw appendix tables to ___ summary pages.", [], "2", "Lampiran dipangkas menjadi 'two summary pages'.", ["2", "two"]),
            ("MCQ", "What surprises the woman about desk analyst survey answers?", ["Monitor height mattered even more to them than chair cushions.", "Zero analysts typed on computers daily.", "Every desk stood inside warehouse bays.", "Staff disliked afternoon lunch breaks."], 0, "Analis lebih memprioritaskan monitor riser ketimbang kursi lebih empuk."),
            ("MCQ", "When will they present this report?", ["At Tuesday's tutorial", "Next Friday night", "Two months ago", "During Saturday's meetup"], 0, "Laporan disiapkan untuk 'Tuesday's management tutorial'."),
            ("FILL_BLANK", "Complete staff group (ONE WORD): Padded floor mats helped ___ pickers.", [], "warehouse", "Matras karet membantu pekerja 'warehouse'.", ["warehouse"]),
            ("FILL_BLANK", "Complete total invited sample (NUMBER ONLY): Total staff surveyed = ___.", [], "80", "Total sampel karyawan ialah 80.", ["80"]),
        ]),
        ("S4", [
            ("N", "Good afternoon. Today we explore how municipal tool libraries reduce household waste and strengthen neighborhood resilience."),
            ("N", "Unlike commercial hardware rentals charging steep daily rates for rarely used tile saws or pressure washers, neighborhood tool banks lend drills, ladders, and soil aerators against modest annual memberships."),
            ("N", "Careful volunteers sharpen saw blades after every return, inspect frayed electrical cords cleanly, and attach waterproof safety cards inside each toolbox lid."),
            ("N", "Beyond lowering garage clutter and landfill scrap from cheap disposable tools, shared workshops host Saturday mending cafes where beginners repair wobbly chairs alongside retired craftspeople."),
        ], [
            ("MCQ", "What core topic does the Section 4 talk examine?", ["Civic benefits of shared community tool-lending libraries", "Manufacturing cheaper plastic power drills for landfills", "Safety laws governing commercial skyscraper cranes", "Marketing discounts on home kitchen appliances"], 0, "Kuliah membahas perpustakaan alat warga (tool libraries)."),
            ("MCQ", "How do community tool banks generally handle borrowing fees?", ["Through affordable annual neighborhood memberships instead of high daily rentals", "Charging double commercial store hourly prices", "Accepting only rare antique coins", "Lending tools solely to construction firms"], 0, "Anggota membayar iuran tahunan ringan."),
            ("MCQ", "Which safety step occurs inside every returned toolbox?", ["Inspecting cords, sharpening blades, and attaching waterproof safety guides", "Repainting handles neon green weekly", "Replacing steel drill bits with plastic", "Locking manuals inside downtown vaults"], 0, "Relawan mengecek kabel, mengasah gergaji, dan melampirkan kartu panduan keselamatan."),
            ("FILL_BLANK", "Complete equipment example (ONE WORD): Libraries lend drills, ladders, and soil ___.", [], "aerators", "Salah satu alat yang disebut adalah 'soil aerators'."),
            ("FILL_BLANK", "Complete household benefit (ONE WORD): Sharing reduces cheap disposable tool waste going to ___.", [], "landfill", "Mengurangi barang sekali pakai masuk 'landfill'."),
            ("MCQ", "What Saturday community event runs alongside tool lending?", ["Neighborhood repair ('mending') cafes pairing beginners with retired artisans", "Silent chess tournaments inside garages", "Competitive saw-sharpening races", "Free driveway concrete pouring"], 0, "Warga belajar membetulkan perabot di 'Saturday mending cafes'."),
            ("FILL_BLANK", "Complete guide material (ONE WORD): Safety cards placed inside lids are ___.", [], "waterproof", "Kartu panduan dibuat tahan air ('waterproof')."),
            ("FILL_BLANK", "Complete membership cadence (ONE WORD): Borrowers join via modest ___ memberships.", [], "annual", "Keanggotaan bersifat tahunan ('annual')."),
            ("MCQ", "What clutter problem do shared tool banks alleviate in homes?", ["Storing bulky drills and ladders used just once every few years", "Stacks of unread city newspapers", "Broken refrigerator compressor coils", "Excess garden grass clippings"], 0, "Menghemat ruang garasi dari alat yang jarang dipakai."),
            ("MCQ", "Who assists beginners during Saturday repair cafes?", ["Retired neighborhood craftspeople", "Commercial drill factory accountants", "Bus drivers on weekday shifts", "Museum security clerks"], 0, "Para pengrajin pensiunan mendampingi pemula."),
        ]),
    ]

    items = []
    q_num = 1
    for sec_tag, turns, qlist in sections:
        aid = f"IELTSG01-{sec_tag}"
        for idx, spec in enumerate(qlist):
            qid = f"IELTS-G-01-Q{q_num:03d}"
            kind = spec[0]
            turns_arg = turns if idx == 0 else None
            if kind == "FILL_BLANK":
                _, prompt, _, ans, exp = spec[:5]
                acc = spec[5] if len(spec) > 5 else [ans]
                items.append(make_q(
                    qid=qid, section="LISTENING", task_type="FILL_BLANK",
                    prompt=f"IELTS GT Listening {sec_tag} Q{q_num}/40: {prompt}",
                    options=[], answer=ans, accepted_answers=acc,
                    explanation=exp, rationale_source="IELTS-GT-MOD-01", difficulty="B2",
                    audio_id=aid, audio_turns=turns_arg, extra={"maxWords": 3},
                ))
            else:
                _, prompt, opts, cidx, exp = spec
                items.append(rotated_mcq(
                    qid=qid, section="LISTENING",
                    prompt=f"IELTS GT Listening {sec_tag} Q{q_num}/40: {prompt}",
                    options=opts, correct_idx=cidx, explanation=exp, rationale_source="IELTS-GT-MOD-01",
                    difficulty="B2", seed=900 + q_num, audio_id=aid, audio_turns=turns_arg,
                ))
            q_num += 1
    assert len(items) == 40
    return items


def _build_gt_reading() -> tuple[list[dict], list[dict]]:
    p_specs = [
        ("P1", "Sec 1: Riverbend Cycling & Pedestrian Pass Rules",
         "PASS A — Day Rider Folding-Bike Ferry Pass ($6): Valid Monday–Friday 06:00–19:00; riders must fold bicycles before stepping aboard wooden pier ramps. No extra charge for small panniers under 8 kg.\n"
         "PASS B — Weekend Family Canal Pass ($14): Covers up to two adults and three children under age sixteen on Saturdays and Sundays between 08:00 and 18:00; trailers allowed on wide afternoon ferries only.\n"
         "PASS C — Senior & Mobility Off-Peak Card ($3): Available to residents aged 62+ daily after 09:30; includes free reserved step-free cabin seating on all crossings.",
         [
             ("CHOICE_SINGLE", "True/False/Not Given: Day Rider pass holders may wheel full-sized unfolded bicycles up ferry ramps on weekdays.", ["True", "False", "Not Given"], 1, "Pass A menyatakan pengendara wajib melipat sepeda ('must fold bicycles') sebelum naik dermaga."),
             ("CHOICE_SINGLE", "True/False/Not Given: Small saddle bags weighing 5 kg require an extra surcharge under Pass A.", ["True", "False", "Not Given"], 1, "Tas di bawah 8 kg gratis ('No extra charge... under 8 kg')."),
             ("CHOICE_SINGLE", "True/False/Not Given: Weekend Family Passes operate seven days a week including Thursdays.", ["True", "False", "Not Given"], 1, "Pass B berlaku khusus hari Sabtu dan Minggu."),
             ("CHOICE_SINGLE", "True/False/Not Given: Bicycle trailers are permitted on every early-morning Saturday departure.", ["True", "False", "Not Given"], 1, "Trailer hanya boleh di kapal siang ('wide afternoon ferries only')."),
             ("CHOICE_SINGLE", "True/False/Not Given: Riverbend ferries serve hot espresso drinks on board.", ["True", "False", "Not Given"], 2, "Menu minuman kapal tidak disebut di teks -> Not Given."),
             ("CHOICE_SINGLE", "True/False/Not Given: Residents aged 65 qualify for reserved step-free cabin seats after 09:30.", ["True", "False", "Not Given"], 0, "Usia 62+ memenuhi syarat Pass C."),
             ("FILL_BLANK", "Fill the blank (ONE NUMBER): Weekend Family Pass covers up to ___ adults.", [], "2", "Pass B mencakup hingga two adults.", ["2", "two"]),
             ("FILL_BLANK", "Fill the blank (PRICE ONLY): Cost of Senior & Mobility Off-Peak Card = $___.", [], "3", "Harga Pass C tertera $3.", ["3"]),
             ("CHOICE_SINGLE", "Which pass restricts bicycle bags above 8 kg?", ["Pass A (Day Rider)", "Pass B only", "Pass C only", "All three passes equally"], 0, "Batas pannier <8 kg hanya tercantum pada Pass A."),
             ("CHOICE_SINGLE", "At 08:30 a.m. Tuesday, can a Senior Card user travel on the ferry using Pass C?", ["No, Pass C starts daily after 09:30", "Yes, Pass C runs 24 hours", "Only with a child under sixteen", "Yes, without paying any fare"], 0, "Pass C hanya aktif sesudah pukul 09:30 setiap hari."),
             ("CHOICE_SINGLE", "Who may board Saturday crossings with up to three children on one ticket?", ["Weekend Family Canal Pass holders", "Day Rider weekday cyclists", "Senior Off-Peak solo riders", "Cargo courier vans"], 0, "Pass B mencakup hingga 2 dewasa dan 3 anak di bawah 16 tahun."),
             ("FILL_BLANK", "Fill the blank (ONE WORD): Riders using Pass A must fold bicycles prior to wooden ___ ramps.", [], "pier", "Teks menyebut 'wooden pier ramps'.", ["pier"]),
             ("CHOICE_SINGLE", "True/False/Not Given: Ferry tickets may only be purchased using cash coins onboard.", ["True", "False", "Not Given"], 2, "Metode pembayaran tidak disebutkan di notice -> Not Given."),
         ], "IELTS-GT-MOD-02"),
        ("P2", "Sec 2: Northstar Timber Mill — Workplace Safety & Leave Handbook",
         "1. Protective Footwear & Acoustic Shields: All shop-floor carpenters, forklift drivers, and visiting inspectors must wear steel-toe boots inside active cutting bays plus ear defenders whenever circular saws exceed 85 decibels.\n"
         "2. Tool Lockout-Tagout Rule: Before clearing jammed wood shavings from planer blades, disconnect the wall breaker switch and clip your personal red padlock onto the box; supervisors keep no duplicate master key for personal locks.\n"
         "3. Paid Safety Training & Parental Leave: Permanent technicians accrue 14 paid training hours each quarter and become eligible for six weeks paid family transition leave after completing 12 uninterrupted employment months.",
         [
             ("CHOICE_SINGLE", "True/False/Not Given: Visiting safety inspectors are exempt from wearing steel-toe boots inside cutting bays.", ["True", "False", "Not Given"], 1, "Inspectors termasuk kelompok yang wajib memakai steel-toe boots."),
             ("CHOICE_SINGLE", "True/False/Not Given: Carpenters must wear ear protection if saw volume climbs past 85 dB.", ["True", "False", "Not Given"], 0, "Aturan mewajibkan ear defenders di atas 85 decibels."),
             ("CHOICE_SINGLE", "True/False/Not Given: Shift supervisors hold spare master keys to unlock personal red padlocks anytime.", ["True", "False", "Not Given"], 1, "Aturan menyatakan 'supervisors keep no duplicate master key'."),
             ("CHOICE_SINGLE", "True/False/Not Given: Part-time office clerks receive identical 14 quarterly shop-floor training hours.", ["True", "False", "Not Given"], 2, "Handbook hanya menyebut permanent technicians; clerical staff tidak dirinci -> Not Given."),
             ("FILL_BLANK", "Complete rule (ONE WORD): Clip your personal ___ padlock onto the breaker box before clearing shavings.", [], "red", "Warna gembok pribadi adalah 'red'."),
             ("FILL_BLANK", "Complete entitlement (NUMBER ONLY): Technicians earn ___ paid training hours per quarter.", [], "14", "Jumlahnya tertera 14 jam per kuartal."),
             ("FILL_BLANK", "Complete eligibility threshold (ONE NUMBER AND A WORD): Six weeks family leave requires ___ uninterrupted months.", [], "12 months", "Syarat masa kerja yaitu '12 uninterrupted employment months'.", ["12 months", "12"]),
             ("CHOICE_SINGLE", "What is the first mandatory step before touching jammed planer blades?", ["Turn off the wall breaker switch and attach a personal lock", "Ask a coworker to shout loudly beside saw bays", "Spray lubricant oil onto wooden shavings", "Wait for quarterly training certificates"], 0, "Prosedur Lockout-Tagout mewajibkan pemutusan sakelar dinding plus gembok pribadi."),
             ("CHOICE_SINGLE", "Why must workers keep the sole key to their own red padlock?", ["To guarantee nobody restores electrical power prematurely while blades are serviced.", "To lock personal lunch coolers in hallways.", "Because metal keys rust inside timber mills.", "To open front office cabinets automatically."], 0, "Mencegah supervisor atau rekan menyalakan daya listrik saat pisau sedang dibuka."),
             ("CHOICE_SINGLE", "Which employee role must follow steel-toe rules alongside carpenters and inspectors?", ["Forklift drivers", "Downtown marketing interns", "External newspaper couriers", "Remote bookkeepers"], 0, "Teks menyebut carpenters, forklift drivers, dan visiting inspectors."),
             ("FILL_BLANK", "Complete threshold (NUMBER ONLY): Ear defenders apply above ___ decibels.", [], "85", "Batas kebisingan adalah 85 desibel."),
             ("CHOICE_SINGLE", "True/False/Not Given: Mill floors close completely every Friday afternoon for cleaning.", ["True", "False", "Not Given"], 2, "Jadwal penutupan hari Jumat tidak disebut di teks."),
             ("CHOICE_SINGLE", "Which section covers electrical isolation procedures?", ["Section 2: Tool Lockout-Tagout Rule", "Section 1 only", "Section 3 only", "None of the sections"], 0, "Bagian 2 khusus menjelaskan penguncian daya saat servis alat."),
         ], "IELTS-GT-MOD-03"),
        ("P3", "Sec 3: Why Neighborhood Seed Libraries Outlast Gardening Fads",
         "Paragraph A — Seed libraries look deceptively modest: a repurposed oak card catalog tucked beside public library mystery shelves, stocked with tiny manila envelopes of heirloom tomatoes, drought-hardy beans, and wildflowers.\n"
         "Paragraph B — Unlike commercial seed packets engineered to yield uniform supermarket rows for one single summer without saving viable offspring, open-pollinated heirloom varieties adapt quietly across consecutive backyards. Growers borrow five packets free in spring, plant them cleanly, and return saved dried seeds in autumn labeled with planting notes and rainfall remarks.\n"
         "Paragraph C — Skeptics once doubted amateurs could avoid cross-pollination mix-ups or moldy harvests. Yet simple spacing guides and volunteer winnowing workshops dramatically raised germination rates over three growing seasons.\n"
         "Paragraph D — Today, small seed banks preserve local culinary heritage while turning solo weekend gardeners into an informal climate-observation network.",
         [
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph A:", ["Humble furniture housing local seed diversity", "Industrial supermarket cold storage rules", "Fungal diseases destroying public libraries", "Designing wooden roofs for oak greenhouses"], 0, "Paragraf A memperkenalkan bentuk fisik lemari katalog berisi benih lokal."),
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph B:", ["How open-pollinated borrowing differs from commercial hybrid seeds", "Laws banning backyard tomato gardens in cities", "Why librarians refuse returning autumn books", "Selling heirloom packets for corporate profit"], 0, "Paragraf B membandingkan benih komersial satu musim vs varietas lokal berulang."),
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph C:", ["Overcoming amateur pollination and drying skepticism", "Buying expensive automated sorting lasers", "Closing gardening workshops permanently", "Why beans refuse rainy spring soil"], 0, "Paragraf C membahas keraguan awal serta cara workshop mengatasinya."),
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph D:", ["Preserving food heritage and tracking local climate shifts", "Moving public libraries out of downtown", "Eliminating autumn rainfall records", "Replacing neighborhood volunteers with robots"], 0, "Paragraf D merangkum warisan pangan serta pengamatan iklim komunitas."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Borrowed seed packets carry an upfront ten-dollar deposit fee at checkout.", ["Yes", "No", "Not Given"], 1, "Paragraf B menyatakan benih dipinjam gratis ('borrow five packets free')."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Early skeptics doubted hobby gardeners could dry and separate seeds reliably.", ["Yes", "No", "Not Given"], 0, "Paragraf C menegaskan 'Skeptics once doubted amateurs could avoid cross-pollination mix-ups or moldy harvests.'"),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Open-pollinated heirloom seeds never adapt to backyard weather patterns.", ["Yes", "No", "Not Given"], 1, "Teks menyatakan varietas tersebut justru beradaptasi antar musim."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Most seed libraries started inside European botanical universities in 1982.", ["Yes", "No", "Not Given"], 2, "Tahun 1982 dan asal universitas Eropa tidak disebutkan."),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Amateurs learn clean saving methods through volunteer ___ workshops.", [], "winnowing", "Paragraf C menyebut 'volunteer winnowing workshops'."),
             ("FILL_BLANK", "Summary Completion (ONE NUMBER): Residents initially borrow up to ___ free packets in spring.", [], "5", "Paragraf B menulis 'borrow five packets free'.", ["5", "five"]),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Seed banks repurpose vintage wooden ___ catalogs inside libraries.", [], "card", "Paragraf A menyebut 'repurposed oak card catalog'."),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Returned autumn packets carry planting and ___ notes.", [], "rainfall", "Paragraf B menyebut 'planting notes and rainfall remarks'."),
             ("CHOICE_SINGLE", "In Paragraph A, 'tucked' is closest in meaning to:", ["placed neatly inside a cozy spot", "thrown outside carelessly", "locked underground", "painted red"], 0, "'Tucked beside' berarti ditempatkan rapi di sudut."),
             ("CHOICE_SINGLE", "What broader network do returning growers build unintentionally according to Paragraph D?", ["A community climate-observation ledger across neighborhood yards", "An international commercial supermarket chain", "A timber shipping association", "A museum of oak furniture"], 0, "Paragraf D menyebut 'informal climate-observation network'."),
         ], "IELTS-GT-MOD-03"),
    ]

    passages = []
    questions = []
    q_idx = 41
    for p_ord, (sfx, title, body, qlist, mod) in enumerate(p_specs, start=1):
        pid = f"IELTSG01-{sfx}"
        passages.append({"id": pid, "title": title, "body": body, "readingOrder": p_ord})
        for sub_i, spec in enumerate(qlist, start=1):
            qid = f"IELTS-G-01-Q{q_idx:03d}"
            kind = spec[0]
            if kind == "FILL_BLANK":
                _, prompt, _, ans, exp = spec[:5]
                acc = spec[5] if len(spec) > 5 else [ans]
                questions.append(make_q(
                    qid=qid, section="READING", task_type="FILL_BLANK",
                    prompt=f"IELTS GT Reading {sfx} ('{title}') Q{sub_i}: {prompt}",
                    options=[], answer=ans, accepted_answers=acc,
                    explanation=exp, rationale_source=mod, difficulty="B2", passage_id=pid, extra={"maxWords": 3},
                ))
            else:
                _, prompt, opts, cidx, exp = spec
                questions.append(make_q(
                    qid=qid, section="READING", task_type="CHOICE_SINGLE",
                    prompt=f"IELTS GT Reading {sfx} ('{title}') Q{sub_i}: {prompt}",
                    options=opts, answer=opts[cidx], explanation=exp,
                    rationale_source=mod, difficulty="B2", passage_id=pid,
                ))
            q_idx += 1
    assert len(questions) == 40
    return passages, questions


def _build_gt_writing_and_speaking() -> list[dict]:
    items = [
        make_q(
            qid="IELTS-G-01-Q081", section="WRITING", task_type="WRITING_RESPONSE",
            prompt="Writing Task 1 (Semi-Formal/Formal Letter — At least 150 words, 20 min): You recently attended a two-day neighborhood first-aid and emergency workshop organized by your local community center, where the instructors were helpful, yet the printed take-home checklist had confusing errors on page four. Write a letter to the Community Center Coordinator. In your letter: (1) thank the team for organizing the practical training, (2) explain which safety steps on page four contained errors, and (3) suggest how future printed packets could be revised cleanly.",
            options=[], answer="", accepted_answers=[],
            explanation="Checklist Band 7+: sapa dengan Dear [Name]/Sir or Madam konsisten dengan penutup Yours sincerely/faithfully, tuntaskan ketiga poin secara merata (>=150 kata), dan pisahkan paragraf jelas per poin.",
            rationale_source="IELTS-GT-MOD-04", difficulty="B2",
            extra={"minWords": 150, "recommendedWords": 180, "rubricCriteria": ["Task Achievement", "Coherence & Cohesion", "Lexical Resource", "Grammatical Range & Accuracy"]},
        ),
        make_q(
            qid="IELTS-G-01-Q082", section="WRITING", task_type="WRITING_RESPONSE",
            prompt="Writing Task 2 (General Essay — At least 250 words, 40 min): Many mid-sized employers now offer four-day compressed workweeks (four 9.5-hour days) instead of traditional five-day schedules so commuters save travel time and electricity. Do the advantages of compressed workweeks for workers and cities outweigh the potential drawbacks for customer service and family routines? Give reasons and examples.",
            options=[], answer="", accepted_answers=[],
            explanation="Checklist Band 7+: nyatakan posisi tesis jelas pada intro, kembangkan 2 argumen inti dengan sebab-akibat nyata dalam body paragraphs (>=250 kata), dan tutup tanpa menambah ide baru.",
            rationale_source="IELTS-GT-MOD-06", difficulty="B2-C1",
            extra={"minWords": 250, "recommendedWords": 290, "rubricCriteria": ["Task Response", "Coherence & Cohesion", "Lexical Resource", "Grammatical Range & Accuracy"]},
        ),
        make_q(
            qid="IELTS-G-01-Q083", section="SPEAKING", task_type="SPEAKING_RESPONSE",
            prompt="Speaking Part 1 (4–5 min): Let's talk about weekend markets and neighborhood errands. Do you prefer shopping at local morning markets or late-evening supermarkets, what item do you buy most regularly, and have neighborhood shops changed over recent years?",
            options=[], answer="", accepted_answers=[],
            explanation="Jawab 2–3 kalimat terstruktur per pertanyaan menggunakan detail kebiasaan nyata serta kontrast perbandingan dulu vs kini.",
            rationale_source="IELTS-GT-MOD-07", difficulty="B1-B2",
            audio_id="IELTSG01-SP1",
            audio_turns=[("M", "Hello! Let's talk about local errands and weekend markets. Do you prefer morning outdoor stalls or quiet late supermarkets, and have local shops changed around your street?")],
            extra={"prepSeconds": 0, "speakSeconds": 60, "rubricCriteria": ["Fluency & Coherence", "Lexical Resource", "Grammatical Range & Accuracy", "Pronunciation"]},
        ),
        make_q(
            qid="IELTS-G-01-Q084", section="SPEAKING", task_type="SPEAKING_RESPONSE",
            prompt="Speaking Part 2 (Cue Card — 1 min prep, 2 min talk): Describe a practical repair, craft project, or home improvement task you completed without hiring a contractor. You should say: what needed fixing, which tools or instructions you consulted, what setback slowed you halfway through, and explain why finishing it yourself felt rewarding.",
            options=[], answer="", accepted_answers=[],
            explanation="Gunakan 1 menit persiapan mencatat 4 titik alur: latar tugas, alat/panduan, kendala di tengah, serta refleksi hasil.",
            rationale_source="IELTS-GT-MOD-07", difficulty="B2",
            extra={"prepSeconds": 60, "speakSeconds": 120, "rubricCriteria": ["Fluency & Coherence", "Lexical Resource", "Grammatical Range & Accuracy", "Pronunciation"]},
        ),
        make_q(
            qid="IELTS-G-01-Q085", section="SPEAKING", task_type="SPEAKING_RESPONSE",
            prompt="Speaking Part 3 (Discussion — 4–5 min): Nowadays affordable disposable appliances often cost less than calling a repair technician. Why do modern households replace broken goods instead of mending them, and how could city tool banks or school shop classes restore practical repair skills?",
            options=[], answer="", accepted_answers=[],
            explanation="Part 3 menuntut pandangan analitis tingkat masyarakat dan kebijakan kota, bukan sekadar cerita pribadi.",
            rationale_source="IELTS-GT-MOD-07", difficulty="B2-C1",
            audio_id="IELTSG01-SP3",
            audio_turns=[("M", "Now let's discuss repair culture broadly. Why do modern households discard broken appliances rather than repairing them, and what civic programs could encourage mending skills again?")],
            extra={"prepSeconds": 0, "speakSeconds": 90, "rubricCriteria": ["Fluency & Coherence", "Lexical Resource", "Grammatical Range & Accuracy", "Pronunciation"]},
        ),
    ]
    return items


def _build_pack() -> dict:
    p_read, q_read = _build_gt_reading()
    questions = _build_gt_listening() + q_read + _build_gt_writing_and_speaking()
    assert len(questions) == 85
    return {
        "packId": "IELTS-G-01",
        "examId": "IELTS_GENERAL",
        "edition": "2026.2",
        "title": "IELTS General Training Paket 1 — Civic Life & Workplace Communication",
        "theme": "Full 85-item / 165-min IELTS General Training simulation (Community Hall, Trail Orientation, Workplace Ergonomics, Seed Libraries, Safety Letter & Workweek Essay).",
        "status": "READY",
        "blueprintCount": 85,
        "durationMinutes": 165,
        "blueprintDurationMinutes": 165,
        "license": "Original",
        "provenance": "EnglishPrepAI-Original-2026",
        "passages": p_read,
        "questions": questions,
    }


def _compile_gt_listening(pack_id: str, audio_prefix: str, sections: list, seed_base: int) -> list[dict]:
    items = []
    q_num = 1
    for sec_tag, turns, qlist in sections:
        aid = f"{audio_prefix}-{sec_tag}"
        for idx, spec in enumerate(qlist):
            qid = f"{pack_id}-Q{q_num:03d}"
            kind = spec[0]
            turns_arg = turns if idx == 0 else None
            if kind == "FILL_BLANK":
                _, prompt, _, ans, exp = spec[:5]
                acc = spec[5] if len(spec) > 5 else [ans]
                items.append(make_q(
                    qid=qid, section="LISTENING", task_type="FILL_BLANK",
                    prompt=f"IELTS GT {pack_id} Listening {sec_tag} Q{q_num}/40: {prompt}",
                    options=[], answer=ans, accepted_answers=acc,
                    explanation=exp, rationale_source="IELTS-GT-MOD-01", difficulty="B2",
                    audio_id=aid, audio_turns=turns_arg, extra={"maxWords": 3},
                ))
            else:
                _, prompt, opts, cidx, exp = spec
                items.append(rotated_mcq(
                    qid=qid, section="LISTENING",
                    prompt=f"IELTS GT {pack_id} Listening {sec_tag} Q{q_num}/40: {prompt}",
                    options=opts, correct_idx=cidx, explanation=exp, rationale_source="IELTS-GT-MOD-01",
                    difficulty="B2", seed=seed_base + q_num, audio_id=aid, audio_turns=turns_arg,
                ))
            q_num += 1
    assert len(items) == 40
    return items


def _compile_gt_reading(pack_id: str, passage_prefix: str, p_specs: list) -> tuple[list[dict], list[dict]]:
    passages = []
    questions = []
    q_idx = 41
    for p_ord, (sfx, title, body, qlist, mod) in enumerate(p_specs, start=1):
        pid = f"{passage_prefix}-{sfx}"
        passages.append({"id": pid, "title": title, "body": body, "readingOrder": p_ord})
        for sub_i, spec in enumerate(qlist, start=1):
            qid = f"{pack_id}-Q{q_idx:03d}"
            kind = spec[0]
            if kind == "FILL_BLANK":
                _, prompt, _, ans, exp = spec[:5]
                acc = spec[5] if len(spec) > 5 else [ans]
                questions.append(make_q(
                    qid=qid, section="READING", task_type="FILL_BLANK",
                    prompt=f"IELTS GT Reading {sfx} ('{title}') Q{sub_i}: {prompt}",
                    options=[], answer=ans, accepted_answers=acc,
                    explanation=exp, rationale_source=mod, difficulty="B2", passage_id=pid, extra={"maxWords": 3},
                ))
            else:
                _, prompt, opts, cidx, exp = spec
                questions.append(make_q(
                    qid=qid, section="READING", task_type="CHOICE_SINGLE",
                    prompt=f"IELTS GT Reading {sfx} ('{title}') Q{sub_i}: {prompt}",
                    options=opts, answer=opts[cidx], explanation=exp,
                    rationale_source=mod, difficulty="B2", passage_id=pid,
                ))
            q_idx += 1
    assert len(questions) == 40
    return passages, questions


def _build_pack_2() -> dict:
    sections_l = [
        ("S1", [
            ("M", "Hello, Westside Evening Ceramic Studio. How may I assist you?"),
            ("W", "Hi, I'd like to book the six-week beginner wheel-throwing class starting Thursday the seventh of November."),
            ("M", "Certainly. Evening sessions run from six-thirty until eight-forty-five p.m. Tuition is one hundred and eighty dollars, which includes twelve kilograms of stoneware clay, glaze dipping, and apron laundry."),
            ("W", "Lovely! Do beginners need personal ribs or sponges?"),
            ("M", "No, communal trimming kits sit beside sink two. Just clip long hair back, wear enclosed canvas shoes, and label every finished mug underneath using cobalt pencil Code B-14."),
        ], [
            ("FILL_BLANK", "Complete course duration (ONE NUMBER): Beginner wheel class runs for ___ weeks.", [], "6", "Kursus berjalan enam minggu.", ["6", "six"]),
            ("FILL_BLANK", "Complete class start date: First Thursday session starts ___.", [], "7 November", "Kelas mulai Thursday 7 November.", ["7 November", "7th November", "November 7"]),
            ("FILL_BLANK", "Complete start time: Class begins at ___ p.m.", [], "6:30", "Jam mulai ialah six-thirty.", ["6:30", "6.30"]),
            ("FILL_BLANK", "Complete total course fee (NUMBER ONLY): Total tuition = $___.", [], "180", "Biaya penuh adalah $180.", ["180"]),
            ("FILL_BLANK", "Complete clay allowance (NUMBER ONLY): Fee includes ___ kg stoneware clay.", [], "12", "Termasuk twelve kilograms tanah liat.", ["12", "twelve"]),
            ("FILL_BLANK", "Complete equipment station (ONE NUMBER): Communal trimming kits sit beside sink ___.", [], "2", "Lokasi perlengkapan ada di sink 2.", ["2", "two"]),
            ("FILL_BLANK", "Complete shoe rule (ONE WORD): Wear enclosed ___ shoes.", [], "canvas", "Peserta memakai enclosed canvas shoes.", ["canvas"]),
            ("FILL_BLANK", "Complete marking tool (ONE WORD): Label mugs underneath with cobalt ___.", [], "pencil", "Wajib menandai bagian bawah dengan cobalt pencil.", ["pencil"]),
            ("FILL_BLANK", "Complete potter code: Student glaze code: ___.", [], "B-14", "Kode identifikasi keramik adalah B-14.", ["B-14"]),
            ("MCQ", "Which item is already included in the $180 tuition fee?", ["Clay, glaze dipping, and apron laundry", "Private locker shelf upgrades", "Electric car parking vouchers", "Custom walnut rolling boards"], 0, "Biaya $180 sudah mencakup tanah liat, glazes, dan cuci celemek."),
        ]),
        ("S2", [
            ("W", "Welcome new staff to Oakridge Botanical Gift Shop! Today we walk through morning opening duties, fragile glass display rules, and compostable packing."),
            ("W", "First, disarm the oak vestibule keypad using your personal four-digit badge pin before eight-forty-five. Never prop open the rear herb-garden screen door, since starlings sneak onto pastry counters!"),
            ("W", "Third, wrap all pressed-flower teacups in double corrugated honey-paper rather than foam peanuts, and log cracked saucers cleanly on the blue clipboard beneath Register Two before lunch."),
        ], [
            ("MCQ", "What cutoff time applies for morning keypad disarming?", ["Before 8:45 a.m.", "At 9:30 a.m.", "Before noon", "After 5:00 p.m."], 0, "Staf membuka panel sebelum delapan empat puluh lima."),
            ("FILL_BLANK", "Complete entrance door area (ONE WORD): Disarm keypad inside the oak ___.", [], "vestibule", "Panel alarm terletak di 'oak vestibule'.", ["vestibule"]),
            ("MCQ", "Why must staff keep the rear herb-garden screen door shut tight?", ["Wild starlings hop inside toward pastry counters", "Heavy rainfall floods Register Two", "Stray cyclists cut through the shop", "Heat pumps lose pressure instantly"], 0, "Pintu kasa ditahan agar burung starling tidak masuk ke meja kue."),
            ("FILL_BLANK", "Complete wrap material (TWO WORDS): Wrap teacups using corrugated ___ instead of plastic foam.", [], "honey paper", "Pembicara menyebut double corrugated honey-paper.", ["honey-paper", "honey paper"]),
            ("FILL_BLANK", "Complete incident log color (ONE WORD): Record cracked saucers on the ___ clipboard.", [], "blue", "Log terletak pada clipboard biru.", ["blue"]),
            ("FILL_BLANK", "Complete register number: Blue clipboard rests under Register ___.", [], "2", "Berada di bawah Register Two.", ["2", "Two"]),
            ("MCQ", "When must any broken ceramics be recorded cleanly?", ["Before the afternoon lunch break", "Only on Friday evenings", "After monthly warehouse audits", "Before disarming the vestibule"], 0, "Catatan pecah wajib diisi sebelum makan siang."),
            ("MCQ", "Which packing filler should NEVER be used for pressed-flower teacups?", ["Synthetic foam peanuts", "Double corrugated honey-paper", "Kraft tissue sleeves", "Recycled ribbon twine"], 0, "Toko menghindari foam peanuts."),
            ("MCQ", "What personal code opens the morning security panel?", ["Each employee's individual four-digit badge pin", "Shared public street number", "Daily printed newspaper code", "Manager's locker padlock"], 0, "Setiap karyawan memakai pin 4 digit masing-masing."),
            ("MCQ", "Which workplace zone needs animal-proofing awareness daily?", ["Rear herb-garden screen exit", "Basement ceramics kiln", "Roof solar panels", "Second-floor bookkeeping loft"], 0, "Pintu kasa kebun belakang rentan dimasuki burung."),
        ]),
        ("S3", [
            ("M", "Nina, have our community survey notes on neighborhood street lighting come together cleanly for Wednesday's seminar?"),
            ("W", "Nearly there! One hundred twenty walkers replied across East Elm and Harbor Lane. Over seventy-six percent preferred warm downward-shielded amber bollards over overhead white glare poles."),
            ("M", "Smart finding! And remember our wildlife advisor noted nocturnal moths stayed healthy along amber sections. Let's open our talk with the walkability map, compare glare lux curves second, and trim battery budget tables down to three clear rows."),
        ], [
            ("FILL_BLANK", "Complete respondent total (NUMBER ONLY): Residents surveyed = ___.", [], "120", "Jumlah responden survei ialah 120.", ["120"]),
            ("MCQ", "Which fixture style won support from over three-quarters of walkers?", ["Warm downward-shielded amber bollards", "Tall overhead white glare poles", "Flashing blue crosswalk strobes", "Solar floodlights on chimneys"], 0, "Lebih dari 76% memilih bollard amber berarah ke bawah."),
            ("MCQ", "Which ecological bonus did their advisor report along amber walkways?", ["Nocturnal moths remained undisturbed", "Canal trout multiplied tenfold overnight", "Street sycamores shed fewer leaves", "Morning frost melted three hours earlier"], 0, "Penasihat menyebut ngengat malam tidak terganggu pencahayaan amber."),
            ("MCQ", "How will Nina and her partner sequence their seminar slides?", ["Walkability map first, then lux glare comparison charts", "Battery budget tables first, ignoring maps", "Alphabetical resident addresses first", "Raw spreadsheet logs without diagrams"], 0, "Mereka membuka dengan peta walkability diikuti perbandingan kurva lux."),
            ("FILL_BLANK", "Complete table edit (ONE NUMBER): Cut battery budget tables to ___ concise rows.", [], "3", "Tabel anggaran diringkas menjadi 'three clear rows'.", ["3", "three"]),
            ("FILL_BLANK", "Complete seminar day (ONE WORD): Presentation takes place on ___.", [], "Wednesday", "Seminar dijadwalkan hari Rabu.", ["Wednesday"]),
            ("MCQ", "Where did respondents walk when testing the two streetlamp zones?", ["East Elm and Harbor Lane", "Pine Station and Cedar Wharf", "Westside Ceramic Studio and Pier Four", "Northstar Timber Mill"], 0, "Responden berada di ruas East Elm dan Harbor Lane."),
            ("FILL_BLANK", "Complete preference metric (NUMBER ONLY): Over ___ percent favored warm amber bollards.", [], "76", "Persentasenya melampaui 76%.", ["76", "seventy-six"]),
            ("MCQ", "Why did residents dislike tall white poles according to Nina?", ["Harsh overhead glare along bedroom windows and sidewalks", "Lack of stainless steel hinges", "Color clashed with ceramic mugs", "Higher daytime shadows"], 0, "Tiang putih tinggi menimbulkan silau menyilaukan."),
            ("MCQ", "Which discipline best matches their wildlife advisor's feedback?", ["Urban light-pollution ecology", "Commercial marine shipping", "Hospital cafeteria nutrition", "Concrete bridge welding"], 0, "Fokus pada dampak polusi cahaya terhadap serangga malam."),
        ]),
        ("S4", [
            ("N", "Welcome to today's civic planning talk on sponge neighborhoods—how permeable pavements and bioswales manage flash downpours in aging towns."),
            ("N", "Conventional smooth asphalt funnels sudden cloudbursts rapidly into undersized storm drains, sweeping tire dust and motor oil straight into local creeks."),
            ("N", "By replacing parking shoulders with porous interlocking pavers over washed gravel beds and sunken herb bioswales beside curbs, cities absorb heavy rain where it lands, replenish perched aquifers, and keep summer basement floors dry cleanly."),
            ("N", "Routine upkeep remains straightforward: municipal vacuum sweepers clear grit from paver seams twice every year so pores never crust over."),
        ], [
            ("MCQ", "What urban challenge do 'sponge neighborhoods' primarily solve?", ["Managing intense cloudbursts while filtering surface runoff", "Expanding six-lane asphalt expressways over parks", "Draining every local creek completely dry", "Heating winter sidewalks with gas boilers"], 0, "Kuliah menjelaskan manajemen limpasan hujan deras via perkerasan tembus air."),
            ("MCQ", "What negative effect occurs when smooth conventional asphalt seals town streets?", ["Polluted runoff surges too quickly into undersized storm drains", "Pavement pores absorb excessive rainwater too fast", "Basements automatically flood from subterranean rivers", "Tires refuse gripping dry stone corners"], 0, "Aspal kedap air mengalirkan limpasan cepat beserta polutan ban/oli ke selokan."),
            ("FILL_BLANK", "Complete permeable paver layer (ONE WORD): Porous pavers rest atop washed ___ beds.", [], "gravel", "Lapisan dasar memakai 'washed gravel beds'.", ["gravel"]),
            ("FILL_BLANK", "Complete vegetation feature (ONE WORD): Sunken planted trenches beside curbs are called ___.", [], "bioswales", "Parit resapan bervegetasi disebut 'bioswales'.", ["bioswales"]),
            ("FILL_BLANK", "Complete annual upkeep frequency (ONE WORD): Vacuum sweepers clear grit ___ every year.", [], "twice", "Pembersihan rutin dilakukan 'twice every year'.", ["twice"]),
            ("MCQ", "What underground benefit follows allowing rain to soak directly through porous seams?", ["Replenishing perched groundwater aquifers", "Softening deep subway concrete walls", "Melting buried gravel beds", "Eliminating neighborhood garden watering lines"], 0, "Resapan memulihkan akuifer lokal."),
            ("MCQ", "Why must sweepers clean paver gaps twice annually?", ["To prevent fine silt crusting and sealing water pores", "To repaint parking meter numbers neon blue", "To dig up tree roots beneath bioswales", "To extract valuable creek quartz"], 0, "Menjaga pori celah batu tidak tersumbat kerak pasir halus."),
            ("MCQ", "Which domestic benefit helps homeowners along converted streets?", ["Drier basement floors during sudden storms", "Cheaper roof ceramic tile discounts", "Faster express train departures", "Free gravel deliveries on Sundays"], 0, "Membantu lantai basement tetap kering saat hujan deras."),
            ("FILL_BLANK", "Complete zone location (ONE WORD): Cities replace roadside parking ___ with porous pavers.", [], "shoulders", "Bagian tepi parkir jalan disebut 'parking shoulders'.", ["shoulders"]),
            ("FILL_BLANK", "Complete runoff contaminant (TWO WORDS): Fast runoff carries tire dust and motor ___ into creeks.", [], "oil", "Teks menyebut 'tire dust and motor oil'.", ["oil", "motor oil"]),
        ]),
    ]

    p_specs = [
        ("P1", "Sec 1: Harbor Rail Lost Property & Bicycle Locker Guide",
         "LOCKER TIER 1 — Covered Platform Racks (Free): Open access all hours beside Gate 2; bring your own hardened U-lock. Cameras monitor entry lanes continuously.\n"
         "LOCKER TIER 2 — Enclosed Steel Keybox ($18/month): Fits folding bikes plus dry pannier helmet shelf inside Concourse West; minimum three-month pass, zero refundable key deposit.\n"
         "LOST ITEM DESK — Window 4 (Monday–Saturday 07:30–19:00): Unclaimed bags held 28 days before civic charity auction; photographic ID required when signing release receipts.",
         [
             ("CHOICE_SINGLE", "True/False/Not Given: Covered Platform Racks near Gate 2 charge three dollars per hour.", ["True", "False", "Not Given"], 1, "Covered Platform Racks tertulis gratis ('Free')."),
             ("CHOICE_SINGLE", "True/False/Not Given: Enclosed Steel Keybox subscribers pay a refundable lock deposit upon signup.", ["True", "False", "Not Given"], 1, "Aturan menulis 'zero refundable key deposit'."),
             ("CHOICE_SINGLE", "True/False/Not Given: Lost Property Window 4 stays open until 19:00 on Sunday afternoons.", ["True", "False", "Not Given"], 1, "Window 4 hanya buka Monday–Saturday."),
             ("CHOICE_SINGLE", "True/False/Not Given: Harbor Rail provides complimentary air pumps beside Gate 2.", ["True", "False", "Not Given"], 2, "Pompa ban tidak disebut -> Not Given."),
             ("FILL_BLANK", "Complete waiting limit (NUMBER ONLY): Unclaimed items held ___ days before auction.", [], "28", "Barang hilang disimpan 28 hari."),
             ("FILL_BLANK", "Complete monthly fee (NUMBER ONLY): Tier 2 Enclosed Steel Keybox costs $___ monthly.", [], "18", "Tarif bulanan Tier 2 adalah $18."),
             ("CHOICE_SINGLE", "What minimum billing period applies to Concourse West steel lockers?", ["Three months", "One week", "Twelve months", "Single day"], 0, "Tercantum 'minimum three-month pass'."),
             ("CHOICE_SINGLE", "Which document must travelers show when reclaiming lost property at Window 4?", ["Photographic identification", "Previous bicycle receipt", "Signed station poster", "Three-month bus pass"], 0, "Wajib menunjukkan photographic ID."),
             ("FILL_BLANK", "Complete locker extra space (ONE WORD): Tier 2 stores a helmet on a dry ___ shelf.", [], "pannier", "Terdapat 'dry pannier helmet shelf'."),
             ("CHOICE_SINGLE", "Which gate sits closest to free Tier 1 racks?", ["Gate 2", "Gate 8", "Window 4", "South Tunnel"], 0, "Tier 1 bersebelahan dengan Gate 2."),
             ("CHOICE_SINGLE", "What happens to bags left unclaimed past four weeks?", ["Transferred to a civic charity auction", "Incinerated inside station basements", "Shipped to Central Library", "Split among staff lockers"], 0, "Setelah 28 hari diserahkan ke lelang amal."),
             ("FILL_BLANK", "Complete security note (ONE WORD): Platform entry lanes are watched continuously by ___.", [], "cameras", "Jalur masuk dipantau 'cameras'."),
             ("CHOICE_SINGLE", "True/False/Not Given: Station guards lend free spare U-locks at Gate 2.", ["True", "False", "Not Given"], 1, "Pesepeda diminta membawa U-lock sendiri ('bring your own')."),
         ], "IELTS-GT-MOD-02"),
        ("P2", "Sec 2: Greenfield Community Clinic — Shift Swap & Cold-Chain Memo",
         "1. Shift Exchanges: Nursing assistants wishing to trade weekend shifts must enter names cleanly inside the shared roster ledger at least 72 hours beforehand so payroll reconciles overtime properly.\n"
         "2. Vaccine Fridge Checks: Morning openers log minimum/maximum thermometer readings on green wall sheets at 08:00 and 16:00; if temperatures drift outside 2 °C to 8 °C, isolate vials inside secondary insulated cooler bags immediately and page Duty Pharmacist.\n"
         "3. Ergonomic Lift Carts: Never wheel supply crates exceeding 18 kg down carpeted corridor stairs manually; summon the freight service elevator with brass badge swipe #3.",
         [
             ("CHOICE_SINGLE", "True/False/Not Given: Nursing staff may swap shifts two hours beforehand via verbal text alone.", ["True", "False", "Not Given"], 1, "Penukaran shift wajib dicatat 72 jam sebelumnya."),
             ("CHOICE_SINGLE", "True/False/Not Given: Fridge thermometer checks occur twice daily on green wall logs.", ["True", "False", "Not Given"], 0, "Dicek pukul 08:00 dan 16:00 pada kertas hijau."),
             ("CHOICE_SINGLE", "True/False/Not Given: Staff should discard vials immediately if temperature reaches 7 °C.", ["True", "False", "Not Given"], 1, "Rentang aman adalah 2 °C hingga 8 °C, jadi 7 °C normal."),
             ("FILL_BLANK", "Complete minimum notice (NUMBER ONLY): Enter shift swaps at least ___ hours ahead.", [], "72", "Batas minimal pengajuan tukar shift 72 jam."),
             ("FILL_BLANK", "Complete manual limit (NUMBER ONLY): Never carry crates heavier than ___ kg down stairs.", [], "18", "Batas aman angkut manual tangga adalah 18 kg."),
             ("CHOICE_SINGLE", "What must openers do first if vaccine storage falls out of 2–8 °C?", ["Move vials to secondary insulated cooler bags and page Duty Pharmacist", "Unplug the fridge wall cord quietly", "Wait until afternoon shift arrival", "Open clinic corridor windows"], 0, "Prosedur mewajibkan pemindahan ke cooler bag serta memanggil apoteker jaga."),
             ("FILL_BLANK", "Complete log sheet color (ONE WORD): Temperature readings go on ___ wall sheets.", [], "green", "Kertas log ditempel berwarna 'green'."),
             ("CHOICE_SINGLE", "True/False/Not Given: Pharmacy interns earn double weekend overtime bonuses.", ["True", "False", "Not Given"], 2, "Tarif lembur apoteker tidak dibahas."),
             ("CHOICE_SINGLE", "How do technicians access the freight service elevator?", ["Swiping brass badge #3", "Entering 72-hour door PIN", "Asking ambulance drivers for keys", "Pulling red wall alarm levers"], 0, "Memakai 'brass badge swipe #3'."),
             ("CHOICE_SINGLE", "Why require 72 hours advance entry in the ledger?", ["To keep weekend payroll calculations accurate", "To paint the green sheets weekly", "To clean cooler bags overnight", "To book carpeted stair repairs"], 0, "Agar bagian payroll mencatat lembur dengan tepat."),
             ("FILL_BLANK", "Complete time check: Afternoon fridge reading time = ___.", [], "16:00", "Pemeriksaan sore dilaksanakan pukul 16:00."),
             ("CHOICE_SINGLE", "Which corridor feature prohibits carrying heavy crates by hand?", ["Carpeted stairs", "Main lobby glass doors", "Outdoor loading docks", "Doctor break lounges"], 0, "Dilarang membawa peti >18 kg turun 'carpeted corridor stairs'."),
             ("CHOICE_SINGLE", "Whom should staff alert during temperature excursions?", ["Duty Pharmacist", "Local newspaper courier", "Parking attendant", "Elevator mechanic"], 0, "Wajib menghubungi Duty Pharmacist."),
         ], "IELTS-GT-MOD-03"),
        ("P3", "Sec 3: How Repair Cafes Reshape Consumer Habits",
         "Paragraph A — Inside humming town halls on Saturday mornings, volunteer electricians huddle beside teenagers holding broken toasters, cracked blender jugs, and frayed sewing-machine pedals.\n"
         "Paragraph B — Unlike warranty service hubs charging steep diagnostic fees just to inspect aging appliances, neighborhood repair cafes pair free bench diagnostics with shared soldering irons, multimeters, and patient side-by-side coaching so visitors learn how latches and heating coils fail.\n"
         "Paragraph C — Critics initially dismissed volunteers as nostalgic hobbyists powerless against glued plastic casings and tiny proprietary chips. Instead, local chapters began cataloging common clip shapes online—allowing hobbyist machinists to 3D-print durable nylon replacement gears for out-of-production kitchen mixers.\n"
         "Paragraph D — Slowly, the psychological shift outweighs the hardware saved: visitors who fix one stubborn lamp rarely treat future household objects as disposable rubbish.",
         [
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph A:", ["Weekend neighborhood venues humming with collaborative repair", "Expensive commercial appliance factory lines", "Recycling broken glass inside industrial ovens", "Hiring private toaster repair contractors"], 0, "Paragraf A melukiskan suasana balai kota penuh relawan perbaikan."),
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph B:", ["Free hands-on diagnostics replacing steep factory bench fees", "Banning multimeters in community halls", "Closing neighborhood sewing-machine stores", "Selling expensive brand-new blenders"], 0, "Paragraf B membandingkan tarif bengkel resmi vs pendampingan gratis."),
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph C:", ["Overcoming glued-casing obstacles with community 3D-printed parts", "Why volunteers refuse modern electronics", "Replacing nylon gears with wood", "Locking repair diagrams behind paywalls"], 0, "Paragraf C menceritakan katalog online dan pencetakan 3D gigi penggerak."),
             ("CHOICE_SINGLE", "Choose the best heading for Paragraph D:", ["Changing how residents view everyday product lifespan", "Calculating municipal electricity bills", "Returning broken toasters to supermarkets", "Closing community repair chapters cleanly"], 0, "Paragraf D menyoroti perubahan cara pandang dari barang sekali pakai."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Repair cafe visitors must pay flat bench inspection fees before tools are opened.", ["Yes", "No", "Not Given"], 1, "Paragraf B menyatakan layanan diagnostik gratis ('free bench diagnostics')."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Shared 3D-printing groups reproduce durable replacement gears for discontinued mixers.", ["Yes", "No", "Not Given"], 0, "Paragraf C menegaskan relawan mencetak gigi nilon untuk mixer lawas."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Every commercial blender company sponsors free town-hall electricity.", ["Yes", "No", "Not Given"], 2, "Sponsor perusahaan blender tidak disinggung."),
             ("CHOICE_SINGLE", "Yes/No/Not Given: Fixing one household item encourages visitors to reconsider tossing future products.", ["Yes", "No", "Not Given"], 0, "Paragraf D menyatakan pergeseran psikologis terhadap barang sekali pakai."),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Visitors share soldering irons and ___ under volunteer guidance.", [], "multimeters", "Paragraf B menyebut 'soldering irons, multimeters'."),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Machinist volunteers print sturdy replacement gears out of ___.", [], "nylon", "Paragraf C menyebut 'durable nylon replacement gears'."),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Unlike warranty centers charging ___ fees, cafes coach residents free.", [], "diagnostic", "Paragraf B menulis 'steep diagnostic fees'."),
             ("FILL_BLANK", "Summary Completion (ONE WORD): Electricians partner with teenagers inside town ___.", [], "halls", "Paragraf A menyebut 'town halls'."),
             ("CHOICE_SINGLE", "In Paragraph A, 'humming' most nearly evokes:", ["bustling cleanly with quiet energetic activity", "leaking water onto concrete", "operating without any lights", "remaining locked all week"], 0, "'Humming town halls' menggambarkan aktivitas komunitas yang hidup."),
             ("CHOICE_SINGLE", "What lasts longer than the fixed hardware according to Paragraph D?", ["Visitors' altered attitude rejecting disposable habits", "Original warranty service booklets", "Glued toaster packaging boxes", "Proprietary microchip serials"], 0, "Pergeseran mental menolak budaya buang lebih awet dari alat itu sendiri."),
         ], "IELTS-GT-MOD-03"),
    ]

    ws_specs = [
        make_q(
            qid="IELTS-G-02-Q081", section="WRITING", task_type="WRITING_RESPONSE",
            prompt="Writing Task 1 (Formal Letter — At least 150 words, 20 min): Your apartment building's shared bicycle storage shed has broken exterior lights and a sticking keypad lock, leaving residents worried about theft after dusk. Write to the Property Manager. In your letter: (1) explain where the storage shed sits and what faults appeared this week, (2) describe how these problems affect commuters returning late, and (3) request specific repair timelines and temporary lighting.",
            options=[], answer="", accepted_answers=[],
            explanation="Pastikan nada formal sopan, ketiga poin terjawab merata >=150 kata, serta penutup selaras dengan sapaan.",
            rationale_source="IELTS-GT-MOD-04", difficulty="B2",
            extra={"minWords": 150, "recommendedWords": 180, "rubricCriteria": ["Task Achievement", "Coherence & Cohesion", "Lexical Resource", "Grammatical Range & Accuracy"]},
        ),
        make_q(
            qid="IELTS-G-02-Q082", section="WRITING", task_type="WRITING_RESPONSE",
            prompt="Writing Task 2 (General Essay — At least 250 words, 40 min): In many cities, older skilled tradespeople are retiring faster than young workers enter carpentry, plumbing, and solar maintenance. What causes this shortage of practical trade apprentices, and what steps should schools and employers take to encourage youth participation?",
            options=[], answer="", accepted_answers=[],
            explanation="Kembangkan minimal 2 sebab terstruktur (stigma status, upah pemula rendah) dan 2 solusi terukur (magang berbayar, pameran sekolah) >=250 kata.",
            rationale_source="IELTS-GT-MOD-06", difficulty="B2-C1",
            extra={"minWords": 250, "recommendedWords": 290, "rubricCriteria": ["Task Response", "Coherence & Cohesion", "Lexical Resource", "Grammatical Range & Accuracy"]},
        ),
        make_q(
            qid="IELTS-G-02-Q083", section="SPEAKING", task_type="SPEAKING_RESPONSE",
            prompt="Speaking Part 1 (4–5 min): Let's discuss public parks and neighborhood walks. Do you live close to a green park or walking trail, what time of day do you prefer walking outdoors, and have local streets become easier to walk along recently?",
            options=[], answer="", accepted_answers=[],
            explanation="Kembangkan 2–3 kalimat natural memakai contoh lokasi sekitar dan kontras kebiasaan siang vs sore.",
            rationale_source="IELTS-GT-MOD-07", difficulty="B1-B2",
            audio_id="IELTSG02-SP1",
            audio_turns=[("W", "Let's talk about neighborhood parks and walks. Is there a green park near your home, and when do you prefer walking outside?")],
            extra={"prepSeconds": 0, "speakSeconds": 60, "rubricCriteria": ["Fluency & Coherence", "Lexical Resource", "Grammatical Range & Accuracy", "Pronunciation"]},
        ),
        make_q(
            qid="IELTS-G-02-Q084", section="SPEAKING", task_type="SPEAKING_RESPONSE",
            prompt="Speaking Part 2 (Cue Card — 1 min prep, 2 min talk): Describe a community workshop, exhibition, or training session that taught you something genuinely useful. You should say: who organized the session, where it happened, which hands-on activity stood out, and why the experience stayed useful afterward.",
            options=[], answer="", accepted_answers=[],
            explanation="Ikuti struktur 4 poin secara runtut selama 1.5–2 menit dengan kosa kata aktivitas nyata.",
            rationale_source="IELTS-GT-MOD-07", difficulty="B2",
            extra={"prepSeconds": 60, "speakSeconds": 120, "rubricCriteria": ["Fluency & Coherence", "Lexical Resource", "Grammatical Range & Accuracy", "Pronunciation"]},
        ),
        make_q(
            qid="IELTS-G-02-Q085", section="SPEAKING", task_type="SPEAKING_RESPONSE",
            prompt="Speaking Part 3 (Discussion — 4–5 min): Many adults stop taking structured evening classes once they finish university. Why do busy workers hesitate to join community workshops, and how might employers make lifelong practical learning more accessible?",
            options=[], answer="", accepted_answers=[],
            explanation="Uraikan argumen abstrak mengenai beban waktu kerja dan insentif cuti belajar berbayar.",
            rationale_source="IELTS-GT-MOD-07", difficulty="B2-C1",
            audio_id="IELTSG02-SP3",
            audio_turns=[("W", "Now let's discuss adult lifelong learning. Why do many busy workers stop attending practical evening workshops, and how can employers encourage continuous skills training?")],
            extra={"prepSeconds": 0, "speakSeconds": 90, "rubricCriteria": ["Fluency & Coherence", "Lexical Resource", "Grammatical Range & Accuracy", "Pronunciation"]},
        ),
    ]

    p_read, q_read = _compile_gt_reading("IELTS-G-02", "IELTSG02", p_specs)
    questions = _compile_gt_listening("IELTS-G-02", "IELTSG02", sections_l, seed_base=1100) + q_read + ws_specs
    assert len(questions) == 85
    return {
        "packId": "IELTS-G-02",
        "examId": "IELTS_GENERAL",
        "edition": "2026.2",
        "title": "IELTS General Training Paket 2 — Community Skills & Urban Resilience",
        "theme": "Full 85-item / 165-min IELTS General Training simulation (Ceramic Studio, Botanical Gift Shop, Lighting Survey, Sponge Streets, Bike Locker Notice, Clinic Safety & Repair Cafes).",
        "status": "READY",
        "blueprintCount": 85,
        "durationMinutes": 165,
        "blueprintDurationMinutes": 165,
        "license": "Original",
        "provenance": "EnglishPrepAI-Original-2026",
        "passages": p_read,
        "questions": questions,
    }


IELTS_GT_PACKS = [_build_pack(), _build_pack_2()]
