package com.example.data

import com.example.model.AboutPillar
import com.example.model.AboutPillarId
import com.example.model.AppLanguage
import com.example.model.FlagType
import com.example.model.InfoCardItem
import com.example.model.MaritimeCourse
import com.example.model.OrgMember
import com.example.model.OrgTier
import com.example.model.TimelineEvent

fun aboutPillarsFor(lang: AppLanguage): List<AboutPillar> = when (lang) {
    AppLanguage.EN -> listOf(
        AboutPillar(
            id = AboutPillarId.MISSION,
            title = "Mission",
            summary = "Form individuals with a maritime vocation and serve the nautical community.",
            cards = listOf(
                InfoCardItem("What we do", "We guide cadets and students with a calling for the sea to grow with academic discipline, strong values, and team spirit."),
                InfoCardItem("Who we serve", "Venezuelan nautical cadets and aspirants who dream of sailing, studying marine sciences, and serving their country from the maritime sector."),
                InfoCardItem("How we achieve it", "Through courses organized by nautical signal flags (Alfa, Bravo, Delta, Eco, and soon Foxtrot), training sessions, pre-term camps, and member gatherings."),
                InfoCardItem("Community service", "Training also means serving: we place what we learn at the service of the nautical community, sector institutions, and people who live by the sea."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VISION,
            title = "Vision",
            summary = "Be a benchmark of excellence, ethics, and camaraderie at sea.",
            cards = listOf(
                InfoCardItem("Excellence", "Our motto says it clearly: Seeking for Academic Excellence. We strive for every cadet to stand out through academic performance and readiness."),
                InfoCardItem("Ethics", "A benchmark at sea is built on honesty, responsibility, and integrity both inside the classroom and aboard ship."),
                InfoCardItem("Camaraderie", "Nobody sails alone. We foster an organization where friendship, mutual support, and respect across courses and cohorts are the norm."),
                InfoCardItem("Outreach", "Showcase Venezuelan cadets to the world with international presence and pride in our maritime heritage."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VALUES,
            title = "Values",
            summary = "Discipline, honor, teamwork, and respect for the sea.",
            cards = listOf(
                InfoCardItem("1 · Discipline", "Daily consistency that turns vocation into readiness: punctuality, order, and commitment to academic goals and the organization."),
                InfoCardItem("2 · Honor", "Acting with word, dignity, and belonging—proudly representing the organization, the university, and Venezuela."),
                InfoCardItem("3 · Teamwork", "On board, everyone depends on everyone. We learn to coordinate, listen, and do our part to bring the crew safely into port."),
                InfoCardItem("4 · Respect for the sea", "The sea offers opportunities, yet demands humility. We respect it by safeguarding safety, the marine environment, and all mariners."),
            ),
        ),
    )
    AppLanguage.FR -> listOf(
        AboutPillar(
            id = AboutPillarId.MISSION,
            title = "Mission",
            summary = "Former des personnes à vocation maritime et servir la communauté nautique.",
            cards = listOf(
                InfoCardItem("Ce que nous faisons", "Nous accompagnons les cadets et étudiants passionnés par la mer avec discipline académique, valeurs solides et esprit d'équipe."),
                InfoCardItem("Pour qui", "Pour les cadets nautiques vénézuéliens et les candidats rêvant de naviguer et de servir le secteur maritime."),
                InfoCardItem("Comment nous y parvenons", "Grâce aux cours organisés par pavillons nautiques (Alfa, Bravo, Delta, Eco, et bientôt Foxtrot), formations et rencontres."),
                InfoCardItem("Service à la communauté", "Former, c'est aussi servir la communauté nautique et les personnes qui vivent de la mer."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VISION,
            title = "Vision",
            summary = "Être une référence d'excellence, d'éthique et de camaraderie en mer.",
            cards = listOf(
                InfoCardItem("Excellence", "Seeking for Academic Excellence : chaque cadet se distingue par sa rigueur et sa préparation."),
                InfoCardItem("Éthique", "Honnêteté, responsabilité et cohérence en classe comme à bord."),
                InfoCardItem("Camaraderie", "Personne ne navigue seul : entraide et respect entre promotions."),
                InfoCardItem("Rayonnement", "Faire connaître les cadets vénézuéliens à l'international."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VALUES,
            title = "Valeurs",
            summary = "Discipline, honneur, travail d'équipe et respect de la mer.",
            cards = listOf(
                InfoCardItem("1 · Discipline", "Constance quotidienne, ponctualité, ordre et engagement académique."),
                InfoCardItem("2 · Honneur", "Parole, dignité et fierté de représenter l'université et le Venezuela."),
                InfoCardItem("3 · Travail d'équipe", "À bord, chacun dépend des autres pour arriver ensemble à bon port."),
                InfoCardItem("4 · Respect de la mer", "Humilité, sécurité en mer et protection du milieu marin."),
            ),
        ),
    )
    AppLanguage.ZH -> listOf(
        AboutPillar(
            id = AboutPillarId.MISSION,
            title = "使命 (Misión)",
            summary = "培养具有航海志向的人才，服务海事社群。",
            cards = listOf(
                InfoCardItem("我们的行动", "陪伴怀揣海洋梦想的学员成长，以学术纪律、坚定价值观和团队精神奠定基础。"),
                InfoCardItem("服务对象", "面向委内瑞拉航海学员及渴望投身海洋科学与海运事业的青年学子。"),
                InfoCardItem("实现方式", "通过国际信号旗编组的课程（Alfa、Bravo、Delta、Eco 与即将开放的 Foxtrot）、行前集训与训练活动。"),
                InfoCardItem("回馈社群", "培养亦是服务：将所学奉献给海事院校、行业机构与海洋从业者。"),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VISION,
            title = "愿景 (Visión)",
            summary = "成为海上卓越、伦理与同袍情谊的标杆。",
            cards = listOf(
                InfoCardItem("卓越", "正如座右铭 Seeking for Academic Excellence 所示，激励每位学员在学业与专业素养上精益求精。"),
                InfoCardItem("伦理", "无论在课堂还是甲板上，始终秉持诚信、责任感与言行一致。"),
                InfoCardItem("同袍情谊", "无人独自远航：跨届别互助共进、彼此尊重。"),
                InfoCardItem("国际视野", "向世界展现委内瑞拉航海学员的风采与海洋传统。"),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VALUES,
            title = "价值观 (Valores)",
            summary = "纪律、荣誉、团队协作与对海洋的敬畏。",
            cards = listOf(
                InfoCardItem("1 · 纪律", "日复一日将热忱化为实力：守时、秩序与对学业目标的坚守。"),
                InfoCardItem("2 · 荣誉", "言行有信、自重自爱，为组织、大学与国家争光。"),
                InfoCardItem("3 · 团队协作", "在船上每个人彼此依托，协同配合方能共同安全靠港。"),
                InfoCardItem("4 · 敬畏海洋", "海洋赐予机遇亦要求谦卑：守护航行安全与海洋生态。"),
            ),
        ),
    )
    AppLanguage.AR -> listOf(
        AboutPillar(
            id = AboutPillarId.MISSION,
            title = "الرسالة",
            summary = "إعداد أشخاص بشغف بحري وخدمة المجتمع البحري.",
            cards = listOf(
                InfoCardItem("ماذا نفعل", "نرافق الطلاب ذوي الشغف بالبحر لينموا بالانضباط الأكاديمي والقيم الراسخة وروح الفريق."),
                InfoCardItem("لمن", "لطلاب البحرية الفنزويليين والمتقدمين الحالمين بالإبحار وخدمة القطاع البحري."),
                InfoCardItem("كيف نحقق ذلك", "عبر الدورات المنظمة وفق أعلام الإشارات البحرية والأنشطة التدريبية والتجمعات."),
                InfoCardItem("خدمة المجتمع", "نضع ما نتعلمه في خدمة المجتمع البحري ومؤسساته والعاملين في البحر."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VISION,
            title = "الرؤية",
            summary = "أن نكون مرجعاً للتميز والأخلاق والزمالة في البحر.",
            cards = listOf(
                InfoCardItem("التميز", "شعارنا يعبّر عنا: السعي للتميز الأكاديمي وتفوق كل طالب في أدائه وإعداده."),
                InfoCardItem("الأخلاق", "الصدق والمسؤولية والنزاهة داخل القاعات وعلى متن السفن."),
                InfoCardItem("الزمالة", "لا أحد يبحر وحده؛ الدعم المتبادل والاحترام بين الأجيال أساسنا."),
                InfoCardItem("الحضور العالمي", "إبراز طلاب البحرية الفنزويليين عالمياً والاعتزاز بتراثنا البحري."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VALUES,
            title = "القيم",
            summary = "الانضباط والشرف والعمل الجماعي واحترام البحر.",
            cards = listOf(
                InfoCardItem("1 · الانضباط", "الالتزام اليومي والدقة والنظام في تحقيق الأهداف الأكاديمية."),
                InfoCardItem("2 · الشرف", "العمل بكرامة وصدق والاعتزاز بتمثيل الجامعة وفنزويلا."),
                InfoCardItem("3 · العمل الجماعي", "على متن السفينة يعتمد الجميع على بعضهم للوصول معاً إلى الميناء."),
                InfoCardItem("4 · احترام البحر", "الحفاظ على السلامة والبيئة البحرية وكل من يبحر."),
            ),
        ),
    )
    AppLanguage.ES -> listOf(
        AboutPillar(
            id = AboutPillarId.MISSION,
            title = "Misión",
            summary = "Formar personas con vocación marítima y servir a la comunidad náutica.",
            cards = listOf(
                InfoCardItem("Qué hacemos", "Acompañamos a cadetes y estudiantes con vocación por el mar para que se formen con disciplina académica, valores sólidos y espíritu de equipo."),
                InfoCardItem("Para quién", "Para cadetes náuticos venezolanos y para aspirantes que sueñan con navegar, estudiar ciencias del mar y servir a su país desde el sector marítimo."),
                InfoCardItem("Cómo lo logramos", "A través de cursos organizados por señales náuticas (Alfa, Bravo, Delta, Eco y pronto Foxtrot), actividades formativas, prevacacionales y encuentros con miembros de la organización."),
                InfoCardItem("Servicio a la comunidad", "Formar también es servir: ponemos lo aprendido al servicio de la comunidad náutica, de las instituciones del sector y de las personas que viven del mar."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VISION,
            title = "Visión",
            summary = "Ser una referencia de excelencia, ética y camaradería en el mar.",
            cards = listOf(
                InfoCardItem("Excelencia", "Nuestro lema lo dice: Seeking for Academic Excellence. Aspiramos a que cada cadete destaque por su rendimiento y su preparación."),
                InfoCardItem("Ética", "Una referencia en el mar se construye con honestidad, responsabilidad y coherencia dentro y fuera de las aulas y de los buques."),
                InfoCardItem("Camaradería", "Nadie navega solo. Queremos una organización donde la amistad, el apoyo mutuo y el respeto entre cursos y generaciones sean la regla."),
                InfoCardItem("Proyección", "Dar a conocer a los cadetes venezolanos ante el mundo, con presencia internacional y orgullo por nuestra tradición marítima."),
            ),
        ),
        AboutPillar(
            id = AboutPillarId.VALUES,
            title = "Valores",
            summary = "Disciplina, honor, trabajo en equipo y respeto por el mar.",
            cards = listOf(
                InfoCardItem("1 · Disciplina", "La constancia diaria que convierte la vocación en preparación: puntualidad, orden y compromiso con las metas académicas y con la organización."),
                InfoCardItem("2 · Honor", "Actuar con palabra, dignidad y sentido de pertenencia, representando con orgullo a la organización, a la universidad y a Venezuela."),
                InfoCardItem("3 · Trabajo en equipo", "A bordo todos dependen de todos. Aprendemos a coordinarnos, a escuchar y a cumplir cada quien su parte para llegar juntos a puerto."),
                InfoCardItem("4 · Respeto por el mar", "El mar da oportunidades, pero exige humildad. Lo respetamos cuidando la seguridad, el ambiente marino y a quienes navegan."),
            ),
        ),
    )
}

fun orgHistoryFor(lang: AppLanguage): List<TimelineEvent> = when (lang) {
    AppLanguage.EN -> listOf(
        TimelineEvent("Past", "Founding · 2019", "Maritime Team was founded in 2019 with a clear purpose: bringing together Venezuelan nautical cadets dedicated to academic excellence and team spirit."),
        TimelineEvent("Present", "Today", "Today the organization is structured across courses (Alfa, Bravo, Delta, and Eco), supports cadet formation, engages the nautical community, and shares its work worldwide."),
        TimelineEvent("Future", "Present & Future", "Looking ahead: launching the Foxtrot course, welcoming new generations of cadets, expanding training activities, and growing international outreach."),
    )
    AppLanguage.FR -> listOf(
        TimelineEvent("Passé", "Fondation · 2019", "Maritime Team naît en 2019 pour rassembler les cadets nautiques vénézuéliens unis par l'excellence académique et l'esprit d'équipe."),
        TimelineEvent("Présent", "Aujourd'hui", "L'organisation s'articule en cours (Alfa, Bravo, Delta et Eco), accompagne ses membres et rayonne auprès de la communauté maritime."),
        TimelineEvent("Futur", "Présent et avenir", "Ouvrir le cours Foxtrot, accueillir de nouvelles générations de cadets et élargir notre portée internationale."),
    )
    AppLanguage.ZH -> listOf(
        TimelineEvent("过去", "创立 · 2019", "Maritime Team 于 2019 年创立，旨在汇聚追求学术卓越与团队精神的委内瑞拉航海学员。"),
        TimelineEvent("现在", "当下发展", "如今组织按 Alfa、Bravo、Delta 和 Eco 课程编组运作，深耕学员培养并连结全球海事社群。"),
        TimelineEvent("未来", "迈向未来", "展望前方：开设 Foxtrot 课程，吸纳新一代学员，拓展训练项目并提升国际影响力。"),
    )
    AppLanguage.AR -> listOf(
        TimelineEvent("الماضي", "التأسيس · 2019", "تأسس فريق ماريتايم عام 2019 لجمع طلاب البحرية الفنزويليين الساعين للتميز الأكاديمي وروح الفريق."),
        TimelineEvent("الحاضر", "اليوم", "تتوزع المنظمة حالياً عبر دورات ألفا وبرافو ودلتا وإيكو، وتعمل على تأهيل أعضائها والتواصل مع المجتمع البحري."),
        TimelineEvent("المستقبل", "الحاضر والمستقبل", "إطلاق دورة فوكستروت واستقطاب أجيال جديدة وتوسيع الأنشطة والانتشار الدولي."),
    )
    AppLanguage.ES -> listOf(
        TimelineEvent("Pasado", "Fundación · 2019", "Maritime Team nace en 2019 con un propósito claro: reunir a cadetes náuticos venezolanos que quieren formarse con excelencia académica y espíritu de equipo."),
        TimelineEvent("Presente", "Presente", "Hoy la organización se distribuye por cursos (Alfa, Bravo, Delta y Eco), trabaja en la formación de sus miembros, se acerca a la comunidad náutica y se da a conocer al mundo a través de sus redes."),
        TimelineEvent("Futuro", "Presente y futuro", "Mirar hacia adelante: abrir el curso Foxtrot, sumar nuevas generaciones de cadetes, crecer en actividades y ampliar el alcance internacional de la organización."),
    )
}

fun galleryLabelsFor(lang: AppLanguage): List<String> = when (lang) {
    AppLanguage.EN -> listOf("Alternative crest", "Pre-term activities", "Facility courses", "Organization members", "Coming soon", "Coming soon")
    AppLanguage.FR -> listOf("Logo alternatif", "Activités pré-rentrée", "Cours en installations", "Membres de l'organisation", "Bientôt", "Bientôt")
    AppLanguage.ZH -> listOf("备用徽标", "假期前集训", "场馆实训课程", "组织成员风采", "敬请期待", "敬请期待")
    AppLanguage.AR -> listOf("الشعار البديل", "أنشطة ما قبل الفصل", "دورات ميدانية", "أعضاء المنظمة", "قريباً", "قريباً")
    AppLanguage.ES -> listOf("Logo alternativo", "Prevacacionales", "Cursos en instalaciones", "Miembros de la organización", "Próximamente", "Próximamente")
}

fun orgMembersFor(lang: AppLanguage): List<OrgMember> = when (lang) {
    AppLanguage.EN -> listOf(
        OrgMember("presidencia", "President", "Second Officer", "Full Name", null, "Academic background and founding contribution within Maritime Team.", "Leads the organization, represents it before the university, and coordinates the entire executive board.", OrgTier.TOP),
        OrgMember("vicepresidencia", "Vice President", "Rank", "Full Name", null, "Academic trajectory and strategic contributions to the organization.", "Supports the presidency and steps in whenever leadership delegation is needed.", OrgTier.TOP),
        OrgMember("comandante1", "First Commander", "Rank", "Full Name", "Term: Year – Year", "Command history and key milestones achieved for the cadet grouping.", "Commands the cadet grouping during their appointed term.", OrgTier.COMMANDER),
        OrgMember("comandante2", "Second Commander", "Rank", "Full Name", "Term: Year – Year", "Command history and key milestones achieved for the cadet grouping.", "Commands the cadet grouping during their appointed term.", OrgTier.COMMANDER),
        OrgMember("comandante3", "Third Commander", "Rank", "Full Name", "Term: Year – Year", "Command history and key milestones achieved for the cadet grouping.", "Commands the cadet grouping during their appointed term.", OrgTier.COMMANDER),
        OrgMember("coord-general", "General Coordinator", "Rank", "Full Name", null, "Leadership trajectory across coordination areas in the organization.", "Synchronizes work across all divisions and bridges the board with every nautical course.", OrgTier.COORDINATOR),
        OrgMember("coord-operaciones", "Operations Coordinator", "Rank", "Full Name", null, "Operational experience planning cadet events and campus exercises.", "Organizes activities, logistics, and field operations for the organization.", OrgTier.COORDINATOR),
        OrgMember("coord-formacion", "Integral Formation Coordinator", "Rank", "Full Name", null, "Trajectory mentoring cadets in discipline, athletics, and core maritime values.", "Drives personal development, sports, and values-based formation for cadets.", OrgTier.COORDINATOR),
        OrgMember("coord-social", "Social Media Coordinator", "Rank", "Full Name", null, "Communications and digital outreach trajectory inside Maritime Team.", "Manages social media channels and the organization's public image.", OrgTier.COORDINATOR),
        OrgMember("coord-academico", "Academic Coordinator", "Rank", "Full Name", null, "Academic mentoring record supporting maritime engineering cohorts.", "Boosts academic excellence with tutoring, study guides, and peer follow-up.", OrgTier.COORDINATOR),
    )
    AppLanguage.ES, AppLanguage.FR, AppLanguage.ZH, AppLanguage.AR -> {
        val sampleBioPrefix = when (lang) {
            AppLanguage.FR -> "Parcours académique et engagement au sein de Maritime Team."
            AppLanguage.ZH -> "成员在组织内的学术成长经历与核心贡献简介。"
            AppLanguage.AR -> "المسيرة الأكاديمية والمساهمة في تأسيس وتطوير المنظمة."
            else -> "Texto de ejemplo: aquí va la trayectoria académica de esta persona y cómo participó en la organización."
        }
        listOf(
            OrgMember("presidencia", "Presidente", "Segundo Oficial", "Nombre Apellido", null, sampleBioPrefix, "Dirige la organización, la representa ante la universidad y coordina a toda la directiva.", OrgTier.TOP),
            OrgMember("vicepresidencia", "Vicepresidente", "Rango", "Nombre Apellido", null, sampleBioPrefix, "Apoya a la presidencia y la sustituye cuando es necesario.", OrgTier.TOP),
            OrgMember("comandante1", "Primer Comandante", "Rango", "Nombre Apellido", "Periodo: año – año", sampleBioPrefix, "Dirige a la agrupación durante su periodo.", OrgTier.COMMANDER),
            OrgMember("comandante2", "Segundo Comandante", "Rango", "Nombre Apellido", "Periodo: año – año", sampleBioPrefix, "Dirige a la agrupación durante su periodo.", OrgTier.COMMANDER),
            OrgMember("comandante3", "Tercer Comandante", "Rango", "Nombre Apellido", "Periodo: año – año", sampleBioPrefix, "Dirige a la agrupación durante su periodo.", OrgTier.COMMANDER),
            OrgMember("coord-general", "Coordinador General", "Rango", "Nombre Apellido", null, sampleBioPrefix, "Coordina el trabajo de todas las áreas y enlaza a la directiva con los cursos.", OrgTier.COORDINATOR),
            OrgMember("coord-operaciones", "Coordinador de Operaciones", "Rango", "Nombre Apellido", null, sampleBioPrefix, "Organiza las actividades, la logística y las operaciones de la organización.", OrgTier.COORDINATOR),
            OrgMember("coord-formacion", "Coordinador de Formación Integral", "Rango", "Nombre Apellido", null, sampleBioPrefix, "Impulsa la formación personal, deportiva y en valores de los cadetes.", OrgTier.COORDINATOR),
            OrgMember("coord-social", "Coordinador de Social Media", "Rango", "Nombre Apellido", null, sampleBioPrefix, "Maneja las redes sociales y la imagen pública de la organización.", OrgTier.COORDINATOR),
            OrgMember("coord-academico", "Coordinador Académico", "Rango", "Nombre Apellido", null, sampleBioPrefix, "Apoya el rendimiento académico con asesorías, material y seguimiento.", OrgTier.COORDINATOR),
        )
    }
}

fun coursesFor(lang: AppLanguage): List<MaritimeCourse> = when (lang) {
    AppLanguage.EN -> listOf(
        MaritimeCourse(
            id = "alfa",
            flagType = FlagType.ALFA,
            flagLetter = "A",
            name = "Alfa",
            altName = "",
            flagDescription = "Alfa Flag: white and blue swallowtail",
            intro = "At sea, every letter has its own signal flag and code word. Alfa represents A in the international phonetic alphabet; its white-and-blue swallowtail flag also bears the name Alfa.",
            signalQuote = "I have a diver down; keep well clear at slow speed.",
            extraMeaning = "Alfa is the first letter of the alphabet—symbolizing the beginning and the very first step of every nautical cadet.",
            historyNote = "Here the cohort's motto, founding milestones, and academic goals are showcased.",
            trainingNote = "Discover how Alfa cadets train, join campus activities, and uphold maritime discipline.",
        ),
        MaritimeCourse(
            id = "bravo",
            flagType = FlagType.BRAVO,
            flagLetter = "B",
            name = "Bravo",
            altName = "",
            flagDescription = "Bravo Flag: solid red swallowtail",
            intro = "Bravo represents B in the international phonetic alphabet. Its solid red swallowtail flag stands out unmistakably at great distances.",
            signalQuote = "I am taking in, or discharging, or carrying dangerous goods.",
            extraMeaning = "Crimson red draws immediate attention from afar—a signal of vigilance that safeguards the entire crew.",
            historyNote = "Here the cohort's motto, heritage, and collective achievements are featured.",
            trainingNote = "Cadets develop safety awareness, seamanship drills, and collaborative leadership.",
        ),
        MaritimeCourse(
            id = "delta",
            flagType = FlagType.DELTA,
            flagLetter = "D",
            name = "Delta",
            altName = "",
            flagDescription = "Delta Flag: yellow, blue, and yellow horizontal bands",
            intro = "Delta is D in the international phonetic alphabet. Its flag carries three horizontal bands: yellow, blue, and yellow.",
            signalQuote = "Keep clear of me; I am maneuvering with difficulty.",
            extraMeaning = "Its message teaches prudence—giving vessels sea room and maneuvering safely with precision.",
            historyNote = "Here the Delta cohort's motto, identity, and projects are presented.",
            trainingNote = "Focused on navigation theory, seamanship workshops, and team coordination.",
        ),
        MaritimeCourse(
            id = "eco",
            flagType = FlagType.ECO,
            flagLetter = "E",
            name = "Eco",
            altName = " (Echo)",
            flagDescription = "Echo Flag: blue upper half, red lower half",
            intro = "Eco—Echo in English—is E in the international phonetic alphabet. Its flag is blue on the upper half and red on the lower half.",
            signalQuote = "I am altering my course to starboard.",
            extraMeaning = "It announces a change of heading: finding your bearings and steering a purposeful course defines life at sea.",
            historyNote = "Here the Eco cohort's motto, purpose, and milestones are shared.",
            trainingNote = "Dedicated to charting direction, peer mentoring, and marine engineering excellence.",
        ),
        MaritimeCourse(
            id = "foxtrot",
            flagType = FlagType.FOXTROT,
            flagLetter = "F",
            name = "Foxtrot",
            altName = "",
            flagDescription = "Foxtrot Flag: white field with red diamond",
            intro = "Foxtrot is F in the international phonetic alphabet. Its flag displays a red diamond centered on a white field.",
            signalQuote = "I am disabled; communicate with me.",
            extraMeaning = "It signals connection and communication. This upcoming course will open soon for new cohorts.",
            historyNote = "Upcoming course reserved for future cadet cohorts of Maritime Team.",
            trainingNote = "Curriculum, cohort crest, and activities will be announced soon.",
            comingSoon = true,
        ),
    )
    else -> listOf(
        MaritimeCourse(
            id = "alfa",
            flagType = FlagType.ALFA,
            flagLetter = "A",
            name = "Alfa",
            altName = "",
            flagDescription = "Bandera Alfa: blanca y azul, de dos puntas",
            intro = "En el mar cada letra tiene su bandera y su palabra clave. Alfa es la A del alfabeto fonético internacional, y su bandera, mitad blanca y mitad azul con dos puntas, también se llama Alfa.",
            signalQuote = "Tengo un buzo sumergido; manténgase bien alejado de mí y a poca velocidad.",
            extraMeaning = "Alfa es la primera letra del alfabeto: por eso también simboliza el comienzo, el primer paso de todo cadete.",
            historyNote = "Aquí se presenta la historia, el lema y el propósito del Curso Alfa dentro de Maritime Team.",
            trainingNote = "Cómo se forman sus cadetes, qué actividades académicas y náuticas realizan y qué los distingue.",
        ),
        MaritimeCourse(
            id = "bravo",
            flagType = FlagType.BRAVO,
            flagLetter = "B",
            name = "Bravo",
            altName = "",
            flagDescription = "Bandera Bravo: roja, de dos puntas",
            intro = "Bravo es la B del alfabeto fonético internacional. Su bandera es roja, con dos puntas, y se distingue desde muy lejos.",
            signalQuote = "Estoy cargando, descargando o transportando mercancías peligrosas.",
            extraMeaning = "El rojo llama la atención a gran distancia: es una bandera de precaución que protege a toda la tripulación.",
            historyNote = "Aquí se presenta la historia, el lema y el propósito del Curso Bravo dentro de Maritime Team.",
            trainingNote = "Cómo se forman sus cadetes, qué actividades realizan en seguridad marítima y qué los distingue.",
        ),
        MaritimeCourse(
            id = "delta",
            flagType = FlagType.DELTA,
            flagLetter = "D",
            name = "Delta",
            altName = "",
            flagDescription = "Bandera Delta: amarilla, azul, amarilla",
            intro = "Delta es la D del alfabeto fonético internacional. Su bandera lleva tres franjas horizontales: amarilla, azul y amarilla.",
            signalQuote = "Manténgase alejado de mí; estoy maniobrando con dificultad.",
            extraMeaning = "Su mensaje es de prudencia: mantener la distancia y dar espacio para maniobrar con seguridad.",
            historyNote = "Aquí se presenta la historia, el lema y el propósito del Curso Delta dentro de Maritime Team.",
            trainingNote = "Cómo se forman sus cadetes, sus talleres de navegación y trabajo coordinado en cubierta.",
        ),
        MaritimeCourse(
            id = "eco",
            flagType = FlagType.ECO,
            flagLetter = "E",
            name = "Eco",
            altName = " (Echo)",
            flagDescription = "Bandera Echo: azul arriba, roja abajo",
            intro = "Eco, en inglés Echo, es la E del alfabeto fonético internacional. Su bandera es azul en la mitad superior y roja en la inferior.",
            signalQuote = "Estoy cambiando mi rumbo a estribor.",
            extraMeaning = "Avisa un cambio de dirección: orientarse y decidir el rumbo es parte esencial de la vida en el mar.",
            historyNote = "Aquí se presenta la historia, el lema y el propósito del Curso Eco dentro de Maritime Team.",
            trainingNote = "Cómo se forman sus cadetes, mentoría entre pares y excelencia en ingeniería marítima.",
        ),
        MaritimeCourse(
            id = "foxtrot",
            flagType = FlagType.FOXTROT,
            flagLetter = "F",
            name = "Foxtrot",
            altName = "",
            flagDescription = "Bandera Foxtrot: blanca con rombo rojo",
            intro = "Foxtrot es la F del alfabeto fonético internacional. Su bandera es blanca con un rombo rojo en el centro.",
            signalQuote = "Estoy incapacitado; comuníquese conmigo.",
            extraMeaning = "Es la señal de pedir contacto y comunicación. Este curso estará disponible próximamente.",
            historyNote = "Curso próximo a aperturarse para nuevas generaciones de cadetes de Maritime Team.",
            trainingNote = "Próximamente se anunciará la cohorte, actividades formativas y calendario de ingreso.",
            comingSoon = true,
        ),
    )
}
