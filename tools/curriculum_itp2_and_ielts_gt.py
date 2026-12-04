"""14 curriculum modules covering TOEFL ITP Level 2 (6 modules) and IELTS General Training (8 modules)."""


def _mod(mid, section, title, obj, theory, ex, mistake, diff, mins, idx, prov, drills):
    exam_id = "IELTS_GENERAL" if mid.startswith("IELTS-GT-") else "ITP_L2"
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
        "provenance": prov,
        "audioScript": None,
        "drills": drills,
    }


def _d(did, prompt, opts, cidx, exp, ttype="CHOICE_SINGLE"):
    return {
        "id": did,
        "taskType": ttype,
        "prompt": prompt,
        "options": opts,
        "answer": opts[cidx],
        "explanation": exp,
    }


ITP2_MODULES = [
    _mod(
        "ITP2-MOD-01", "LISTENING",
        "ITP Level 2 Listening: Everyday Campus Dialogues & Routine Instructions",
        "Memahami percakapan keseharian kampus berkecepatan sedang serta instruksi praktis pada 30 soal Listening Level 2.",
        "(1) TOEFL ITP Level 2 berfokus pada situasi sekolah menengah/sarjana awal (skala 200-500, total 95 soal / 70 menit). "
        "(2) Part A Level 2 memakai kosakata sehari-hari yang jelas: jadwal kelas, buku teks, transportasi kampus, dan permintaan izin. "
        "(3) Perhatikan kata kerja penentu aksi pembicara berikutnya ('I will check the notice board right after lunch').",
        "M: 'Does the library stay open past six on Fridays?' W: 'Actually, they lock the reading wing at five all weekend.' | Makna: Perpustakaan tutup lebih awal pada hari Jumat.",
        "Memilih jawaban yang menyebut angka jam enam tanpa menangkap koreksi 'Actually... at five'.",
        "A2-B1", 12, 1, "ITP2-L-01",
        [
            _d("DRILL-ITP2-01-Q1", "How many Listening questions and minutes belong to standard TOEFL ITP Level 2?",
               ["30 questions in 22 minutes", "50 questions in 35 minutes", "40 questions in 60 minutes", "25 questions in 17 minutes"],
               0, "TOEFL ITP Level 2 menyediakan 30 soal Listening dalam 22 menit (total tes 95 soal / 70 menit)."),
            _d("DRILL-ITP2-01-Q2", "Woman: 'Did you register for the afternoon writing workshop?' Man: 'It filled up ten minutes before I arrived.' — What happened?",
               ["The man missed getting a seat in the workshop.", "The workshop started ten minutes late.", "The man taught the afternoon workshop.", "The woman registered on the man's behalf."],
               0, "'Filled up before I arrived' berarti kuota sudah penuh sebelum ia datang."),
            _d("DRILL-ITP2-01-Q3", "Which listening detail deserves primary focus during short Level 2 dialogues?",
               ["Action words and implied limitations in the second speaker's reply", "First speaker's clothing description", "Exact background room noise", "Memorizing every proper name spelling"],
               0, "Baris kedua memuat inti maksud atau tindakan lanjutan."),
        ],
    ),
    _mod(
        "ITP2-MOD-02", "LISTENING",
        "ITP Level 2 Listening Talks: Announcements & Introductory Class Briefings",
        "Menangkap gagasan utama dan detail faktual dari pengumuman sekolah dan kuliah pengantar tingkat menengah.",
        "(1) Part B/C Level 2 menguji kemampuan merangkum tujuan pengumuman (pendaftaran wisata studi, aturan laboratorium, prosedur perpustakaan). "
        "(2) Catat perubahan jadwal atau persyaratan spesifik ('bring a student ID before noon'). "
        "(3) Jawaban benar memparafrase informasi pembicara dalam kalimat sederhana.",
        "Announcement: 'Starting Monday, science lockers on Floor 2 will require magnetic ID cards rather than brass keys.' | Pertanyaan: Bagaimana cara membuka loker mulai Senin?",
        "Terpaku pada detail contoh lama ('brass keys') sebagai aturan baru.",
        "B1", 12, 2, "ITP2-L-02",
        [
            _d("DRILL-ITP2-02-Q1", "In an extended school announcement, where is the core purpose normally stated?",
               ["In the opening one or two sentences", "After all closing greetings", "Only inside question four", "Never spoken aloud"],
               0, "Kalimat pembuka hampir selalu memperkenalkan topik atau alasan pengumuman."),
            _d("DRILL-ITP2-02-Q2", "If a teacher says 'Bring a raincoat instead of an umbrella for the botanical walk', what should students pack?",
               ["A raincoat", "An umbrella", "Two umbrellas", "No rain gear"],
               0, "'Instead of' memilih opsi pertama ('a raincoat') dan menolak opsi kedua."),
            _d("DRILL-ITP2-02-Q3", "What is the target CEFR and score range of TOEFL ITP Level 2?",
               ["High-beginning to intermediate (CEFR A2-B1, scale 200-500)", "Advanced mastery only (C2, 600-677)", "Speaking-only diagnostic (0-9)", "Writing portfolio only"],
               0, "Level 2 menyasar rentang skor 200-500 untuk kemampuan dasar hingga menengah."),
        ],
    ),
    _mod(
        "ITP2-MOD-03", "STRUCTURE",
        "ITP Level 2 Grammar Core: Sentence Patterns, Verb Tense & Agreement",
        "Mengamankan keakuratan tata bahasa inti (Subject-Verb-Object, Simple Past/Present/Future, serta kesesuaian subjek-verb) pada 25 soal Structure Level 2.",
        "(1) Seksi 2 TOEFL ITP Level 2 berjumlah 25 butir (17 menit) dengan kompleksitas klausa menengah. "
        "(2) Pastikan setiap kalimat memiliki tepat satu subjek jelas dan verb bertense serasi dengan penanda waktu ('last week -> Past', 'every morning -> Present', 'next semester -> Future'). "
        "(3) Gunakan bentuk tunggal untuk subjek each/every/everyone dan bentuk jamak untuk both/several/many.",
        "'Every bicycle parked beside the east gate ___ a numbered permit sticker.' -> 'needs' | 'Yesterday, the biology club visited the coastal aquarium.'",
        "Menghilangkan akhiran -s pada Present tunggal orang ketiga atau mencampur lampau dengan kata bantu present.",
        "A2-B1", 15, 3, "ITP2-S-03",
        [
            _d("DRILL-ITP2-03-Q1", "Last semester, forty exchange students ___ an introductory marine conservation course.",
               ["completed", "complete", "completing", "have complete"],
               0, "Penanda lampau spesifik 'Last semester' menuntut bentuk Simple Past ('completed')."),
            _d("DRILL-ITP2-03-Q2", "Every chemistry workbench along the south wall ___ equipped with two safety eyewash bottles.",
               ["is", "are", "were being", "have"],
               0, "'Every + singular noun' selalu menggunakan kata kerja tunggal ('is')."),
            _d("DRILL-ITP2-03-Q3", "Identify the error: '[A] Our coach remind [B] every runner [C] to drink water [D] after morning drills.'",
               ["[A] Our coach remind", "[B] every runner", "[C] to drink water", "[D] after morning drills"],
               0, "Subjek tunggal 'Our coach' dalam fakta kebiasaan memerlukan '-s' -> 'reminds'.", "ERROR_IDENTIFICATION"),
        ],
    ),
    _mod(
        "ITP2-MOD-04", "STRUCTURE",
        "ITP Level 2 Grammar Builder: Modals, Prepositions, Pronouns & Comparisons",
        "Menguasai modal dasar, preposisi waktu/tempat (in/on/at), possessive vs subject pronoun, dan perbandingan reguler.",
        "(1) Gunakan 'at' untuk jam spesifik ('at 8:30'), 'on' untuk hari/tanggal ('on Monday morning'), dan 'in' untuk bulan/tahun/kota ('in July, in 2025'). "
        "(2) Comparative reguler pendek memakai '-er + than'; superlative memakai 'the + -est'; jangan menggandakan 'more + -er'. "
        "(3) Pronoun kepemilikan di depan nomina selalu tanpa apostrof: 'its, your, their'.",
        "'The morning train arrives at 7:15 on Tuesdays in April.' | 'This library wing is quieter than the main lobby.'",
        "Tertukar preposisi 'in Monday' vs 'on Monday' atau menulis 'more quieter'.",
        "A2-B1", 15, 4, "ITP2-S-04",
        [
            _d("DRILL-ITP2-04-Q1", "The robotics workshop opens ___ Wednesday afternoon ___ 2:00 p.m.",
               ["on / at", "in / on", "at / in", "for / by"],
               0, "Hari memakai preposisi 'on', sedangkan jam pasti memakai 'at'."),
            _d("DRILL-ITP2-04-Q2", "The second draft of the science essay reads much ___ than yesterday's outline.",
               ["clearer", "more clearer", "clearest", "most clear"],
               0, "Comparative kata sifat satu suku kata 'clear' dibentuk menjadi 'clearer' tanpa 'more'."),
            _d("DRILL-ITP2-04-Q3", "Identify the error: '[A] Neither Maya nor her lab partner [B] brought their [C] extra calculator [D] to the quiz.'",
               ["[A] Neither Maya nor her lab partner", "[B] brought their", "[C] extra calculator", "[D] to the quiz"],
               1, "Subjek terdekat 'her lab partner' tunggal, jadi memakai possessive tunggal ('her' / 'his or her').", "ERROR_IDENTIFICATION"),
        ],
    ),
    _mod(
        "ITP2-MOD-05", "READING",
        "ITP Level 2 Reading & Vocabulary: Contextual Synonyms & Stated Facts",
        "Mengerjakan 40 soal Reading & Vocabulary Level 2 dalam 31 menit secara cepat lewat petunjuk konteks serta fakta tersurat.",
        "(1) Seksi 3 Level 2 terdiri dari 40 butir (31 menit) yang mencakup Reading Comprehension sekaligus pertanyaan kosakata dalam konteks. "
        "(2) Baca kalimat sekitar kata target untuk menangkap definisi appositive ('arid, or extremely dry, climates') maupun petunjuk kontras ('although...'). "
        "(3) Untuk pertanyaan detail, cocokkan kata kunci tepat tanpa membaca ulang seluruh teks berulang kali.",
        "Kalimat: 'Unlike fragile silk lanterns, woven bamboo frames endure tropical storms.' | 'Endure' bermakna tahan/bertahan (survive) karena dikontraskan dengan 'fragile'.",
        "Memilih arti kamus primer yang tidak cocok dengan kalimat atau menghabiskan >45 detik pada satu kosakata.",
        "B1", 14, 5, "ITP2-R-05",
        [
            _d("DRILL-ITP2-05-Q1", "In 'Compact coastal towns preserve walkable alleys to curb commuter traffic', 'curb' most nearly means:",
               ["reduce", "expand", "advertise", "build"],
               0, "Jalur jalan kaki bertujuan mengurangi/menahan ('reduce') kemacetan kendaraan."),
            _d("DRILL-ITP2-05-Q2", "How many Reading & Vocabulary questions appear in TOEFL ITP Level 2?",
               ["40 questions in 31 minutes", "50 questions in 55 minutes", "30 questions in 22 minutes", "25 questions in 17 minutes"],
               0, "Level 2 menguji 40 soal Reading & Vocabulary selama 31 menit."),
            _d("DRILL-ITP2-05-Q3", "What clue helps determine an unfamiliar word's meaning fastest in context?",
               ["Contrast conjunctions ('however', 'unlike') or restatements next to the word", "Checking page footer numbers", "Counting capital letters in the title", "Ignoring surrounding sentences"],
               0, "Konektor kontras dan appositive di kalimat yang sama sering mengungkap sinonim langsung kata target."),
        ],
    ),
    _mod(
        "ITP2-MOD-06", "READING",
        "ITP Level 2 Pacing, Peta 200-500 & Transisi Menuju Level 1",
        "Merencanakan ritme pengerjaan 95 soal dalam 70 menit serta menjembatani kosakata dan klausa menuju TOEFL ITP Level 1.",
        "(1) Alokasi ritme Level 2: Listening ~44 detik/soal, Structure ~40 detik/soal, Reading ~46 detik/soal; pastikan seluruh 95 nomor terisi karena tanpa penalti salah. "
        "(2) Siswa yang konsisten mencapai >=450 di Level 2 siap naik ke target Level 1 (500+ untuk beasiswa dalam negeri). "
        "(3) Gunakan mode latihan + kamus Flashcards SM-2 secara harian untuk mempercepat pengenalan kata kerja dan idiom.",
        "Target transisi: Akurasi >=80% pada ITP2-L2-01 menandakan kesiapan kuat menghadapi ITP Paket 1-6 Level 1.",
        "Menganggap persiapan Level 2 terpisah total dari Level 1 sehingga tidak melatih struktur paralel dan klausa bertingkat.",
        "B1", 12, 6, "ITP2-R-06",
        [
            _d("DRILL-ITP2-06-Q1", "What is the official ETS scale range for TOEFL ITP Level 2?",
               ["200 to 500", "310 to 677", "1 to 6", "0 to 9.0"],
               0, "TOEFL ITP Level 2 memakai rentang skor 200-500, sedangkan Level 1 memakai 310-677."),
            _d("DRILL-ITP2-06-Q2", "Which total question count and test duration define a complete TOEFL ITP Level 2 administration?",
               ["95 questions in 70 minutes", "140 questions in 115 minutes", "120 tasks in 90 minutes", "85 items in 165 minutes"],
               0, "30 Listening (22m) + 25 Structure (17m) + 40 Reading (31m) = 95 soal / 70 menit."),
            _d("DRILL-ITP2-06-Q3", "Which skill bridge most helps a Level 2 learner transition smoothly into Level 1?",
               ["Mastering complex clauses, reduced participles, and longer academic passages", "Memorizing random three-digit numbers", "Dropping listening practice completely", "Practicing only 5-word dialogues"],
               0, "Klausa kompleks, participle reduksi, dan bacaan multi-paragraf merupakan pembeda utama Level 1."),
        ],
    ),
]

IELTS_GT_MODULES = [
    _mod(
        "IELTS-GT-MOD-01", "LISTENING",
        "IELTS General Training Listening: Forms, Schedules & Distractor Control",
        "Mengamankan akurasi pada Parts 1-4 IELTS Listening (sama dengan format Academic) dengan fokus penulisan nama, tanggal, angka, dan batas kata.",
        "(1) Listening pada IELTS General Training identik dengan Academic: 4 bagian, 40 soal, sekitar 30 menit + waktu pengecekan. "
        "(2) Pembicara kerap meralat informasi ('Let's book Tuesday the 14th — oh wait, the hall closes Tuesday, make it Thursday the 16th'). "
        "(3) Patuhi batas kata ketat ('NO MORE THAN TWO WORDS AND/OR A NUMBER'); kelebihan satu kata otomatis salah.",
        "Pendaftaran klub olahraga: batas 'TWO WORDS AND/OR A NUMBER' -> '16 May' (sah) vs 'Thursday the 16th of May' (gagal karena melebihi batas).",
        "Menulis jawaban yang benar secara fakta tetapi melanggar batas jumlah kata atau salah ejaan.",
        "B1-B2", 16, 1, "IELTS-GT-L01",
        [
            _d("DRILL-IELTSGT-01-Q1", "How does IELTS General Training Listening compare with IELTS Academic Listening?",
               ["They share the exact same 40-question, 4-part Listening test format.", "General Training has 80 listening questions.", "General Training skips Parts 3 and 4.", "Academic uses multiple-choice only while GT uses essays."],
               0, "IELTS Listening dan Speaking identik antara Academic dan General Training."),
            _d("DRILL-IELTSGT-01-Q2", "If a speaker first says '$45' and immediately corrects it to '$38 with a commuter pass', which value belongs in the form?",
               ["$38", "$45", "$83", "Either amount"],
               0, "Pengoreksian diri ('self-correction') membatalkan angka pertama; catat angka revisi terakhir."),
            _d("DRILL-IELTSGT-01-Q3", "With prompt rule 'ONE WORD ONLY', which entry is scored incorrect even if accurate?",
               ["public transport", "tram", "bicycle", "ferry"],
               0, "'public transport' terdiri atas dua kata sehingga melanggar instruksi ONE WORD ONLY."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-02", "READING",
        "GT Reading Section 1: Notices, Advertisements, Timetables & Social Survival",
        "Mencari informasi cepat pada teks keseharian pendek (pengumuman lingkungan, tarif bus, katalog layanan) serta menguasai True/False/Not Given.",
        "(1) Bagian 1 General Training Reading berisi 2-3 teks pendek bertema kelangsungan hidup sosial sehari-hari (iklan apartemen, jadwal perpustakaan, aturan taman kota). "
        "(2) Gunakan teknik scanning angka, waktu, syarat usia, atau pengecualian ('except bank holidays'). "
        "(3) Bedakan FALSE (bertentangan langsung dengan teks) dari NOT GIVEN (informasi memang tidak tercantum).",
        "Notice: 'Residents may reserve allotment plots online starting 1 March; weekend drop-in keys remain unavailable.' | Pernyataan 'Keys are handed out on Sundays' -> FALSE.",
        "Menjawab TRUE karena menurut pengalaman umum loket perumahan buka akhir pekan, padahal teks menyatakan unavailable.",
        "B1", 15, 2, "IELTS-GT-R02",
        [
            _d("DRILL-IELTSGT-02-Q1", "What kind of texts characterize IELTS General Training Reading Section 1?",
               ["Everyday practical notices, schedules, brochures, and community advertisements", "Abstract astrophysics journal monographs", "Two 1,200-word historical theses", "Formal court sentencing transcripts"],
               0, "Bagian 1 GT menguji kelangsungan hidup sosial melalui iklan, jadwal, dan brosur sehari-hari."),
            _d("DRILL-IELTSGT-02-Q2", "When does an IELTS statement receive NOT GIVEN instead of FALSE?",
               ["When the text neither confirms nor contradicts the specific claim", "When the text states the opposite explicitly", "Whenever the sentence contains a date", "When one synonym replaces a verb"],
               0, "NOT GIVEN berlaku jika teks tidak memuat bukti konfirmasi maupun bantahan atas klaim tersebut."),
            _d("DRILL-IELTSGT-02-Q3", "What reading sub-skill saves the most time on Section 1 timetable matching?",
               ["Scanning immediately for numbers, proper nouns, and restrictive modifiers ('only', 'except')", "Translating every adjective word by word", "Reading Question 40 before Question 1", "Memorizing all headings in advance"],
               0, "Scanning kata kunci spesifik mencegah pemborosan waktu pada Section 1 agar Section 3 mendapat porsi waktu cukup."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-03", "READING",
        "GT Reading Section 2 & 3: Workplace Handbooks & Extended General Interest Passages",
        "Menganalisis dokumen tempat kerja (kebijakan cuti, SOP keselamatan, pelatihan staf) serta teks bacaan umum berdurasi panjang di Section 3.",
        "(1) Section 2 memfokuskan Bahasa Inggris tempat kerja (job descriptions, training manuals, staff benefits, safety checklists). "
        "(2) Section 3 menyajikan satu artikel bacaan umum panjang (mirip tingkat kesulitan wacana panjang) lengkap dengan Matching Headings, Summary Completion, atau Yes/No/Not Given. "
        "(3) Alokasikan waktu ~15 menit untuk Sec 1, ~20 menit untuk Sec 2, dan ~25 menit untuk Sec 3 (total 60 menit / 40 soal tanpa waktu transfer tambahan).",
        "Workplace Handbook: 'Employees completing 12 continuous months qualify for flexible parental scheduling, whereas seasonal contractors follow hourly shifts.'",
        "Menghabiskan 35 menit untuk Section 1-2 sehingga Section 3 yang paling berbobot dikerjakan tergesa-gesa.",
        "B2", 20, 3, "IELTS-GT-R03",
        [
            _d("DRILL-IELTSGT-03-Q1", "What theme distinguishes IELTS General Training Reading Section 2?",
               ["Workplace policies, employee manuals, training instructions, and career terms", "Children's fictional rhymes", "Street signs only", "Theoretical nuclear equations"],
               0, "Section 2 berfokus pada survival di lingkungan kerja (workplace survival)."),
            _d("DRILL-IELTSGT-03-Q2", "How much extra time does IELTS Reading give after the 60-minute test to transfer answers?",
               ["None — all answers must be entered within the 60 minutes", "10 extra minutes like Listening", "5 extra minutes automatically", "15 minutes after Writing"],
               0, "Berbeda dengan IELTS Listening berbasis kertas, Reading tidak memberi waktu transfer tambahan di luar 60 menit."),
            _d("DRILL-IELTSGT-03-Q3", "Which time pacing split works best across the 3 General Training Reading sections?",
               ["Around 15 min (Sec 1), 20 min (Sec 2), and 25 min (Sec 3)", "35 min on Sec 1 alone", "20 min only total", "Equal 5 min per section"],
               0, "Section 3 memuat teks terpanjang dan tersulit sehingga membutuhkan porsi waktu terbesar (~25 menit)."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-04", "WRITING",
        "GT Writing Task 1: Formal & Semi-Formal Letters (Complaints, Requests, Applications)",
        "Menulis surat resmi dan semi-resmi >=150 kata dalam 20 menit dengan register bahasa tepat, salam pembuka/penutup serasi, serta pemenuhan tiga poin perintah.",
        "(1) GT Task 1 meminta surat minimal 150 kata (disarankan 170-190 kata dalam 20 menit) yang menuntaskan SELURUH tiga poin instruksi (bullet points). "
        "(2) Register Formal (penerima tidak dikenal, misal manajer layanan atau panitia): buka dengan 'Dear Sir or Madam,' dan tutup 'Yours faithfully,' tanpa kontraksi (gunakan 'I am writing', bukan 'I'm'). "
        "(3) Register Semi-Formal (rekan kerja, tetangga, pemilik kos yang dikenal nama): buka dengan 'Dear Mr. Tan,' / 'Dear Elena,' dan tutup 'Yours sincerely,'.",
        "Pembuka Formal: 'Dear Sir or Madam, I am writing to report a billing discrepancy on my annual rail pass...' -> Akhiri: 'I look forward to hearing from you. Yours faithfully, ...'",
        "Mencampur 'Dear Sir or Madam' dengan penutup 'Best wishes,' atau melewatkan satu dari tiga bullet points sehingga skor Task Achievement tertahan di Band 5.",
        "B2", 20, 4, "IELTS-GT-W01F",
        [
            _d("DRILL-IELTSGT-04-Q1", "When addressing a letter to an unnamed manager ('Dear Sir or Madam'), which closing matches IELTS formal conventions?",
               ["Yours faithfully,", "Yours sincerely,", "Cheers,", "Talk soon,"],
               0, "'Dear Sir or Madam' selalu berpasangan dengan 'Yours faithfully,'; 'Dear [Name]' berpasangan dengan 'Yours sincerely,'."),
            _d("DRILL-IELTSGT-04-Q2", "Why must all three bullet points in IELTS GT Writing Task 1 receive developed paragraphs or clear sentences?",
               ["Omitting or barely mentioning one bullet caps Task Achievement heavily.", "Bullet points are optional decoration.", "Examiners count only bullet 1.", "Addressing bullet 3 deducts 20 words."],
               0, "Rubrik Task Achievement menilai penuntasan penuh dan merata atas ketiga poin soal surat."),
            _d("DRILL-IELTSGT-04-Q3", "Which sentence shows an appropriate formal register for a complaint letter to a utility company?",
               ["I would be grateful if your technical team could inspect the meter before Friday.", "Hey folks, your meter guy messed up my bill big time!", "Please fix this ASAP, thx!", "I'm kinda annoyed 'cause the bill's super crazy."],
               0, "Register formal memakai struktur sopan tidak langsung dan menghindari slang serta kontraksi."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-05", "WRITING",
        "GT Writing Task 1: Informal Letters (Friends, Invitations, Apologies & Advice)",
        "Menguasai nada hangat alami, kontraksi wajar, frasa pembuka/penutup bersahabat, serta organisasi jelas untuk surat pribadi kepada teman atau kerabat.",
        "(1) Informal Letter (kepada teman dekat/keluarga): buka dengan 'Dear [First Name],', sapa dengan hangat sebelum masuk ke tujuan ('Hope you are settling well into your new flat!'). "
        "(2) Kontraksi ('I'd love to', 'we're planning') dan phrasal verbs wajar ('drop by, catch up, sort out') dianjurkan untuk memperlihatkan penguasaan register informal. "
        "(3) Tetap jaga kejelasan paragraf per poin tugas dan tutup dengan 'Best wishes,' atau 'Warm regards,' + nama depan saja.",
        "Pembuka: 'Dear Nina, Thanks so much for your note—I'm thrilled you'll visit Bandung next month! Here are two quiet neighborhood guesthouses near campus...'",
        "Menulis surat ke teman dekat dengan bahasa kaku birokratis ('I hereby submit my formal invitation pursuant to...') sehingga melanggar kesesuaian tone.",
        "B1-B2", 18, 5, "IELTS-GT-W01I",
        [
            _d("DRILL-IELTSGT-05-Q1", "Which tone adjustment differentiates an informal friend letter from a formal complaint letter in GT Task 1?",
               ["Using natural contractions, friendly opening remarks, and everyday phrasal verbs", "Writing in bullet lists with legal citations", "Removing paragraph breaks completely", "Using passive formal phrasing like 'Herewith enclosed'"],
               0, "Register informal justru menuntut kehangatan pribadi, kontraksi alami, dan diksi akrab yang tetap rapi."),
            _d("DRILL-IELTSGT-05-Q2", "Which closing suits an informal IELTS letter to a close friend?",
               ["Best wishes, [First Name]", "Yours faithfully, Dr. [Last Name]", "Respectfully submitted,", "To Whom It May Concern,"],
               0, "'Best wishes' atau 'All the best' + nama depan sesuai untuk surat informal."),
            _d("DRILL-IELTSGT-05-Q3", "What minimum word count applies to IELTS General Training Writing Task 1?",
               ["At least 150 words (recommended 20 minutes)", "At least 250 words", "Exactly 50 words", "At least 500 words"],
               0, "Task 1 menuntut minimal 150 kata dalam alokasi sekitar 20 menit."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-06", "WRITING",
        "GT Writing Task 2: Opinion, Discussion & Problem-Solution Essays",
        "Merancang esai argumentatif >=250 kata (40 menit, bobot 2/3 skor Writing) dengan posisi konsisten, topik paragraf fokus, dan kohesi jernih.",
        "(1) Task 2 berbobot dua kali lipat Task 1 dan menuntut minimal 250 kata (target aman 270-310 kata dalam 40 menit). "
        "(2) Gunakan struktur 4 paragraf rapi: Intro (parafrase isu + tesis posisi jelas), Body 1 (argumen pertama + penjelasan sebab-akibat + contoh nyata), Body 2 (argumen kedua atau sisi berlawanan), Conclusion (ringkas tesis tanpa gagasan baru). "
        "(3) Topik GT Task 2 berfokus pada isu kehidupan bermasyarakat, kerja jarak jauh, keluarga, transportasi, atau pendidikan praktis.",
        "Tesis jelas: 'While subsidized urban transit improves commuter punctuality, raising service frequency achieves broader emissions reductions than free fares alone.'",
        "Menulis posisi setengah hati ('both sides have points') tanpa kesimpulan sikap jelas saat diminta 'To what extent do you agree or disagree?'.",
        "B2-C1", 22, 6, "IELTS-GT-W02",
        [
            _d("DRILL-IELTSGT-06-Q1", "Which writing task carries two-thirds of the overall IELTS Writing band score?",
               ["Writing Task 2 (minimum 250 words)", "Writing Task 1 (letter/report)", "Both count equally at 50%", "Speaking Part 1"],
               0, "Task 2 berbobot ~67% dari skor akhir IELTS Writing, sehingga wajib mendapat porsi ~40 menit."),
            _d("DRILL-IELTSGT-06-Q2", "In an Opinion essay ('To what extent do you agree?'), where should your thesis stance appear?",
               ["Clearly in the introduction and reinforced consistently in the conclusion", "Hidden only in the final line of Body 2", "Omitted completely to stay neutral", "Written inside the title header"],
               0, "Posisi penulis yang jelas sejak pendahuluan menjaga skor Task Response di Band 7+."),
            _d("DRILL-IELTSGT-06-Q3", "How should an example support a Body paragraph in Task 2?",
               ["Connect a concrete policy or everyday mechanism directly to the paragraph's topic sentence", "Invent exaggerated global percentages like '99.7% of doctors in 2019'", "Repeat the prompt wording three times", "Start a new unrelated topic"],
               0, "Contoh konkret yang menjelaskan mekanisme nyata jauh lebih meyakinkan daripada angka statistik karangan."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-07", "SPEAKING",
        "IELTS General Training Speaking Parts 1-3: Natural Fluency & Cohesive Extension",
        "Mengembangkan jawaban spontan pada topik keseharian, monolog 2 menit Cue Card, serta diskusi analitis Part 3 tanpa hafalan kaku.",
        "(1) IELTS Speaking berdurasi 11-14 menit dan identik formatnya dengan Academic: Part 1 (4-5 menit topik akrab), Part 2 (1 menit persiapan + 1-2 menit monolog), Part 3 (4-5 menit analisis sosial abstrak). "
        "(2) Kembangkan setiap jawaban Part 1 minimal 2-3 kalimat menggunakan pola Alasan + Contoh kecil, bukan 'Yes/No' pendek. "
        "(3) Gunakan penanda wacana alami ('Actually...', 'Looking back...', 'Comparing older and younger commuters...') serta rekaman lokal di aplikasi untuk memantau WPM dan filler.",
        "Part 1 'Do you enjoy cooking?' -> 'Yes, especially simple weekend noodle soups, because chopping fresh herbs helps me switch off after long hours at a desk.'",
        "Menghafalkan skrip panjang dari template internet sehingga intonasi terdengar kaku dan menyimpang dari pertanyaan penguji.",
        "B1-C1", 18, 7, "IELTS-GT-S01",
        [
            _d("DRILL-IELTSGT-07-Q1", "What speaking pattern immediately improves Part 1 Fluency & Coherence without sounding rehearsed?",
               ["Answer directly, add one clear reason, and give a brief everyday detail (2-3 sentences)", "Reply with single-word 'Yes' or 'No' only", "Recite a memorized 300-word speech on climate change", "Speak nonstop without pausing for air"],
               0, "Jawaban 2-3 kalimat yang diperluas dengan alasan dan detail konkret menunjukkan kefasihan alami."),
            _d("DRILL-IELTSGT-07-Q2", "During the 1-minute preparation before IELTS Speaking Part 2, how should you use the note card?",
               ["Jot quick bullet keywords across setting, core event, and personal reflection", "Write complete verbatim paragraphs", "Skip making notes completely", "Memorize dictionary definitions"],
               0, "Kata kunci singkat menjaga alur cerita terstruktur selama 1.5-2 menit tanpa membaca kata per kata."),
            _d("DRILL-IELTSGT-07-Q3", "Which score criteria make up the official IELTS Speaking rubric?",
               ["Fluency & Coherence, Lexical Resource, Grammatical Range & Accuracy, and Pronunciation", "Speed, Accent Imitation, Handwriting, and Word Count", "Grammar Multiple Choice and Essay Length", "Listening Accuracy and Reading Speed"],
               0, "Keempat kriteria resmi penilaian lisan IELTS berfokus pada kefasihan, kosakata, variasi tata bahasa, dan pelafalan."),
        ],
    ),
    _mod(
        "IELTS-GT-MOD-08", "READING",
        "IELTS General Training Mock Strategy & Perbedaan Academic vs General",
        "Memetakan perbedaan konversi skor Band Reading General Training vs Academic serta ritme simulasi lengkap 165 menit.",
        "(1) Listening (30m) & Speaking (11-14m) identik di kedua jalur, tetapi Reading General Training memiliki batas jumlah benar lebih tinggi untuk Band yang sama karena teks Section 1-2 lebih mudah (contoh latihan: ~34/40 di GT vs ~30/40 di Academic untuk kisaran Band 7). "
        "(2) Writing Task 1 GT menulis surat (Formal/Semi-Formal/Informal), bukan deskripsi grafik/peta Academic. "
        "(3) Gunakan modul Buku Kesalahan setelah simulasi penuh untuk menutup pola distractor TFNG dan keselarasan register surat.",
        "Cek perbedaan sebelum ujian: Surat >=150 kata (GT Task 1) vs Laporan Grafik/Proses >=150 kata (Academic Task 1).",
        "Berlatih grafik garis untuk GT Task 1 atau mengira konversi Band Reading GT sama persis dengan tabel Reading Academic.",
        "B2", 14, 8, "IELTS-GT-ALL",
        [
            _d("DRILL-IELTSGT-08-Q1", "Which two skills differ structurally between IELTS Academic and IELTS General Training?",
               ["Reading (passages/domains) and Writing Task 1 (chart report vs letter)", "Listening and Speaking", "Only Pronunciation grading", "Listening Parts 1 and 2"],
               0, "Hanya Reading dan Writing Task 1 yang berbeda antara IELTS Academic dan General Training."),
            _d("DRILL-IELTSGT-08-Q2", "Why does achieving Band 7 in General Training Reading typically require more raw correct answers than Academic Reading?",
               ["Sections 1 and 2 test lighter everyday/workplace texts compared with three dense academic articles.", "General Training has 60 Reading questions instead of 40.", "General Training bans True/False/Not Given questions.", "Academic students get double credit per item."],
               0, "Karena tingkat kesulitan awal teks GT lebih bersahabat, ambang benar mentah untuk Band setara biasanya sedikit lebih tinggi."),
            _d("DRILL-IELTSGT-08-Q3", "In GT Writing, how should the 60-minute clock be split between Task 1 and Task 2?",
               ["20 minutes on Task 1 letter (~150+ words) and 40 minutes on Task 2 essay (~250+ words)", "50 minutes on Task 1 and 10 minutes on Task 2", "Equal 30/30 minutes ignoring word counts", "Write Task 2 only"],
               0, "Pembagian 20 menit / 40 menit selaras dengan persyaratan panjang kata dan bobot ganda Task 2."),
        ],
    ),
]
