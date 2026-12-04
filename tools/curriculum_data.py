"""Structured curriculum modules (70 modules, 210+ interactive drills) across all 5 exam tracks."""

CURRICULUM_MODULES = [
    # ---------------- TOEFL ITP LEVEL 1 ----------------
    {
        "id": "ITP-MOD-01",
        "examId": "ITP_L1",
        "section": "LISTENING",
        "title": "Listening Part A: Idioms, Negatives & Implied Meaning",
        "objective": "Menangkap makna tersirat, ungkapan idiomatis, dan bentuk negatif ganda pada dialog singkat 2 pembicara.",
        "theory": (
            "Part A menguji pemahaman implikasi pembicara kedua dalam 2–3 giliran ucap. "
            "Jawaban benar umumnya merupakan parafrase makna, bukan pengulangan kata persis seperti rekaman. "
            "Fokus pada empat pola: (1) conditional contrary-to-fact (had I known...), "
            "(2) negative comparison (couldn't be better), (3) phrasal/idiomatic verbs (call it a day, brush up on), "
            "dan (4) polite refusal atau suggestion (Why don't we...?)."
        ),
        "workedExample": (
            "Woman: 'Are you joining the chemistry study group tonight?' | "
            "Man: 'I wish I could, but my lab report is due at eight tomorrow.' | "
            "Jawaban: He cannot attend because he must complete an assignment."
        ),
        "commonMistake": "Memilih opsi yang mengulang kata 'chemistry' atau 'eight' namun membalik status kehadiran pembicara.",
        "difficulty": "B1-B2",
        "estimatedMinutes": 15,
        "sortIndex": 1,
        "license": "Original",
        "provenance": "ETS-ITP-L-PA",
        "audioScript": "W: Are you joining the chemistry study group tonight? M: I wish I could, but my lab report is due at eight tomorrow.",
        "drills": [
            {
                "id": "DRILL-ITP-01-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Man: 'The library annex is packed.' Woman: 'Tell me about it! I spent twenty minutes looking for a single outlet.' — What does the woman mean?",
                "options": [
                    "She completely agrees that the annex is crowded.",
                    "She wants the man to explain where the outlets are.",
                    "She waited twenty minutes to speak with a librarian.",
                    "She prefers studying outside the library annex."
                ],
                "answer": "She completely agrees that the annex is crowded.",
                "explanation": "'Tell me about it' adalah idiom persetujuan kuat terhadap keluhan pembicara pertama."
            },
            {
                "id": "DRILL-ITP-01-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Woman: 'Did Professor Sato postpone the midterm?' Man: 'If only she had!' — What does the man imply?",
                "options": [
                    "The midterm was not postponed.",
                    "Professor Sato only tests one chapter.",
                    "The man already finished the exam.",
                    "The exam moved to next week."
                ],
                "answer": "The midterm was not postponed.",
                "explanation": "Konstruksi 'If only + past perfect' mengungkapkan penyesalan terhadap fakta yang tidak terjadi (ujian tetap berlangsung)."
            },
            {
                "id": "DRILL-ITP-01-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Man: 'Should I rewrite the entire introduction?' Woman: 'No need to start from scratch—just tighten the thesis.' — What does the woman suggest?",
                "options": [
                    "Keep most of the introduction and revise the thesis statement.",
                    "Delete the draft and begin a new topic.",
                    "Ask another student to edit the paper.",
                    "Submit the draft without making any edits."
                ],
                "answer": "Keep most of the introduction and revise the thesis statement.",
                "explanation": "'Start from scratch' berarti mengulang dari nol; 'No need to' menolak keharusan menulis ulang semuanya."
            }
        ]
    },
    {
        "id": "ITP-MOD-02",
        "examId": "ITP_L1",
        "section": "LISTENING",
        "title": "Listening Part B & C: Extended Dialogues & Academic Lectures",
        "objective": "Mengidentifikasi topik utama, relasi sebab-akibat, dan detail berurutan dalam percakapan panjang serta kuliah singkat.",
        "theory": (
            "Dua kalimat awal rekaman Part B/C hampir selalu memperkenalkan topik dan konteks pembicara. "
            "Pertanyaan tersusun kronologis mengikuti jalannya audio. Catat penanda transisi seperti "
            "'first', 'however', 'in contrast', dan 'for instance' untuk mengantisipasi butir pertanyaan berikutnya."
        ),
        "workedExample": (
            "Lecturer: 'Unlike broad-leafed trees, desert succulents retain moisture inside thick stems and open stomata only at night.' "
            "-> Pertanyaan alasan adaptasi berfokus pada pengurangan penguapan siang hari."
        ),
        "commonMistake": "Terhenti memikirkan satu istilah ilmiah yang tidak familiar hingga tertinggal jawaban nomor berikutnya.",
        "difficulty": "B2",
        "estimatedMinutes": 20,
        "sortIndex": 2,
        "license": "Original",
        "provenance": "ETS-ITP-L-PBC",
        "audioScript": "Today we compare two passive cooling methods used in historic courtyard houses: thermal mass walls and shaded water basins.",
        "drills": [
            {
                "id": "DRILL-ITP-02-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "In an opening lecture: 'Before synthetic dyes transformed textiles in 1856, weavers depended on crushed insects, roots, and minerals.' What will the talk most likely focus on next?",
                "options": [
                    "Natural sources used for early fabric coloring",
                    "Modern factory pollution controls",
                    "How synthetic fibers resist sunlight",
                    "Trade disputes over cotton prices"
                ],
                "answer": "Natural sources used for early fabric coloring",
                "explanation": "Kalimat pembuka menempatkan fokus pada bahan pewarna alami sebelum penemuan pewarna sintetis."
            },
            {
                "id": "DRILL-ITP-02-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Advisor: 'Because your internship runs Mondays and Wednesdays, the Tuesday morning seminar fits best without delaying graduation.' Why does the advisor recommend Tuesday's seminar?",
                "options": [
                    "It avoids schedule conflicts and keeps the student on track.",
                    "It requires fewer credits than other seminars.",
                    "It takes place at the same site as the internship.",
                    "It is only offered during summer sessions."
                ],
                "answer": "It avoids schedule conflicts and keeps the student on track.",
                "explanation": "'Fits best without delaying graduation' langsung merujuk jadwal bebas bentrok sekaligus memenuhi syarat kelulusan."
            },
            {
                "id": "DRILL-ITP-02-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Lecturer: 'Notice that clay tablets survived thousands of years precisely because accidental fires baked them rock-hard.' What preserved the tablets?",
                "options": [
                    "Heat from fires hardened the clay.",
                    "Scribes coated them in protective wax.",
                    "Dry desert winds prevented erosion.",
                    "Storage inside stone vaults kept them dry."
                ],
                "answer": "Heat from fires hardened the clay.",
                "explanation": "Penanda sebab 'precisely because' menunjuk langsung pada pembakaran akibat kebakaran."
            }
        ]
    },
    {
        "id": "ITP-MOD-03",
        "examId": "ITP_L1",
        "section": "STRUCTURE",
        "title": "Structure: Clauses, Inversion & Subject-Verb Agreement",
        "objective": "Melengkapi struktur kalimat akademik dengan subjek, kata kerja utama, klausa relatif, dan inversi yang tepat.",
        "theory": (
            "Langkah cepat Structure (1–15): (1) Pisahkan frasa preposisi dan appositive antara koma agar inti Subject + Verb terlihat. "
            "(2) Periksa jumlah klausa: N klausa membutuhkan N-1 konektor yang tepat. "
            "(3) Jika kalimat diawali ekspresi negatif (Never, Rarely, Seldom, Not only, Only by...), gunakan inversi Auxiliary + Subject + Verb."
        ),
        "workedExample": "'Seldom ___ such rapid coastal sedimentation in a single season.' -> 'have researchers documented'.",
        "commonMistake": "Lupa melakukan inversi setelah kata keterangan negatif di awal kalimat.",
        "difficulty": "B1-B2",
        "estimatedMinutes": 20,
        "sortIndex": 3,
        "license": "Original",
        "provenance": "ETS-ITP-S-COMP",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-ITP-03-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Not until the eighteenth century ___ reliable marine chronometers for measuring longitude.",
                "options": [
                    "did clockmakers build",
                    "clockmakers built",
                    "built clockmakers",
                    "were clockmakers built"
                ],
                "answer": "did clockmakers build",
                "explanation": "'Not until...' di awal kalimat mewajibkan inversi auxiliary 'did' + subject + bare infinitive."
            },
            {
                "id": "DRILL-ITP-03-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "The museum's collection of ceramic vessels, along with several Bronze Age tools, ___ displayed in the east wing.",
                "options": ["is", "are", "were", "have been"],
                "answer": "is",
                "explanation": "Inti subjek tunggal adalah 'collection'; frasa 'along with...' tidak mengubah jumlah subjek."
            },
            {
                "id": "DRILL-ITP-03-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "___ from volcanic ash, obsidian fractures into edges sharper than surgical steel.",
                "options": ["Formed", "Forming", "It forms", "To form it"],
                "answer": "Formed",
                "explanation": "Reduced passive participle clause ('When it is formed from volcanic ash...') merujuk subjek 'obsidian'."
            }
        ]
    },
    {
        "id": "ITP-MOD-04",
        "examId": "ITP_L1",
        "section": "STRUCTURE",
        "title": "Written Expression: Word Forms, Pronouns & Comparisons",
        "objective": "Mengidentifikasi kesalahan tata bahasa bertanda [A]–[D] pada kelas kata, rujukan pronomina, preposisi, dan paralelisme.",
        "theory": (
            "Written Expression (16–40) memeriksa ketelitian morfologi dan kohesi: "
            "(1) noun vs adjective vs adverb (economic vs economical; rapid vs rapidly), "
            "(2) kesesuaian pronoun dengan antecedent (its vs their), "
            "(3) paralelisme elemen setara (gerund dengan gerund, noun dengan noun), "
            "(4) preposisi dan perbandingan standar (more durable than, similar to, capable of)."
        ),
        "workedExample": "'The archive [A] houses maps, [B] each of which [C] require [D] careful humidity control.' -> [C] require -> requires (each tunggal).",
        "commonMistake": "Mengacu pada kata benda jamak terdekat alih-alih kata inti frasa seperti 'each', 'one', atau 'the number of'.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 20,
        "sortIndex": 4,
        "license": "Original",
        "provenance": "ETS-ITP-S-ERR",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-ITP-04-Q1",
                "taskType": "ERROR_IDENTIFICATION",
                "prompt": "Solar panels [A] convert sunlight [B] direct into electricity [C] without using [D] moving parts.",
                "options": ["[A] convert", "[B] direct", "[C] without using", "[D] moving parts"],
                "answer": "[B] direct",
                "explanation": "Diperlukan adverb 'directly' untuk memodifikasi kata kerja 'convert'."
            },
            {
                "id": "DRILL-ITP-04-Q2",
                "taskType": "ERROR_IDENTIFICATION",
                "prompt": "Each [A] of the [B] newly installed seismographs [C] transmit real-time tremors to [D] the regional hub.",
                "options": ["[A] of", "[B] newly installed", "[C] transmit", "[D] the regional hub"],
                "answer": "[C] transmit",
                "explanation": "Subjek tunggal 'Each' membutuhkan kata kerja tunggal 'transmits'."
            },
            {
                "id": "DRILL-ITP-04-Q3",
                "taskType": "ERROR_IDENTIFICATION",
                "prompt": "Migratory cranes [A] navigate across continents by [B] tracking coastlines, [C] reading star patterns, and [D] they sense magnetic fields.",
                "options": ["[A] navigate", "[B] tracking", "[C] reading", "[D] they sense"],
                "answer": "[D] they sense",
                "explanation": "Paralelisme setelah preposisi 'by' menuntut bentuk gerund 'sensing', bukan klausa baru 'they sense'."
            }
        ]
    },
    {
        "id": "ITP-MOD-05",
        "examId": "ITP_L1",
        "section": "READING",
        "title": "Reading Comprehension: Main Idea, Inference & Vocabulary",
        "objective": "Menentukan gagasan utama, sinonim kontekstual, rujukan pronomina, dan inferensi berbasis teks akademik.",
        "theory": (
            "Baca kalimat pertama tiap paragraf untuk memetakan struktur teks sebelum masuk ke soal detail. "
            "Pada soal kosakata-dalam-konteks, uji substitusi makna ke kalimat asli agar kelas kata dan logika cocok. "
            "Untuk inferensi, hindari klaim ekstrem ('all', 'never', 'solely') yang melampaui bukti bacaan."
        ),
        "workedExample": "'Because tidal mills depended on lunar cycles, bakers adapted work hours to high tide.' -> Inferensi sah: jadwal kerja bergeser tiap hari mengikuti pasang surut.",
        "commonMistake": "Memilih definisi kamus yang paling sering dipakai walau bertentangan dengan konteks kalimat.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 25,
        "sortIndex": 5,
        "license": "Original",
        "provenance": "ETS-ITP-R-ALL",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-ITP-05-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Excerpt: 'Although early electric streetcars were virtually silent, critics warned that overhead cables would clutter city skylines.' What does 'virtually' mean here?",
                "options": ["almost completely", "artificially", "temporarily", "digitally"],
                "answer": "almost completely",
                "explanation": "Dalam prosa akademik, 'virtually' sebelum adjektiva bermakna 'nearly / almost completely'."
            },
            {
                "id": "DRILL-ITP-05-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Excerpt: 'Beavers build dams that slow spring runoff; these barriers trap sediment and create wetlands.' What does 'these barriers' refer to?",
                "options": ["dams", "beavers", "wetlands", "runoff"],
                "answer": "dams",
                "explanation": "Demonstratif 'these barriers' merujuk langsung pada objek fisik 'dams' pada klausa sebelumnya."
            },
            {
                "id": "DRILL-ITP-05-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Excerpt: 'Seed banks store duplicates in permafrost vaults because mechanical freezers remain vulnerable to prolonged power outages.' Why are permafrost vaults used?",
                "options": [
                    "They preserve low temperatures even if electricity fails.",
                    "They germinate seeds faster than laboratory trays.",
                    "They eliminate the need to catalog plant species.",
                    "They prevent moisture from ever freezing."
                ],
                "answer": "They preserve low temperatures even if electricity fails.",
                "explanation": "Kontras terhadap kerentanan freezer mekanis terhadap pemadaman listrik menunjuk ketahanan suhu alami permafrost."
            }
        ]
    },
    {
        "id": "ITP-MOD-06",
        "examId": "ITP_L1",
        "section": "READING",
        "title": "ITP Level 1 Pacing & Non-Penalty Answering Strategy",
        "objective": "Mengatur ritme 35m Listening, 25m Structure, dan 55m Reading tanpa meninggalkan nomor kosong.",
        "theory": (
            "TOEFL ITP tidak mengenakan penalti untuk jawaban salah. Pastikan setiap butir terisi sebelum waktu habis. "
            "Di Structure, targetkan <=35 detik per nomor agar tersisa waktu memeriksa Written Expression. "
            "Di Reading (5 teks / 50 soal / 55 menit), jatah maksimal ~10–11 menit per bacaan."
        ),
        "workedExample": "Tandai soal inferensi panjang dengan Flag lalu kerjakan soal kosakata & pronoun reference terlebih dahulu untuk mengunci poin cepat.",
        "commonMistake": "Menghabiskan 5 menit pada satu soal Reading sulit hingga mengorbankan 8 soal mudah di teks terakhir.",
        "difficulty": "B1-B2",
        "estimatedMinutes": 10,
        "sortIndex": 6,
        "license": "Original",
        "provenance": "ETS-ITP-STRATEGY",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-ITP-06-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "With 90 seconds remaining in ITP Reading and 4 unanswered items, what is the optimal action?",
                "options": [
                    "Fill in reasonable answers for all 4 items because wrong answers carry no penalty.",
                    "Leave uncertain items blank so accuracy percentage is higher.",
                    "Spend the final 90 seconds rereading the entire passage from line 1.",
                    "Skip to the end without selecting any option."
                ],
                "answer": "Fill in reasonable answers for all 4 items because wrong answers carry no penalty.",
                "explanation": "Skor ITP dihitung dari jumlah jawaban benar tanpa pengurangan poin."
            },
            {
                "id": "DRILL-ITP-06-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which skill sections belong to a standard TOEFL ITP Level 1 core examination?",
                "options": [
                    "Listening Comprehension, Structure & Written Expression, and Reading Comprehension",
                    "Reading, Listening, Integrated Speaking, and Essay Writing",
                    "Listening, Reading, Writing Task 1, and Speaking Part 2",
                    "Vocabulary Only and Grammar Dictation"
                ],
                "answer": "Listening Comprehension, Structure & Written Expression, and Reading Comprehension",
                "explanation": "TOEFL ITP Level 1 menguji Listening (50), Structure & Written Expression (40), dan Reading (50)."
            },
            {
                "id": "DRILL-ITP-06-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "During Listening Part A, what should you do once you select an answer?",
                "options": [
                    "Shift attention immediately to the next spoken item.",
                    "Continue re-checking previous grammar items.",
                    "Wait for the speaker to repeat the dialogue twice.",
                    "Skip the narrator's question."
                ],
                "answer": "Shift attention immediately to the next spoken item.",
                "explanation": "Rekaman ITP hanya diputar satu kali dengan jeda singkat antar soal."
            }
        ]
    },

    # ---------------- TOEFL iBT 2026 ----------------
    {
        "id": "IBT-MOD-01",
        "examId": "IBT_2026",
        "section": "READING",
        "title": "iBT 2026 Reading: Complete the Words & Read in Daily Life",
        "objective": "Melengkapi rumpang morfologis/kontekstual (Complete the Words) dan mengekstrak aturan/tenggat pada teks fungsional harian.",
        "theory": (
            "Mulai 21 Januari 2026, TOEFL iBT memasukkan tugas 'Complete the Words' (mengisi huruf/kata rumpang dalam paragraf pendek) "
            "serta 'Read in Daily Life' (pengumuman, email, jadwal kampus, formulir kebijakan). "
            "Cermati part of speech, imbuhan kata kerja/nomina, serta kata syarat seperti 'unless', 'prior to', dan 'exempt'."
        ),
        "workedExample": "'All lab users must sub___ safety logs before Friday.' -> 'submit' (transitif setelah modal 'must').",
        "commonMistake": "Menuliskan bentuk nomina ('submission') atau lampau ('submitted') pada posisi verb dasar.",
        "difficulty": "B1-B2",
        "estimatedMinutes": 15,
        "sortIndex": 1,
        "license": "Original",
        "provenance": "ETS-IBT26-R-DAILY",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IBT-01-Q1",
                "taskType": "FILL_BLANK",
                "prompt": "Complete the word in context: 'Campus shuttle buses will run on an ext_____ schedule during final exam week.' (Type the full word)",
                "options": [],
                "answer": "extended",
                "acceptedAnswers": ["extended"],
                "explanation": "Adjektiva 'extended' berarti jadwal diperpanjang selama pekan ujian."
            },
            {
                "id": "DRILL-IBT-01-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Notice: 'Library lockers expire May 18. Items left after May 20 are donated unless students request a 7-day extension by email.' How can a student keep items until May 25?",
                "options": [
                    "Email the library to request a 7-day extension before items are donated.",
                    "Leave a handwritten note inside the locker on May 21.",
                    "Pay a daily fee at the main desk on May 25.",
                    "Extensions are never granted during May."
                ],
                "answer": "Email the library to request a 7-day extension before items are donated.",
                "explanation": "Teks menyatakan syarat eksplisit: 'unless students request a 7-day extension by email'."
            },
            {
                "id": "DRILL-IBT-01-Q3",
                "taskType": "FILL_BLANK",
                "prompt": "Complete the word: 'Volunteers will dis_______ reusable water bottles at the orientation booth.' (Type the full word)",
                "options": [],
                "answer": "distribute",
                "acceptedAnswers": ["distribute"],
                "explanation": "Setelah modal 'will', dibutuhkan kata kerja dasar 'distribute'."
            }
        ]
    },
    {
        "id": "IBT-MOD-02",
        "examId": "IBT_2026",
        "section": "READING",
        "title": "iBT 2026 Reading: Academic Passages & Rhetorical Purpose",
        "objective": "Mengevaluasi tujuan retoris penulis, klaim empiris, dan hubungan logis dalam bacaan akademik modern.",
        "theory": (
            "Tugas Read an Academic Passage menuntut pembacaan hubungan antar-ide, bukan sekadar mencocokkan kata kunci. "
            "Ketika ditanya 'Why does the author mention X?', baca 1 kalimat sebelum X karena X hampir selalu berperan sebagai bukti, "
            "pengecualian, atau perbandingan bagi klaim utama paragraf."
        ),
        "workedExample": "Klaim: 'Soil fungi accelerate forest recovery.' -> Kalimat berikut menyebut 'pine seedlings paired with mycorrhizal networks grew 40% taller.' -> Fungsi: memberi bukti kuantitatif.",
        "commonMistake": "Memilih opsi yang sekadar merangkum fakta 'pine seedlings' tanpa menjelaskan fungsinya mendukung klaim.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 20,
        "sortIndex": 2,
        "license": "Original",
        "provenance": "ETS-IBT26-R-ACAD",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IBT-02-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Passage: 'Urban heat islands raise nighttime temperatures. For instance, dense asphalt plazas retain solar heat hours after sunset.' Why does the author mention dense asphalt plazas?",
                "options": [
                    "To provide a concrete mechanism illustrating why urban areas stay warm at night",
                    "To argue that cities should ban all paved sidewalks",
                    "To prove rural farms cool down slower than plazas",
                    "To question whether thermometers are accurate in cities"
                ],
                "answer": "To provide a concrete mechanism illustrating why urban areas stay warm at night",
                "explanation": "Frasa 'For instance' menandai ilustrasi/contoh konkret bagi klaim sebelumnya."
            },
            {
                "id": "DRILL-IBT-02-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Passage: 'Early models assumed birds navigated solely by visual landmarks; however, overcast trials showed homing pigeons still oriented accurately.' What did overcast trials demonstrate?",
                "options": [
                    "Visual landmarks alone cannot explain pigeon navigation.",
                    "Pigeons refuse to fly under cloudy skies.",
                    "Early navigation models were completely accurate.",
                    "Wind speed determines homing direction."
                ],
                "answer": "Visual landmarks alone cannot explain pigeon navigation.",
                "explanation": "Penanda kontras 'however' membantah asumsi 'solely by visual landmarks'."
            },
            {
                "id": "DRILL-IBT-02-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which statement best describes the tone of a passage comparing two competing battery chemistries using peer-reviewed cycle counts?",
                "options": [
                    "Analytical and evidence-based",
                    "Sarcastic and dismissive",
                    "Nostalgic and informal",
                    "Promotional and exaggerated"
                ],
                "answer": "Analytical and evidence-based",
                "explanation": "Perbandingan data empiris dari publikasi ilmiah menunjukkan nada analitis objektif."
            }
        ]
    },
    {
        "id": "IBT-MOD-03",
        "examId": "IBT_2026",
        "section": "LISTENING",
        "title": "iBT 2026 Listening: Choose a Response, Conversations & Announcements",
        "objective": "Memahami maksud pragmatis dalam respon singkat, perubahan jadwal/kebijakan pengumuman, dan dialog kampus.",
        "theory": (
            "Tugas 'Listen and Choose a Response' menguji kesesuaian sosial dan pragmatik bahasa Inggris kampus (permintaan izin, konfirmasi, keluhan, penawaran bantuan). "
            "Pada pengumuman kampus, perhatikan apa yang berubah, siapa yang terdampak, dan tindakan lanjutan."
        ),
        "workedExample": "Audio: 'Would you mind switching shifts on Thursday?' -> Jawaban tepat menolak/menerima tanpa kebingungan 'mind' ('Not at all, Thursday afternoon works for me').",
        "commonMistake": "Salah menafsirkan pertanyaan negatif ('Do you mind if...') dengan menjawab 'Yes' padahal bermaksud mengizinkan.",
        "difficulty": "B1-B2",
        "estimatedMinutes": 20,
        "sortIndex": 3,
        "license": "Original",
        "provenance": "ETS-IBT26-L-CONV",
        "audioScript": "M: Would you mind swapping lab shifts on Thursday? W: Not at all. Thursday afternoon actually fits my schedule better.",
        "drills": [
            {
                "id": "DRILL-IBT-03-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Speaker says: 'I didn't catch the room number for Friday's workshop—was it 302 or 312?' Choose the best natural response.",
                "options": [
                    "It was moved to 312 because 302 is under repair.",
                    "Yes, I attend workshops every Friday morning.",
                    "I already caught the campus shuttle at three.",
                    "You can bring a notebook and a pencil."
                ],
                "answer": "It was moved to 312 because 302 is under repair.",
                "explanation": "Respons langsung menjawab konfirmasi nomor ruang secara alami dan informatif."
            },
            {
                "id": "DRILL-IBT-03-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Announcement: 'Due to roof maintenance, the North Studio will close at 4 PM today. Ceramics lockers remain accessible via the courtyard ramp.' What remains open?",
                "options": [
                    "Access to ceramics lockers via the courtyard ramp",
                    "The North Studio painting hall until midnight",
                    "Roof observation decks for students",
                    "Main lobby printing kiosks inside North Studio"
                ],
                "answer": "Access to ceramics lockers via the courtyard ramp",
                "explanation": "Pengumuman secara eksplisit mengecualikan akses loker keramik melalui jalur halaman."
            },
            {
                "id": "DRILL-IBT-03-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Speaker says: 'Could you share the slides from yesterday's seminar?' Best response if you agree:",
                "options": [
                    "Sure, I will email you the PDF right after lunch.",
                    "No, yesterday's seminar lasted ninety minutes.",
                    "That slide projector belongs to the dean.",
                    "I rarely sit near the front row."
                ],
                "answer": "Sure, I will email you the PDF right after lunch.",
                "explanation": "Menjawab permintaan berbagi materi dengan persetujuan dan waktu pengiriman jelas."
            }
        ]
    },
    {
        "id": "IBT-MOD-04",
        "examId": "IBT_2026",
        "section": "LISTENING",
        "title": "iBT 2026 Listening: Academic Talks & Note-Taking",
        "objective": "Menangkap struktur kuliah singkat iBT 2026, hubungan antar-konsep, dan fungsi penanda wacana dosen.",
        "theory": (
            "Kuliah akademik iBT 2026 lebih ringkas namun padat informasi. Gunakan simbol panah (->), kontras (vs), dan tanda bintang (*) "
            "saat dosen memperkenalkan pengecualian teori atau temuan terbaru."
        ),
        "workedExample": "Dosen: 'Notice that tree rings don't just show age—wide rings reflect wet years, while tight bands record drought.' -> Catat: wide=wet, tight=drought.",
        "commonMistake": "Mencatat kalimat panjang kata demi kata sehingga kehilangan ide pembicara berikutnya.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 20,
        "sortIndex": 4,
        "license": "Original",
        "provenance": "ETS-IBT26-L-TALK",
        "audioScript": "Notice that tree rings record more than age. Wide rings reflect abundant rainfall, whereas tightly compressed bands indicate prolonged drought.",
        "drills": [
            {
                "id": "DRILL-IBT-04-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Lecturer says: 'Hold on—before we praise dams for flood control, look at what happens to downstream deltas starved of silt.' What is the lecturer doing?",
                "options": [
                    "Introducing an unintended negative consequence",
                    "Summarizing engineering blueprints for a new dam",
                    "Dismissing river flooding as unimportant",
                    "Changing the exam date for geology students"
                ],
                "answer": "Introducing an unintended negative consequence",
                "explanation": "Penanda 'Hold on—before we praise...' menandai pergeseran ke dampak negatif yang sering terlewat."
            },
            {
                "id": "DRILL-IBT-04-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "In a talk on bioluminescence: 'Deep-sea anglerfish host glowing bacteria in a lure rather than producing light themselves.' How does the fish glow?",
                "options": [
                    "Through symbiotic light-emitting bacteria",
                    "By reflecting moonlight down to the seafloor",
                    "Through electric sparks along its fins",
                    "By storing fluorescent algae in its scales"
                ],
                "answer": "Through symbiotic light-emitting bacteria",
                "explanation": "Ikan tidak memproduksi cahaya sendiri melainkan menampung bakteri bercahaya."
            },
            {
                "id": "DRILL-IBT-04-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which note-taking habit best supports Academic Talk comprehension?",
                "options": [
                    "Mapping key terms, comparisons, and cause-effect arrows briefly",
                    "Writing down every spoken preposition verbatim",
                    "Waiting until the talk ends before writing anything",
                    "Memorizing only speaker names without concepts"
                ],
                "answer": "Mapping key terms, comparisons, and cause-effect arrows briefly",
                "explanation": "Catatan simbolis menjaga fokus pada alur gagasan dan relasi logis."
            }
        ]
    },
    {
        "id": "IBT-MOD-05",
        "examId": "IBT_2026",
        "section": "WRITING",
        "title": "iBT 2026 Writing: Build a Sentence, Write an Email & Academic Discussion",
        "objective": "Menyusun kalimat utuh dari potongan kata, menulis email fungsional efektif, dan menyumbang argumen diskusi akademik.",
        "theory": (
            "Format Writing iBT 2026 terdiri atas 3 tugas: "
            "(1) Build a Sentence: perhatikan urutan embedded question (Wh + S + V) dan posisi modifier; "
            "(2) Write an Email: langsung ke tujuan, penuhi seluruh poin prompt dengan nada sopan; "
            "(3) Academic Discussion: tulis ~100–130 kata merespons topik dosen & rekan kelas dengan alasan spesifik."
        ),
        "workedExample": "Fragments: ['explain', 'did', 'why', 'the', 'closed', 'museum', 'was'] -> 'Did she explain why the museum was closed?' (urutan S+V pada klausa why).",
        "commonMistake": "Menggunakan inversi tanya di dalam embedded clause ('why was the museum closed').",
        "difficulty": "B2-C1",
        "estimatedMinutes": 25,
        "sortIndex": 5,
        "license": "Original",
        "provenance": "ETS-IBT26-W-ALL",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IBT-05-Q1",
                "taskType": "SENTENCE_BUILD",
                "prompt": "Arrange all fragments to form a grammatical question: 'Do you know ___?'",
                "options": ["when", "the", "chemistry", "tutor", "arrives"],
                "answer": "when|the|chemistry|tutor|arrives",
                "explanation": "Embedded question setelah 'Do you know' memakai urutan S + V ('when the chemistry tutor arrives')."
            },
            {
                "id": "DRILL-IBT-05-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which opening sentence is clearest for a formal email requesting a rescheduled lab briefing?",
                "options": [
                    "Dear Dr. Patel, I am writing to request an alternative time for Tuesday's safety briefing because my field survey overlaps with it.",
                    "Hey Patel! Stuff came up Tuesday so maybe do the lab thing later?",
                    "Safety briefings are very important in science and everyone likes them.",
                    "I hope your weekend was nice; anyway, goodbye."
                ],
                "answer": "Dear Dr. Patel, I am writing to request an alternative time for Tuesday's safety briefing because my field survey overlaps with it.",
                "explanation": "Email efektif langsung menyebut sapaan sopan, tujuan spesifik, dan alasan singkat."
            },
            {
                "id": "DRILL-IBT-05-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "In an Academic Discussion post (~110 words), what strengthens your contribution most?",
                "options": [
                    "Stating a clear stance, referencing a peer's point, and adding one original example",
                    "Copying the professor's prompt sentence three times to increase word count",
                    "Listing single keywords without complete sentences",
                    "Using slang abbreviations instead of academic phrasing"
                ],
                "answer": "Stating a clear stance, referencing a peer's point, and adding one original example",
                "explanation": "Rubrik Academic Discussion menilai keterkaitan argumen terhadap diskusi kelas dan elaborasi orisinal."
            }
        ]
    },
    {
        "id": "IBT-MOD-06",
        "examId": "IBT_2026",
        "section": "SPEAKING",
        "title": "iBT 2026 Speaking: Listen & Repeat dan Take an Interview",
        "objective": "Melatih pengulangan kalimat akurat (Listen & Repeat) dan jawaban wawancara spontan terstruktur (Take an Interview).",
        "theory": (
            "Pada 'Listen and Repeat', kelompokkan kalimat panjang menjadi frasa makna (chunking) dan jaga penekanan kata kunci. "
            "Pada 'Take an Interview', jawab tiap pertanyaan pewawancara dengan pola 3 langkah: Direct Answer -> Reason -> Concrete Example dalam ~40 detik."
        ),
        "workedExample": "Prompt: 'Please bring your student ID card to the registration desk before nine.' -> Chunk 1: 'Please bring your student ID card' | Chunk 2: 'to the registration desk' | Chunk 3: 'before nine.'",
        "commonMistake": "Berhenti terlalu lama di tengah kalimat saat lupa satu kata minor sehingga intonasi putus.",
        "difficulty": "B2",
        "estimatedMinutes": 20,
        "sortIndex": 6,
        "license": "Original",
        "provenance": "ETS-IBT26-SP-ALL",
        "audioScript": "Please bring your student ID card to the registration desk before nine.",
        "drills": [
            {
                "id": "DRILL-IBT-06-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "During 'Listen and Repeat', if you stumble slightly on one word mid-sentence, what is best?",
                "options": [
                    "Keep steady pacing and complete the remaining phrase cleanly.",
                    "Stop speaking entirely for ten seconds.",
                    "Restart the entire sentence three times until time expires.",
                    "Whisper unrelated words to fill the silence."
                ],
                "answer": "Keep steady pacing and complete the remaining phrase cleanly.",
                "explanation": "Kelancaran alami dan penyelesaian frasa utama lebih penting daripada mengulang panik."
            },
            {
                "id": "DRILL-IBT-06-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "What structure makes a 40-second 'Take an Interview' answer easy for raters to follow?",
                "options": [
                    "Direct claim -> one supporting reason -> one brief concrete example",
                    "Long background history without ever stating an opinion",
                    "Listing ten disconnected adjectives",
                    "Repeating the interviewer's question word for word twice"
                ],
                "answer": "Direct claim -> one supporting reason -> one brief concrete example",
                "explanation": "Alur Claim-Reason-Example menjaga kejelasan koherensi dalam waktu singkat."
            },
            {
                "id": "DRILL-IBT-06-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "How is the overall TOEFL iBT score reported under the post-January 2026 format?",
                "options": [
                    "On a 1–6 scale alongside transitional 0–120 comparability guidance",
                    "Strictly on the 310–677 TOEFL ITP paper scale",
                    "As Pass/Fail with no section subscores",
                    "Using a 10–90 scale like PTE"
                ],
                "answer": "On a 1–6 scale alongside transitional 0–120 comparability guidance",
                "explanation": "Format iBT 2026 memakai skala band 1–6 (dengan masa transisi referensi 0–120)."
            }
        ]
    },

    # ---------------- IELTS ACADEMIC ----------------
    {
        "id": "IELTS-MOD-01",
        "examId": "IELTS_ACADEMIC",
        "section": "LISTENING",
        "title": "IELTS Listening Parts 1–4: Form Limits & Self-Correction Traps",
        "objective": "Menangkap angka, ejaan nama/alamat, serta jebakan koreksi diri pembicara sambil mematuhi batas kata.",
        "theory": (
            "IELTS Listening terdiri dari 4 bagian (40 soal, ~30 menit). Aturan batas kata seperti 'NO MORE THAN TWO WORDS AND/OR A NUMBER' wajib dipatuhi mutlak. "
            "Waspadai distractor self-correction ('Let's book Tuesday—oh wait, Dr. Kim is away, make it Thursday'). "
            "Perhatikan kata kerja/jamak setelah rumpang agar bentuk singular/plural tepat."
        ),
        "workedExample": "Audio: 'Our deposit is thirty pounds—sorry, that increased this month to thirty-five pounds.' -> Jawaban: '35' (bukan 30).",
        "commonMistake": "Menulis jawaban lebih dari batas kata atau langsung mencatat angka pertama sebelum pembicara selesai kalimat.",
        "difficulty": "B1-C1",
        "estimatedMinutes": 25,
        "sortIndex": 1,
        "license": "Original",
        "provenance": "IELTS-L-P14",
        "audioScript": "Clerk: The studio deposit was thirty pounds last semester, oh sorry, that rate updated to thirty-five pounds this month.",
        "drills": [
            {
                "id": "DRILL-IELTS-01-Q1",
                "taskType": "FILL_BLANK",
                "prompt": "Instruction: NO MORE THAN ONE WORD AND/OR A NUMBER. Audio says: 'Originally we scheduled the field walk for 14 May, no wait, the bus is booked, so let's confirm 21 May.' Date: ___ May",
                "options": [],
                "answer": "21",
                "acceptedAnswers": ["21", "21st", "twenty-one"],
                "explanation": "Pembicara meralat tanggal 14 menjadi 21 May."
            },
            {
                "id": "DRILL-IELTS-01-Q2",
                "taskType": "FILL_BLANK",
                "prompt": "Instruction: ONE WORD ONLY. Audio says: 'Visitors must store large rucksacks inside the ground-floor ___ before entering the reading room.'",
                "options": [],
                "answer": "lockers",
                "acceptedAnswers": ["lockers", "locker"],
                "explanation": "Kata benda jamak 'lockers' cocok secara gramatikal dan konteks penyimpanan tas."
            },
            {
                "id": "DRILL-IELTS-01-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "If a prompt instructs 'NO MORE THAN TWO WORDS', what happens if you write 'the main entrance'?",
                "options": [
                    "It is marked incorrect because it contains three words.",
                    "The examiner ignores 'the' automatically.",
                    "It receives half credit.",
                    "It is accepted if spelled accurately."
                ],
                "answer": "It is marked incorrect because it contains three words.",
                "explanation": "Artikel 'the' tetap dihitung sebagai 1 kata; melebihi batas kata membuat jawaban salah."
            }
        ]
    },
    {
        "id": "IELTS-MOD-02",
        "examId": "IELTS_ACADEMIC",
        "section": "READING",
        "title": "IELTS Reading: True / False / Not Given Logic",
        "objective": "Membedakan secara presisi antara kontradiksi fakta (FALSE) dan ketiadaan bukti dalam bacaan (NOT GIVEN).",
        "theory": (
            "Aturan emas TFNG / YNNG: "
            "TRUE = seluruh elemen pernyataan didukung teks (umumnya diparafrase). "
            "FALSE = teks secara eksplisit menyatakan fakta yang berlawanan atau mustahil berdampingan dengan pernyataan. "
            "NOT GIVEN = teks tidak mengonfirmasi maupun membantah klaim spesifik (mis. perbandingan 'more than' atau niat yang tidak ditulis)."
        ),
        "workedExample": "Teks: 'Electric ferries cut harbor diesel use by 60%.' Pernyataan: 'Electric ferries eliminated 100% of harbor pollution.' -> FALSE (bertentangan; hanya 60% pengurangan diesel, bukan 100%).",
        "commonMistake": "Menjawab FALSE padahal teks hanya tidak menyebut informasi pembanding sama sekali (seharusnya NOT GIVEN).",
        "difficulty": "B2-C1",
        "estimatedMinutes": 20,
        "sortIndex": 2,
        "license": "Original",
        "provenance": "IELTS-R-TFNG",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IELTS-02-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Text: 'Archeologists recovered twelve bronze coins from the northern courtyard in 2019.' Statement: 'The twelve coins were minted by Roman merchants.' -> TRUE, FALSE, or NOT GIVEN?",
                "options": ["TRUE", "FALSE", "NOT GIVEN"],
                "answer": "NOT GIVEN",
                "explanation": "Teks menyebut jumlah koin dan lokasi temuan, namun tidak memberi informasi siapa pencetak koinnya."
            },
            {
                "id": "DRILL-IELTS-02-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Text: 'Unlike older glass thermometers, infrared sensors measure surface temperature without physical contact.' Statement: 'Infrared sensors require direct physical touch to record temperature.' -> TRUE, FALSE, or NOT GIVEN?",
                "options": ["TRUE", "FALSE", "NOT GIVEN"],
                "answer": "FALSE",
                "explanation": "Teks secara langsung menyatakan pengukuran dilakukan 'without physical contact', bertentangan dengan 'require direct physical touch'."
            },
            {
                "id": "DRILL-IELTS-02-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Text: 'Nearly all participants reported improved sleep within three weeks of dimming bedroom screens.' Statement: 'Most participants experienced better sleep after reducing evening screen brightness.' -> TRUE, FALSE, or NOT GIVEN?",
                "options": ["TRUE", "FALSE", "NOT GIVEN"],
                "answer": "TRUE",
                "explanation": "'Nearly all' sesuai dengan 'Most', dan 'improved sleep' memparafrasekan 'better sleep'."
            }
        ]
    },
    {
        "id": "IELTS-MOD-03",
        "examId": "IELTS_ACADEMIC",
        "section": "READING",
        "title": "IELTS Reading: Matching Headings & Summary Completion",
        "objective": "Menangkap ide sentral paragraf untuk Matching Headings dan menjaga akurasi tata bahasa pada Summary Completion.",
        "theory": (
            "Untuk Matching Headings, baca keseluruhan paragraf untuk menangkap pesan utama, bukan mencari 1 kata yang sama persis dengan opsi heading (jebakan keyword-matching). "
            "Untuk Summary Completion, pastikan kata yang disisipkan memenuhi batas kata sekaligus sesuai jenis kata (singular/plural/participle)."
        ),
        "workedExample": "Paragraf menguraikan mengapa proyek kanal abad ke-19 gagal karena kebocoran kapur dan anggaran membengkak -> Heading tepat: 'Geological and financial obstacles to early construction'.",
        "commonMistake": "Memilih heading hanya karena satu contoh kecil di akhir paragraf.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 20,
        "sortIndex": 3,
        "license": "Original",
        "provenance": "IELTS-R-MATCH",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IELTS-03-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "A paragraph opens by noting tidal turbines disrupt fish rarely, then spends five sentences explaining maintenance corrosion in saltwater and high repair boat costs. Best heading?",
                "options": [
                    "Operational challenges in marine environments",
                    "Why marine mammals prefer coastal turbines",
                    "Government subsidies for inland wind farms",
                    "A history of nineteenth-century shipyards"
                ],
                "answer": "Operational challenges in marine environments",
                "explanation": "Mayoritas paragraf membahas korosi air laut dan biaya kapal perbaikan (tantangan operasional)."
            },
            {
                "id": "DRILL-IELTS-03-Q2",
                "taskType": "FILL_BLANK",
                "prompt": "Summary (ONE WORD ONLY from text): Text states 'Mangrove roots trap suspended mud, gradually raising shoreline elevation.' Summary: 'By capturing floating mud, mangroves slowly increase coastal ___.'",
                "options": [],
                "answer": "elevation",
                "acceptedAnswers": ["elevation"],
                "explanation": "Setelah adjektiva 'coastal', dibutuhkan kata benda 'elevation' dari kalimat sumber."
            },
            {
                "id": "DRILL-IELTS-03-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "In IELTS Reading Matching Features (matching researchers to claims), why should you scan for proper names first?",
                "options": [
                    "Capitalized researcher names stand out rapidly and anchor exact paragraphs.",
                    "Questions always follow strict alphabetical order of names.",
                    "Each researcher always receives exactly two questions.",
                    "Proper names never appear inside quotations."
                ],
                "answer": "Capitalized researcher names stand out rapidly and anchor exact paragraphs.",
                "explanation": "Huruf kapital mempercepat pemindaian lokasi temuan tiap peneliti di teks."
            }
        ]
    },
    {
        "id": "IELTS-MOD-04",
        "examId": "IELTS_ACADEMIC",
        "section": "WRITING",
        "title": "IELTS Writing Task 1 Academic: Overview, Trends & Comparisons",
        "objective": "Menyusun laporan data objektif >=150 kata dengan paragraf Overview jelas dan komparasi angka yang akurat.",
        "theory": (
            "Task 1 Academic (20 menit, min. 150 kata) menilai 4 kriteria: Task Achievement (TA), Coherence & Cohesion (CC), Lexical Resource (LR), Grammatical Range & Accuracy (GRA). "
            "Struktur wajib: (1) Paraphrase intro, (2) Overview 2–3 kecenderungan utama TANPA angka rinci, (3) Body 1 & Body 2 mengelompokkan kategori secara logis dengan angka tepat."
        ),
        "workedExample": "Overview kuat: 'Overall, renewable electricity expanded steadily across all three regions, whereas coal output declined sharply after 2015.'",
        "commonMistake": "Tidak menulis paragraf Overview atau menyisipkan opini pribadi mengenai penyebab tren di luar grafik.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 25,
        "sortIndex": 4,
        "license": "Original",
        "provenance": "IELTS-W-T1",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IELTS-04-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which sentence belongs in an IELTS Writing Task 1 Overview paragraph?",
                "options": [
                    "Overall, rail ridership rose across the decade while domestic air travel peaked mid-period before declining.",
                    "In my opinion, governments should invest more in high-speed trains to cut emissions.",
                    "Rail ridership was 42.3 million in 2012, 44.1 million in 2013, and 45.8 million in 2014.",
                    "This chart proves trains are better than planes."
                ],
                "answer": "Overall, rail ridership rose across the decade while domestic air travel peaked mid-period before declining.",
                "explanation": "Overview merangkum tren besar secara objektif tanpa daftar angka mentah atau opini pribadi."
            },
            {
                "id": "DRILL-IELTS-04-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "What is the minimum recommended word count for IELTS Writing Task 1?",
                "options": ["150 words", "100 words", "250 words", "80 words"],
                "answer": "150 words",
                "explanation": "IELTS Task 1 mensyaratkan minimal 150 kata."
            },
            {
                "id": "DRILL-IELTS-04-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "When describing a manufacturing process diagram, which grammar feature helps Task Achievement & GRA most?",
                "options": [
                    "Sequencing linkers (Initially, Subsequently) combined with passive voice where the agent is unimportant",
                    "First-person storytelling ('Yesterday I visited a factory')",
                    "Bullet points instead of connected paragraphs",
                    "Hypothetical guesses about factory profits"
                ],
                "answer": "Sequencing linkers (Initially, Subsequently) combined with passive voice where the agent is unimportant",
                "explanation": "Diagram proses mendeskripsikan tahapan berurutan secara objektif menggunakan passive voice dan penanda urutan."
            }
        ]
    },
    {
        "id": "IELTS-MOD-05",
        "examId": "IELTS_ACADEMIC",
        "section": "WRITING",
        "title": "IELTS Writing Task 2 Academic: Essay Coherence & Band 7+ Precision",
        "objective": "Menulis esai argumentatif >=250 kata yang menjawab seluruh bagian pertanyaan dengan posisi konsisten dan kohesi alami.",
        "theory": (
            "Task 2 berbobot 2/3 nilai Writing (40 menit, min. 250 kata). Pastikan seluruh sisi pertanyaan terjawab (mis. kedua pandangan pada 'Discuss both views and give your own opinion'). "
            "Kembangkan tiap paragraf tubuh secara utuh: Topic Sentence -> Mechanism/Reason -> Concrete Illustration -> Mini-link to thesis."
        ),
        "workedExample": "Prompt: 'Some argue public museums should charge zero admission, while others favor tickets.' -> Body 1: manfaat akses gratis; Body 2: keberlanjutan pendanaan + posisi penulis.",
        "commonMistake": "Menulis paragraf berisi 4 gagasan dangkal tanpa penjelasan mekanisme sebab-akibat.",
        "difficulty": "B2-C1",
        "estimatedMinutes": 30,
        "sortIndex": 5,
        "license": "Original",
        "provenance": "IELTS-W-T2",
        "audioScript": None,
        "drills": [
            {
                "id": "DRILL-IELTS-05-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Prompt: 'Discuss both views and give your opinion.' Which structure meets Task Response completely?",
                "options": [
                    "Intro with clear thesis -> Body 1 (View A) -> Body 2 (View B + reasoned stance) -> Conclusion",
                    "Intro -> Three paragraphs supporting only View A -> Conclusion",
                    "Listing pros and cons in bullet form without an opinion",
                    "Writing 160 words without topic sentences"
                ],
                "answer": "Intro with clear thesis -> Body 1 (View A) -> Body 2 (View B + reasoned stance) -> Conclusion",
                "explanation": "Seluruh komponen prompt (kedua pandangan dan opini penulis) wajib tercakup jelas."
            },
            {
                "id": "DRILL-IELTS-05-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which sentence demonstrates natural academic lexical precision without forced memorized idioms?",
                "options": [
                    "Subsidizing regional rail lines can curb commuter car reliance and ease highway congestion.",
                    "Every coin has two sides in this modern fast-paced world nowadays.",
                    "Public transport is a double-edged sword that goes without saying.",
                    "In a nutshell, trains are good because good things happen."
                ],
                "answer": "Subsidizing regional rail lines can curb commuter car reliance and ease highway congestion.",
                "explanation": "Kolokasi tepat ('curb reliance', 'ease congestion') jauh lebih dihargai daripada klise hafalan."
            },
            {
                "id": "DRILL-IELTS-05-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "What is the minimum word target for IELTS Writing Task 2?",
                "options": ["250 words", "150 words", "200 words", "400 words"],
                "answer": "250 words",
                "explanation": "Task 2 menuntut minimal 250 kata."
            }
        ]
    },
    {
        "id": "IELTS-MOD-06",
        "examId": "IELTS_ACADEMIC",
        "section": "SPEAKING",
        "title": "IELTS Speaking Parts 1, 2 & 3: Fluency, Cue Card & Abstract Analysis",
        "objective": "Mengembangkan jawaban alami pada Part 1, monolog 1–2 menit terstruktur pada Part 2 Cue Card, dan argumen analitis pada Part 3.",
        "theory": (
            "Empat kriteria IELTS Speaking (11–14 menit): Fluency & Coherence (FC), Lexical Resource (LR), Grammatical Range & Accuracy (GRA), dan Pronunciation (P). "
            "Pada Part 2, manfaatkan 1 menit persiapan untuk mencatat kata kunci cerita (setting, kejadian inti, dampak) agar bicara lancar 1.5–2 menit tanpa kehabisan bahan. "
            "Di Part 3, bahas tren masyarakat secara umum, bukan semata pengalaman pribadi."
        ),
        "workedExample": "Part 3 'Why do historic neighborhoods attract tourists?' -> Jawab dari sisi arsitektur unik, identitas budaya lokal, dan keseimbangan vs kepadatan turis.",
        "commonMistake": "Berhenti bicara pada detik ke-35 di Part 2 atau menjawab Part 3 dengan cerita pribadi pendek saja.",
        "difficulty": "B1-C1",
        "estimatedMinutes": 20,
        "sortIndex": 6,
        "license": "Original",
        "provenance": "IELTS-SP-ALL",
        "audioScript": "Describe a public library or study space you visited recently. Explain where it was, why you went there, and what made it useful.",
        "drills": [
            {
                "id": "DRILL-IELTS-06-Q1",
                "taskType": "CHOICE_SINGLE",
                "prompt": "During IELTS Speaking Part 2, how long do you have to prepare notes and how long should you speak?",
                "options": [
                    "1 minute preparation, 1–2 minutes speaking",
                    "5 minutes preparation, 30 seconds speaking",
                    "No preparation, 5 minutes speaking",
                    "2 minutes preparation, 10 minutes speaking"
                ],
                "answer": "1 minute preparation, 1–2 minutes speaking",
                "explanation": "Format resmi IELTS Part 2 memberi 1 menit persiapan dengan catatan dan 1–2 menit monolog."
            },
            {
                "id": "DRILL-IELTS-06-Q2",
                "taskType": "CHOICE_SINGLE",
                "prompt": "How does IELTS Speaking Part 3 differ from Part 1?",
                "options": [
                    "Part 3 shifts from personal daily habits to broader, abstract societal discussions.",
                    "Part 3 tests spelling through written dictation.",
                    "Part 3 only asks your hometown and favorite food.",
                    "Part 3 allows reading directly from a printed essay."
                ],
                "answer": "Part 3 shifts from personal daily habits to broader, abstract societal discussions.",
                "explanation": "Part 3 menggali analisis konsep abstrak, perbandingan generasi, kebijakan, dan sebab-akibat sosial."
            },
            {
                "id": "DRILL-IELTS-06-Q3",
                "taskType": "CHOICE_SINGLE",
                "prompt": "Which habit improves Fluency & Coherence without risking memorized-speech penalties?",
                "options": [
                    "Using natural signposting ('Looking back', 'On the other hand') while extending answers with brief reasons",
                    "Reciting a memorized 200-word script regardless of the examiner's question",
                    "Answering every question with 'Yes' or 'No' only",
                    "Speaking as fast as possible without pausing between clauses"
                ],
                "answer": "Using natural signposting ('Looking back', 'On the other hand') while extending answers with brief reasons",
                "explanation": "Pengembangan ide alami dan kohesi wacana lebih bernilai daripada kecepatan bicara ekstrem atau hafalan."
            }
        ]
    }
]

from curriculum_extra_oer import EXTRA_CURRICULUM_MODULES
from curriculum_toeflitp_comprehensive import COMPREHENSIVE_ITP_MODULES
from curriculum_itp2_and_ielts_gt import ITP2_MODULES, IELTS_GT_MODULES
from curriculum_ielts_grammar_tenses import IELTS_GRAMMAR_TENSES_MODULES

CURRICULUM_MODULES.extend(EXTRA_CURRICULUM_MODULES)
CURRICULUM_MODULES.extend(COMPREHENSIVE_ITP_MODULES)
CURRICULUM_MODULES.extend(ITP2_MODULES)
CURRICULUM_MODULES.extend(IELTS_GT_MODULES)
CURRICULUM_MODULES.extend(IELTS_GRAMMAR_TENSES_MODULES)

