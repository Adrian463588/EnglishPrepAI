"""12 original IELTS Grammar & English Tenses modules (IELTS-GRAM-01..06 & IELTS-GT-GRAM-01..06)."""


def _gram_mod(mid, exam_id, section, title, obj, theory, ex, mistake, diff, mins, idx, drills):
    return {
        "id": mid,
        "examId": exam_id,
        "section": section,
        "title": title,
        "objective": obj,
        "theory": theory,
        "workedExample": ex,
        "commonMistake": mistake,
        "difficulty": diff,
        "estimatedMinutes": mins,
        "sortIndex": idx,
        "license": "Original",
        "provenance": "EnglishPrepAI-Original-2026",
        "audioScript": None,
        "drills": drills,
    }


def _d(did, prompt, opts, cidx, exp):
    return {
        "id": did,
        "taskType": "CHOICE_SINGLE",
        "prompt": prompt,
        "options": opts,
        "answer": opts[cidx],
        "explanation": exp,
    }


IELTS_GRAMMAR_TENSES_MODULES = [
    _gram_mod(
        "IELTS-GRAM-01", "IELTS_ACADEMIC", "WRITING",
        "Present Tenses in IELTS: Simple, Continuous, Perfect & Change Over Time",
        "Menguasai empat aspek present tense untuk deskripsi grafik tren berkelanjutan, fakta riset, dan pengalaman di Writing & Speaking.",
        "(1) Present Simple ('Data shows', 'Water boils') menyatakan fakta umum, proses ilmiah permanen, atau jadwal tetap. "
        "(2) Present Continuous ('Urban density is rising') menyoroti perubahan sementara yang sedang berlangsung sekarang. "
        "(3) Present Perfect Simple ('Emissions have doubled since 2010') menghubungkan hasil di masa lalu hingga kini (for/since/already). "
        "(4) Present Perfect Continuous ('Researchers have been monitoring coral recovery for six years') menekankan durasi aksi yang masih berlanjut.",
        "'Coastal sensors have been recording salinity shifts since January, and average levels remain elevated.' -> Durasi aksi berkelanjutan (have been recording) + fakta keadaan saat ini (remain).",
        "Memakai Present Perfect dengan penanda waktu lampau tertutup seperti 'yesterday' atau 'in 2015'.",
        "B1-B2", 18, 11,
        [
            _d("DRILL-IGRAM-01-Q1", "Since 2018, municipal bike lanes ___ commuter traffic injuries across three districts.", ["have steadily reduced", "had steadily reduced", "are steadily reduce", "reduced since"], 0, "'Since 2018' hingga kini menuntut Present Perfect Simple: have steadily reduced."),
            _d("DRILL-IGRAM-01-Q2", "Which sentence expresses an ongoing temporary trend right now rather than a permanent rule?", ["Battery recycling capacity is expanding rapidly this quarter.", "Lithium conducts heat along anode foils.", "Every laboratory logs solvent weights monthly.", "The chart illustrates steel exports in 1995."], 0, "Present Continuous ('is expanding... this quarter') menekankan tren sementara saat ini."),
            _d("DRILL-IGRAM-01-Q3", "Marine biologists ___ juvenile reef fish around the restored atoll for nearly a decade.", ["have been observing", "are observing since", "were observe", "have observe"], 0, "Durasi berlangsung sampai sekarang ('for nearly a decade') tepat memakai Present Perfect Continuous."),
        ],
    ),
    _gram_mod(
        "IELTS-GRAM-02", "IELTS_ACADEMIC", "WRITING",
        "Past Tenses & Narrative Cohesion: Simple, Continuous, Past Perfect & Historical Data",
        "Membedakan Past Simple, Past Continuous, dan Past Perfect untuk Writing Task 1 berangka tahun lampau serta Speaking Part 2 storytelling.",
        "(1) Past Simple ('Attendance peaked in 2016') wajib untuk setiap periode waktu historis yang sudah selesai sepenuhnya. "
        "(2) Past Continuous ('Traffic was climbing steadily when tolls took effect') melukiskan latar peristiwa saat aksi kedua menyela. "
        "(3) Past Perfect ('Before rail links opened, freight volume had stagnated') menegaskan urutan kejadian lebih awal sebelum titik masa lalu lain.",
        "'By the time solar subsidies expired in 2021, rooftop installations had tripled from their 2017 baseline.' -> Past Perfect menandai puncak yang tercapai sebelum momen lampau 2021.",
        "Melompat dari Past Simple ke Present Simple di tengah paragraf Task 1 yang seluruh angkanya berasal dari tahun 2005–2015.",
        "B1-B2", 18, 12,
        [
            _d("DRILL-IGRAM-02-Q1", "By the time the harbor tunnel opened in 2019, ferry ridership ___ by forty percent.", ["had already fallen", "has already fallen", "is already falling", "falls already"], 0, "Kejadian lebih dulu sebelum titik lampau 2019 membutuhkan Past Perfect ('had already fallen')."),
            _d("DRILL-IGRAM-02-Q2", "While technicians ___ the coastal buoy yesterday, calm winds suddenly reversed direction.", ["were calibrating", "calibrated when", "have calibrated", "are calibrating"], 0, "Aksi latar sedang berlangsung di masa lalu memakai Past Continuous ('were calibrating')."),
            _d("DRILL-IGRAM-02-Q3", "For an IELTS Task 1 line graph spanning 1990 to 2010 only, which verb tense stays most accurate for trend verbs?", ["Consistent Past Simple (with Past Perfect for 'by 2010' milestones)", "Present Continuous throughout every sentence", "Future Perfect Continuous for historical totals", "Base infinitives without subjects"], 0, "Rentang historis tertutup 1990–2010 wajib dilaporkan dalam Past Tense secara konsisten."),
        ],
    ),
    _gram_mod(
        "IELTS-GRAM-03", "IELTS_ACADEMIC", "WRITING",
        "Future Forms & Academic Projections: Will, Going to, Future Continuous & Future Perfect",
        "Menulis proyeksi data 2030/2050 pada Task 1 dan prediksi kebijakan pada Task 2 menggunakan ragam bentuk future yang akurat.",
        "(1) 'Will / Is projected to' dipakai untuk ramalan netral berbasis bukti grafik ('Demand is projected to reach 80 GW by 2040'). "
        "(2) 'Be going to' menandakan niat terencana atau bukti visual langsung saat ini. "
        "(3) Future Continuous ('Engineers will be testing') menggambarkan aktivitas yang sedang berjalan pada waktu tertentu di masa depan. "
        "(4) Future Perfect ('By 2035, enrollment will have risen by 18%') menandai capaian tuntas sebelum tenggat masa depan ('by + year').",
        "'According to municipal estimates, per-capita water consumption will have declined by twelve percent by 2032.' -> Penanda batas waktu 'by 2032' berpasangan rapi dengan 'will have declined'.",
        "Mengulang 'will' di setiap klausa pada Task 1 proyeksi; kombinasikan 'is forecast to', 'is expected to', dan 'will have reached' untuk Lexical & Grammatical Range Band 7+.",
        "B2", 16, 13,
        [
            _d("DRILL-IGRAM-03-Q1", "By 2040, geothermal turbines ___ nearly a third of the island's winter electricity.", ["will have supplied", "are supplied by", "supplied yesterday", "have been supply"], 0, "Target tuntas sebelum tahun masa depan ('By 2040') memakai Future Perfect ('will have supplied')."),
            _d("DRILL-IGRAM-03-Q2", "Which Task 1 sentence reports a 2035 projection naturally without overusing bare 'will'?", ["Rail freight is forecast to overtake road haulage before 2035.", "Rail freight overtaken road haulage in 2035 tomorrow.", "Rail freight did overtook road haulage soon.", "Rail freight was forecasts to grow in 2035."], 0, "Ekspresi pasif proyeksi ('is forecast to + base verb') lazim dipakai dalam laporan IELTS Task 1."),
            _d("DRILL-IGRAM-03-Q3", "This time next month, visiting researchers ___ freshwater samples across the northern delta.", ["will be collecting", "collected next month", "have collected tomorrow", "are collect"], 0, "Aktivitas yang sedang berlangsung pada momen spesifik masa depan memakai Future Continuous."),
        ],
    ),
    _gram_mod(
        "IELTS-GRAM-04", "IELTS_ACADEMIC", "WRITING",
        "Conditionals 0, 1, 2, 3 & Mixed Conditionals for Hypothesis & Evaluation",
        "Membangun argumen sebab-akibat hipotesis dan evaluasi kebijakan di IELTS Writing Task 2 serta Speaking Part 3 dengan empat tipe conditional plus inversi formal.",
        "(1) Type 0 (Present + Present): kebenaran ilmiah ('If ice melts, salinity drops'). "
        "(2) Type 1 (Present + will/may): dampak kebijakan nyata ('If transit stays free, emissions will fall'). "
        "(3) Type 2 (Past + would/could): skenario tidak nyata saat ini ('If cities banned single-use cups, litter would shrink'). "
        "(4) Type 3 (Past Perfect + would have V3) & Mixed ('Had planners expanded rail earlier [past], commuters would face lower fares today [present]').",
        "'Were municipalities to subsidize repair cafes, landfill electronics would decline markedly.' -> Inversi conditional Type 2 yang rapi untuk Task 2 Band 8.",
        "Memakai 'would' di dalam klausa 'If...' pada kondisi hipotesis standar ('If taxes would increase...' -> salah; pakai Past Simple).",
        "B2-C1", 20, 14,
        [
            _d("DRILL-IGRAM-04-Q1", "Had the committee audited irrigation canals in 2018, seasonal farmers ___ fewer shortages today.", ["would experience", "will experienced", "would have experience", "experienced had"], 0, "Mixed Conditional menggabungkan sebab lampau ('Had... audited') dengan akibat masa kini ('would experience')."),
            _d("DRILL-IGRAM-04-Q2", "Which Type 2 conditional sentence follows formal written accuracy cleanly?", ["If employers subsidized rail passes, morning highway congestion would drop noticeably.", "If employers would subsidize rail passes, highway congestion drops noticeably.", "If employers had subsidize rail passes, congestion will drop.", "If employers will subsidize rail passes yesterday, congestion dropped."], 0, "Klausa 'If' pada Type 2 memakai Past Simple ('subsidized'), bukan 'would'."),
            _d("DRILL-IGRAM-04-Q3", "Which formal inverted structure carries the same meaning as 'If funding were withdrawn...'?", ["Were funding to be withdrawn...", "Was funding withdrawn to be...", "Would funding be withdrawn...", "Had funding is withdrawn..."], 0, "Inversi Type 2 formal menggunakan 'Were + Subject + to-infinitive' tanpa kata 'if'."),
        ],
    ),
    _gram_mod(
        "IELTS-GRAM-05", "IELTS_ACADEMIC", "WRITING",
        "Passive Voice, Process Diagrams & Impersonal Academic Reporting",
        "Mengubah kalimat aktif menjadi pasif proses maupun impersonal reporting untuk Process Diagram Task 1 dan objektifitas argumen Task 2.",
        "(1) Process Task 1 berfokus pada bahan dan tahap, bukan pelaku manusia: 'Sorted bottles are crushed, washed, and melted at 1,500 °C.' "
        "(2) Impersonal reporting menghindari kata ganti personal berlebih: 'It is widely argued that...' atau 'Urban noise is known to elevate stress.' "
        "(3) Pastikan hanya kata kerja transitif yang dipasifkan; intransitif seperti 'occur, happen, rise, fall, exist' TIDAK pernah memiliki bentuk pasif ('was fallen' = salah).",
        "'Once raw cocoa beans are fermented for five days, they are spread onto bamboo racks to dry in sunlight.' -> Rangkaian pasif + sekuenser waktu untuk Process Task 1.",
        "Menulis 'Steel production was risen' atau 'Accident was happened' untuk verb intransitif.",
        "B2", 18, 15,
        [
            _d("DRILL-IGRAM-05-Q1", "After mineral brine is pumped into shallow ponds, surplus moisture ___ naturally by desert winds.", ["is evaporated", "evaporating is", "was happen", "are evaporate"], 0, "Pada Process Diagram, subjek pasif tunggal 'surplus moisture' membutuhkan 'is evaporated'."),
            _d("DRILL-IGRAM-05-Q2", "Which sentence commits NO passive voice error with intransitive verbs?", ["Between 2000 and 2005, per-capita coal consumption rose sharply before stabilizing.", "Between 2000 and 2005, coal consumption was risen sharply.", "Noticeable delays were occurred on northern lines.", "Urban temperatures were appeared higher each June."], 0, "Rise, occur, dan appear bersifat intransitif sehingga tidak boleh dipasifkan ('was risen' salah)."),
            _d("DRILL-IGRAM-05-Q3", "Which structure expresses an objective academic generalization cleanly?", ["Early literacy programs are thought to strengthen long-term comprehension.", "People think early literacy programs is thinking to strengthen reading.", "Early literacy programs thought to strengthening comprehension.", "We are thinking maybe literacy programs helps everything."], 0, "Konstruksi impersonal pasif 'are thought to + V1' menjaga nada objektif Task 2."),
        ],
    ),
    _gram_mod(
        "IELTS-GRAM-06", "IELTS_ACADEMIC", "READING",
        "Complex Clauses, Defining/Non-Defining Relatives, Participle Reductions & Punctuation",
        "Mengurai serta menulis kalimat kompleks dengan relative clause, participle clause, dan tanda baca akurat untuk Reading comprehension dan Writing Band 7–8.",
        "(1) Defining Relative Clause (tanpa koma; 'which/that/who') membatasi identitas noun secara esensial. "
        "(2) Non-Defining Relative Clause (diapit koma; hanya 'which/who/whose', BUKAN 'that') memberi keterangan tambahan atau mengulas klausa sebelumnya ('..., which reduced waste significantly'). "
        "(3) Participle Reduction meringkas klausa padat makna: aktif memakai V-ing ('Powered' = pasif; 'Using sensors' = aktif). "
        "(4) Hindari comma splice (menghubungkan dua kalimat lengkap hanya dengan koma tanpa konjungsi atau titik koma).",
        "'Constructed in 1998, the tidal barrier—which protects twelve coastal villages—has prevented severe flooding twice.' -> Passive participle opener + non-defining clause diapit koma/em-dash.",
        "Memakai 'that' setelah koma dalam non-defining clause (', that grew slowly' -> wajib ', which grew slowly').",
        "B2-C1", 20, 16,
        [
            _d("DRILL-IGRAM-06-Q1", "The municipal transit app, ___ launched across sixteen suburbs last winter, shortened average transfers by nine minutes.", ["which", "that", "what", "whom"], 0, "Non-defining relative clause sesudah koma wajib menggunakan 'which', tidak pernah 'that'."),
            _d("DRILL-IGRAM-06-Q2", "___ along exposed limestone cliffs, native wild thyme tolerates salt spray remarkably well.", ["Growing", "Grown because", "To grew", "Has growing"], 0, "Klausa partisipel aktif yang merujuk ke subjek utama 'native wild thyme' menggunakan V-ing ('Growing')."),
            _d("DRILL-IGRAM-06-Q3", "Which option avoids a comma splice error cleanly?", ["Demand climbed rapidly in March; however, warehouse inventories remained stable.", "Demand climbed rapidly in March, warehouse inventories remained stable.", "Demand climbed rapidly in March, however inventories remained stable.", "Because demand climbed rapidly in March; inventories stayed stable."], 0, "Titik koma sebelum conjunctive adverb 'however,' menghubungkan dua klausa independen tanpa comma splice."),
        ],
    ),
    _gram_mod(
        "IELTS-GT-GRAM-01", "IELTS_GENERAL", "WRITING",
        "Modals of Politeness, Permission, Advice & Obligation in Letters and Essays",
        "Mengatur tingkat kesopanan surat formal/semi-formal Task 1 GT serta kekuatan rekomendasi di Task 2 memakai modal verbs tepat.",
        "(1) Surat keluhan atau permohonan formal memakai bentuk lembut/tentatif: 'I would appreciate it if you could...', 'Might it be possible to...', 'I had to...' vs 'You must' yang terkesan memerintah. "
        "(2) Saran & peringatan Task 2: 'should / ought to / had better' (untuk risiko mendesak), 'need not' vs 'must not' (tidak perlu vs dilarang keras!). "
        "(3) Penyesalan lampau memakai 'should have + V3' ('The notice should have stated the fee clearly').",
        "'I would be grateful if your housing office could inspect the stairwell lighting before Friday.' -> Nada sopan dan profesional untuk surat ke pengelola.",
        "Menulis 'could to inspect' atau menyamakan makna 'don't have to' (opsional) dengan 'must not' (larangan keras).",
        "B1-B2", 16, 9,
        [
            _d("DRILL-IGT-GRAM-01-Q1", "Which sentence best opens a polite request in a Formal IELTS General Task 1 letter?", ["I would be most grateful if your department could issue a duplicate invoice.", "You must send me another invoice quickly today.", "Give me a new invoice right now because I want it.", "I should have got my invoice from you yesterday, didn't I?"], 0, "'I would be most grateful if... could + V1' menjaga register formal yang sopan tanpa nada menuntut."),
            _d("DRILL-IGT-GRAM-01-Q2", "Volunteers ___ bring heavy tools because the center already supplies spades and gloves.", ["need not", "must not", "cannot allowed", "should not to"], 0, "Makna 'tidak wajib/tidak perlu' adalah 'need not' (bukan 'must not' yang berarti dilarang)."),
            _d("DRILL-IGT-GRAM-01-Q3", "Visitors had better ___ boots along the muddy riverbank path after rainfall.", ["wear", "to wear", "wearing", "wore"], 0, "Ekspresi 'had better' selalu diikuti bare infinitive (tanpa 'to'): 'had better wear'."),
        ],
    ),
    _gram_mod(
        "IELTS-GT-GRAM-02", "IELTS_GENERAL", "WRITING",
        "Articles, Determiners, Distributives & Quantifiers (Count vs Non-Count Precision)",
        "Mengeliminasi error paling sering pada Writing IELTS GT maupun Academic: penggunaan 'a/an/the/zero article', 'few vs a few', 'little vs a little', serta 'each/every/both/neither'.",
        "(1) Zero article berlaku untuk benda jamak/tak terhitung yang bermakna umum ('Education builds resilience'), sedangkan 'the' menunjuk hal spesifik ('The education program launched in May'). "
        "(2) Kuantifier bermakna positif vs negatif: 'a few / a little' berarti ada cukup positif, sedangkan 'few / little' bermakna hampir tidak ada / kurang sekali! "
        "(3) Distributives: 'each' + singular verb, 'both' + plural verb, 'neither A nor B' menyesuaikan noun terdekat.",
        "'Although only a few seats remained, few commuters had checked the updated platform schedule.' -> 'a few' = beberapa tersedia; 'few' = sangat sedikit.",
        "Menggunakan 'the' di depan semua kata benda abstrak umum ('The society needs the patience' -> 'Society needs patience').",
        "B1-B2", 18, 10,
        [
            _d("DRILL-IGT-GRAM-02-Q1", "Because only ___ residents attended the late briefing, the committee postponed voting.", ["few", "a few of", "little resident", "many of"], 0, "'Few' + plural countable noun menekankan jumlah sangat minim hingga rapat ditunda."),
            _d("DRILL-IGT-GRAM-02-Q2", "Which sentence uses English articles accurately for general vs specific nouns?", ["Public libraries offer quiet workspaces, and the downtown library even lends sewing machines.", "The public libraries offer the quiet workspaces everywhere.", "A water is essential for desert agriculture.", "Each of libraries have good lighting."], 0, "Jamak umum memakai zero article ('Public libraries'), sedangkan rujukan spesifik memakai 'the downtown library'."),
            _d("DRILL-IGT-GRAM-02-Q3", "Neither the shift supervisor nor the two apprentices ___ notified about Saturday's power shutoff.", ["were", "was", "is been", "are been"], 0, "Pada pasangan 'Neither A nor B', verb mengikuti subjek terdekat 'apprentices' (jamak -> were)."),
        ],
    ),
    _gram_mod(
        "IELTS-GT-GRAM-03", "IELTS_GENERAL", "WRITING",
        "Reported Speech, Requests & Time Expressions in Complaints & Work Emails",
        "Menguasai kalimat tidak langsung (statement, question, order) beserta pergeseran keterangan waktu untuk menceritakan kronologi pada surat keluhan GT dan Speaking Part 2.",
        "(1) Pergeseran kala saat reporting verb lampau ('The clerk assured me that a refund WOULD arrive within five days'). "
        "(2) Pertanyaan tidak langsung memakai urutan pernyataan Subject + Verb tanpa 'do/does/did': 'Could you let me know when the technician will arrive?' "
        "(3) Perintah/instruksi berubah ke 'told/asked + object + (not) to + V1'. "
        "(4) Penanda waktu ikut bergeser: 'today -> that day', 'tomorrow -> the next day', 'ago -> before'.",
        "'The receptionist promised she would email the revised contract the following morning, yet nothing arrived.' -> Mundur kala + 'the following morning'.",
        "Mempertahankan urutan tanya langsung dalam klausa tak langsung ('Please tell me what time does the clinic open' -> wajib 'what time the clinic opens').",
        "B2", 16, 11,
        [
            _d("DRILL-IGT-GRAM-03-Q1", "Could you confirm whether the replacement heater ___ available before Monday?", ["will be", "will it be", "would was", "does it"], 0, "Embedded question memakai susunan subjek + kata kerja biasa tanpa inversi tanya."),
            _d("DRILL-IGT-GRAM-03-Q2", "The landlord told tenants ___ heavy furniture across uncarpeted oak hallways.", ["not to drag", "don't drag", "not dragging", "to not dragged"], 0, "Reported imperative negatif mengikuti pola 'told/asked + object + not to + V1'."),
            _d("DRILL-IGT-GRAM-03-Q3", "He apologized and explained that he ___ the inspection form the day before.", ["had misplaced", "has misplace", "misplacing", "will misplaced"], 0, "Past action reported in the past + 'the day before' membutuhkan Past Perfect ('had misplaced')."),
        ],
    ),
    _gram_mod(
        "IELTS-GT-GRAM-04", "IELTS_GENERAL", "READING",
        "Comparisons, Degree Modifiers, Hedging & Question Tags",
        "Memahami perbedaan gradasi perbandingan ('far more', 'nowhere near as... as'), hedging argumentatif, serta fungsi question tags pada dialog Listening S1/S3.",
        "(1) Modifikasi komparatif: 'much / far / considerably + -er / more...' untuk selisih besar; 'slightly / marginally' untuk selisih tipis. "
        "(2) Double comparatives menunjukkan korelasi langsung: 'The closer housing sits to tram stops, the lower household car ownership drops.' "
        "(3) Hedging menghindari klaim absolut yang lemah: pakai 'tend to', 'appear to', 'in many cases' ketimbang 'always/every/never'. "
        "(4) Question tags: pernyataan positif diikuti tag negatif, 'Let's... -> shall we?', 'Nobody called, did they?'.",
        "'Electric cargo bikes are nowhere near as expensive to maintain as diesel vans, yet they cover eighty percent of local parcel stops.' -> 'nowhere near as... as' + kontras faktual.",
        "Menggabungkan 'more' dengan '-er' ('more cheaper') atau memakai 'than' sesudah konstruksi 'as... as'.",
        "B1-B2", 16, 12,
        [
            _d("DRILL-IGT-GRAM-04-Q1", "The earlier households book seasonal chimney cleaning, ___ appointment slots stay available.", ["the more flexible", "the most flexible", "more flexible", "as flexible"], 0, "Double comparative berpasangan paralel 'The + comparative..., the + comparative...'."),
            _d("DRILL-IGT-GRAM-04-Q2", "Nobody collected the spare storage key from reception, ___?", ["did they", "didn't he", "did nobody", "haven't they"], 0, "Subjek negatif 'Nobody' menghasilkan positive tag dengan kata ganti jamak netral 'did they'."),
            _d("DRILL-IGT-GRAM-04-Q3", "Why is cautious 'hedging' ('tends to reduce commute stress') rewarded in IELTS Task 2 essays?", ["Because academic claims require nuanced scope rather than sweeping overgeneralizations", "Because hedging increases word count unnecessarily", "Because examiners forbid presenting clear opinions", "Because vague wording hides missing grammar"], 0, "Hedging menunjukkan ketepatan logika argumen dan kehati-hatian bukti."),
        ],
    ),
    _gram_mod(
        "IELTS-GT-GRAM-05", "IELTS_GENERAL", "WRITING",
        "Common IELTS Mistakes Lab: Affect/Effect, There/Their/They're, Capitalization & Prepositions",
        "Membereskan kesalahan ejaan dan pemakaian kata mirip (confusable pairs) yang paling kerap menurunkan skor Lexical & Grammatical Accuracy di IELTS Writing dan Listening.",
        "(1) 'Affect' = kata kerja (memengaruhi); 'Effect' = kata benda (dampak/efek). "
        "(2) 'Except' = kecuali; 'Accept' = menerima. 'Complement' = melengkapi; 'Compliment' = pujian. "
        "(3) 'Their' (milik mereka), 'There' (di sana/eksistensial), 'They're' (= they are). "
        "(4) 'Its' (kepunyaan benda) vs 'It's' (it is/has). "
        "(5) Kapitalisasi resmi: hari/bulan, bahasa ('English'), judul khusus; hindari mengkapitalisasi nama musim ('spring') atau konsep umum.",
        "'Extended noise can adversely affect sleep quality, and the long-term effect on morning focus is well documented.' -> 'affect' (V) dibedakan tegas dari 'effect' (N).",
        "Menulis 'It has a huge affect on traffic' atau mengakhiri surat formal memakai 'their' padahal maksudnya 'there'.",
        "B1-B2", 15, 13,
        [
            _d("DRILL-IGT-GRAM-05-Q1", "Subsidized evening classes could positively ___ local small-business owners' confidence.", ["affect", "effect as verb", "effective", "effecting"], 0, "Setelah auxiliary modal 'could + adverb', dibutuhkan kata kerja 'affect' (memengaruhi)."),
            _d("DRILL-IGT-GRAM-05-Q2", "Which sentence uses 'its / it's / their / there' without a single spelling mistake?", ["The clinic revised its weekend hours so their regular patients wait less there.", "The clinic revised it's weekend hours so there regular patients wait less their.", "Its clear the clinic will change their roof tomorrow.", "Their is no elevator inside the clinic's old wing."], 0, "'Its' = kepunyaan klinik; 'their' = milik pasien; 'there' = lokasi klinik."),
            _d("DRILL-IGT-GRAM-05-Q3", "Which word correctly completes: 'All neighborhood applicants were ___ except two late entries.'?", ["accepted", "excepted", "accepting of", "expect"], 0, "'Accepted' berarti diterima, sedangkan 'except' berarti dikecualikan."),
        ],
    ),
    _gram_mod(
        "IELTS-GT-GRAM-06", "IELTS_GENERAL", "SPEAKING",
        "Cohesion, Discourse Markers & Sentence Variety Across Spoken & Written Tasks",
        "Menyatukan kesesuaian register formal (surat & esai) dan kelancaran transisi natural (Speaking Parts 1–3) tanpa penanda mekanis yang kaku.",
        "(1) Dalam tulisan formal: gunakan 'Consequently', 'Nevertheless', 'Granted that..., yet...', dan pronomina rujukan ('this measure', 'such delays') ketimbang mengulang 'First/Second/Finally' berlebihan. "
        "(2) Dalam Speaking Parts 1–3: pakai penanda wacana natural ('To be honest', 'What really struck me was...', 'Having said that', 'In the long run') dengan variasi durasi kalimat pendek dan kompleks. "
        "(3) Gabungkan modifier dan adverbial jelas tanpa dangling modifier.",
        "'Looking back on the workshop, what stood out most was how patiently the instructors demonstrated each step.' -> Cleft sentence + transisi lisan alami.",
        "Mengawali setiap kalimat Writing dengan konjungsi berat ('Moreover', 'Furthermore', 'In addition') secara berurutan tanpa merujuk substansi.",
        "B2-C1", 16, 14,
        [
            _d("DRILL-IGT-GRAM-06-Q1", "Which spoken transition sounds natural and fluent in IELTS Speaking Part 3 without seeming memorized?", ["'That's a fair point; having said that, rural areas often face different transport constraints.'", "'With the rapid development of society, everything is a double-edged sword.'", "'Firstly, let me enumerate point one, point two, and point three.'", "'No comment, I do not know anything about towns.'"], 0, "'Having said that...' mengakui sudut pandang sebelumnya lalu mengimbangi dengan argumen baru secara alami."),
            _d("DRILL-IGT-GRAM-06-Q2", "Which written cohesion technique demonstrates Band 7+ Lexical/Cohesive sophistication?", ["Referring back to a prior sentence using summary nouns ('this shortfall', 'such incentives')", "Starting every single sentence with 'Firstly', 'Secondly', 'Thirdly', 'Fourthly'", "Repeating the exact full phrase 'plastic supermarket shopping bags' eight times", "Omitting paragraph breaks altogether"], 0, "Referensi anaporik memakai 'this/such + kata benda ringkasan' membangun kohesi mulus."),
            _d("DRILL-IGT-GRAM-06-Q3", "Spot the clean sentence without a dangling participle modifier:", ["Walking past the fountain, Maya noticed the repaired brass plaque.", "Walking past the fountain, the repaired brass plaque caught Maya's eye right there.", "Having unlocked the gate, the bicycles rolled down the hill by themselves.", "Before painting the door, the hinges broke twice yesterday."], 0, "Subjek klausa utama 'Maya' adalah pelaku yang sebenarnya 'Walking past the fountain'."),
        ],
    ),
]
