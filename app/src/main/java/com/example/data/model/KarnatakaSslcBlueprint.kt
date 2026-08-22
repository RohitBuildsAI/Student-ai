package com.example.data.model

data class SslcChapterWeightage(
    val chapterName: String,
    val subject: String,
    val marks: Int,
    val keyTopics: List<String>,
    val guaranteedQuestionTypes: String
)

data class SslcPatternSection(
    val partName: String,
    val questionType: String,
    val questionCount: Int,
    val marksPerQuestion: Int,
    val totalMarks: Int,
    val description: String
)

object KarnatakaSslcBlueprint {

    val examPatternSections = listOf(
        SslcPatternSection(
            partName = "Part I",
            questionType = "Multiple Choice Questions (MCQ)",
            questionCount = 8,
            marksPerQuestion = 1,
            totalMarks = 8,
            description = "Objective 4-option questions testing direct definitions, fundamental formulas, and optical/algebraic laws."
        ),
        SslcPatternSection(
            partName = "Part II",
            questionType = "Very Short Answer (VSA)",
            questionCount = 8,
            marksPerQuestion = 1,
            totalMarks = 8,
            description = "One-word or one-sentence conceptual recall questions (laws, units, definitions, terms)."
        ),
        SslcPatternSection(
            partName = "Part III",
            questionType = "Short Answer I (SA-I)",
            questionCount = 8,
            marksPerQuestion = 2,
            totalMarks = 16,
            description = "Brief mathematical steps, balanced chemical reactions, differences, or 2 distinct points."
        ),
        SslcPatternSection(
            partName = "Part IV",
            questionType = "Short Answer II (SA-II)",
            questionCount = 9,
            marksPerQuestion = 3,
            totalMarks = 27,
            description = "Derivations, geometric constructions, OGIVE curves, analytical reasoning, and 3-step numerical problems."
        ),
        SslcPatternSection(
            partName = "Part V",
            questionType = "Long Answer (LA-I)",
            questionCount = 4,
            marksPerQuestion = 4,
            totalMarks = 16,
            description = "Graphical solution of linear equations, complex applications, detailed historical causes, or 4-point diagrams."
        ),
        SslcPatternSection(
            partName = "Part VI",
            questionType = "Long Answer / Theorem (LA-II)",
            questionCount = 1,
            marksPerQuestion = 5,
            totalMarks = 5,
            description = "Guaranteed 5-mark theorem in Mathematics (Thales / BPT or Pythagoras) / Comprehensive Science mechanism."
        )
    )

    val subjectBlueprints = mapOf(
        "Mathematics" to listOf(
            SslcChapterWeightage("Triangles", "Mathematics", 8, listOf("Basic Proportionality Theorem (BPT/Thales)", "Pythagoras Theorem", "Criteria of Similarity"), "Guaranteed 5-Mark Theorem & 3-Mark Rider"),
            SslcChapterWeightage("Pair of Linear Equations", "Mathematics", 6, listOf("Graphical Method of Solution", "Elimination & Substitution", "Consistency Conditions"), "Guaranteed 4-Mark Graph Question"),
            SslcChapterWeightage("Arithmetic Progressions", "Mathematics", 6, listOf("nth Term formula (an)", "Sum of n terms (Sn)", "Word problems"), "2-Mark SA & 3-Mark Sums"),
            SslcChapterWeightage("Quadratic Equations", "Mathematics", 6, listOf("Sridharacharya Formula", "Discriminant (D=b²-4ac)", "Speed-distance Word Problems"), "2-Mark Nature of Roots & 4-Mark Problem"),
            SslcChapterWeightage("Statistics", "Mathematics", 6, listOf("Mean by Step-deviation", "Mode & Median Formulas", "Less-than / More-than OGIVE"), "Guaranteed 3-Mark OGIVE Graph & 3-Mark Mean/Mode"),
            SslcChapterWeightage("Introduction to Trigonometry & Heights", "Mathematics", 8, listOf("Trigonometric Identities", "Specific Angle Table", "Heights and Distances 30°/45°/60°"), "3-Mark Identity Proof & 4-Mark Height Problem"),
            SslcChapterWeightage("Constructions & Circles", "Mathematics", 7, listOf("Division of line segment", "Tangents to circle from external point", "Similar triangles construction"), "Guaranteed 3-Mark Construction"),
            SslcChapterWeightage("Coordinate Geometry", "Mathematics", 5, listOf("Distance Formula", "Section Formula", "Area of Triangle"), "2-Mark & 3-Mark Coordinate Problems"),
            SslcChapterWeightage("Surface Areas and Volumes", "Mathematics", 7, listOf("Frustum of a Cone", "Combination of solids", "Conversion of solid shapes"), "3-Mark & 4-Mark Mensuration Problems")
        ),
        "Science" to listOf(
            SslcChapterWeightage("Light: Reflection & Refraction (Physics)", "Science", 7, listOf("Mirror & Lens formulas", "Ray diagrams for concave/convex", "Power of lens (Dioptre)", "Snell's Law"), "3-Mark Ray Diagram & 3-Mark Numerical"),
            SslcChapterWeightage("Electricity & Magnetic Effects (Physics)", "Science", 13, listOf("Ohm's Law (V=IR)", "Joule's Heating (H=I²Rt)", "Resistors in series & parallel", "Fleming's Left Hand Rule", "Electric Motor"), "3-Mark Circuit Numerical & 4-Mark Motor Diagram"),
            SslcChapterWeightage("Chemical Reactions & Equations (Chemistry)", "Science", 4, listOf("Types of reactions", "Balancing chemical equations", "Redox & Rancidity"), "2-Mark Balancing & 2-Mark Reasoning"),
            SslcChapterWeightage("Acids, Bases and Salts (Chemistry)", "Science", 6, listOf("Bleaching Powder", "Plaster of Paris", "Baking Soda", "pH Scale in daily life", "Neutralisation"), "3-Mark Preparation & Uses"),
            SslcChapterWeightage("Metals and Non-Metals (Chemistry)", "Science", 6, listOf("Reactivity series", "Extraction of metals (Roasting & Calcination)", "Corrosion prevention", "Ionic bonding"), "3-Mark Extraction & 2-Mark Properties"),
            SslcChapterWeightage("Carbon and its Compounds (Chemistry)", "Science", 6, listOf("Covalent bonding", "Homologous series", "Saturated vs Unsaturated", "Saponification & Esterification"), "3-Mark Structure & 2-Mark Reactions"),
            SslcChapterWeightage("Life Processes (Biology)", "Science", 6, listOf("Photosynthesis 3 steps", "Human Heart double circulation", "Respiration in mitochondria", "Nephron urine formation"), "Guaranteed 4-Mark Nephron/Heart Diagram"),
            SslcChapterWeightage("Control and Coordination (Biology)", "Science", 5, listOf("Reflex Arc mechanism", "Human Brain parts (Cerebrum, Cerebellum, Medulla)", "Plant hormones (Auxin, Cytokinin, ABA)"), "Guaranteed 3-Mark Brain Diagram/Reflex Arc"),
            SslcChapterWeightage("Heredity and Evolution (Biology)", "Science", 5, listOf("Mendel's Monohybrid (3:1) & Dihybrid (9:3:3:1) Cross", "Sex determination in humans (XX/XY)"), "3-Mark Punnett Square Cross")
        ),
        "Social Science" to listOf(
            SslcChapterWeightage("History: Freedom Movement in Karnataka & India", "Social Science", 15, listOf("Advent of Europeans", "Kittur Rani Chennamma & Sangolli Rayanna", "Surapura Rebellion (Venkatappa Nayaka)", "Bedas of Halagali", "1857 Revolt Causes", "Non-Cooperation & Quit India"), "4-Mark Karnataka Resistance & 4-Mark 1857 Causes"),
            SslcChapterWeightage("Political Science & Sociology", "Social Science", 19, listOf("India's Foreign Policy (Panchasheel)", "UNO & Organs", "Untouchability Prevention (Article 17)", "Social Stratification"), "3-Mark Foreign Policy & 2-Mark Social Laws"),
            SslcChapterWeightage("Geography: Climate, Soils & Karnataka Resources", "Social Science", 22, listOf("Tropical Monsoon & Seasons", "Coffee Cultivation in Chikkamagaluru", "Iron Ore in Kudremukh & Sandur", "Water & Multi-purpose projects (KRS, Bhakra)"), "3-Mark Climate Reasons & 3-Mark Resource Distribution"),
            SslcChapterWeightage("Map Drawing & Location Marking", "Social Science", 4, listOf("82.5° E Longitude", "Bhadravathi VISL", "Mangaluru Port", "Kaiga Nuclear Plant", "KRS Dam", "Hampi", "Tuticorin"), "Guaranteed 4-Mark India Map Drawing with 4 Locations"),
            SslcChapterWeightage("Economics & Business Studies", "Social Science", 14, listOf("Rural Development (73rd Amendment)", "Panchayati Raj", "Types of Bank Accounts (Savings, Current, RD)", "Consumer Protection Act (COPRA 1986)"), "3-Mark Banking Types & 3-Mark COPRA Rights")
        )
    )

    val topGuaranteedDiagrams = listOf(
        "Science: Structure of Human Nephron (4 Marks)",
        "Science: Human Brain - Cerebrum, Cerebellum, Medulla (3-4 Marks)",
        "Science: Human Eye with ciliary muscles and retina (4 Marks)",
        "Science: Simple Electric Motor (Fleming's Left Hand Rule) (4 Marks)",
        "Science: Electrolysis of Water / Action of steam on metal (3 Marks)",
        "Science: Ray Diagram of Convex Lens when object is between F1 and 2F1 (3 Marks)",
        "Mathematics: Graphical representation of pair of linear equations (4 Marks)",
        "Mathematics: Construction of tangents to a circle from an external point (3 Marks)",
        "Mathematics: Less-than & More-than OGIVE curve for median (3 Marks)",
        "Social Science: Outline Map of India with 4 state/national landmarks (4 Marks)"
    )
}
