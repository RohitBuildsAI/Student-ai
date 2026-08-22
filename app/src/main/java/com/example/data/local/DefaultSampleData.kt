package com.example.data.local

import com.example.data.model.*

object DefaultSampleData {

    const val scienceDocId = "doc_science_light_101"
    const val mathDocId = "doc_math_quadratic_102"
    const val mathTrianglesDocId = "doc_math_triangles_kseab_108"
    const val socialDocId = "doc_social_climate_103"
    const val socialKarnatakaDocId = "doc_social_karnataka_resistance_109"
    const val bioDocId = "doc_bio_lifeprocesses_104"
    const val chemDocId = "doc_chem_reactions_105"
    const val chemAcidsDocId = "doc_sci_acids_salts_110"
    const val mathTrigDocId = "doc_math_trig_106"
    const val socialHistoryDocId = "doc_social_history_107"

    val initialProfile = StudentProfileEntity(
        id = 1,
        name = "Aarav Sharma",
        classLevel = "Class 10 (SSLC)",
        board = "Karnataka SSLC (KSEAB)",
        medium = "English & Kannada",
        targetPercentage = 95,
        dailyStudyGoalMinutes = 60,
        studyStreakDays = 7,
        lastActiveTimestamp = System.currentTimeMillis()
    )

    val sampleDocuments = listOf(
        DocumentEntity(
            id = mathTrianglesDocId,
            title = "Triangles & Theorems (Thales Theorem)",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "KSEAB_SSLC_Maths_Triangles_Ch2.pdf",
            rawContent = """Triangles is one of the highest-weightage units in Karnataka SSLC (8 Marks).
Theorem 1 (Basic Proportionality Theorem / Thales Theorem - 5 Marks Guaranteed):
Statement: If a line is drawn parallel to one side of a triangle to intersect the other two sides in distinct points, the other two sides are divided in the same ratio.
Proof steps: In triangle ABC, line DE || BC. Draw DM perpendicular to AC and EN perpendicular to AB. Join BE and CD.
Area(ADE) = 1/2 * AD * EN. Area(BDE) = 1/2 * DB * EN.
Area(ADE)/Area(BDE) = AD/DB.
Similarly, Area(ADE)/Area(CDE) = AE/EC.
Since triangle BDE and triangle CDE are on the same base DE and between same parallels DE and BC, Area(BDE) = Area(CDE).
Hence AD/DB = AE/EC. Proved.
Pythagoras Theorem: In a right-angled triangle, the square of the hypotenuse is equal to the sum of the squares of the other two sides (AC^2 = AB^2 + BC^2).""",
            subject = "Mathematics",
            chapter = "Chapter 2: Triangles (KSEAB 8 Marks)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = true,
            estimatedReadMinutes = 9
        ),
        DocumentEntity(
            id = socialKarnatakaDocId,
            title = "Opposition to British Rule in Karnataka",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "SSLC_History_Karnataka_Resistance_Ch4.pdf",
            rawContent = """Karnataka witnessed valiant armed struggles against British East India Company colonial rule long before 1857.
1. Kittur Rebellion (1824): Kittur Rani Chennamma resisted the British policy of Doctrine of Lapse when British Collector Thackeray rejected adopted son Shivalingappa. Thackeray was killed in battle. Chennamma was captured and imprisoned at Bailhongal fort.
2. Sangolli Rayanna (1829-1830): Loyal army commander of Kittur who organized guerilla warfare against the British, burning government offices and taluk treasuries. Betrayed and hanged at Nandagad in 1831.
3. Surapura Rebellion (1857-1858): Raja Venkatappa Nayaka of Surapura (Yadgir) allied with Nana Saheb during 1857 uprising. Colonel Hughes captured Surapura fort.
4. Bedas of Halagali (1857): Opposed the British Indian Arms Act of 1857 prohibiting carrying weapons without license; heroically fought till death.""",
            subject = "Social Science",
            chapter = "History: Resistance in Karnataka (KSEAB)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = true,
            estimatedReadMinutes = 8
        ),
        DocumentEntity(
            id = chemAcidsDocId,
            title = "Acids, Bases, Salts & Bleaching Powder",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "KSEAB_SSLC_Chemistry_Acids_Ch2.pdf",
            rawContent = """Acids, Bases and Salts carries 6 marks in KSEAB Science.
1. pH Scale: pH < 7 Acidic, pH = 7 Neutral, pH > 7 Basic. Tooth decay starts when mouth pH < 5.5. Acid rain occurs when rain pH < 5.6.
2. Bleaching Powder (CaOCl2): Prepared by action of chlorine on dry slaked lime: Ca(OH)2 + Cl2 -> CaOCl2 + H2O. Used as disinfectant for water and bleaching agent in textile.
3. Baking Soda (NaHCO3): Prepared using Solvay process (NaCl + H2O + CO2 + NH3 -> NH4Cl + NaHCO3). Used in baking powder (mixed with tartaric acid) and antacids.
4. Plaster of Paris (CaSO4 . 1/2 H2O): Obtained by heating gypsum (CaSO4 . 2H2O) at 373 K (100°C). Used for setting fractured bones, making statues and blackboard chalk.
5. Neutralisation: Acid + Base -> Salt + Water (HCl + NaOH -> NaCl + H2O).""",
            subject = "Science",
            chapter = "Chemistry: Acids, Bases & Salts",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = true,
            estimatedReadMinutes = 8
        ),
        DocumentEntity(
            id = scienceDocId,
            title = "Light: Reflection and Refraction",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "NCERT_Class10_Physics_Ch10.pdf",
            rawContent = """Light is a form of energy that enables us to see objects. Reflection of light is the phenomenon of bouncing back of light rays into the same medium when they fall on a surface. 
Laws of Reflection: 
1. The angle of incidence is equal to the angle of reflection (i = r). 
2. The incident ray, the reflected ray and the normal to the mirror at the point of incidence, all lie in the same plane.
Spherical Mirrors: Concave mirror (converging) and Convex mirror (diverging).
Mirror Formula: 1/f = 1/v + 1/u.
Magnification: m = -v/u = h'/h.
Refraction of light: Bending of light as it passes obliquely from one transparent medium to another.
Snell's Law: sin i / sin r = constant = n2/n1 (refractive index).
Lens Formula: 1/f = 1/v - 1/u. Power of lens: P = 1/f (in metres), unit is Dioptre (D).""",
            subject = "Science",
            chapter = "Chapter 10: Light (Physics 7M)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = true,
            estimatedReadMinutes = 8
        ),
        DocumentEntity(
            id = mathDocId,
            title = "Quadratic Equations",
            sourceType = SourceType.YOUTUBE,
            sourceUrlOrFileName = "https://www.youtube.com/watch?v=kY3n_2k41xU",
            rawContent = """A quadratic equation in the variable x is an equation of the form ax^2 + bx + c = 0, where a, b, c are real numbers and a != 0.
Methods of solving quadratic equations:
1. Factorisation (splitting the middle term).
2. Completing the square.
3. Quadratic Formula (Sridharacharya's rule): x = (-b ± √(b^2 - 4ac)) / (2a).
Nature of Roots (Discriminant D = b^2 - 4ac):
- If D > 0: Two distinct real roots.
- If D = 0: Two equal real roots (x = -b / 2a).
- If D < 0: No real roots (roots are imaginary).""",
            subject = "Mathematics",
            chapter = "Chapter 4: Quadratic Equations (6M)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = false,
            estimatedReadMinutes = 6
        ),
        DocumentEntity(
            id = socialDocId,
            title = "Indian Climate & Monsoons",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "SSLC_SocialScience_Geography_Ch4.pdf",
            rawContent = """India has a 'Tropical Monsoon' type of climate. The climate of India is influenced by latitude, altitude, distance from the sea, relief, and monsoon winds.
Four Seasons in India:
1. Winter Season (December to February): Coldest month is January. Mawsynram receives highest rainfall in the world.
2. Summer Season (March to May): High temperature, local convectional rain like Kalbaisakhi (West Bengal), Mango Showers (Kerala), Coffee Blossom (Karnataka).
3. South-West Monsoon Season (June to September): Also called Rainy Season. Arabian Sea branch and Bay of Bengal branch.
4. Retreating Monsoon Season (October to November): North-East winds cause rainfall on the Coromandel coast (Tamil Nadu).""",
            subject = "Social Science",
            chapter = "Geography: Indian Climate (KSEAB)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = false,
            estimatedReadMinutes = 7
        ),
        DocumentEntity(
            id = bioDocId,
            title = "Life Processes: Nutrition, Respiration & Excretion",
            sourceType = SourceType.TEXT_NOTE,
            sourceUrlOrFileName = "NCERT_Class10_Biology_Ch6.txt",
            rawContent = """Life processes are basic physiological functions necessary for maintaining life in an organism.
1. Autotrophic Nutrition: Plants convert carbon dioxide and water into carbohydrates in the presence of chlorophyll and sunlight: 6CO2 + 12H2O -> C6H12O6 + 6O2 + 6H2O.
2. Respiration: Aerobic respiration takes place in mitochondria producing 38 ATP. Anaerobic respiration in yeast produces ethanol and CO2; in muscles produces lactic acid causing cramps.
3. Transportation: Xylem transports water and minerals unidirectionally; Phloem translocates food (sucrose) bidirectionally using ATP.
4. Excretion: Nephron is the structural and functional unit of the human kidney consisting of Bowman's capsule and renal tubule.""",
            subject = "Science",
            chapter = "Chapter 6: Life Processes (Bio 6M)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = true,
            estimatedReadMinutes = 9
        ),
        DocumentEntity(
            id = chemDocId,
            title = "Chemical Reactions and Equations",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "NCERT_Class10_Chemistry_Ch1.pdf",
            rawContent = """Chemical Reaction is a process where reactants transform into new substances with different properties.
Types of Reactions:
1. Combination: A + B -> AB (e.g., CaO + H2O -> Ca(OH)2 + Heat - slaking of lime).
2. Decomposition: AB -> A + B (Thermal, Electrolytic, Photolytic decomposition like 2AgCl in sunlight -> 2Ag + Cl2).
3. Displacement: More reactive element displaces less reactive (Fe + CuSO4 -> FeSO4 + Cu).
4. Double Displacement & Precipitation: Na2SO4 + BaCl2 -> BaSO4(ppt) + 2NaCl.
5. Redox Reactions: Oxidation is gain of oxygen/loss of electrons; Reduction is loss of oxygen/gain of electrons.
Corrosion and Rancidity prevention using antioxidants or nitrogen flushing.""",
            subject = "Science",
            chapter = "Chapter 1: Chemical Reactions",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = false,
            estimatedReadMinutes = 8
        ),
        DocumentEntity(
            id = mathTrigDocId,
            title = "Introduction to Trigonometry & Heights",
            sourceType = SourceType.TEXT_NOTE,
            sourceUrlOrFileName = "Class10_Trigonometry_Summary.txt",
            rawContent = """Trigonometry deals with relations of the sides and angles of right-angled triangles.
Ratios:
sin θ = Opp/Hyp, cos θ = Adj/Hyp, tan θ = Opp/Adj = sin θ/cos θ.
cosec θ = 1/sin θ, sec θ = 1/cos θ, cot θ = 1/tan θ.
Standard Values:
sin 0° = 0, sin 30° = 1/2, sin 45° = 1/√2, sin 60° = √3/2, sin 90° = 1.
Fundamental Identities:
1. sin² θ + cos² θ = 1
2. 1 + tan² θ = sec² θ
3. 1 + cot² θ = cosec² θ
Angle of Elevation is angle formed by line of sight with horizontal when object is above horizontal level.""",
            subject = "Mathematics",
            chapter = "Chapter 8: Trigonometry (8M)",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = false,
            estimatedReadMinutes = 7
        ),
        DocumentEntity(
            id = socialHistoryDocId,
            title = "Nationalism in India & Freedom Movement",
            sourceType = SourceType.PDF,
            sourceUrlOrFileName = "Class10_History_Ch2.pdf",
            rawContent = """Nationalism in India grew as part of the anti-colonial movement.
Key Milestones:
1. Rowlatt Act (1919) and Jallianwala Bagh Massacre (13 April 1919) under General Dyer.
2. Non-Cooperation Movement (1920-1922) launched by Mahatma Gandhi; withdrawn after Chauri Chaura incident (1922).
3. Simon Commission (1928) boycotted with slogan 'Simon Go Back'.
4. Lahore Congress (1929) under Jawaharlal Nehru declared 'Purna Swaraj' (Complete Independence).
5. Salt March (Dandi March, 12 March - 6 April 1930) broke salt law and initiated Civil Disobedience Movement.
6. Quit India Movement launched in August 1942 with slogan 'Do or Die'.""",
            subject = "Social Science",
            chapter = "History: Nationalism in India",
            classLevel = "Class 10 (SSLC)",
            board = "Karnataka SSLC (KSEAB)",
            isBookmarked = true,
            estimatedReadMinutes = 8
        )
    )

    val sampleSummaries = listOf(
        StudySummaryEntity(
            documentId = scienceDocId,
            mainIdea = "Light is an electromagnetic radiation undergoing reflection and refraction according to precise optical laws, enabling focal ray diagrams, lens calculations, and optical magnification.",
            importantConcepts = listOf(
                "Laws of Reflection and Refraction",
                "Concave and Convex Mirrors ray diagrams",
                "Sign Convention (New Cartesian Coordinate System)",
                "Snell's Law and Absolute Refractive Index",
                "Lens Formula and Power of Lens (Dioptre)"
            ),
            definitions = listOf(
                DefinitionItem("Reflection", "The bouncing back of light rays into the same medium upon hitting a reflective surface."),
                DefinitionItem("Refraction", "The phenomenon of bending of light rays as they travel from one optical medium to another of different optical density."),
                DefinitionItem("Power of Lens", "The reciprocal of its focal length in metres (P = 1/f), representing its degree of convergence or divergence. Unit is Dioptre (D)."),
                DefinitionItem("Refractive Index", "Ratio of speed of light in vacuum (c) to speed of light in medium (v): n = c / v.")
            ),
            formulas = listOf(
                FormulaItem("Mirror Formula", "1/f = 1/v + 1/u", "Relates focal length (f), image distance (v), and object distance (u) for spherical mirrors."),
                FormulaItem("Lens Formula", "1/f = 1/v - 1/u", "Relates focal length (f), image distance (v), and object distance (u) for thin lenses."),
                FormulaItem("Linear Magnification", "m = h' / h = -v / u (Mirrors) | m = +v / u (Lenses)", "Ratio of height of image to height of object."),
                FormulaItem("Snell's Law", "n1 * sin(i) = n2 * sin(r)", "Governs the angle of refraction across two medium boundaries.")
            ),
            examples = listOf(
                ExampleItem("Dentist's Mirror", "Dentists use concave mirrors to see enlarged virtual images of teeth when placed within focal length."),
                ExampleItem("Rear-view Mirror", "Convex mirrors are used in vehicles because they always give an erect, diminished image and a wider field of view.")
            ),
            keyPoints = listOf(
                "A concave mirror forms real & inverted images for all positions except when the object is between pole and focus (where it forms virtual & erect).",
                "Convex mirror and concave lens always form virtual, erect, and diminished images.",
                "Focal length of concave mirror/lens is negative (-), convex mirror/lens is positive (+).",
                "Speed of light in vacuum is 3 × 10^8 m/s."
            ),
            quickRevisionNotes = listOf(
                "Mirror Formula: 1/f = 1/v + 1/u",
                "Lens Formula: 1/f = 1/v - 1/u",
                "P = 1/f (in metres) [Dioptre 'D']",
                "1 D is the power of a lens of focal length 1 metre",
                "Sign convention: u is always negative (-)",
                "Convex mirror: f is positive (+), Concave mirror: f is negative (-)"
            )
        ),
        StudySummaryEntity(
            documentId = mathDocId,
            mainIdea = "Quadratic equations are 2nd-degree polynomials of the form ax² + bx + c = 0, solvable by factoring or the quadratic formula, with roots determined by the discriminant.",
            importantConcepts = listOf(
                "Standard quadratic form: ax² + bx + c = 0 (a ≠ 0)",
                "Discriminant D = b² - 4ac",
                "Nature of roots based on D",
                "Sridharacharya quadratic formula"
            ),
            definitions = listOf(
                DefinitionItem("Quadratic Equation", "An algebraic equation of second degree having highest power of variable as 2."),
                DefinitionItem("Discriminant", "The term D = b² - 4ac which determines whether roots are real, equal, or non-real.")
            ),
            formulas = listOf(
                FormulaItem("Quadratic Formula", "x = (-b ± √(b² - 4ac)) / (2a)", "Gives the two roots for any quadratic equation ax² + bx + c = 0."),
                FormulaItem("Discriminant", "D = b² - 4ac", "D > 0 (2 distinct real roots), D = 0 (2 equal real roots), D < 0 (no real roots).")
            ),
            examples = listOf(
                ExampleItem("Factorisation Example", "x² - 5x + 6 = 0 -> (x - 2)(x - 3) = 0 -> x = 2, 3.")
            ),
            keyPoints = listOf(
                "Every quadratic equation has exactly two roots (real or complex).",
                "If D = 0, the equal roots are given by x = -b / (2a).",
                "Sum of roots = -b/a, Product of roots = c/a."
            ),
            quickRevisionNotes = listOf(
                "ax² + bx + c = 0 (a ≠ 0)",
                "Roots: x = (-b ± √D) / (2a)",
                "D = b² - 4ac",
                "D > 0: Real & Distinct",
                "D = 0: Real & Equal",
                "D < 0: No real roots"
            )
        ),
        StudySummaryEntity(
            documentId = bioDocId,
            mainIdea = "Life processes are essential biochemical activities including nutrition, respiration, transportation, and excretion that sustain living organisms.",
            importantConcepts = listOf(
                "Photosynthesis biochemical steps & stomatal regulation",
                "Aerobic vs Anaerobic respiration pathways",
                "Human Circulatory double circulation & Heart structure",
                "Nephron filtration, selective reabsorption, and urine formation"
            ),
            definitions = listOf(
                DefinitionItem("Translocation", "Transport of soluble products of photosynthesis (sucrose) through phloem using energy in form of ATP."),
                DefinitionItem("Nephron", "The microscopic structural and functional filtration unit of kidney.")
            ),
            formulas = listOf(
                FormulaItem("Photosynthesis", "6CO2 + 12H2O --(Sunlight/Chlorophyll)--> C6H12O6 + 6O2 + 6H2O", "Light energy conversion to chemical bond energy."),
                FormulaItem("Aerobic Respiration", "Glucose -> Pyruvate (Cytoplasm) -> 6CO2 + 6H2O + 38 ATP (Mitochondria)", "Complete oxidation of glucose in presence of oxygen.")
            ),
            examples = listOf(
                ExampleItem("Muscle Cramps", "Accumulation of lactic acid due to anaerobic breakdown of pyruvate during strenuous muscle exercise.")
            ),
            keyPoints = listOf(
                "Xylem transport is driven by physical forces (transpiration pull) without metabolic energy.",
                "Phloem translocation requires metabolic energy in the form of ATP.",
                "Left ventricle has the thickest muscular wall to pump oxygenated blood to all body parts."
            ),
            quickRevisionNotes = listOf(
                "Mouth: Salivary amylase breaks starch into maltose",
                "Stomach: Pepsin digests protein in acidic pH (HCl)",
                "Small Intestine: Complete digestion by Trypsin, Lipase, Amylase",
                "Kidney: Ultrafiltration in Glomerulus, Reabsorption in PCT/Loop of Henle"
            )
        )
    )

    // ==========================================
    // 25 HIGH-YIELD FLASHCARDS
    // ==========================================
    val sampleFlashcards = listOf(
        // Science - Optics (1-4)
        FlashcardEntity(
            id = "fc_sci_1",
            documentId = scienceDocId,
            question = "What is the SI unit of power of a lens and define 1 unit?",
            answer = "Dioptre (D). One dioptre is the power of a lens whose focal length is 1 metre (1 D = 1 m⁻¹). P = 1 / f(in m).",
            topic = "Lens Power",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_sci_2",
            documentId = scienceDocId,
            question = "Why are convex mirrors preferred as rear-view mirrors in vehicles?",
            answer = "1. They always produce an erect and diminished image.\n2. They provide a much wider field of view because they curve outward towards the driver.",
            topic = "Spherical Mirrors",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_sci_3",
            documentId = scienceDocId,
            question = "State Snell's Law of refraction of light.",
            answer = "The ratio of sine of angle of incidence (i) to sine of angle of refraction (r) is constant for light of a given colour and given pair of media: sin(i) / sin(r) = n₂₁.",
            topic = "Refraction",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_sci_4",
            documentId = scienceDocId,
            question = "What is the relation between radius of curvature (R) and focal length (f) of a spherical mirror?",
            answer = "R = 2f (or focal length f = R / 2).",
            topic = "Mirror Formulas",
            difficulty = DifficultyLevel.EASY
        ),

        // Math - Quadratics (5-8)
        FlashcardEntity(
            id = "fc_math_1",
            documentId = mathDocId,
            question = "What is the Discriminant formula for ax² + bx + c = 0?",
            answer = "D = b² - 4ac.",
            topic = "Quadratic Equations",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_math_2",
            documentId = mathDocId,
            question = "What is the nature of roots of ax² + bx + c = 0 if D = 0?",
            answer = "The quadratic equation has two equal and real roots: x = -b / (2a).",
            topic = "Nature of Roots",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_math_3",
            documentId = mathDocId,
            question = "State the Quadratic Formula (Sridharacharya's Rule).",
            answer = "x = (-b ± √(b² - 4ac)) / (2a), valid when b² - 4ac ≥ 0.",
            topic = "Quadratic Formula",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_math_4",
            documentId = mathDocId,
            question = "Write the formula for Sum and Product of roots of ax² + bx + c = 0.",
            answer = "Sum of roots (α + β) = -b / a\nProduct of roots (α · β) = c / a",
            topic = "Root Properties",
            difficulty = DifficultyLevel.MEDIUM
        ),

        // Social Science - Climate & Geography (9-12)
        FlashcardEntity(
            id = "fc_soc_1",
            documentId = socialDocId,
            question = "What are 'Mango Showers' and 'Coffee Blossoms'?",
            answer = "Pre-monsoon local rainfall during summer. 'Mango Showers' aid early ripening of mangoes in Kerala; 'Coffee Blossoms' benefit coffee crops in Karnataka.",
            topic = "Indian Climate",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_soc_2",
            documentId = socialDocId,
            question = "Which place in India receives the highest rainfall in the world?",
            answer = "Mawsynram in the Khasi Hills of Meghalaya, receiving over 11,000 mm of annual rainfall.",
            topic = "Monsoon Rainfall",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_soc_3",
            documentId = socialDocId,
            question = "Which coastal area receives rainfall from the Retreating (North-East) Monsoon in Oct-Nov?",
            answer = "The Coromandel Coast (Tamil Nadu & southern Andhra Pradesh).",
            topic = "Retreating Monsoon",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_soc_4",
            documentId = socialDocId,
            question = "What are the two major branches of the South-West Monsoon in India?",
            answer = "1. The Arabian Sea Branch\n2. The Bay of Bengal Branch",
            topic = "Monsoon Wind Branches",
            difficulty = DifficultyLevel.EASY
        ),

        // Science - Biology / Life Processes (13-16)
        FlashcardEntity(
            id = "fc_bio_1",
            documentId = bioDocId,
            question = "Differentiate between Xylem and Phloem transport mechanisms.",
            answer = "Xylem: Transports water/minerals unidirectionally from roots by passive suction pull (transpiration).\nPhloem: Translocates food (sucrose) bidirectionally using ATP energy.",
            topic = "Plant Transportation",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_bio_2",
            documentId = bioDocId,
            question = "Why does muscle fatigue and cramping occur during intense sprinting?",
            answer = "Due to anaerobic breakdown of pyruvate into Lactic Acid in muscle cells when oxygen is scarce: Glucose -> Pyruvate -> Lactic Acid + 2 ATP.",
            topic = "Respiration Pathways",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_bio_3",
            documentId = bioDocId,
            question = "What is the structural and functional unit of the human kidney?",
            answer = "Nephron. It comprises the Bowman's capsule, Glomerulus (filtration), PCT, Loop of Henle, and Collecting Duct.",
            topic = "Excretion",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_bio_4",
            documentId = bioDocId,
            question = "What is the primary function of bile juice produced by the liver?",
            answer = "1. Makes the acidic food entering from stomach alkaline for pancreatic enzymes.\n2. Emulsifies large fat globules into smaller droplets.",
            topic = "Digestive System",
            difficulty = DifficultyLevel.MEDIUM
        ),

        // Science - Chemistry (17-20)
        FlashcardEntity(
            id = "fc_chem_1",
            documentId = chemDocId,
            question = "What type of reaction is the slaking of quicklime with water: CaO + H₂O -> Ca(OH)₂?",
            answer = "Combination Reaction and highly Exothermic Reaction (releases large amount of heat).",
            topic = "Chemical Reactions",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_chem_2",
            documentId = chemDocId,
            question = "Why is silver chloride (AgCl) stored in dark-coloured bottles?",
            answer = "To prevent its photolytic decomposition into grey metallic silver and chlorine gas by sunlight: 2AgCl (white) --(Sunlight)--> 2Ag (grey) + Cl₂ (gas).",
            topic = "Photolytic Decomposition",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_chem_3",
            documentId = chemDocId,
            question = "Define Redox Reaction with an example.",
            answer = "A reaction where oxidation (loss of e⁻ / gain of O) and reduction (gain of e⁻ / loss of O) take place simultaneously. Example: CuO + H₂ -> Cu + H₂O (CuO reduced to Cu, H₂ oxidised to H₂O).",
            topic = "Redox Reactions",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_chem_4",
            documentId = chemDocId,
            question = "Why are potato chips flushed with Nitrogen gas inside packets?",
            answer = "Nitrogen is an unreactive inert gas that prevents oxidation and rancidity of oils/fats, keeping chips crisp and fresh.",
            topic = "Rancidity Prevention",
            difficulty = DifficultyLevel.EASY
        ),

        // Math - Trigonometry (21-23)
        FlashcardEntity(
            id = "fc_trig_1",
            documentId = mathTrigDocId,
            question = "State the three fundamental Trigonometric Pythagorean Identities.",
            answer = "1. sin² θ + cos² θ = 1\n2. 1 + tan² θ = sec² θ\n3. 1 + cot² θ = cosec² θ",
            topic = "Trigonometric Identities",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_trig_2",
            documentId = mathTrigDocId,
            question = "What are the exact values of sin 30°, sin 45°, and sin 60°?",
            answer = "sin 30° = 1/2\nsin 45° = 1/√2\nsin 60° = √3/2",
            topic = "Trigonometric Values",
            difficulty = DifficultyLevel.EASY
        ),
        FlashcardEntity(
            id = "fc_trig_3",
            documentId = mathTrigDocId,
            question = "Define Angle of Elevation vs Angle of Depression.",
            answer = "Elevation: Angle made by line of sight with horizontal when looking UP.\nDepression: Angle made by line of sight with horizontal when looking DOWN. (Both angles are equal due to alternate interior angles).",
            topic = "Heights & Distances",
            difficulty = DifficultyLevel.EASY
        ),

        // Social Science - History (24-25)
        FlashcardEntity(
            id = "fc_hist_1",
            documentId = socialHistoryDocId,
            question = "When and from where did Mahatma Gandhi start the historic Salt March (Dandi March)?",
            answer = "12 March 1930 from Sabarmati Ashram to Dandi (reached 6 April 1930), covering 240 miles with 78 volunteers, marking the start of Civil Disobedience Movement.",
            topic = "Dandi Salt March",
            difficulty = DifficultyLevel.MEDIUM
        ),
        FlashcardEntity(
            id = "fc_hist_2",
            documentId = socialHistoryDocId,
            question = "Why was the Non-Cooperation Movement called off by Gandhiji in 1922?",
            answer = "Due to the violent Chauri Chaura incident (Uttar Pradesh) in February 1922, where a police station was burned, killing 22 policemen. Gandhiji insisted on absolute non-violence (Ahimsa).",
            topic = "Non-Cooperation Movement",
            difficulty = DifficultyLevel.MEDIUM
        )
    )

    // ==========================================
    // 25 IMPORTANT QUESTIONS & PREVIOUS YEAR QUESTIONS (PYQs)
    // ==========================================
    val sampleQuestions = listOf(
        // Q_KSEAB_1 (Math Triangles - 5 Marks Guaranteed Theorem) [PYQ Karnataka SSLC 2024 / 2023 / 2022]
        PracticeQuestionEntity(
            id = "pq_kseab_thales_5m",
            documentId = mathTrianglesDocId,
            question = "State and Prove Basic Proportionality Theorem (Thales Theorem).",
            answer = "Statement: If a line is drawn parallel to one side of a triangle to intersect the other two sides in distinct points, the other two sides are divided in the same ratio (AD/DB = AE/EC).",
            explanation = "Guaranteed 5-mark theorem in Part VI of Karnataka SSLC Mathematics paper. Full marks require Statement, Given, To Prove, Construction, Figure, and Proof with reasons.",
            type = QuestionType.LONG_ANSWER,
            difficulty = DifficultyLevel.HARD,
            marks = 5,
            topic = "Triangles (Thales Theorem)",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Guaranteed 5-mark question in KSEAB SSLC Mathematics Part VI.",
            introduction = "Statement: If a line is drawn parallel to one side of a triangle to intersect the other two sides in distinct points, then the other two sides are divided in the same ratio.",
            mainPoints = listOf(
                "Given: In triangle ABC, line DE || BC intersecting AB at D and AC at E.",
                "To Prove: AD / DB = AE / EC.",
                "Construction: Join BE and CD. Draw DM ⊥ AC and EN ⊥ AB.",
                "Proof: Area(ΔADE) = 1/2 * AD * EN; Area(ΔBDE) = 1/2 * DB * EN => Area(ADE)/Area(BDE) = AD/DB (Eq 1).",
                "Area(ΔADE) = 1/2 * AE * DM; Area(ΔCDE) = 1/2 * EC * DM => Area(ADE)/Area(CDE) = AE/EC (Eq 2).",
                "Since ΔBDE and ΔCDE are on the same base DE and between same parallels DE and BC, Area(ΔBDE) = Area(ΔCDE).",
                "Therefore, from Eq (1) and Eq (2): AD / DB = AE / EC."
            ),
            conclusion = "Hence Basic Proportionality Theorem (Thales Theorem) is proved."
        ),

        // Q_KSEAB_2 (Math Linear Equations - 4 Marks Guaranteed Graph) [PYQ Karnataka SSLC 2024]
        PracticeQuestionEntity(
            id = "pq_kseab_graph_4m",
            documentId = mathDocId,
            question = "Solve the given pair of linear equations graphically:\n2x + y = 6\n2x - y = 2",
            answer = "Unique Solution: x = 2, y = 2. Lines intersect at point (2, 2).",
            explanation = "Graphical method carries guaranteed 4 marks in Part V of Karnataka SSLC Mathematics. Form table of values (minimum 3 coordinates per equation), plot on graph sheet, and note intersection point.",
            type = QuestionType.LONG_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 4,
            topic = "Linear Equations (Graphical Solution)",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Guaranteed 4-mark question in Part V of Karnataka SSLC Mathematics.",
            introduction = "To find the solution graphically, we construct table of coordinate values for both linear equations.",
            mainPoints = listOf(
                "For 2x + y = 6 => y = 6 - 2x. Coordinates: (0, 6), (1, 4), (2, 2), (3, 0).",
                "For 2x - y = 2 => y = 2x - 2. Coordinates: (0, -2), (1, 0), (2, 2), (3, 4).",
                "Plot both lines on the Cartesian plane with scale 1 cm = 1 unit on both axes.",
                "Both straight lines intersect at the point P(2, 2)."
            ),
            conclusion = "The unique solution is x = 2 and y = 2."
        ),

        // Q_KSEAB_3 (History Karnataka - 3 Marks) [PYQ Karnataka SSLC 2023]
        PracticeQuestionEntity(
            id = "pq_kseab_rayanna_3m",
            documentId = socialKarnatakaDocId,
            question = "Explain the role and bravery of Sangolli Rayanna in the armed struggle against the British in Kittur.",
            answer = "1. Sangolli Rayanna was the loyal commander of Rani Chennamma's Kittur army.\n2. After Chennamma's arrest, he mobilized peasants and soldiers in guerilla warfare.\n3. He burned British taluk offices and treasuries around Kittur and Nandagad before being captured through betrayal and martyred in 1831.",
            explanation = "Frequent 3-mark analytical question from KSEAB Social Science Chapter on Freedom Struggle in Karnataka.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Resistance in Karnataka",
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "High-priority Karnataka regional history question in KSEAB Social Science Part IV.",
            introduction = "Sangolli Rayanna was a prominent freedom fighter and military chief under Kittur Rani Chennamma.",
            mainPoints = listOf(
                "Bravery: Refused to accept British hegemony after the fall of Kittur in 1824.",
                "Guerilla Tactics: Mobilized local youth and organized secret armed camps in the forests of Khanapur and Sampgaon.",
                "Disruption of Colonial Rule: Targeted British treasuries, weapons depots, and tax collection centers.",
                "Martyrdom: Betrayed by traitorous local chieftains, captured by the British, and hanged at Nandagad in 1831."
            ),
            conclusion = "Sangolli Rayanna remains an enduring symbol of anti-colonial resistance and bravery in Karnataka history."
        ),

        // Q_KSEAB_4 (Social Map Work - 4 Marks) [PYQ Karnataka SSLC 2024 / 2023]
        PracticeQuestionEntity(
            id = "pq_kseab_map_4m",
            documentId = socialDocId,
            question = "Draw an outline map of India and locate the following:\n(a) 82° 30' E (82.5° E) Longitude (Standard Meridian of India)\n(b) Bhadravathi (Visvesvaraya Iron and Steel Works)\n(c) Krishnaraja Sagara (KRS) Dam\n(d) Kaiga Nuclear Power Plant",
            answer = "Draw outline map of India (1 Mark) and mark each landmark precisely (3 Marks for 4 points): 82.5° E through Mirzapur, Bhadravathi in Shivamogga, KRS Dam near Mysuru, Kaiga in Uttara Kannada.",
            explanation = "Guaranteed 4-mark question in KSEAB Social Science. 1 mark for drawing the Indian outline map and 3 marks for marking the 4 locations.",
            type = QuestionType.LONG_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 4,
            topic = "Map Work & Karnataka Geography",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Guaranteed 4-mark Map Drawing question in Karnataka SSLC Social Science.",
            introduction = "Map marking is a compulsory 4-mark scoring question in KSEAB Social Science.",
            mainPoints = listOf(
                "Draw accurate outline of Indian subcontinent with pen/pencil (1 Mark).",
                "(a) 82° 30' E Longitude: Passes through Mirzapur (UP), Andhra Pradesh, and Bay of Bengal.",
                "(b) Bhadravathi: Situated on Bhadra river in Shivamogga district, Karnataka (Sir MV Iron Works).",
                "(c) Krishnaraja Sagara (KRS) Dam: Built across Cauvery river in Mandya/Mysuru district.",
                "(d) Kaiga Nuclear Power Plant: Situated on Kali river in Uttara Kannada district, Karnataka."
            ),
            conclusion = "Neat and proportional placement ensures full 4/4 marks."
        ),

        // Q_KSEAB_5 (Chemistry Acids & Bases - 3 Marks) [PYQ Karnataka SSLC 2024]
        PracticeQuestionEntity(
            id = "pq_kseab_acids_3m",
            documentId = chemAcidsDocId,
            question = "What is Plaster of Paris? Write its chemical formula, preparation equation from gypsum, and two important uses.",
            answer = "Plaster of Paris is Calcium Sulphate Hemihydrate (CaSO₄ · ½H₂O). Prepared by heating gypsum (CaSO₄ · 2H₂O) at 373 K: CaSO₄ · 2H₂O -> CaSO₄ · ½H₂O + 1½ H₂O. Uses: 1. Setting fractured bones in plaster casts. 2. Making statues, decorative ornaments, and blackboard chalk.",
            explanation = "Frequent 3-mark question in Part IV of Karnataka SSLC Science.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Acids, Bases and Salts",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Direct chemical compound question in KSEAB Science 3-mark section.",
            introduction = "Plaster of Paris is a white powder that sets hard into gypsum on mixing with water.",
            mainPoints = listOf(
                "Chemical Name: Calcium Sulphate Hemihydrate (CaSO₄ · ½H₂O).",
                "Preparation: Heating Gypsum at 373 K (100°C): CaSO₄ · 2H₂O --(373 K)--> CaSO₄ · ½H₂O + 1½ H₂O.",
                "Precautions: Temperature must not exceed 373 K, otherwise anhydrous calcium sulphate (dead burnt plaster) is formed.",
                "Uses: Setting fractured bones, making fireproofing materials, and ornamental ceiling mouldings."
            ),
            conclusion = "Upon re-hydration, it hardens rapidly by forming interlocking monoclinic gypsum crystals."
        ),

        // Q1 (Science Optics - Numerical 3 Marks) [PYQ CBSE 2023]
        PracticeQuestionEntity(
            id = "pq_sci_1",
            documentId = scienceDocId,
            question = "A convex lens of focal length 20 cm produces an image of an object placed 30 cm in front of it. Find the image position and its magnification.",
            answer = "v = +60 cm; m = -2 (Real, inverted, and magnified 2 times).",
            explanation = "Using Lens formula: 1/f = 1/v - 1/u. Here f = +20 cm, u = -30 cm. 1/v = 1/20 - 1/30 = 1/60 => v = +60 cm. Magnification m = v/u = 60/(-30) = -2.",
            type = QuestionType.NUMERICAL,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Lens Formula & Numericals",
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Lens and Mirror formula numericals carry 3-5 marks guaranteed in Section C/D of Board Exams.",
            introduction = "Recall Cartesian Sign Convention: Convex lens focal length is positive (+), object distance is always negative (-).",
            mainPoints = listOf(
                "Given: f = +20 cm, u = -30 cm",
                "Formula: 1/f = 1/v - 1/u => 1/v = 1/f + 1/u",
                "Calculation: 1/v = 1/20 + 1/(-30) = 1/60 => v = +60 cm",
                "Magnification: m = v/u = +60 / -30 = -2"
            ),
            conclusion = "Image is formed 60 cm behind the lens; the negative magnification indicates a real and inverted image of double size."
        ),

        // Q2 (Science Optics - MCQ 1 Mark) [PYQ Karnataka SSLC 2022]
        PracticeQuestionEntity(
            id = "pq_sci_2",
            documentId = scienceDocId,
            question = "Which of the following materials cannot be used to make a lens?",
            answer = "Clay",
            explanation = "Clay is opaque and does not allow light to pass through, hence it cannot cause refraction.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Lenses",
            options = listOf("Water", "Glass", "Plastic", "Clay"),
            correctOptionIndex = 3,
            isPYQ = true,
            pyqYear = "2022",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Direct conceptual NCERT question asked repeatedly in Board MCQ sections."
        ),

        // Q3 (Science Optics - 2 Marks) [PYQ Karnataka SSLC 2024]
        PracticeQuestionEntity(
            id = "pq_sci_3",
            documentId = scienceDocId,
            question = "State two laws of refraction of light and express Snell's law mathematically.",
            answer = "1. Incident ray, refracted ray, and normal at the point of incidence all lie in the same plane.\n2. sin(i)/sin(r) = n₂₁ (constant).",
            explanation = "Snell's law governs refraction between two transparent optical media.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 2,
            topic = "Refraction",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Fundamental optics theory question in 2-mark category.",
            introduction = "Refraction is the bending of light at the boundary between two optical media.",
            mainPoints = listOf(
                "Law 1: Coplanar rule for incident, refracted ray, and normal.",
                "Law 2: Ratio of sine of angle of incidence to sine of refraction is constant."
            ),
            conclusion = "Expressed as n₁ * sin(i) = n₂ * sin(r)."
        ),

        // Q4 (Science Optics - 5 Marks Ray Diagram) [PYQ CBSE 2020]
        PracticeQuestionEntity(
            id = "pq_sci_4",
            documentId = scienceDocId,
            question = "Explain with a neat ray diagram the image formation by a concave mirror when an object is placed between its pole (P) and principal focus (F).",
            answer = "A virtual, erect, and magnified image is formed behind the mirror.",
            explanation = "This is the unique case for a concave mirror where rays diverge after reflection and appear to meet behind the mirror.",
            type = QuestionType.LONG_ANSWER,
            difficulty = DifficultyLevel.HARD,
            marks = 5,
            topic = "Mirror Ray Diagrams",
            isPYQ = true,
            pyqYear = "2020",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "5-mark ray diagram questions test geometric precision and exact ray annotations.",
            introduction = "When an object is placed between pole and focus of concave mirror, rays diverge upon reflection.",
            mainPoints = listOf(
                "Ray 1: Parallel to principal axis reflects through Focus (F).",
                "Ray 2: Passing through Center of Curvature reflects back along the same path.",
                "Extensions backwards meet behind mirror to form virtual image A'B'.",
                "Properties: Virtual, Erect, Magnified, Behind mirror."
            ),
            conclusion = "This principle powers dentist headlamps and shaving vanity mirrors."
        ),

        // Q5 (Science Optics - MCQ 1 Mark) [PYQ CBSE 2024]
        PracticeQuestionEntity(
            id = "pq_sci_5",
            documentId = scienceDocId,
            question = "A student determines the focal length of a concave mirror by focusing the image of a distant tree on a screen. The image formed on the screen is:",
            answer = "Real, inverted and diminished at focus",
            explanation = "Parallel rays from a distant object converge at the principal focus (F) of a concave mirror, creating a real, inverted, point-like image on the screen.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Spherical Mirrors",
            options = listOf(
                "Virtual, erect and magnified",
                "Real, inverted and diminished at focus",
                "Virtual, inverted and diminished",
                "Real, erect and same size"
            ),
            correctOptionIndex = 1,
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Practical experiment-based question from CBSE physics lab curriculum."
        ),

        // Q6 (Math Quadratics - 2 Marks) [PYQ Karnataka SSLC 2023]
        PracticeQuestionEntity(
            id = "pq_math_1",
            documentId = mathDocId,
            question = "Find the discriminant of the quadratic equation 2x² - 4x + 3 = 0 and hence state the nature of its roots.",
            answer = "D = -8; No real roots exist (roots are non-real/imaginary).",
            explanation = "a = 2, b = -4, c = 3. D = b² - 4ac = (-4)² - 4(2)(3) = 16 - 24 = -8. Since D < 0, no real roots.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 2,
            topic = "Nature of Roots",
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Standard 2-mark discriminant computation problem in every board exam."
        ),

        // Q7 (Math Quadratics - 3 Marks) [PYQ CBSE 2022]
        PracticeQuestionEntity(
            id = "pq_math_2",
            documentId = mathDocId,
            question = "Find the roots of the quadratic equation 3x² - 2√6x + 2 = 0 using the quadratic formula.",
            answer = "x = √(2/3), √(2/3) (Two equal real roots).",
            explanation = "a = 3, b = -2√6, c = 2. D = (-2√6)² - 4(3)(2) = 24 - 24 = 0. Roots x = -b / (2a) = (2√6) / 6 = √6 / 3 = √(2/3).",
            type = QuestionType.NUMERICAL,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Quadratic Formula",
            isPYQ = true,
            pyqYear = "2022",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Surd coefficients frequently trip students up on the quadratic formula."
        ),

        // Q8 (Math Quadratics - 4 Marks Word Problem) [PYQ Karnataka SSLC 2024]
        PracticeQuestionEntity(
            id = "pq_math_3",
            documentId = mathDocId,
            question = "An express train takes 1 hour less than a passenger train to travel 132 km between Mysore and Bangalore. If the average speed of the express train is 11 km/h more than that of the passenger train, find their average speeds.",
            answer = "Passenger train speed = 33 km/h, Express train speed = 44 km/h.",
            explanation = "Let passenger speed = x km/h, express speed = (x + 11) km/h. 132/x - 132/(x+11) = 1 => x² + 11x - 1452 = 0 => (x - 33)(x + 44) = 0 => x = 33 km/h.",
            type = QuestionType.LONG_ANSWER,
            difficulty = DifficultyLevel.HARD,
            marks = 4,
            topic = "Quadratic Word Problems",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Speed-Time-Distance quadratic word problems carry top marks in Section D."
        ),

        // Q9 (Math Quadratics - MCQ 1 Mark) [PYQ ICSE 2023]
        PracticeQuestionEntity(
            id = "pq_math_4",
            documentId = mathDocId,
            question = "If the quadratic equation kx² - 6x + 1 = 0 has two equal real roots, what is the value of k?",
            answer = "k = 9",
            explanation = "For equal roots, D = b² - 4ac = 0 => (-6)² - 4(k)(1) = 0 => 36 - 4k = 0 => 4k = 36 => k = 9.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Quadratic Equations",
            options = listOf("3", "6", "9", "12"),
            correctOptionIndex = 2,
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "ICSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Parameter calculation (finding k for equal roots) is a classic 1-mark question."
        ),

        // Q10 (Social Climate - 2 Marks) [PYQ Karnataka SSLC 2021]
        PracticeQuestionEntity(
            id = "pq_soc_1",
            documentId = socialDocId,
            question = "Explain why Tamil Nadu receives high rainfall in the months of October and November.",
            answer = "Due to the Retreating (North-East) Monsoon winds blowing over the Bay of Bengal, picking up moisture and striking the Coromandel coast.",
            explanation = "During retreating monsoon season, high pressure builds over north India, winds reverse and pick moisture from Bay of Bengal.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 2,
            topic = "Retreating Monsoon",
            isPYQ = true,
            pyqYear = "2021",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "High occurrence in Geography section of State Board SSLC exam."
        ),

        // Q11 (Social Climate - MCQ 1 Mark) [PYQ CBSE 2023]
        PracticeQuestionEntity(
            id = "pq_soc_2",
            documentId = socialDocId,
            question = "Pre-monsoon convectional showers in Karnataka that help coffee crops bloom are known as:",
            answer = "Coffee Blossom",
            explanation = "In Karnataka, summer pre-monsoon rains are locally known as Coffee Blossom (or Cherry Blossoms).",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Indian Climate",
            options = listOf("Kalbaisakhi", "Mango Showers", "Coffee Blossom", "Loo"),
            correctOptionIndex = 2,
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.IMPORTANT,
            whyImportant = "Frequently asked in MCQ questions comparing regional weather terms."
        ),

        // Q12 (Social Climate - 3 Marks) [PYQ CBSE 2021]
        PracticeQuestionEntity(
            id = "pq_soc_3",
            documentId = socialDocId,
            question = "State any three factors that influence the climate and weather mechanism of India.",
            answer = "1. Latitude (Tropic of Cancer dividing India).\n2. Himalayas (blocking freezing Siberian winds).\n3. Altitude and relief features causing orographic rainfall.",
            explanation = "Latitude, altitude, distance from sea, monsoon winds, and upper air jet streams shape India's climate.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Climate Factors",
            isPYQ = true,
            pyqYear = "2021",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "3-mark structured question assessing geographic mechanisms."
        ),

        // Q13 (Biology Life Processes - 3 Marks) [PYQ CBSE 2024]
        PracticeQuestionEntity(
            id = "pq_bio_1",
            documentId = bioDocId,
            question = "Write the three events that occur during the process of photosynthesis in green plants.",
            answer = "1. Absorption of light energy by chlorophyll.\n2. Conversion of light energy to chemical energy and splitting of water into hydrogen and oxygen.\n3. Reduction of carbon dioxide to carbohydrates.",
            explanation = "Directly defined in NCERT Class 10 Biology Chapter 6.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Photosynthesis",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "One of the most frequently asked 3-mark questions in Board examinations."
        ),

        // Q14 (Biology Life Processes - MCQ 1 Mark) [PYQ Karnataka SSLC 2023]
        PracticeQuestionEntity(
            id = "pq_bio_2",
            documentId = bioDocId,
            question = "During cellular respiration, the breakdown of pyruvate into carbon dioxide, water, and energy takes place in:",
            answer = "Mitochondria",
            explanation = "Glycolysis (glucose to pyruvate) occurs in cytoplasm; aerobic oxidation of pyruvate occurs in the mitochondria producing 38 ATP.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Respiration Pathways",
            options = listOf("Cytoplasm", "Mitochondria", "Chloroplast", "Nucleus"),
            correctOptionIndex = 1,
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Crucial cellular respiration milestone question."
        ),

        // Q15 (Biology Life Processes - 5 Marks Nephron) [PYQ CBSE 2022]
        PracticeQuestionEntity(
            id = "pq_bio_3",
            documentId = bioDocId,
            question = "Describe the structure and functioning of a Nephron in the human kidney. Mention how urine is formed.",
            answer = "Composed of Bowman's capsule, Glomerulus, PCT, Loop of Henle, and DCT. Urine formation involves 3 steps: Ultrafiltration, Selective Reabsorption, and Tubular Secretion.",
            explanation = "Ultrafiltration occurs under high hydrostatic pressure in glomerulus. Glucose, amino acids, salts, and water are reabsorbed in tubules.",
            type = QuestionType.LONG_ANSWER,
            difficulty = DifficultyLevel.HARD,
            marks = 5,
            topic = "Human Excretory System",
            isPYQ = true,
            pyqYear = "2022",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "5-mark excretory system question tested in alternating years across all major boards.",
            introduction = "The nephron is the microscopic filtration unit of the kidney, with over 1 million per kidney.",
            mainPoints = listOf(
                "Ultrafiltration in Bowman's Capsule: Blood filtered through glomerulus.",
                "Selective Reabsorption: Useful substances (glucose, ions, water) reabsorbed along PCT.",
                "Tubular Secretion: Excess ions and urea secreted into collecting duct.",
                "Regulated by ADH (Antidiuretic hormone) for water balance."
            ),
            conclusion = "The concentrated urine passes through ureters into the urinary bladder."
        ),

        // Q16 (Biology Life Processes - MCQ 1 Mark) [PYQ CBSE 2021]
        PracticeQuestionEntity(
            id = "pq_bio_4",
            documentId = bioDocId,
            question = "The enzyme present in human saliva that initiates carbohydrate digestion is:",
            answer = "Salivary Amylase",
            explanation = "Salivary amylase (ptyalin) breaks down dietary starch into maltose disaccharide in the mouth at pH ~6.8.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Human Digestion",
            options = listOf("Pepsin", "Trypsin", "Salivary Amylase", "Lipase"),
            correctOptionIndex = 2,
            isPYQ = true,
            pyqYear = "2021",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Standard 1-mark question on human digestive enzymes."
        ),

        // Q17 (Chemistry - 2 Marks) [PYQ Karnataka SSLC 2024]
        PracticeQuestionEntity(
            id = "pq_chem_1",
            documentId = chemDocId,
            question = "Why is respiration considered an exothermic reaction? Write the chemical equation.",
            answer = "Because glucose combines with oxygen in cells to release energy (ATP) along with CO₂ and H₂O: C₆H₁₂O₆ + 6O₂ -> 6CO₂ + 6H₂O + Energy.",
            explanation = "Reactions that release heat/energy are exothermic.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 2,
            topic = "Exothermic Reactions",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Frequently repeated reasoning question in 2-mark category."
        ),

        // Q18 (Chemistry - MCQ 1 Mark) [PYQ CBSE 2023]
        PracticeQuestionEntity(
            id = "pq_chem_2",
            documentId = chemDocId,
            question = "When iron nails are dipped in blue copper sulphate solution (CuSO₄), what colour change is observed after 30 minutes?",
            answer = "Blue changes to light green and reddish-brown copper deposits on nail",
            explanation = "Iron is more reactive than copper; it displaces copper to form light green FeSO₄ and deposits reddish-brown copper: Fe + CuSO₄ -> FeSO₄ + Cu.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Displacement Reactions",
            options = listOf(
                "Blue changes to colourless with white precipitate",
                "Blue changes to light green and reddish-brown copper deposits on nail",
                "Blue changes to yellow with no deposit",
                "No change in colour occurs"
            ),
            correctOptionIndex = 1,
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Core experiment question from Class 10 Chemistry syllabus."
        ),

        // Q19 (Chemistry - 3 Marks Balancing) [PYQ CBSE 2022]
        PracticeQuestionEntity(
            id = "pq_chem_3",
            documentId = chemDocId,
            question = "Balance the following chemical equations:\n(a) Fe + H₂O -> Fe₃O₄ + H₂\n(b) HNO₃ + Ca(OH)₂ -> Ca(NO₃)₂ + H₂O\n(c) BaCl₂ + H₂SO₄ -> BaSO₄ + HCl",
            answer = "(a) 3Fe + 4H₂O -> Fe₃O₄ + 4H₂\n(b) 2HNO₃ + Ca(OH)₂ -> Ca(NO₃)₂ + 2H₂O\n(c) BaCl₂ + H₂SO₄ -> BaSO₄ + 2HCl",
            explanation = "Chemical equations are balanced to satisfy the Law of Conservation of Mass.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Balancing Chemical Equations",
            isPYQ = true,
            pyqYear = "2022",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Balancing questions are guaranteed in Section B of board exams."
        ),

        // Q20 (Math Trigonometry - 3 Marks Identity Proof) [PYQ CBSE 2024]
        PracticeQuestionEntity(
            id = "pq_trig_1",
            documentId = mathTrigDocId,
            question = "Prove the identity: (sin θ - 2 sin³ θ) / (2 cos³ θ - cos θ) = tan θ.",
            answer = "LHS = sin θ(1 - 2 sin² θ) / [cos θ(2 cos² θ - 1)] = tan θ * (cos 2θ / cos 2θ) = tan θ = RHS.",
            explanation = "Factor sin θ from numerator: sin θ(1 - 2 sin² θ) = sin θ(cos² θ - sin² θ). Factor cos θ from denominator: cos θ(2 cos² θ - (sin² θ + cos² θ)) = cos θ(cos² θ - sin² θ). Cancelling terms gives sin θ / cos θ = tan θ.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.HARD,
            marks = 3,
            topic = "Trigonometric Identities",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "One of the most famous NCERT Trigonometric proof problems."
        ),

        // Q21 (Math Trigonometry - MCQ 1 Mark) [PYQ Karnataka SSLC 2023]
        PracticeQuestionEntity(
            id = "pq_trig_2",
            documentId = mathTrigDocId,
            question = "If sin θ + cos θ = √2 cos θ, then what is the value of tan θ?",
            answer = "√2 - 1",
            explanation = "Divide both sides by cos θ: tan θ + 1 = √2 => tan θ = √2 - 1.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 1,
            topic = "Trigonometry",
            options = listOf("√2 + 1", "√2 - 1", "1 / √2", "2"),
            correctOptionIndex = 1,
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "High-yield competitive/board algebraic trigonometric MCQ."
        ),

        // Q22 (Math Heights - 4 Marks) [PYQ CBSE 2023]
        PracticeQuestionEntity(
            id = "pq_trig_3",
            documentId = mathTrigDocId,
            question = "From a point on the ground 30 m away from the foot of a vertical tower, the angle of elevation of the top of the tower is found to be 30°. Find the height of the tower.",
            answer = "Height = 10√3 metres (~17.32 m).",
            explanation = "tan 30° = h / 30 => 1/√3 = h / 30 => h = 30 / √3 = 10√3 metres.",
            type = QuestionType.NUMERICAL,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 4,
            topic = "Heights and Distances",
            isPYQ = true,
            pyqYear = "2023",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Standard application problem on Heights and Distances."
        ),

        // Q23 (Social History - 3 Marks) [PYQ CBSE 2024]
        PracticeQuestionEntity(
            id = "pq_hist_1",
            documentId = socialHistoryDocId,
            question = "Explain why Mahatma Gandhi decided to start the Civil Disobedience Movement with the Salt Satyagraha in 1930.",
            answer = "1. Salt was consumed by all social strata (rich and poor alike).\n2. The British salt tax and state monopoly on its manufacture was the most oppressive symbol of colonial exploitation.",
            explanation = "Gandhiji found in salt a powerful universal symbol that could unite the entire nation.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 3,
            topic = "Civil Disobedience Movement",
            isPYQ = true,
            pyqYear = "2024",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Core historical analytical question in Indian Freedom struggle."
        ),

        // Q24 (Social History - MCQ 1 Mark) [PYQ Karnataka SSLC 2022]
        PracticeQuestionEntity(
            id = "pq_hist_2",
            documentId = socialHistoryDocId,
            question = "At which historic Congress session was the resolution of 'Purna Swaraj' (Complete Independence) formally adopted in December 1929?",
            answer = "Lahore Session",
            explanation = "Presided by Jawaharlal Nehru in Dec 1929, the Lahore session declared 26 January 1930 as Independence Day.",
            type = QuestionType.MCQ,
            difficulty = DifficultyLevel.EASY,
            marks = 1,
            topic = "Indian National Movement",
            options = listOf("Nagpur Session", "Lahore Session", "Calcutta Session", "Belgaum Session"),
            correctOptionIndex = 1,
            isPYQ = true,
            pyqYear = "2022",
            pyqBoard = "Karnataka SSLC",
            pyqVerified = true,
            importanceRank = ImportanceRank.VERY_IMPORTANT,
            whyImportant = "Key milestone question in modern Indian history."
        ),

        // Q25 (Social History - 2 Marks) [PYQ CBSE 2020]
        PracticeQuestionEntity(
            id = "pq_hist_3",
            documentId = socialHistoryDocId,
            question = "What was the Rowlatt Act (1919) and why was it called the 'Black Act' by Indian nationalists?",
            answer = "It gave enormous powers to the British colonial government to repress political activities and detain any person without trial for up to two years.",
            explanation = "Passed hurriedly despite unanimous opposition from Indian members in the Imperial Legislative Council.",
            type = QuestionType.SHORT_ANSWER,
            difficulty = DifficultyLevel.MEDIUM,
            marks = 2,
            topic = "Rowlatt Act & Nationalism",
            isPYQ = true,
            pyqYear = "2020",
            pyqBoard = "CBSE",
            pyqVerified = true,
            importanceRank = ImportanceRank.HIGH_PRIORITY,
            whyImportant = "Critical milestone leading to Jallianwala Bagh and Non-Cooperation Movement."
        )
    )

    val sampleWeakTopics = listOf(
        WeakTopicEntity(
            topic = "Lens Formula & Numericals",
            subject = "Science",
            totalAnswered = 10,
            correctCount = 5,
            accuracyPercentage = 50,
            recommendedAction = "Revise sign convention rules and practice 5 numerical problems."
        ),
        WeakTopicEntity(
            topic = "Quadratic Word Problems",
            subject = "Mathematics",
            totalAnswered = 8,
            correctCount = 4,
            accuracyPercentage = 50,
            recommendedAction = "Practice forming algebraic equations from speed-distance word problems."
        ),
        WeakTopicEntity(
            topic = "Trigonometric Identities",
            subject = "Mathematics",
            totalAnswered = 14,
            correctCount = 8,
            accuracyPercentage = 57,
            recommendedAction = "Memorize sin²θ + cos²θ = 1 and practice algebraic proof substitutions."
        ),
        WeakTopicEntity(
            topic = "Monsoon Wind Branches",
            subject = "Social Science",
            totalAnswered = 12,
            correctCount = 10,
            accuracyPercentage = 83,
            recommendedAction = "Great grasp! Take a quick 5-minute refresher before exam."
        )
    )
}
