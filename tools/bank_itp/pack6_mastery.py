"""Pack 6 full 140-item TOEFL ITP Level 1 Mastery simulation (50 L + 40 S/WE + 50 R)
covering patterns across ITP-MOD-01..36."""

import re
from pack_schema_helpers import make_q, rotated_mcq

# ---- Listening (50 items: 30 Part A + 8 Part B + 12 Part C) ----
_PART_A_6 = [
    ("Q001", "What does the woman imply about the library roof garden?",
     [("M", "Did the librarians unlock the roof study terrace after repairs finished?"), ("W", "Not unless the wind speed drops below fifteen knots today."), ("N", "What does the woman imply about the library roof garden?")],
     ["It remains closed unless outdoor winds calm down.", "Engineers finished repairing it last week.", "Students already reserved every table upstairs.", "Wind speeds only matter inside the basement."], 0, "ITP-MOD-12"),
    ("Q002", "What does the man mean about Dr. Sato's lecture notes?",
     [("W", "Could I copy Thursday's hydrology slides from your flash drive?"), ("M", "Beats me—my roommate borrowed that drive for his presentation."), ("N", "What does the man mean about Dr. Sato's lecture notes?")],
     ["He does not currently have the flash drive to lend.", "He already emailed Thursday's hydrology slides.", "His roommate deleted all hydrology diagrams.", "He skipped Thursday's lecture completely."], 0, "ITP-MOD-01"),
    ("Q003", "What does the woman suggest doing before submitting the paper?",
     [("M", "Should I rewrite all five body paragraphs from scratch tonight?"), ("W", "Why not trim the redundant opening and check verb agreement first?"), ("N", "What does the woman suggest doing before submitting the paper?")],
     ["Editing the introduction and checking grammar before rewriting everything.", "Starting a completely unrelated essay topic tonight.", "Waiting until next semester to turn in the paper.", "Asking a librarian to grade the draft."], 0, "ITP-MOD-27"),
    ("Q004", "What does the man mean when he says 'I couldn't agree more'?",
     [("W", "This new air filter makes the darkroom far more breathable."), ("M", "I couldn't agree more—the solvent smell used to give me headaches."), ("N", "What does the man mean when he says 'I couldn't agree more'?")],
     ["He completely shares her relief about the improved air quality.", "He still dislikes the new darkroom ventilation.", "He doubts the air filter removes solvent odors.", "He plans to switch out of photography class."], 0, "ITP-MOD-36"),
    ("Q005", "What does the woman imply about registering for Organic Chemistry?",
     [("M", "Did you grab the final laboratory seat in Section B?"), ("W", "If only the portal hadn't timed out while I typed my student ID!"), ("N", "What does the woman imply about registering for Organic Chemistry?")],
     ["She lost the lab seat because the registration website disconnected.", "She happily enrolled in Section B ahead of time.", "The chemistry department eliminated Friday lab sections.", "Her roommate dropped Section B in her favor."], 0, "ITP-MOD-20"),
    ("Q006", "What is the man going to do next?",
     [("W", "Aren't you taking the express bus downtown at five?"), ("M", "Hardly! My advisor just asked for revised chart captions by six."), ("N", "What is the man going to do next?")],
     ["Stay behind to update his chart captions for his advisor.", "Board the five o'clock downtown shuttle immediately.", "Cancel his advising appointment indefinitely.", "Take his advisor to dinner downtown."], 0, "ITP-MOD-12"),
    ("Q007", "What does the woman mean about the campus stationery kiosk?",
     [("M", "Did the print kiosk restock spiral graph notebooks yet?"), ("W", "Every rack looked stationary—not a single notebook added since Monday."), ("N", "What does the woman mean about the campus stationery kiosk?")],
     ["No new notebooks have arrived since earlier this week.", "The print kiosk moved to a different building.", "Graph notebooks sold out five minutes ago.", "Students switched to digital graphing calculators."], 0, "ITP-MOD-30"),
    ("Q008", "What does the man imply about Professor Hale?",
     [("W", "Is Professor Hale likely to postpone Friday's acoustics quiz?"), ("M", "Don't count on it—she hasn't shifted a midterm date in twelve years."), ("N", "What does the man imply about Professor Hale?")],
     ["She is very unlikely to delay Friday's quiz.", "She postpones exams whenever students ask politely.", "She prefers oral interviews over written quizzes.", "She plans to retire at the end of Friday."], 0, "ITP-MOD-35"),
    ("Q009", "What does the woman mean?",
     [("M", "This broken barometer cost twice as much as our grant allowed."), ("W", "Looks like it's back to the drawing board for our balloon payload."), ("N", "What does the woman mean?")],
     ["They must redesign their instrument plan from the beginning.", "The balloon team should paint a mural inside the workshop.", "Another grant already arrived to cover the barometer.", "Broken barometers work fine above three kilometers."], 0, "ITP-MOD-36"),
    ("Q010", "What does the man suggest to the woman?",
     [("W", "I spent an hour searching the microfilm drawers and couldn't find any 1922 harbor maps."), ("M", "Have you checked whether the digital annex already scanned them?"), ("N", "What does the man suggest to the woman?")],
     ["Look for scanned versions in the library's digital archive.", "Reorganize the microfilm cabinet alphabetically.", "Travel to the harbor commissioner office tomorrow.", "Draw approximate coastline sketches from memory."], 0, "ITP-MOD-01"),
    ("Q011", "What does the woman imply about the dormitory heating?",
     [("M", "Is the radiator finally humming in your third-floor room?"), ("W", "If only! I wore two wool sweaters just to finish one reading packet."), ("N", "What does the woman imply about the dormitory heating?")],
     ["The third-floor heater is still not working.", "Sweaters belong only in winter basement lockers.", "Her reading packet caught near a warm pipe.", "She turned the radiator down purposely."], 0, "ITP-MOD-01"),
    ("Q012", "What does the man mean about attending the symphony concert?",
     [("W", "Everyone from our acoustics seminar bought balcony tickets for Saturday."), ("M", "Count me in once my lab write-up clears inspection tomorrow."), ("N", "What does the man mean about attending the symphony concert?")],
     ["He expects to join after finishing tomorrow's lab check.", "He dislikes orchestral music and prefers silence.", "Balcony seats sold out before seminar ended.", "He wants the woman to write his lab report."], 0, "ITP-MOD-36"),
    ("Q013", "What does the woman imply about Professor Kwon's syllabus?",
     [("M", "Did the professor cut two chapters from next week's reading list?"), ("W", "Quite the opposite—she slipped in three archival soil monographs."), ("N", "What does the woman imply about Professor Kwon's syllabus?")],
     ["The professor actually increased the reading workload.", "All archival monographs became optional extras.", "Students voted to drop two chapters peacefully.", "Next week's classes were replaced by field walks."], 0, "ITP-MOD-12"),
    ("Q014", "What does the man mean?",
     [("W", "How did your group decide between coastal and alpine datasets?"), ("M", "Out of the blue, the oceanography center unlocked five clean decades of buoy readings."), ("N", "What does the man mean?")],
     ["Unexpectedly receiving long ocean records solved their choice.", "Alpine snow gauges broke during a blue storm.", "The group rejected ocean data due to gaps.", "They wrote letters for five decades waiting."], 0, "ITP-MOD-36"),
    ("Q015", "What does the woman advise the man to do?",
     [("M", "My grammar exercises feel slow whenever sentences begin with prepositional phrases."), ("W", "Try crossing out phrases between commas first so the core verb jumps right out."), ("N", "What does the woman advise the man to do?")],
     ["Isolate modifying phrases to spot the true subject-verb pair swiftly.", "Skip every sentence containing commas.", "Memorize dictionary definitions for all prepositions.", "Only practice Structure Section questions backwards."], 0, "ITP-MOD-15"),
    ("Q016", "What does the man imply about the campus print shop?",
     [("W", "Can I pick up my bound thesis before the bursar's office closes at four?"), ("M", "They're backed up with forty law manuals, so don't hold your breath."), ("N", "What does the man imply about the campus print shop?")],
     ["Her thesis probably will not be finished before four o'clock.", "Print shop clerks close at noon every Friday.", "Law manuals cost less to bind than science theses.", "The bursar delivers bound copies directly to dorms."], 0, "ITP-MOD-36"),
    ("Q017", "What does the woman mean about the telescope viewing night?",
     [("M", "Are astronomy tutors setting up mirrors on the west lawn tonight?"), ("W", "Plans are still up in the air because heavy cloud decks drifted inland."), ("N", "What does the woman mean about the telescope viewing night?")],
     ["Clouds make the outdoor viewing schedule uncertain right now.", "Tutors suspended lenses from high weather balloons.", "Evening starlight looked unusually sharp inland.", "Students relocated telescopes onto the library steps."], 0, "ITP-MOD-36"),
    ("Q018", "What does the man imply about Nora?",
     [("W", "Did Nora memorize every irregular verb list before the benchmark test?"), ("M", "You bet—she reviewed index cards on every morning bus ride for six weeks."), ("N", "What does the man imply about Nora?")],
     ["She practiced diligently over several weeks before testing.", "She forgot to bring her flashcard box onto the bus.", "She dislikes flashcards and prefers video clips.", "She missed the morning shuttle six weeks in a row."], 0, "ITP-MOD-12"),
    ("Q019", "What does the woman suggest about the wet soil vials?",
     [("M", "Where did lab assistants store yesterday's river sediment vials?"), ("W", "Check beside the drying oven—nobody puts moist clay near sensitive optical scales."), ("N", "What does the woman suggest about the wet soil vials?")],
     ["The vials are likely near the drying unit rather than precision balances.", "Assistants threw away all wet sediment samples.", "Optical scales require humid soil underneath them.", "Nobody entered the laboratory yesterday afternoon."], 0, "ITP-MOD-12"),
    ("Q020", "What does the man mean?",
     [("W", "Your presentation slides explain glacial erosion remarkably clearly."), ("M", "Thanks—it took three rough outlines before the flow clicked together."), ("N", "What does the man mean?")],
     ["Revising multiple drafts helped clarify his slides.", "He copied an existing slide deck without edits.", "Three colleagues canceled their presentation sections.", "He forgot to illustrate glacial erosion altogether."], 0, "ITP-MOD-01"),
    ("Q021", "What does the woman imply about borrowing lab calculators?",
     [("M", "Can non-majors sign out programmable calculators from the math desk?"), ("W", "Only if you leave a current campus ID badge as collateral until five."), ("N", "What does the woman imply about borrowing lab calculators?")],
     ["He can borrow one temporarily by leaving his student ID card.", "Non-majors must buy brand-new calculators.", "The math desk closes permanently at five.", "Calculators require an extra cash deposit."], 0, "ITP-MOD-01"),
    ("Q022", "What does the man mean about his roommate Daniel?",
     [("W", "How come Daniel isn't joining our weekend botany hike?"), ("M", "He came down with a mild fever and chose to take it easy indoors."), ("N", "What does the man mean about his roommate Daniel?")],
     ["Daniel stayed home resting because he feels unwell.", "Daniel already climbed the trail earlier alone.", "Daniel lost his hiking boots in the dorm.", "Daniel switched majors from botany to medicine."], 0, "ITP-MOD-35"),
    ("Q023", "What does the woman imply about the architecture studio?",
     [("M", "Did everyone turn in their wooden truss bridges on schedule?"), ("W", "Barely half of us slept last night pulling off final glue joints before dawn."), ("N", "What does the woman imply about the architecture studio?")],
     ["Several students stayed up all night completing their models.", "Wood glue froze solid before midnight.", "Studio instructors extended the deadline by two weeks.", "Only half the class chose wooden trusses."], 0, "ITP-MOD-36"),
    ("Q024", "What does the man mean about the new transit route?",
     [("W", "Taking the river ferry saves thirty minutes compared with downtown buses, doesn't it?"), ("M", "Wait until winter fog stalls every crossing past nine o'clock."), ("N", "What does the man mean about the new transit route?")],
     ["Seasonal fog can reduce the ferry's reliability later on.", "Ferry tickets cost far less than bus passes.", "Downtown buses run faster exclusively in fog.", "The river froze completely last autumn."], 0, "ITP-MOD-12"),
    ("Q025", "What does the woman suggest the man do with his draft?",
     [("M", "My advisor wrote 'wordy conclusion' across my last page."), ("W", "Cut phrases like 'return back' and 'repeat again' and your paragraph tightens instantly."), ("N", "What does the woman suggest the man do with his draft?")],
     ["Remove redundant words to sharpen the concluding paragraph.", "Double the length of his closing paragraph.", "Ask his advisor to rewrite the conclusion.", "Move the introduction to the end of the paper."], 0, "ITP-MOD-27"),
    ("Q026", "What does the man imply about the museum archive tour?",
     [("W", "Should we wear heavy winter coats inside the climate-controlled manuscript vault?"), ("M", "Trust me, you'll be thankful for layers once the vault cools to sixteen degrees."), ("N", "What does the man imply about the museum archive tour?")],
     ["Bringing warm jackets is wise because the vault is chilly.", "Museum guides ban winter coats near manuscripts.", "Manuscript vaults run hot to dry antique ink.", "No visitors may enter before noon."], 0, "ITP-MOD-12"),
    ("Q027", "What does the woman mean?",
     [("M", "Did the dean approve funding for extra underwater microphones?"), ("W", "Not yet—the committee put that request off until Tuesday's budget session."), ("N", "What does the woman mean?")],
     ["The decision was delayed until next week's meeting.", "Extra hydrophones arrived inside crates yesterday.", "The committee rejected every equipment request.", "Underwater tests moved to a lake Tuesday."], 0, "ITP-MOD-35"),
    ("Q028", "What does the man imply about comparing basalt and limestone?",
     [("W", "Aren't coastal basalt slabs less porous than soft limestone cliffs?"), ("M", "You hit the nail on the head—water barely seeps through dense basalt."), ("N", "What does the man imply about comparing basalt and limestone?")],
     ["The woman stated the rock permeability contrast accurately.", "Limestone blocks seawater better than basalt.", "Heavy waves shatter basalt faster than chalk.", "Both minerals dissolve at identical speeds."], 0, "ITP-MOD-36"),
    ("Q029", "What does the woman mean about the seminar schedule?",
     [("M", "Is Thursday's paleoclimate colloquium still meeting in Hall 204?"), ("W", "Check your inbox—it got shifted down to Room 110 after projector repairs."), ("N", "What does the woman mean about the seminar schedule?")],
     ["An email announced that the room changed to Room 110.", "Hall 204 gained three extra digital projectors.", "Thursday's colloquium moved to Wednesday morning.", "The paleoclimate guest missed her morning train."], 0, "ITP-MOD-01"),
    ("Q030", "What does the man imply about his vocabulary practice?",
     [("W", "How did you push your Reading comprehension score up forty points in three weeks?"), ("M", "Seeing the same ten academic words on flashcards over spaced days kept them sticking."), ("N", "What does the man imply about his vocabulary practice?")],
     ["Repeated spaced flashcard review improved his retention cleanly.", "Cramming fifty words once worked best for him.", "He avoided flashcards and studied punctuation alone.", "Reading scores depend solely on guessing speed."], 0, "ITP-MOD-28"),
]

_PART_B1_TURNS = [
    ("W", "Hi Sam, did you finish organizing the freshman orientation booth schedules?"),
    ("M", "Almost, though half the volunteer guides still haven't confirmed Tuesday morning shifts."),
    ("W", "Remember last fall when three science clubs set up tables beside the noisy fountain? Nobody could hear instructions over the water."),
    ("M", "Good point. Let's assign orientation tables inside the shaded courtyard arcade instead, and post clear QR map cards at the main steps."),
    ("W", "Smart idea—and let's run a short microphone check at eight sharp so late arrivals hear campus shuttle updates clearly."),
]
_PART_B2_TURNS = [
    ("M", "Elena, are you carrying out the harbor silt sampling alone tomorrow morning?"),
    ("W", "Luckily no—Dr. Ortiz paired me with a mechanical engineering senior to lower the heavy brass corer."),
    ("M", "Smart call. Last autumn's storm churned thick gravel beneath the pier, so shallow plastic scoops broke twice."),
    ("W", "Right, we packed steel sample sleeves plus spare glass jars, and we'll log pH immediately on the boat before algae alter acidity."),
]
_PART_C1_TURNS = [
    ("N", "Good morning. Today we examine ancient Polynesian wayfinding—ocean navigation across thousands of miles of open Pacific without magnetic compasses."),
    ("N", "Rather than guessing blindly, trained navigators memorized star paths along the horizon. Since stars rise and set at consistent compass bearings, a rising constellation acts like a luminous signpost on clear nights."),
    ("N", "When clouds hide the night sky, wayfinders crouch inside double-hulled canoes to read subtle ocean swells. Because deep swells refract cleanly around coral atolls, rhythmic cross-waves reveal hidden islands long before palm trees appear above sea level."),
]
_PART_C2_TURNS = [
    ("N", "Let us turn to urban cooling architecture before air conditioners existed. In hot arid regions of Iran and southern Spain, builders paired thick mud-brick walls with tall windcatchers called badgirs."),
    ("N", "Thick earthen masonry carries high thermal mass, meaning it absorbs daytime solar heat slowly and releases warmth only after midnight deserts chill."),
    ("N", "Meanwhile, courtyard fountains moisten dry breezes descending down windcatcher shafts, lowering indoor sitting rooms by six to eight degrees using zero electricity."),
]
_PART_C3_TURNS = [
    ("N", "Finally, let us compare analog paper library catalogs with early digital OCR indexing. Handwritten index cards stored local margin notes from librarians, yet searching twenty drawers took patience."),
    ("N", "Modern full-text indexing lets scholars locate specific technical theorems in milliseconds. However, optical scanners sometimes misread faded ink or complex tables unless human editors audit noisy OCR lines."),
    ("N", "Consequently, best-practice archives keep both clean human metadata curation and rapid search indices side by side."),
]


def _build_listening() -> list[dict]:
    items = []
    for idx_tag, qtext, turns, opts, cidx, mod in _PART_A_6:
        qid = f"ITP-L1-06-{idx_tag}"
        aid = f"ITP06-PA-{idx_tag}"
        items.append(
            rotated_mcq(qid, "LISTENING", f"Listening Part A (Pack 6 {idx_tag}): {qtext}", opts, cidx,
                        "Periksa implikasi dan makna idiom pada giliran pembicara kedua.", mod, "B2",
                        seed=600 + len(items), audio_id=aid, audio_turns=turns)
        )
    bc_specs = [
        ("PB1", _PART_B1_TURNS, [
            ("What problem did last fall's orientation booths encounter?", ["Fountain splash noise made spoken directions hard to hear.", "Students lost all campus map booklets indoors.", "The courtyard locked before eight o'clock.", "No volunteers registered for science booths."], 0, "ITP-MOD-02"),
            ("Where do the speakers decide to place the tables this term?", ["Inside the shaded courtyard arcade", "Beside the noisy water fountain", "Inside the basement cafeteria", "Across the street parking lot"], 0, "ITP-MOD-02"),
            ("Why do they plan to test the microphone at eight o'clock?", ["To ensure late arrivals can hear shuttle announcements clearly", "To record musical background tracks", "To measure courthouse echo levels", "To contact missing student ID badges"], 0, "ITP-MOD-02"),
            ("What action still remains incomplete for Sam?", ["Confirming Tuesday morning volunteer guide shifts", "Printing QR map cards for dorms", "Repairing the courtyard fountain", "Mailing paper diplomas"], 0, "ITP-MOD-02"),
        ]),
        ("PB2", _PART_B2_TURNS, [
            ("Why is Elena glad to work with a mechanical engineering senior?", ["The heavy brass sediment corer needs two operators cleanly.", "Engineering labs supplied extra digital cameras.", "Boats require five certified divers aboard.", "Dr. Ortiz cannot read glass jar labels."], 0, "ITP-MOD-02"),
            ("Why did shallow plastic scoops fail during last autumn's sampling?", ["Dense storm-churned gravel under the pier broke them.", "Saltwater melted thin glass handles instantly.", "Deep ocean whales knocked the buoy aside.", "Students packed paper coffee cups instead."], 0, "ITP-MOD-02"),
            ("Why will the team record pH aboard the boat?", ["Biological algae can alter water acidity during transport delays.", "Boat engines erase penciled jar labels.", "Laboratory pH meters only read saltwater indoors.", "Harbor authorities collect fees per dry vial."], 0, "ITP-MOD-02"),
            ("What spare containers does Elena mention packing?", ["Extra glass sample jars", "Copper weather vanes", "Wooden map cylinders", "Folding canvas tents"], 0, "ITP-MOD-02"),
        ]),
        ("PC1", _PART_C1_TURNS, [
            ("What is the main subject of the Pacific navigation talk?", ["Traditional non-instrument navigation using horizon stars and ocean swells", "Manufacturing bronze magnetic compasses on atolls", "Modern sonar depth charting across mid-ocean trenches", "Botanical classification of floating island palms"], 0, "ITP-MOD-12"),
            ("Why do rising stars function smoothly as directional guides?", ["They emerge at predictable bearings along the horizon.", "Stars stay stationary overhead throughout every hour.", "Telescopes project artificial lines onto wet clouds.", "Moonlight erases southern stars every winter."], 0, "ITP-MOD-12"),
            ("How do navigators locate islands beneath cloudy night skies?", ["By sensing refracted ocean swell patterns bouncing past atolls", "By dropping heavy steel anchors repeatedly", "By radioing coastal lighthouse stations", "By following migratory sea turtles blindly"], 0, "ITP-MOD-12"),
            ("What characteristic of swells makes them useful at long range?", ["Deep ocean swells refract distinctly around submerged island reefs.", "Surface ripples stop completely within ten yards of coral.", "Waves glow faintly bright blue over shallow reefs.", "Tides always blow westward year-round."], 0, "ITP-MOD-12"),
        ]),
        ("PC2", _PART_C2_TURNS, [
            ("What passive cooling principle does the lecturer emphasize?", ["Pairing high-thermal-mass walls with windcatchers and courtyard evaporation", "Sealing window glass tightly beneath black iron roofs", "Running basement steam boilers during humid nights", "Replacing mud bricks with thin aluminum sheets"], 0, "ITP-MOD-02"),
            ("How does thick earthen masonry manage extreme midday sun?", ["It absorbs daytime heat slowly and releases it once night cools.", "It reflects sunlight back into neighboring alleys exclusively.", "It freezes shallow groundwater pipelines inside floors.", "It spins rooftop turbine blades silently."], 0, "ITP-MOD-02"),
            ("What role do courtyard fountains play inside windcatcher designs?", ["Evaporative cooling lowers descending breeze temperatures naturally.", "Fountains wash heavy wind dust into street drains.", "Ponds amplify outside street noise indoors.", "Moving water seals wooden doorways shut."], 0, "ITP-MOD-02"),
            ("Roughly how many degrees cooler can rooms stay using passive badgirs?", ["Six to eight degrees cooler without electrical power", "Thirty degrees below outdoor zero", "Only one-half degree at midnight", "Fifty degrees warmer than deserts"], 0, "ITP-MOD-02"),
        ]),
        ("PC3", _PART_C3_TURNS, [
            ("What advantage did traditional paper catalog cards retain?", ["Handwritten librarian margin notes alongside catalog entries", "Millisecond searching across forty million pages", "Automatic translation into twenty languages", "Zero physical storage space inside libraries"], 0, "ITP-MOD-02"),
            ("What caveat does the speaker note regarding automated OCR scans?", ["Faded ink or tables can confuse scanners unless humans audit errors.", "Digital files fade permanently after five searches.", "OCR removes punctuation from modern books only.", "Optical scanners refuse black printing ink."], 0, "ITP-MOD-02"),
            ("How do leading research archives solve the tradeoff described?", ["Combining human metadata auditing with fast digital full-text search", "Destroying paper catalogs immediately after scanning", "Banning digital search tools inside rare-book halls", "Reprinting every website onto index cards"], 0, "ITP-MOD-02"),
            ("What tone best describes the speaker's conclusion?", ["Balanced and pragmatic toward pairing curation with digital search", "Strongly opposed to using any computers", "Mocking traditional library workers", "Indifferent to transcription accuracy"], 0, "ITP-MOD-02"),
        ]),
    ]
    q_counter = 31
    for tag, turns, qs in bc_specs:
        aid = f"ITP06-{tag}"
        for idx_q, (qtext, opts, cidx, mod) in enumerate(qs):
            qid = f"ITP-L1-06-Q{q_counter:03d}"
            items.append(
                rotated_mcq(qid, "LISTENING", f"Listening Part B/C (Pack 6 {tag} Q{q_counter}): {qtext}", opts, cidx,
                            "Periksa topik pembuka dan detail sebab-akibat yang disampaikan pembicara.", mod, "B2",
                            seed=700 + q_counter, audio_id=aid, audio_turns=(turns if idx_q == 0 else None))
            )
            q_counter += 1
    assert len(items) == 50
    return items


# ---- Structure & Written Expression (40 items: 15 Part A + 25 Part B) ----
_STRUCT_A_6 = [
    ("That tidal currents redistribute coastal nutrients ___ widely confirmed by acoustic drifter logs.", ["is", "are", "were being", "have"], 0, "ITP-MOD-13", "Klausa nomina subjek 'That...' selalu dihitung tunggal ('is')."),
    ("Economics, together with urban geography, ___ systematic frameworks for zoning transit corridors.", ["provides", "provide", "are providing", "have provided"], 0, "ITP-MOD-14", "'Economics' subjek tunggal dan frasa 'together with...' tidak mengubah jumlah verb."),
    ("Mary Anning, ___, uncovered complete Jurassic ichthyosaur skeletons along Lyme Regis cliffs.", ["a pioneering fossil collector", "was a pioneering fossil collector", "because she collected fossils", "collected fossils pioneering"], 0, "ITP-MOD-15", "Appositive di antara dua koma harus berbentuk frasa nomina murni."),
    ("The bathymetric chart ___ aboard our survey vessel revealed three uncharted seamounts.", ["compiled", "was compiled", "compiling it", "had compile"], 0, "ITP-MOD-16", "Past participle modifier 'compiled' menerangkan noun tanpa menggandakan main verb finit."),
    ("Archivists inspect brittle paper seams, reinforce loose thread bindings, and ___ high-resolution master scans.", ["store", "storing", "to store", "stored"], 0, "ITP-MOD-17", "Paralelisme present simple ('inspect..., reinforce..., and store')."),
    ("The observatory ___ dome shutters open automatically sits atop dry volcanic basalt.", ["whose", "which", "who", "whom"], 0, "ITP-MOD-18", "Kepemilikan 'the observatory's dome shutters' dinyatakan oleh 'whose'."),
    ("The number of certified wetland stewards across coastal towns ___ substantially since 2019.", ["has grown", "have grown", "grow", "are growing"], 0, "ITP-MOD-19", "'The number of + plural noun' adalah subjek tunggal ('has grown')."),
    ("Had the seismic buoys transmitted thirty seconds sooner, coastal ferries ___ cleared the harbor channel cleanly.", ["could have", "can have", "will have", "could had"], 0, "ITP-MOD-20", "Inversi kondisional tipe 3 memerlukan pasangan 'could/would have + V3'."),
    ("Researchers ought to ___ delicate silica cores inside shock-absorbing wooden crates.", ["pack", "packs", "packing", "to packing"], 0, "ITP-MOD-21", "'ought to' diikuti verb dasar tanpa -s/-ing ('pack')."),
    ("Since each weather mast powers ___ radio transmitter via solar panels, outages rarely last.", ["its", "it's", "their", "them"], 0, "ITP-MOD-22", "Rujukan posesif tunggal sebelum nomina 'radio transmitter' ialah 'its'."),
    ("Throughout the midnight acoustic sweep, underwater hydrophone signals sounded remarkably ___.", ["clear", "clearly", "clearness", "clearing"], 0, "ITP-MOD-23", "Linking verb 'sounded' menuntut predicate adjective 'clear'."),
    ("The specific heat capacity of liquid water is significantly greater than ___ dry granite.", ["that of", "those of", "them of", "one"], 0, "ITP-MOD-24", "Pembanding benda tak terhitung/tunggal memakai 'that of'."),
    ("___ volcanic basalt, compacted clay tiles resist coastal salt spray without cracking swiftly.", ["Like", "Alike", "Liking", "As likely"], 0, "ITP-MOD-26", "Preposisi pembanding di depan nomina ialah 'Like', bukan 'Alike'."),
    ("No longer ___ hand-drawn tide notebooks suffice once automated harbor telemetry arrived.", ["did", "have", "are", "was"], 0, "ITP-MOD-27", "Ekspresi negatif pembuka 'No longer' + lampau menuntut auxiliary 'did' sebelum subjek plural + infinitive 'suffice'."),
    ("By next September, municipal engineers ___ upgrading all twelve stormwater retention ponds.", ["will have finished", "have finished", "had finish", "finishing"], 0, "ITP-MOD-34", "Penanda masa depan sebelum titik tertentu ('By next September') memakai Future Perfect."),
]

_PART_B_6 = [
    ("[A] Neither the lab coordinator [B] nor the visiting fellows [C] has verified [D] the final pipette count.", 2, "ITP-MOD-14", "'Neither A nor B' menyesuaikan kata benda terdekat jamak 'fellows' -> 'have verified'."),
    ("[A] Despite of heavy monsoon cloudbursts, [B] solar batteries retained [C] enough reserve charge [D] through Monday.", 0, "ITP-MOD-15", "'Despite' langsung diikuti nomina tanpa 'of'."),
    ("[A] The seismic sensors installing [B] along the western fault [C] stream telemetry continuously [D] to the base station.", 0, "ITP-MOD-16", "Sensor dipasang secara pasif -> 'installed', bukan 'installing'."),
    ("[A] Coastal rangers monitor sea-turtle nests, [B] record hatching weights, [C] and to protect fragile dunes [D] overnight.", 2, "ITP-MOD-17", "Deretan paralel present plural butuh 'protect', bukan 'to protect'."),
    ("[A] Although wetland grass traps silt effectively, [B] but coastal builders [C] occasionally overlook [D] its storm-surge value.", 1, "ITP-MOD-18", "Jangan menggandakan konektor kontras 'Although' dan 'but' dalam satu kalimat."),
    ("[A] Fewer agricultural runoff entered [B] the restored estuary [C] once vegetated buffer strips [D] matured along banks.", 0, "ITP-MOD-19", "'Runoff' adalah uncountable noun -> harus 'Less', bukan 'Fewer'."),
    ("[A] It is vital [B] that every field volunteer [C] wears insulated gloves [D] near cryogenic canisters.", 2, "ITP-MOD-20", "Subjunctive sesudah 'It is vital that...' menuntut bare infinitive 'wear'."),
    ("[A] Early astronomers might [B] spotted Jupiter's moons sooner [C] had clearer lenses [D] existed in 1580.", 1, "ITP-MOD-21", "Modal lampau butuh 'have' -> 'might have spotted'."),
    ("[A] Every archival photograph [B] must be cataloged carefully [C] inside their protective [D] acid-free linen sleeve.", 2, "ITP-MOD-22", "Rujukan subjek tunggal 'Every archival photograph' adalah 'its', bukan 'their'."),
    ("[A] Porcelain kiln thermometers [B] must be calibrated [C] careful against certified [D] platinum reference points.", 2, "ITP-MOD-23", "Memodifikasi kata kerja pasif 'be calibrated' memerlukan adverb 'carefully'."),
    ("[A] Among all four acoustic baffles, [B] the perforated cedar panel [C] absorbed echoes most quietest [D] inside Hall B.", 2, "ITP-MOD-24", "Bentuk ganda 'most quietest' salah -> 'most quietly'."),
    ("[A] Submersible spotlights depend to [B] pressurized quartz glass [C] to withstand crushing depths [D] beneath ridges.", 0, "ITP-MOD-25", "Preposisi pasangan baku adalah 'depend on', bukan 'depend to'."),
    ("[A] Graduate botanists often make [B] detailed pollen microscopy [C] before publishing regional [D] forest monographs.", 0, "ITP-MOD-26", "Kolokasi kerja riset adalah 'do/conduct', bukan 'make'."),
    ("[A] Once the harbor channel [B] opens Tuesday morning, [C] tugboats must return back [D] toward outer buoys.", 2, "ITP-MOD-27", "'return back' bersifat redundan -> cukup 'return'."),
    ("[A] The insulated granite walls [B] proved enough dense [C] to block traffic rumble [D] beside reading desks.", 1, "ITP-MOD-27", "Posisi 'enough' sesudah adjective -> 'dense enough'."),
    ("[A] Archaeologists have meticulously [B] lain fragile glass bowls [C] across cushioned velvet trays [D] inside vault drawers.", 1, "ITP-MOD-29", "Kata kerja transitif dengan objek ('fragile glass bowls') memakai past participle 'laid', bukan intransitif 'lain'."),
    ("[A] Dr. Lin requested several [B] updated geological informations [C] prior to drafting [D] her field safety briefing.", 1, "ITP-MOD-31", "'Information' adalah noncount singular -> tanpa akhiran -s ('information')."),
    ("[A] Three optical evaluation criterion [B] govern whether archived glass slides [C] enter the permanent [D] museum vault.", 0, "ITP-MOD-32", "Sesudah 'Three' wajib bentuk jamak tak beraturan 'criteria'."),
    ("[A] Please forward your signed [B] lab waiver form to Professor Lee [C] and myself [D] before Tuesday noon.", 2, "ITP-MOD-33", "Objek preposisi 'to' tanpa kesamaan subjek memakai 'me', bukan 'myself'."),
    ("[A] Coastline monitors have tracked [B] mangrove seedling survival [C] since volunteers plant [D] buffer rows in 2016.", 2, "ITP-MOD-34", "Titik lampau spesifik sesudah 'since' wajib Simple Past ('planted')."),
    ("[A] Night-shift technicians did not [B] must reset manual switches [C] after automated circuit relays [D] took over.", 1, "ITP-MOD-35", "Auxiliary 'did not' tidak boleh mendahului modal murni 'must' -> 'did not have to reset'."),
    ("[A] Alike dry desert basins, [B] high alpine plateaus lose soil heat [C] swiftly once afternoon [D] clouds clear.", 0, "ITP-MOD-26", "'Alike' tidak dapat berdiri sebagai preposisi sebelum frasa nomina -> ganti 'Like'."),
    ("[A] Between all five regional stations, [B] North Pier logged [C] the steadiest barometric trace [D] last autumn.", 0, "ITP-MOD-25", "Lebih dari dua kelompok memakai 'Among', bukan 'Between'."),
    ("[A] Botanists separated [B] both endangered seedlings and [C] kept it safely inside [D] misted glass nurseries.", 2, "ITP-MOD-22", "Rujukan jamak 'both endangered seedlings' menuntut pronoun objek 'them', bukan 'it'."),
    ("[A] Seldom the desert observatory [B] suspends laser calibrations [C] during clear autumn nights [D] free of dust.", 0, "ITP-MOD-20", "Adverb pembuka negatif 'Seldom' memicu inversi auxiliary 'does' -> 'Seldom does the desert observatory suspend...'."),
]


def _build_structure() -> list[dict]:
    items = []
    for idx, (prompt, opts, cidx, mod, exp) in enumerate(_STRUCT_A_6, start=51):
        items.append(rotated_mcq(f"ITP-L1-06-Q{idx:03d}", "STRUCTURE", f"Pack 6 Structure Q{idx}: {prompt}", opts, cidx, exp, mod, "B2", seed=650 + idx))
    for offset, (raw_s, err_i, mod, exp) in enumerate(_PART_B_6):
        qnum = 66 + offset
        m = re.findall(r"\[([A-D])\]\s+([^\[.;?!]+)", raw_s)
        assert len(m) == 4, f"Pack 6 Q{qnum}: bad [A]..[D] spans in {raw_s}"
        opts = [f"[{t}] {sp.strip()}" for t, sp in m]
        items.append(make_q(
            qid=f"ITP-L1-06-Q{qnum:03d}",
            section="STRUCTURE",
            task_type="ERROR_IDENTIFICATION",
            prompt=raw_s,
            options=opts,
            answer=opts[err_i],
            explanation=exp,
            rationale_source=mod,
            difficulty="B2",
        ))
    assert len(items) == 40
    return items


# ---- Reading (5 original academic passages x 10 Qs = 50 items) ----
_PACK6_PASSAGES = [
    ("P1", "Polynesian Star Paths and Swell Reading",
     "Long before European mariners adopted gimbaled brass compasses, Micronesian and Polynesian wayfinders crossed vast stretches of the Pacific aboard double-hulled voyaging canoes. "
     "Rather than navigating passively by drifting currents, master navigators spent decades memorizing star compasses—mental maps dividing the 360-degree horizon into rising and setting bearings of over one hundred stars. "
     "Because stars climb steeply near the Earth's equator, a skilled wayfinder shifts smoothly to successive guide stars following approximately the same arc once the primary star climbs too high to check accurately. "
     "During overcast nights or bright tropical noons, navigators knelt near the hull planking to feel rhythmic ocean swells refracting around distant coral islands. "
     "Even a low sandy atoll bends oncoming deep-water swells into distinct intersecting wave trains detectable over fifty kilometers downwind, converting open sea into a legible geometric chart.",
     [
         ("What is the main idea of this passage?", ["Pacific wayfinders navigated accurately across open ocean using systematic star arcs and wave refraction.", "European brass compasses replaced double-hulled canoes everywhere by 1400.", "Overcast nights halted every ancient Polynesian sea voyage immediately.", "Coral islands reflect starlight bright enough to illuminate horizon lines."], 0, "ITP-MOD-28"),
         ("Why do equatorial navigators switch between multiple rising stars during a night?", ["Each equatorial star climbs rapidly away from the horizon reference belt.", "Wind gusts extinguish faint starlight every two hours.", "Stars revolve randomly southward across tropical oceans.", "Double-hulled canoes block views of zenith constellations."], 0, "ITP-MOD-28"),
         ("In the passage, the word 'successive' is closest in meaning to:", ["consecutive", "stationary", "accidental", "broken"], 0, "ITP-MOD-30"),
         ("How do coral atolls help navigators during cloudy weather?", ["Atolls bend oncoming deep ocean swells into recognizable intersecting wave patterns.", "Lagoon sands tint surrounding seawater bright emerald.", "Reefs silence underwater fish sounds completely.", "Atolls block wind gusts fifty kilometers upstream."], 0, "ITP-MOD-28"),
         ("Where does the author explain how navigators measure bearings during daylight or cloud cover?", ["Sentences 4 and 5 (hull swell reading)", "Sentence 1 alone", "Only the definition of European compasses", "Nowhere in the passage"], 0, "ITP-MOD-28"),
         ("The pronoun 'it' does not appear, whereas 'they' in implied navigators—which phrase defines 'star compasses'?", ["Mental maps organizing horizon rising and setting points of over a hundred stars", "Brass needles sealed inside mahogany housings", "Printed paper almanacs carried inside hulls", "Wooden paddles carved to match star shapes"], 0, "ITP-MOD-28"),
         ("Which detail is NOT mentioned in the passage?", ["Polynesian canoes carried magnetized iron needles inside clay bowls.", "Master navigators trained for decades.", "Star arcs rise steeply near the equator.", "Refracted swells reveal islands beyond visual horizon."], 0, "ITP-MOD-28"),
         ("The word 'legible' in the final sentence is closest in meaning to:", ["readable", "frozen", "hazardous", "hidden"], 0, "ITP-MOD-30"),
         ("It can be inferred from the passage that Pacific wayfinding:", ["relied on rigorous empirical observation passed across generations.", "depended purely on lucky drift toward windward reefs.", "worked exclusively within sight of volcanic peaks.", "avoided nocturnal sailing altogether."], 0, "ITP-MOD-28"),
         ("What contrasts ancient Pacific voyages with European crossings in Sentence 1?", ["Absence of metallic magnetic instruments aboard Pacific canoes", "Use of steel steam engines on island ferries", "Larger passenger capacities on river barges", "Shorter daylight hours in high latitudes"], 0, "ITP-MOD-05"),
     ]),
    ("P2", "Earth-Brick Windcatchers in Arid Cities",
     "Centuries before mechanical chillers hummed atop city rooftops, architects across desert towns developed passive cooling assemblies pairing massive earthen brick walls with tall rooftop shafts known as windcatchers. "
     "Sun-dried adobe and thick lime plaster possess high thermal inertia, absorbing fierce afternoon solar radiation slowly through dense clay pores so interior living quarters stay calm until cool night air flushes stored heat back outdoors. "
     "Overhead, multi-sided windcatcher towers intercept brisk upper breezes well clear of dusty street canyons and funnel cleaner air downward across shallow courtyard basins or damp ceramic jars. "
     "As dry air passes above evaporating water, latent heat absorption drops incoming draft temperatures cleanly by several degrees without consuming external grid fuel. "
     "Contemporary sustainable architects study these vernacular towers to shrink urban peak electricity loads across fast-growing arid cities.",
     [
         ("What primary topic does the passage examine?", ["Passive thermal and evaporative cooling strategies in desert windcatcher architecture.", "How clay bricks crack rapidly under winter freezing cycles.", "Commercial manufacturing quotas for rooftop electrical chillers.", "History of iron aqueduct pipelines beneath coastal Rome."], 0, "ITP-MOD-28"),
         ("According to paragraph text, what property helps thick adobe walls stabilize indoor afternoon comfort?", ["High thermal inertia delaying daytime heat penetration", "Mirror-like aluminum coatings blocking street winds", "Pressurized brine pipes coiled inside roofs", "Transparent glass corners reflecting sky glare"], 0, "ITP-MOD-28"),
         ("Why are windcatcher shafts built high above courtyard rooftops?", ["To capture cleaner, stronger upper breezes above dusty ground alleys", "To collect winter rainwater runoff for farming", "To anchor wireless city telegraph cables", "To shade neighboring market umbrellas"], 0, "ITP-MOD-05"),
         ("The word 'vernacular' in the final sentence most closely means:", ["locally evolved traditional", "expensive imported", "temporary wooden", "digitally automated"], 0, "ITP-MOD-30"),
         ("Which mechanism directly cools descending tower air before it enters sitting rooms?", ["Water evaporation absorbing latent heat inside courtyards", "Ice blocks trucked weekly from mountain glaciers", "Solar-heated sand pits under bedrooms", "Sulfur burners mounted inside brick chimneys"], 0, "ITP-MOD-28"),
         ("All of the following are mentioned EXCEPT:", ["Windcatchers require constant diesel backup generators.", "Adobe masonry absorbs solar heat slowly.", "Upper air funnels downward across damp jars or basins.", "Modern architects study passive towers to curb peak cooling demand."], 0, "ITP-MOD-28"),
         ("The word 'brisk' in Sentence 3 is closest in meaning to:", ["lively and cool", "stagnant", "corrosive", "deafening"], 0, "ITP-MOD-30"),
         ("What can be inferred about peak urban electricity demand in arid regions?", ["Integrating passive thermal design could reduce reliance on mechanical cooling.", "Mud-brick walls increase midday air-conditioner loads.", "Windcatchers work solely in foggy rainy climates.", "Courtyard ponds double residential electricity bills."], 0, "ITP-MOD-28"),
         ("In Sentence 2, the word 'it' refers to:", ["interior space / stored heat in 'high thermal inertia...'", "sun-dried adobe's thermal mass absorbing heat", "cool night air", "lime quarries"], 0, "ITP-MOD-05"),
         ("Which sentence discusses modern architectural interest in passive cooling towers?", ["Sentence 5", "Sentence 1 only", "Sentence 3 only", "None of the sentences"], 0, "ITP-MOD-28"),
     ]),
    ("P3", "Mycorrhizal Fungal Networks in Temperate Forests",
     "Beneath peaceful temperate woodland litter lies an intricate underground partnership linking tree roots with microscopic fungal threads called hyphae. "
     "Known scientifically as mycorrhizae, these symbiotic networks dramatically multiply a tree's effective absorptive surface area, reaching tiny mineral pockets of phosphorus and nitrogen far too narrow for sturdy wooden root hairs alone. "
     "In fair exchange for dissolved mineral ions and trace moisture delivered by the fungus, sunlit canopy trees channel surplus photosynthetic sugars downward into fine fungal filaments. "
     "Field tracer experiments using harmless carbon isotopes show that mature overstory maples and firs even transfer modest carbohydrate reserves toward shaded saplings struggling underneath dense summer leaf cover. "
     "Although ecologists caution against anthropomorphizing forests as conscious planners, maintaining undisturbed fungal soil mats clearly speeds woodland recovery following selective harvests.",
     [
         ("What is the main focus of this passage?", ["The symbiotic nutrient and carbon exchange between tree roots and underground fungi.", "Why overstory maples shed bark early during dry summers.", "How synthetic nitrogen fertilizers sterilize clay farmland.", "Architectural wood grain patterns inside fir logs."], 0, "ITP-MOD-05"),
         ("How do fungal hyphae help trees access limited soil minerals?", ["Fine microscopic threads penetrate tiny pores inaccessible to thicker roots.", "Fungi freeze topsoil water around deep taproots.", "Threads drill directly into solid limestone aquifers.", "Mushrooms attract pollinating beetles onto trunks."], 0, "ITP-MOD-28"),
         ("What do canopy trees provide to fungal partners in return?", ["Sugars produced through sunlight photosynthesis", "Compressed leaf litter shields against winter snow", "Metallic iron ions pulled from tree bark", "Acoustic vibrations deterring tunneling rodents"], 0, "ITP-MOD-28"),
         ("The word 'surplus' in Sentence 3 is closest in meaning to:", ["excess", "scarce", "contaminated", "frozen"], 0, "ITP-MOD-30"),
         ("What did harmless carbon isotope tracing reveal about mature forest trees?", ["Overstory trees can channel modest sugars toward shaded young saplings.", "Old maples absorb soil sugars backward into bark.", "Isotopes kill symbiotic fungal hyphae within days.", "Saplings refuse mineral nitrogen until autumn."], 0, "ITP-MOD-28"),
         ("What cautionary note do ecologists express in the final sentence?", ["Scientists avoid describing trees as possessing human-like conscious intent.", "Fungi prevent selective tree harvesting altogether.", "Undisturbed forest soils block sapling sprouting.", "Carbon isotopes remain radioactive for millennia."], 0, "ITP-MOD-28"),
         ("The word 'intricate' in Sentence 1 most nearly means:", ["complex and finely woven", "shallow", "audible", "artificial"], 0, "ITP-MOD-30"),
         ("Which detail is NOT stated in the passage?", ["Tree roots rely solely on broad leaves to absorb soil phosphorus.", "Hyphae expand absorptive root reach.", "Symbiotic exchange trades minerals for sugars.", "Protecting fungal soil mats helps logged woodlands recover faster."], 0, "ITP-MOD-28"),
         ("What practical forestry implication follows from the final sentence?", ["Minimizing severe soil disturbance aids post-harvest forest regrowth.", "Clearing away soil fungi speeds timber growth threefold.", "Shaded saplings always die without synthetic spray.", "Woodland litter should be burned before replanting."], 0, "ITP-MOD-28"),
         ("Where does the author explain the laboratory evidence supporting sugar movement between trees?", ["Sentence 4 (isotope tracer experiments)", "Sentence 1", "Sentence 2", "Sentence 5 alone"], 0, "ITP-MOD-28"),
     ]),
    ("P4", "Standardization of Nineteenth-Century Timekeeping",
     "Until the mid-nineteenth century, nearly every coastal harbor and inland market town kept its own distinct solar noon calibrated to the sun crossing the local meridian. "
     "Because Boston's solar noon arrived roughly eleven minutes ahead of New York's and forty-four minutes ahead of Buffalo's, traveler pocket watches differed steadily along eastbound or westbound roads without disturbing horse-drawn stagecoaches. "
     "Once high-speed steam locomotives shared single-track rural lines across hundreds of kilometers, however, conflicting municipal clocks created dangerous dispatch confusion and costly siding delays. "
     "In 1883, North American rail superintendents divided the continent into hourly standard time zones anchored every fifteen degrees of longitude, compelling towns alongside tracks to synchronize civic clocks gradually. "
     "Uniform railway time soon reshaped everyday commerce, telegraphic news dispatches, and factory shifts far beyond steel train depots.",
     [
         ("What is the central subject of the passage?", ["Why expanding rail networks prompted the shift from local solar clocks to standardized time zones.", "How pocket-watch jewel bearings reduced mechanical friction cleanly.", "Why telegraph operators refused evening shifts before 1890.", "Architectural differences between Boston and Buffalo brick stations."], 0, "ITP-MOD-28"),
         ("Why did eleven-minute clock differences pose little trouble during stagecoach travel?", ["Horse-drawn travel moved slowly enough that small local offsets rarely affected schedules.", "Every stagecoach carried synchronized telegraph receivers.", "Drivers refused to carry watches on dusty highways.", "Boston and New York shared identical solar noon."], 0, "ITP-MOD-28"),
         ("What geometric rule anchored the 1883 hourly North American time zones?", ["Boundaries spaced every fifteen degrees of Earth longitude", "Every municipal river bend resetting minutes to zero", "Alternating winter and spring harbor tides", "Distances measured in stagecoach axles"], 0, "ITP-MOD-28"),
         ("The word 'compelling' in Sentence 4 is closest in meaning to:", ["pressuring into adoption", "forbidding quietly", "measuring by weight", "splitting apart"], 0, "ITP-MOD-30"),
         ("All of the following were consequences of uniform railway time EXCEPT:", ["Horse-drawn stagecoach routes expanded tenfold nationwide.", "Telegraphic dispatches gained synchronized timestamps.", "Factory shifts standardized around track clocks.", "Single-track train dispatching became safer."], 0, "ITP-MOD-28"),
         ("The word 'offset' isn't used, whereas 'synchronizing' / 'dispatches'—what caused dispatch hazards on single-track rail lines?", ["Train crews working from conflicting local town solar clocks", "Melting copper rails inside summer canyons", "Excess snow burying longitude posts", "Pocket watches rusting in harbor mist"], 0, "ITP-MOD-05"),
         ("It can be inferred that prior to 1883:", ["Two towns fifty kilometers west or east routinely set noon several minutes apart.", "International hourly time zones already governed Atlantic ships.", "Municipal leaders banned pocket watches on trains.", "Every American factory followed Boston time."], 0, "ITP-MOD-28"),
         ("The word 'distinct' in Sentence 1 most nearly means:", ["separate and individual", "dimly lit", "broken", "identical"], 0, "ITP-MOD-30"),
         ("Where does the author list non-rail domains transformed by standardized time?", ["Sentence 5", "Sentence 1", "Sentence 2", "Sentence 3"], 0, "ITP-MOD-28"),
         ("What best characterizes the author's presentation throughout the passage?", ["Historical cause-and-effect explanation", "Humorous personal anecdote", "Technical watch-repair tutorial", "Argument opposing modern time zones"], 0, "ITP-MOD-05"),
     ]),
    ("P5", "Acoustic Ecology of Shallow Coral Reefs",
     "Far from being mute underwater gardens, healthy tropical coral reefs crackle continuously with snapping shrimp claws, fish grunts, and urchin grazing clicks. "
     "Bioacoustics teams suspending waterproof hydrophones across Indo-Pacific reefs discovered that these biological choruses carry kilometers offshore, creating an audible beacon across open water. "
     "Tiny microscopic coral larvae and juvenile reef fish, which drift helplessly offshore for weeks after hatching, use directional reef soundscapes to swim homeward toward thriving calcified habitats rather than barren sandy flats. "
     "When bleaching heat waves silence resident snapping shrimp and vocal damselfish, degraded rubble banks lose their acoustic allure, slowing natural larval settlement dramatically. "
     "In field playback trials, researchers broadcasting healthy reef recordings beside degraded rubble patches doubled juvenile fish arrival rates within single lunar cycles, showing how sound cues accelerate reef recovery.",
     [
         ("What is the main topic of this passage?", ["How natural underwater soundscapes guide juvenile reef organisms back to healthy coral habitats.", "Why snapping shrimp hunt nocturnal urchins near sandy flats.", "Acoustic insulation formulas for aluminum hydrophone tubes.", "How deep-sea submarines avoid tropical lagoons."], 0, "ITP-MOD-28"),
         ("Why do drifting fish and coral larvae depend on reef sound?", ["Biological crackles serve as long-range directional cues toward shelter.", "Loud shrimp clicks push waves swiftly toward open sea.", "Sunlight never reaches shallow sandy flats.", "Predators flee wherever underwater sounds echo."], 0, "ITP-MOD-28"),
         ("What happens acoustically when severe heat bleaching degrades a reef?", ["Resident marine life dwindles and the acoustic chorus grows quiet.", "Coral rubble begins crackling twice as loudly.", "Hydrophones melt within lukewarm tropical lagoons.", "Larvae swim toward silent flats preferentially."], 0, "ITP-MOD-28"),
         ("The word 'allure' in Sentence 4 is closest in meaning to:", ["attraction", "weight", "toxicity", "altitude"], 0, "ITP-MOD-30"),
         ("What outcome occurred during acoustic playback experiments on damaged rubble?", ["Juvenile fish arrival rates doubled inside one lunar cycle.", "Adult whales abandoned nearby channels immediately.", "Bleached corals regained pigments overnight.", "Snapping shrimp stopped clicking near speakers."], 0, "ITP-MOD-28"),
         ("The word 'barren' in Sentence 3 most nearly means:", ["empty of thriving life", "crowded", "noisy", "frozen"], 0, "ITP-MOD-30"),
         ("All of the following are true according to the passage EXCEPT:", ["Coral reefs generate almost no measurable sound underwater.", "Snapping shrimp and damselfish contribute to reef noise.", "Reef sounds travel kilometers offshore.", "Sound playback can assist early fish recruitment."], 0, "ITP-MOD-28"),
         ("Which organisms actively generate the reef chorus mentioned in Sentence 1?", ["Snapping shrimp, grunting fish, and grazing sea urchins", "Giant kelp blades and drifting jellyfish", "Deep-water sharks and polar seals", "Tidal turbines and harbor ferries"], 0, "ITP-MOD-05"),
         ("What conservation application is supported by Sentence 5?", ["Acoustic enrichment alongside habitat care may speed damaged-reef repopulation.", "Hydrophones alone rebuild concrete breakwater walls.", "Silencing reefs preserves juvenile coral colonies.", "Fishing boats should anchor only near noisy shrimp beds."], 0, "ITP-MOD-28"),
         ("Where does the author contrast thriving reefs with open sandy flats for drifting larvae?", ["Sentence 3", "Sentence 1", "Sentence 2", "Sentence 4"], 0, "ITP-MOD-28"),
     ]),
]


def _build_reading() -> tuple[list[dict], list[dict]]:
    passages = []
    questions = []
    q_idx = 91
    for p_ord, (pid_sfx, title, body, qlist) in enumerate(_PACK6_PASSAGES, start=1):
        pid = f"ITP06-{pid_sfx}"
        assert len(qlist) == 10
        passages.append({"id": pid, "title": title, "body": body, "readingOrder": p_ord})
        for sub_i, (qtext, opts, cidx, mod) in enumerate(qlist, start=1):
            qid = f"ITP-L1-06-Q{q_idx:03d}"
            questions.append(
                rotated_mcq(qid, "READING", f"Pack 6 Passage {p_ord} ('{title}') — Q{sub_i}/10: {qtext}",
                            opts, cidx, "Periksa gagasan utama, detail bacaan, dan kosakata dalam konteks.", mod, "B2",
                            seed=800 + q_idx, passage_id=pid)
            )
            q_idx += 1
    assert len(questions) == 50
    return passages, questions


def build_itp_pack_6() -> dict:
    p_read, q_read = _build_reading()
    questions = _build_listening() + _build_structure() + q_read
    assert len(questions) == 140
    return {
        "packId": "ITP-L1-06",
        "examId": "ITP_L1",
        "edition": "2026.2",
        "title": "ITP Paket 6 — Comprehensive 677 Mastery Simulation",
        "theme": "Full 140-item mastery form synthesizing all 19 Structure patterns, Word Forms, Idioms, Reading tactics, and acoustic/science passages.",
        "status": "READY",
        "blueprintCount": 140,
        "durationMinutes": 115,
        "blueprintDurationMinutes": 115,
        "license": "Original",
        "provenance": "EnglishPrepAI-Original-2026",
        "passages": p_read,
        "questions": questions,
    }
