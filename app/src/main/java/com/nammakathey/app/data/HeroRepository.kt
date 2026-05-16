package com.nammakathey.app.data

import androidx.compose.ui.graphics.Color
import com.nammakathey.app.model.District
import com.nammakathey.app.model.Hero
import com.nammakathey.app.model.QuizQuestion
import com.nammakathey.app.model.UserProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HeroRepository(private val progressDao: ProgressDao) {
    val districts: List<District> = DistrictSeed.all
    val heroes: List<Hero> by lazy { HeroSeed.all }

    fun heroesForDistrict(districtId: String): List<Hero> = heroes.filter { it.districtId == districtId }
    fun heroById(heroId: String): Hero = heroes.first { it.id == heroId }
    fun districtById(districtId: String): District = districts.first { it.id == districtId }

    fun observeProgress(): Flow<UserProgress> = progressDao.observeAll().map { rows ->
        UserProgress(
            storiesCompleted = rows.count { it.completed },
            quizScore = rows.sumOf { it.bestScore },
            xp = rows.sumOf { it.xpEarned },
            badges = rows.mapNotNull { it.badge }.toSet()
        )
    }

    suspend fun completeHero(heroId: String, score: Int, badge: String) {
        progressDao.upsert(
            HeroProgressEntity(
                heroId = heroId,
                completed = true,
                bestScore = score,
                xpEarned = 80 + score * 20,
                badge = badge
            )
        )
    }
}

object DistrictSeed {
    val all = listOf(
        d("bengaluru_urban", "Bengaluru Urban", "ಬೆಂಗಳೂರು ನಗರ", 0xFF62CFF4, .55f, .72f),
        d("bengaluru_rural", "Bengaluru Rural", "ಬೆಂಗಳೂರು ಗ್ರಾಮಾಂತರ", 0xFF8CE99A, .50f, .67f),
        d("mysuru", "Mysuru", "ಮೈಸೂರು", 0xFFFFD166, .38f, .83f),
        d("mandya", "Mandya", "ಮಂಡ್ಯ", 0xFFFF9F1C, .43f, .76f),
        d("kodagu", "Kodagu", "ಕೊಡಗು", 0xFF7BDFF2, .29f, .88f),
        d("hassan", "Hassan", "ಹಾಸನ", 0xFFA0E7E5, .33f, .70f),
        d("chikkamagaluru", "Chikkamagaluru", "ಚಿಕ್ಕಮಗಳೂರು", 0xFFB5E48C, .27f, .60f),
        d("shivamogga", "Shivamogga", "ಶಿವಮೊಗ್ಗ", 0xFFFFADAD, .32f, .48f),
        d("tumakuru", "Tumakuru", "ತುಮಕೂರು", 0xFFCDB4DB, .47f, .61f),
        d("chitradurga", "Chitradurga", "ಚಿತ್ರದುರ್ಗ", 0xFFFFC6FF, .50f, .48f),
        d("davanagere", "Davanagere", "ದಾವಣಗೆರೆ", 0xFFFDFFB6, .43f, .43f),
        d("ballari", "Ballari", "ಬಳ್ಳಾರಿ", 0xFFCAFFBF, .58f, .38f),
        d("koppal", "Koppal", "ಕೊಪ್ಪಳ", 0xFF9BF6FF, .50f, .29f),
        d("vijayanagara", "Vijayanagara", "ವಿಜಯನಗರ", 0xFFFFE066, .55f, .32f),
        d("belagavi", "Belagavi", "ಬೆಳಗಾವಿ", 0xFF80ED99, .20f, .13f),
        d("dharwad", "Dharwad", "ಧಾರವಾಡ", 0xFF48CAE4, .29f, .22f),
        d("gadag", "Gadag", "ಗದಗ", 0xFFFFAFCC, .39f, .25f),
        d("haveri", "Haveri", "ಹಾವೇರಿ", 0xFFFFD6A5, .35f, .34f),
        d("uttara_kannada", "Uttara Kannada", "ಉತ್ತರ ಕನ್ನಡ", 0xFF90DBF4, .16f, .34f),
        d("udupi", "Udupi", "ಉಡುಪಿ", 0xFFA3C4F3, .15f, .55f),
        d("dakshina_kannada", "Dakshina Kannada", "ದಕ್ಷಿಣ ಕನ್ನಡ", 0xFFB9FBC0, .16f, .72f),
        d("chikkaballapura", "Chikkaballapura", "ಚಿಕ್ಕಬಳ್ಳಾಪುರ", 0xFFFFC8DD, .61f, .63f),
        d("kolar", "Kolar", "ಕೋಲಾರ", 0xFFFFB703, .65f, .72f),
        d("ramanagara", "Ramanagara", "ರಾಮನಗರ", 0xFF06D6A0, .47f, .80f),
        d("vijayapura", "Vijayapura", "ವಿಜಯಪುರ", 0xFFBDE0FE, .40f, .08f),
        d("bagalkote", "Bagalkote", "ಬಾಗಲಕೋಟೆ", 0xFFFB8500, .33f, .11f),
        d("kalaburagi", "Kalaburagi", "ಕಲಬುರಗಿ", 0xFFD0F4DE, .65f, .12f),
        d("bidar", "Bidar", "ಬೀದರ್", 0xFFFEC5BB, .78f, .05f),
        d("raichur", "Raichur", "ರಾಯಚೂರು", 0xFFE4C1F9, .62f, .24f),
        d("yadgir", "Yadgir", "ಯಾದಗಿರಿ", 0xFFFFF3B0, .69f, .18f),
        d("chamarajanagar", "Chamarajanagar", "ಚಾಮರಾಜನಗರ", 0xFF98F5E1, .43f, .93f)
    )

    private fun d(id: String, name: String, kn: String, color: Long, x: Float, y: Float) =
        District(id, name, kn, Color(color), x, y)
}

object HeroSeed {
    private val requested = mapOf(

        "bengaluru_urban" to listOf(
            "Kempe Gowda",
            "V.K. Gokak",
            "Umabai Kundapur"
        ),

        "bengaluru_rural" to listOf(
            "Magadi Kempegowda",
            "Kengal Hanumanthaiah",
            "G.P. Rajarathnam"
        ),

        "mysuru" to listOf(
            "Maharaja Chamaraja Wadiyar X",
            "Kuvempu",
            "Tagaduru Ramachandra Rao"
        ),

        "mandya" to listOf(
            "Sir M. Visvesvaraya",
            "B.M. Srikantaiah",
            "Saalumarada Thimmakka"
        ),

        "kodagu" to listOf(
            "Field Marshal K.M. Cariappa",
            "General K.S. Thimayya",
            "Panje Mangesh Rao"
        ),

        "hassan" to listOf(
            "Gorur Ramaswamy Iyengar",
            "P. Lankesh"
        ),

        "chikkamagaluru" to listOf(
            "Poornachandra Tejaswi",
            "Lakshmisa",
            "Baba Budan"
        ),

        "shivamogga" to listOf(
            "Kuvempu",
            "Keladi Chennamma",
            "Shantaveri Gopalagowda"
        ),

        "tumakuru" to listOf(
            "Sri Shivakumara Swamiji",
            "Gubbi Veeranna",
            "Bellary Raghava"
        ),

        "chitradurga" to listOf(
            "Onake Obavva",
            "Madakari Nayaka",
            "TaRaSu"
        ),

        "davanagere" to listOf(
            "G.S. Shivarudrappa",
            "T.R. Subba Rao",
            "Nittur Srinivasa Rau"
        ),

        "ballari" to listOf(
            "Tekur Subramanyam",
            "Mylara Mahadevappa",
            "Daroji Eeramma"
        ),

        "belagavi" to listOf(
            "Kittur Chennamma",
            "Sangolli Rayanna",
            "Betageri Krishna Sharma"
        ),

        "dharwad" to listOf(
            "Da Ra Bendre",
            "Gangubai Hangal",
            "N.S. Hardikar"
        ),

        "gadag" to listOf(
            "Kumaravyasa",
            "Huilgol Narayana Rao",
            "Panchakshari Gawai"
        ),

        "haveri" to listOf(
            "Mailara Mahadevappa",
            "Kanakadasa",
            "Sarvajna"
        ),

        "uttara_kannada" to listOf(
            "Dinakara Desai",
            "Ambigara Chowdaiah",
            "Karkala Madhava Rao"
        ),

        "udupi" to listOf(
            "Kota Shivaram Karanth",
            "Karnad Sadashiva Rao"
        ),

        "dakshina_kannada" to listOf(
            "Abbakkadevi",
            "Kayyara Kinhanna Rai",
            "Koti and Chennaya"
        ),

        "chikkaballapura" to listOf(
            "Sir M. Visvesvaraya",
            "V. Seetharamaiah",
            "M. Bhaktavatsalam"
        ),

        "kolar" to listOf(
            "D.V. Gundappa",
            "Masti Venkatesha Iyengar",
            "K. Chengalaraya Reddy"
        ),

        "ramanagara" to listOf(
            "Sri Balagangadharanatha Swamiji",
            "Kempe Gowda",
            "PuTiNa"
        ),

        "vijayapura" to listOf(
            "Kandagal Hanumantraya",
            "Hardekar Manjappa",
            "Poojya Shri Siddheshwar Swamiji"
        ),

        "bagalkote" to listOf(
            "Mudvedu Krishna Rao",
            "Ranna",
            "Halagali Bedas"
        ),

        "kalaburagi" to listOf(
            "Basavanna",
            "Poojya Sharanabasaveshwara",
            "Jayadevi Tayi Ligade"
        ),

        "bidar" to listOf(
            "Akka Mahadevi",
            "Bheemanna Khandre",
            "Chennabasavanna"
        ),

        "raichur" to listOf(
            "Pandit Taranath",
            "Joladarashi Doddangouda",
            "Shanta Devi Malwad"
        ),

        "yadgir" to listOf(
            "Raja Venkatappa Nayaka"
        ),

        "chamarajanagar" to listOf(
            "Siddalingaiah",
            "B. Rachaiah"
        )
    )

    val all: List<Hero> by lazy {
        requested.flatMap { (district, names) -> names.map { hero(district, it) } }
    }

    private fun hero(districtId: String, name: String): Hero {
        val id = name.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_') + "_" + districtId
        val district = DistrictSeed.all.first { it.id == districtId }
        val specialStory = specialStories[name]
        val birth = births[name] ?: "a period remembered in Karnataka's history"
        val birthplace = birthplaces[name] ?: district.name
        val awardsForHero = awards[name] ?: listOf("public respect and lasting remembrance")
        val story = specialStory ?: "$name was born in $birthplace, with records placing the birth around $birth. From early life, $name became connected with the people, language, art, learning, or public service of Karnataka. The work associated with $name helped communities remember the value of courage, knowledge, fairness, and responsibility."
            .plus(" Through contributions linked to ${district.name}, $name earned ${awardsForHero.joinToString()} and a place in Karnataka's shared memory. Young learners can remember this life as a reminder that every talent becomes powerful when it is used for society and the nation.")
        return Hero(
            id = id,
            districtId = districtId,
            name = name,
            kannadaName = kannadaNames[name] ?: name,
            imageUrl = imageFor(name),
            tagline = taglines[name] ?: "A Karnataka inspirer who served society with dedication.",
            kannadaTagline = "ಸಮಾಜಕ್ಕೆ ಸೇವೆ ಮಾಡಿದ ಕರ್ನಾಟಕದ ಪ್ರೇರಣಾದಾಯಕ ವ್ಯಕ್ತಿ.",
            birth = birth,
            death = deaths[name],
            birthplace = birthplace,
            achievements = achievements[name] ?: listOf("Inspired public service", "Strengthened Karnataka's cultural memory", "Encouraged learning and courage"),
            contributions = listOf("Community service", "Education and inspiration", "Karnataka heritage"),
            awards = awardsForHero,
            story = story,
            kannadaStory = kannadaStories[name] ?: "ಇವರು ಕರ್ನಾಟಕದ ಮಕ್ಕಳಿಗೆ ಧೈರ್ಯ, ಸೇವೆ ಮತ್ತು ಕಲಿಕೆಯ ಮಹತ್ವವನ್ನು ನೆನಪಿಸುವ ಪ್ರೇರಣಾದಾಯಕ ವ್ಯಕ್ತಿ. ಅವರ ಜೀವನವು ನಮ್ಮ ಪ್ರತಿಭೆಯನ್ನು ಸಮಾಜದ ಒಳ್ಳೆಯದಕ್ಕೆ ಬಳಸಬೇಕು ಎಂದು ಹೇಳುತ್ತದೆ.",
            quiz = quizFor(name, district.name)
        )
    }

    private fun imageFor(name: String): String {
        val file = imageFiles[name] ?: "${name.replace(" ", "_")}.jpg"
        return "https://commons.wikimedia.org/wiki/Special:FilePath/$file"
    }

    private fun quizFor(name: String, district: String) = listOf(
        QuizQuestion(
            question = "What can children learn from $name?",
            kannadaQuestion = "$name ಅವರಿಂದ ಮಕ್ಕಳು ಏನು ಕಲಿಯಬಹುದು?",
            options = listOf("Service and courage", "Ignoring school", "Giving up quickly", "Being unkind"),
            kannadaOptions = listOf("ಸೇವೆ ಮತ್ತು ಧೈರ್ಯ", "ಶಾಲೆಯನ್ನು ನಿರ್ಲಕ್ಷಿಸುವುದು", "ಬೇಗ ಕೈಬಿಡುವುದು", "ದಯೆಯಿಲ್ಲದಿರುವುದು"),
            answerIndex = 0,
            explanation = "$name's story celebrates courage, learning, and service.",
            kannadaExplanation = "ಅವರ ಕಥೆ ಧೈರ್ಯ, ಕಲಿಕೆ ಮತ್ತು ಸೇವೆಯನ್ನು ನೆನಪಿಸುತ್ತದೆ."
        ),
        QuizQuestion(
            question = "Which place is connected to this story?",
            kannadaQuestion = "ಈ ಕಥೆಗೆ ಯಾವ ಸ್ಥಳ ಸಂಬಂಧಿಸಿದೆ?",
            options = listOf(district, "Kerala", "Punjab", "Assam"),
            kannadaOptions = listOf(district, "ಕೇರಳ", "ಪಂಜಾಬ್", "ಅಸ್ಸಾಂ"),
            answerIndex = 0,
            explanation = "This hero card belongs to $district.",
            kannadaExplanation = "ಈ ಹೀರೋ ಕಾರ್ಡ್ $district ಜಿಲ್ಲೆಗೆ ಸೇರಿದೆ."
        ),
        QuizQuestion(
            question = "What is the best way to honor inspiring people?",
            kannadaQuestion = "ಪ್ರೇರಣಾದಾಯಕ ವ್ಯಕ್ತಿಗಳನ್ನು ಗೌರವಿಸುವ ಉತ್ತಮ ಮಾರ್ಗ ಯಾವುದು?",
            options = listOf("Learn and help others", "Forget their work", "Mock history", "Waste talent"),
            kannadaOptions = listOf("ಕಲಿ ಮತ್ತು ಇತರರಿಗೆ ಸಹಾಯಮಾಡಿ", "ಅವರ ಕೆಲಸ ಮರೆತುಬಿಡಿ", "ಇತಿಹಾಸವನ್ನು ಹಾಸ್ಯಮಾಡಿ", "ಪ್ರತಿಭೆಯನ್ನು ವ್ಯರ್ಥಮಾಡಿ"),
            answerIndex = 0,
            explanation = "We honor them by practicing their values.",
            kannadaExplanation = "ಅವರ ಮೌಲ್ಯಗಳನ್ನು ಅನುಸರಿಸುವುದೇ ನಿಜವಾದ ಗೌರವ."
        )
    )

    private val specialStories = mapOf(
        "Kempegowda" to "Kempegowda was born around 1510 in the Yelahanka region and grew up watching how markets, farms, tanks, and temples shaped daily life. He later founded Bengaluru and planned it as a city where traders, farmers, artisans, and families could grow together. He built markets, water tanks, temples, and protective watchtowers, showing children that good leaders think about tomorrow. Kempegowda passed away in 1569, but Bengaluru still remembers him as a visionary city builder.",
        "Sir M. Visvesvaraya" to "Sir Mokshagundam Visvesvaraya was born on 15 September 1861 in Muddenahalli village of Karnataka. He became one of India’s greatest engineers and helped modernize irrigation systems, dams, flood protection, and water management projects. As Diwan of Mysore, he encouraged education and industry, and he received the Bharat Ratna for his extraordinary service. He passed away on 14 April 1962 and remains a symbol of discipline, innovation, and service to the nation.",
        "Kuvempu" to "Kuppali Venkatappa Puttappa, lovingly known as Kuvempu, was born on 29 December 1904 near Hirekodige in the Malnad region. His early life among forests and hills shaped his love for nature, Kannada, and human dignity. Through poems, novels, and plays, he taught people to respect equality and dream of Vishwamanava, the universal human being. Kuvempu received the Jnanpith Award, Padma Vibhushan, and Karnataka Ratna, and after his death on 11 November 1994, he continued to inspire children to love Kannada with an open heart.",
        "Kittur Rani Chennamma" to "Kittur Rani Chennamma was born on 23 October 1778 in Kakati near Belagavi. From a young age, she learned courage, horse riding, and leadership, and later became the queen of Kittur. She resisted British control and became one of India’s earliest women freedom fighters. Rani Chennamma passed away on 21 February 1829, but her story still teaches children that justice needs brave voices.",
        "Sangolli Rayanna" to "Sangolli Rayanna was born on 15 August 1798 in the Belagavi region and grew up with deep loyalty to Kittur. After Kittur fell, he continued the freedom struggle by gathering support from villages and refusing to surrender his love for the land. His courage made him a folk hero of Karnataka. Rayanna was executed on 26 January 1831, but he is remembered as a symbol of sacrifice and fearless patriotism.",
        "Saalumarada Thimmakka" to "Saalumarada Thimmakka was born around 1910 in Karnataka and became famous for planting and nurturing long rows of banyan trees. Her early life was simple, but her care for nature made her work extraordinary. She received honors including the Padma Shri for her environmental service. Her life shows children that one person, with patience and love, can give shade, shelter birds, and inspire the world.",
        "C. V. Raman" to "Chandrasekhara Venkata Raman was born on 7 November 1888 in Tiruchirappalli and grew up with a powerful curiosity about light and sound. His scientific work led to the discovery of the Raman Effect, one of India’s proudest achievements in physics. He received the Nobel Prize in Physics and the Bharat Ratna. Raman passed away on 21 November 1970, but his life still tells children that careful questions can reveal the secrets of the universe.",
        "Harekala Hajabba" to "Harekala Hajabba was born on 17 October 1952 in Harekala near Mangaluru. Though he worked as a fruit seller and had a humble early life, he dreamed that children in his village should have a school. His determination helped bring education to many children, and he received the Padma Shri for this service. His story teaches young learners that a caring heart can build hope for an entire community."
    )

    private val kannadaStories = mapOf(
        "Kempegowda" to "ಬೆಂಗಳೂರು ನಗರವನ್ನು ಕನಸಿನಲ್ಲಿ ಕಂಡ ಕೆಂಪೇಗೌಡರು ವ್ಯಾಪಾರ, ನೀರು, ದೇವಾಲಯಗಳು ಮತ್ತು ಜನರ ಸುರಕ್ಷತೆಯನ್ನು ಯೋಚಿಸಿದರು. ಒಳ್ಳೆಯ ನಾಯಕರು ನಾಳೆಯನ್ನೂ ನೋಡುತ್ತಾರೆ ಎಂಬುದನ್ನು ಅವರ ಕಥೆ ಮಕ್ಕಳಿಗೆ ಕಲಿಸುತ್ತದೆ.",
        "Sir M. Visvesvaraya" to "ಸರ್ ಎಂ. ವಿಶ್ವೇಶ್ವರಯ್ಯರು ಭಾರತದ ಮಹಾನ್ ಇಂಜಿನಿಯರ್. ಶಿಸ್ತು, ವಿಜ್ಞಾನ ಮತ್ತು ಪರಿಶ್ರಮದಿಂದ ಜನರ ಬದುಕು ಬದಲಾಗಬಹುದು ಎಂದು ಅವರು ತೋರಿಸಿದರು.",
        "Kuvempu" to "ಕುವೆಂಪು ಕನ್ನಡ ಸಾಹಿತ್ಯಕ್ಕೆ ವಿಶಾಲವಾದ ಧ್ವನಿ ನೀಡಿದರು. ಪ್ರಕೃತಿ, ಸಮಾನತೆ ಮತ್ತು ವಿಶ್ವಮಾನವತೆಯನ್ನು ಅವರು ಹಾಡಿದರು.",
        "Kittur Rani Chennamma" to "ಕಿತ್ತೂರು ರಾಣಿ ಚೆನ್ನಮ್ಮ ಬ್ರಿಟಿಷರ ವಿರುದ್ಧ ಧೈರ್ಯದಿಂದ ನಿಂತರು. ನ್ಯಾಯಕ್ಕಾಗಿ ಧ್ವನಿ ಎತ್ತಿದ ಅವರ ಜೀವನ ಮಕ್ಕಳು ಹೆಮ್ಮೆಪಡುವ ಕಥೆ.",
        "Saalumarada Thimmakka" to "ಸಾಲುಮರದ ತಿಮ್ಮಕ್ಕ ಅನೇಕ ಆಲದ ಮರಗಳನ್ನು ಬೆಳೆಸಿ ಪ್ರಕೃತಿಯ ತಾಯಿ ಆದರು. ಒಂದು ಒಳ್ಳೆಯ ಕೆಲಸ ಜಗತ್ತಿಗೆ ನೆರಳು ನೀಡಬಹುದು ಎಂದು ಅವರು ತೋರಿಸಿದರು."
    )

    private val taglines = mapOf(
        "Kempegowda" to "Visionary founder of Bengaluru.",
        "Sir M. Visvesvaraya" to "Engineer, statesman, and builder of modern Mysore.",
        "Kuvempu" to "Poet of universal humanity and Kannada pride.",
        "Kittur Rani Chennamma" to "Fearless queen and early freedom fighter.",
        "Sangolli Rayanna" to "Brave warrior of Kittur's freedom struggle.",
        "C. V. Raman" to "Nobel-winning physicist who explored light.",
        "Saalumarada Thimmakka" to "Tree mother who made roads greener.",
        "Harekala Hajabba" to "Fruit seller who built hope through education."
    )

    private val births = mapOf(
        "Kempegowda" to "1510", "Sir M. Visvesvaraya" to "15 September 1861", "Kuvempu" to "29 December 1904",
        "Kittur Rani Chennamma" to "23 October 1778", "Sangolli Rayanna" to "15 August 1798", "C. V. Raman" to "7 November 1888",
        "Saalumarada Thimmakka" to "1910", "Harekala Hajabba" to "17 October 1952"
    )
    private val deaths = mapOf(
        "Kempegowda" to "1569", "Sir M. Visvesvaraya" to "14 April 1962", "Kuvempu" to "11 November 1994",
        "Kittur Rani Chennamma" to "21 February 1829", "Sangolli Rayanna" to "26 January 1831", "C. V. Raman" to "21 November 1970"
    )
    private val birthplaces = mapOf(
        "Kempegowda" to "Yelahanka region", "Sir M. Visvesvaraya" to "Muddenahalli", "Kuvempu" to "Hirekodige",
        "Kittur Rani Chennamma" to "Kakati", "C. V. Raman" to "Tiruchirappalli", "Harekala Hajabba" to "Harekala"
    )
    private val awards = mapOf(
        "Sir M. Visvesvaraya" to listOf("Bharat Ratna", "Knight Commander of the British Indian Empire"),
        "C. V. Raman" to listOf("Nobel Prize in Physics", "Bharat Ratna"),
        "Kuvempu" to listOf("Jnanpith Award", "Padma Vibhushan", "Karnataka Ratna"),
        "Saalumarada Thimmakka" to listOf("Padma Shri", "National Citizen Award"),
        "Harekala Hajabba" to listOf("Padma Shri")
    )
    private val achievements = mapOf(
        "Kempegowda" to listOf("Founded Bengaluru", "Planned markets and water tanks", "Built watchtowers"),
        "Sir M. Visvesvaraya" to listOf("Pioneering engineering work", "Diwan of Mysore", "Promoted education and industry"),
        "C. V. Raman" to listOf("Discovered Raman Effect", "Won Nobel Prize", "Advanced Indian science")
    )
    private val kannadaNames = mapOf(
        "Kempegowda" to "ಕೆಂಪೇಗೌಡ", "Sir M. Visvesvaraya" to "ಸರ್ ಎಂ. ವಿಶ್ವೇಶ್ವರಯ್ಯ", "Kuvempu" to "ಕುವೆಂಪು",
        "Kittur Rani Chennamma" to "ಕಿತ್ತೂರು ರಾಣಿ ಚೆನ್ನಮ್ಮ", "Sangolli Rayanna" to "ಸಂಗೊಳ್ಳಿ ರಾಯಣ್ಣ", "Saalumarada Thimmakka" to "ಸಾಲುಮರದ ತಿಮ್ಮಕ್ಕ"
    )
    private val imageFiles = mapOf(
        "Sir M. Visvesvaraya" to "Sir_M_Visvesvaraya.JPG",
        "C. V. Raman" to "Sir_CV_Raman.JPG",
        "Kuvempu" to "Kuvempu.jpg",
        "Kittur Rani Chennamma" to "Kittur_Rani_Chennamma.jpg",
        "Sangolli Rayanna" to "Sangolli_Rayanna.jpg",
        "Saalumarada Thimmakka" to "Saalumarada_Thimmakka.jpg",
        "Harekala Hajabba" to "Harekala_Hajabba.jpg"
    )
}
