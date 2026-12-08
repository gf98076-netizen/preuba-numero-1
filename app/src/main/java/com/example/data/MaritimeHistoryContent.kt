package com.example.data

import com.example.model.AppLanguage
import com.example.model.HistoryEra
import com.example.model.InfoCardItem
import com.example.model.TimelineEvent

fun historyHighlightsFor(lang: AppLanguage): List<InfoCardItem> = when (lang) {
    AppLanguage.EN -> listOf(
        InfoCardItem(
            "Sea, lake, and river",
            "Venezuela faces the Caribbean and the Atlantic, holds Lake Maracaibo—the largest lake by surface area in South America—and the mighty Orinoco River as a vital navigation highway.",
        ),
        InfoCardItem(
            "Dates to remember",
            "July 24, Navy Day. June 21, Merchant Marine Day. August 10, 1946, founding of the Nautical School of Venezuela.",
        ),
    )
    AppLanguage.FR -> listOf(
        InfoCardItem(
            "Mer, lac et fleuve",
            "Le Venezuela s'ouvre sur les Caraïbes et l'Atlantique, abrite le lac Maracaibo, plus grand lac d'Amérique du Sud, et le grand fleuve Orénoque.",
        ),
        InfoCardItem(
            "Dates clés",
            "24 juillet : Journée de la Marine. 21 juin : Journée de la Marine marchande. 10 août 1946 : création de l'École nautique du Venezuela.",
        ),
    )
    AppLanguage.ZH -> listOf(
        InfoCardItem(
            "海洋、湖泊与大河",
            "委内瑞拉面向加勒比海与大西洋，拥有南美洲面积最大的马拉开波湖，以及作为重要航运干线的奥里诺科河。",
        ),
        InfoCardItem(
            "重要纪念日",
            "7 月 24 日：海军节；6 月 21 日：商船海员节；1946 年 8 月 10 日：委内瑞拉航海学校创立。",
        ),
    )
    AppLanguage.AR -> listOf(
        InfoCardItem(
            "بحر وبحيرة ونهر",
            "تطل فنزويلا على الكاريبي والأطلسي وتضم بحيرة ماراكايبو الكبرى ونهر أورينوكو كممر ملاحي رئيسي.",
        ),
        InfoCardItem(
            "تواريخ للذكرى",
            "24 يوليو يوم البحرية، 21 يونيو يوم البحرية التجارية، 10 أغسطس 1946 تأسيس المدرسة البحرية الفنزويلية.",
        ),
    )
    AppLanguage.ES -> listOf(
        InfoCardItem(
            "Mar, lago y río",
            "Venezuela mira al Caribe y al Atlántico, tiene el Lago de Maracaibo, el mayor lago de Suramérica por superficie, y el gran río Orinoco como vía de navegación.",
        ),
        InfoCardItem(
            "Fechas para recordar",
            "24 de julio, Día de la Armada. 21 de junio, Día de la Marina Mercante. 10 de agosto de 1946, creación de la Escuela Náutica de Venezuela.",
        ),
    )
}

fun historyErasFor(lang: AppLanguage): List<HistoryEra> = when (lang) {
    AppLanguage.EN -> listOf(
        HistoryEra(
            id = "era-1",
            title = "The earliest navigators",
            events = listOf(
                TimelineEvent("Before 1498", "Peoples of the water", "Long before European arrival, indigenous peoples across Venezuelan territory navigated coasts, rivers, and the lake in canoes and pirogues. The Guaiqueríes on Margarita Island and the eastern coast were master fishermen and pearl divers."),
                TimelineEvent("Before 1499", "Stilt houses on the lake", "On Lake Maracaibo, the Añú (Paraujanos) built villages on stilt houses (palafitos)—a waterborne way of life that would inspire the name of the entire nation."),
            ),
        ),
        HistoryEra(
            id = "era-2",
            title = "Discovery and colonial era",
            events = listOf(
                TimelineEvent("1498", "Columbus in the Gulf of Paria", "On his third voyage, Christopher Columbus sailed along the coasts of Paria in eastern Venezuela—the first documented European contact with South America's mainland, which he called Tierra de Gracia."),
                TimelineEvent("1499", "Ojeda, Vespucci, and the name Venezuela", "Alonso de Ojeda, with Juan de la Cosa and Amerigo Vespucci, explored the coast to Lake Maracaibo. Seeing villages on stilts reminded them of Venice, inspiring the name Venezuela ('Little Venice')."),
                TimelineEvent("1500 – 1541", "The pearls of Cubagua", "Pearl oyster beds on Cubagua Island drew sailors and settlers, giving rise to Nueva Cádiz—considered South America's first Spanish city before an earthquake and tsunami ruined it in 1541."),
                TimelineEvent("c. 1577", "La Guaira, gateway to Caracas", "La Guaira port became the primary maritime outlet for the Caracas province, handling cacao, cargo, and dispatches while its coastal forts defended against corsairs and pirates."),
                TimelineEvent("1728 – 1785", "Guipuzcoana Company of Caracas", "This Basque trading company held royal shipping privileges between Venezuela and Spain, sailing cacao-laden ships from La Guaira and Puerto Cabello and shaping port life for decades."),
            ),
        ),
        HistoryEra(
            id = "era-3",
            title = "Independence and the Navy",
            events = listOf(
                TimelineEvent("1810", "Public Nautical School in La Guaira", "In September 1810, the Supreme Junta of Caracas founded a Public Nautical School in La Guaira with a three-year curriculum—the earliest recognized root of Venezuelan nautical education."),
                TimelineEvent("1811", "First classes and first master", "Classes opened in 1811 with few instructors; its first master was marine pilot Vicente Parrado. Today the Caribbean Maritime University traces its lineage to this moment."),
                TimelineEvent("1816", "Luis Brión and the patriot fleet", "Admiral Luis Brión placed his squadron at Simón Bolívar's service from Les Cayes, Haiti, clashing with Spanish ships off Los Frailes near Margarita to open the liberating expedition."),
                TimelineEvent("1823", "Naval Battle of Lake Maracaibo", "On July 24, 1823, Admiral José Prudencio Padilla defeated the Spanish fleet on the lake, sealing western independence—commemorated today as Venezuelan Navy Day."),
            ),
        ),
        HistoryEra(
            id = "era-4",
            title = "Republic and 19th century",
            events = listOf(
                TimelineEvent("1873 – 1876", "Modernizing the naval force", "Under Guzmán Blanco, plans launched to modernize the Navy with steamships, upgrade naval bases in Puerto Cabello, Maracaibo, and Ciudad Bolívar, build lighthouses and port captaincies, and establish a nautical school."),
                TimelineEvent("1902 – 1903", "Naval blockade of the coasts", "In late 1902, European warships blockaded Venezuelan ports over debt claims until the 1903 Washington Protocols, marking a defining chapter in defending maritime sovereignty."),
            ),
        ),
        HistoryEra(
            id = "era-5",
            title = "Oil and the 20th century",
            events = listOf(
                TimelineEvent("1914 – 1922", "Oil beneath the lake", "Oil discoveries around Lake Maracaibo—confirmed by the Barroso 2 gusher in 1922—transformed Venezuela into a major exporter, bringing tankers, terminals, and bustling maritime activity."),
                TimelineEvent("1942", "The Caribbean in wartime", "During World War II, German U-boats entered the Caribbean in Operation Neuland and attacked tankers near Venezuelan shores, turning maritime navigation into a vital national security concern."),
                TimelineEvent("1946", "Nautical School of Venezuela", "On August 10, 1946, the Nautical School of Venezuela was created independently of the Navy to train Merchant Marine officers, opening in Macuto that same year."),
                TimelineEvent("1958", "First Merchant Marine Officers Convention", "On June 21, 1958, Caracas hosted the first National Convention of Merchant Marine Officers—establishing today's Merchant Marine Day in Venezuela."),
                TimelineEvent("1962", "Bridge over Lake Maracaibo", "Inauguration of the General Rafael Urdaneta Bridge, an engineering landmark linking both shores of the lake while preserving clear navigation height for vessels."),
                TimelineEvent("1966", "Officers College Regulations", "In August 1966, the Official Gazette published the first bylaws of the College of Merchant Marine Officers, formalizing the profession across the country."),
            ),
        ),
        HistoryEra(
            id = "era-6",
            title = "21st century",
            events = listOf(
                TimelineEvent("2000", "Caribbean Maritime University (UMC) founded", "On July 7, 2000, the historic Nautical School and University Institute became the National Experimental Maritime University of the Caribbean—Venezuela's sole university training marine engineers."),
                TimelineEvent("2001 – 2002", "Modern maritime legislation", "A new Law on Merchant Marines and Related Activities modernized the legal framework alongside the creation of INEA, the national aquatic spaces authority."),
                TimelineEvent("2019", "Maritime Team is born", "A group of Venezuelan nautical cadets founded Maritime Team to grow together, pursue academic excellence, and represent Venezuela at sea through International Code of Signals courses."),
            ),
        ),
    )
    else -> listOf(
        HistoryEra(
            id = "era-1",
            title = "Los primeros navegantes",
            events = listOf(
                TimelineEvent("Antes de 1498", "Pueblos del agua", "Mucho antes de la llegada de los europeos, los pueblos indígenas del actual territorio venezolano ya surcaban costas, ríos y el lago en canoas y piraguas. Los guaiqueríes, en la isla de Margarita y la costa oriental, eran expertos pescadores y buscadores de perlas."),
                TimelineEvent("Antes de 1499", "Casas sobre el lago", "En el Lago de Maracaibo, los añú o paraujanos levantaron viviendas sobre palafitos: una forma de vida pensada para el agua que, con el tiempo, daría nombre a todo un país."),
            ),
        ),
        HistoryEra(
            id = "era-2",
            title = "Descubrimiento y colonia",
            events = listOf(
                TimelineEvent("1498", "Colón en el Golfo de Paria", "En su tercer viaje, Cristóbal Colón recorrió las costas de Paria, en el oriente venezolano. Es el primer contacto europeo documentado con la tierra firme de Suramérica, a la que llamó Tierra de Gracia."),
                TimelineEvent("1499", "Ojeda, Vespucio y el nombre de Venezuela", "Alonso de Ojeda, junto a Juan de la Cosa y Américo Vespucio, exploró la costa y llegó al Lago de Maracaibo. Según la tradición, los poblados sobre palafitos les recordaron a Venecia y de ahí surgió el nombre de Venezuela, la pequeña Venecia."),
                TimelineEvent("1500 – 1541", "Las perlas de Cubagua", "La explotación de ostras perleras en la isla de Cubagua atrajo a navegantes y colonos. Allí surgió Nueva Cádiz, considerada la primera ciudad española de Suramérica, que fue arruinada por un terremoto y un maremoto en 1541."),
                TimelineEvent("Hacia 1577", "La Guaira, puerta de Caracas", "El puerto de La Guaira se convirtió en la principal salida al mar de la provincia de Caracas. Por sus muelles pasaban el cacao, las mercancías y las noticias, y su fortificación protegía la costa de corsarios y piratas."),
                TimelineEvent("1728 – 1785", "Compañía Guipuzcoana de Caracas", "Esta compañía comercial vasca tuvo el privilegio de comerciar por mar con la provincia de Venezuela. Sus buques salían de La Guaira y Puerto Cabello cargados de cacao hacia España, y marcaron la economía y la vida portuaria durante décadas."),
            ),
        ),
        HistoryEra(
            id = "era-3",
            title = "Independencia y Armada",
            events = listOf(
                TimelineEvent("1810", "Escuela Pública de Náutica en La Guaira", "En septiembre de 1810, la Junta Suprema de Caracas creó una Escuela Pública de Náutica en La Guaira, con un plan de estudios de tres años. Es el origen más antiguo reconocido de la educación náutica venezolana."),
                TimelineEvent("1811", "Primeras clases y primer maestro", "La escuela inició sus clases en 1811, con muy pocos profesores. El primer maestro fue el piloto de marina Vicente Parrado. Hoy la Universidad Marítima del Caribe considera ese momento el inicio de su historia."),
                TimelineEvent("1816", "Luis Brión y la flota patriota", "El almirante Luis Brión puso su escuadra al servicio de Simón Bolívar desde Los Cayos, en Haití. Ese año, la flota patriota se enfrentó a la española en Los Frailes, cerca de Margarita, y abrió el camino de la expedición libertadora."),
                TimelineEvent("1823", "Batalla Naval del Lago de Maracaibo", "El 24 de julio de 1823, el almirante José Prudencio Padilla venció a la escuadra española en el lago y selló la independencia en el occidente del país. Por eso el 24 de julio se celebra el Día de la Armada."),
            ),
        ),
        HistoryEra(
            id = "era-4",
            title = "La república y el siglo XIX",
            events = listOf(
                TimelineEvent("1873 – 1876", "Modernizar la fuerza naval", "Durante el gobierno de Guzmán Blanco se propuso renovar la Armada con buques de vapor, mejorar los apostaderos de Puerto Cabello, Maracaibo y Ciudad Bolívar, construir faros y capitanías de puerto y crear una escuela náutica."),
                TimelineEvent("1902 – 1903", "Bloqueo de las costas", "A fines de 1902, buques de guerra de varias potencias europeas bloquearon puertos venezolanos para exigir el pago de deudas. El conflicto terminó con los protocolos de Washington en 1903 y quedó como un episodio clave de la defensa de la soberanía en el mar."),
            ),
        ),
        HistoryEra(
            id = "era-5",
            title = "Petróleo y siglo XX",
            events = listOf(
                TimelineEvent("1914 – 1922", "El petróleo del lago", "El hallazgo y la explotación del petróleo en la cuenca del Lago de Maracaibo, que se afirmó con el reventón del pozo Barroso 2 en 1922, convirtieron al país en gran exportador. Surgieron tanqueros, muelles y una nueva vida marítima en el occidente."),
                TimelineEvent("1942", "El Caribe en la guerra", "Durante la Segunda Guerra Mundial, submarinos alemanes llegaron al Caribe en la Operación Neuland y atacaron buques cisterna cerca de las costas de Venezuela, país clave por su petróleo. La navegación en el mar venezolano se volvió una cuestión de seguridad nacional."),
                TimelineEvent("1946", "Nace la Escuela Náutica de Venezuela", "El 10 de agosto de 1946 se creó la Escuela Náutica de Venezuela, independiente de la Marina de Guerra, para formar oficiales de la Marina Mercante. Comenzó a funcionar en Macuto ese mismo año. Su historia continúa en la sección dedicada a la Universidad Marítima del Caribe."),
                TimelineEvent("1958", "Primera Convención de Oficiales de la Marina Mercante", "El 21 de junio de 1958 se celebró en Caracas la primera Convención Nacional de Oficiales de la Marina Mercante. De ahí viene la fecha en que hoy se celebra el Día de la Marina Mercante en Venezuela."),
                TimelineEvent("1962", "Puente sobre el Lago de Maracaibo", "Se inauguró el puente General Rafael Urdaneta, una de las grandes obras de ingeniería del país, construido para unir ambas orillas del lago sin interrumpir la navegación de los buques que lo recorren."),
                TimelineEvent("1966", "Reglamento del Colegio de Oficiales", "En agosto de 1966 se publicó en Gaceta Oficial el primer reglamento del Colegio de Oficiales de la Marina Mercante, que ordenó el ejercicio de la profesión de marino mercante en el país."),
            ),
        ),
        HistoryEra(
            id = "era-6",
            title = "Siglo XXI",
            events = listOf(
                TimelineEvent("2000", "Nace la Universidad Marítima del Caribe", "El 7 de julio de 2000, la antigua Escuela Náutica y el Instituto Universitario de Marina Mercante se transformaron en la Universidad Nacional Experimental Marítima del Caribe, hoy la única universidad del país que forma ingenieros marítimos."),
                TimelineEvent("2001 – 2002", "Nueva legislación marítima", "Se renovó el marco legal del sector con una nueva ley de marinas y actividades conexas y se creó el Instituto Nacional de los Espacios Acuáticos (INEA), organismo que regula la navegación y los espacios acuáticos del país."),
                TimelineEvent("2019", "Nace Maritime Team", "Un grupo de cadetes náuticos venezolanos funda Maritime Team con la idea de crecer juntos, estudiar con excelencia y representar a Venezuela en el mar. Hoy la organización se divide en cursos identificados con banderas del Código Internacional de Señales."),
            ),
        ),
    )
}

fun umcInfoCardsFor(lang: AppLanguage): List<InfoCardItem> = when (lang) {
    AppLanguage.EN -> listOf(
        InfoCardItem("Unique in the nation", "It is the only Venezuelan university that trains maritime engineers, graduating officers for the Merchant Marine."),
        InfoCardItem("Main campus", "Avenida El Ejército, Catia La Mar, La Guaira State (formerly Vargas), just minutes from Maiquetía International Airport."),
        InfoCardItem("Historic campuses", "La Guaira (1810 – 1811), Macuto (1946 – 1955), and Catia La Mar (since 1955)."),
        InfoCardItem("Degree programs", "Maritime Engineering—with majors in Operations and Marine Installations—alongside Environmental Engineering and Informatics."),
    )
    else -> listOf(
        InfoCardItem("Única en el país", "Es la única universidad venezolana que forma ingenieros marítimos, quienes egresan para ejercer como oficiales de la Marina Mercante."),
        InfoCardItem("Sede principal", "Avenida El Ejército, Catia La Mar, estado La Guaira (antes Vargas), a pocos minutos del aeropuerto internacional de Maiquetía."),
        InfoCardItem("Sedes a lo largo de su historia", "La Guaira (1810 – 1811), Macuto (1946 – 1955) y Catia La Mar (desde 1955)."),
        InfoCardItem("Carreras", "Ingeniería marítima, con menciones como Operaciones e Instalaciones Marinas, además de ingeniería ambiental e informática."),
    )
}

fun umcTimelineFor(lang: AppLanguage): List<TimelineEvent> = when (lang) {
    AppLanguage.EN -> listOf(
        TimelineEvent("Sept. 1810", "Public Nautical School", "The Supreme Junta of Caracas establishes the nation's first nautical school in La Guaira with a three-year plan."),
        TimelineEvent("1811", "First classes", "Instruction begins with two teachers. The first master is marine pilot Vicente Parrado, marking the university's founding heritage."),
        TimelineEvent("Aug 10, 1946", "Nautical School of Venezuela", "A government decree establishes the Nautical School of Venezuela separately from the Navy, opening classes November 4 in Macuto."),
        TimelineEvent("Jul 28, 1951", "Cornerstone in Catia La Mar", "The first stone is laid for dedicated higher-education facilities along Avenida El Ejército in Catia La Mar."),
        TimelineEvent("1955", "Move to Catia La Mar", "Between March and April 1955, the school relocates from Macuto to its permanent campus in Catia La Mar."),
        TimelineEvent("1970 – 1973", "Graduate Merchant Marine Studies", "Establishment of the Graduate School of Merchant Marine Studies."),
        TimelineEvent("1982 – 1983", "University Institute of Merchant Marine", "Elevated to University Institute status, uniting undergraduate nautical studies and graduate programs."),
        TimelineEvent("Jul 7, 2000", "National Experimental Maritime University of the Caribbean", "Reaches full national experimental university status dedicated to educating maritime engineers."),
    )
    else -> listOf(
        TimelineEvent("Sept. 1810", "Escuela Pública de Náutica", "La Junta Suprema de Caracas crea en La Guaira la primera escuela de náutica del país, con un plan de tres años."),
        TimelineEvent("1811", "Primeras clases", "Comienzan las clases con dos profesores. El primer maestro es el piloto de marina Vicente Parrado. La universidad cuenta su historia desde entonces."),
        TimelineEvent("10 ago. 1946", "Escuela Náutica de Venezuela", "Un decreto de la Junta Revolucionaria de Gobierno crea la Escuela Náutica de Venezuela, separada de la Marina de Guerra. Inicia clases el 4 de noviembre en Macuto, en el litoral central."),
        TimelineEvent("28 jul. 1951", "Primera piedra en Catia La Mar", "Se coloca la primera piedra de las nuevas instalaciones, un conjunto de edificios pensados para la educación superior en la avenida El Ejército, en Catia La Mar."),
        TimelineEvent("1955", "Traslado a Catia La Mar", "Entre marzo y abril de 1955 la escuela se muda de Macuto a su sede definitiva en Catia La Mar, donde sigue funcionando hoy."),
        TimelineEvent("1970 – 1973", "Estudios Superiores de Marina Mercante", "Se crea la Escuela de Estudios Superiores de la Marina Mercante, nivel de postgrado. Las fuentes señalan 1970 y 1973 según el documento que se consulte."),
        TimelineEvent("1982 – 1983", "Instituto Universitario de Marina Mercante", "La Escuela Náutica se eleva a Instituto Universitario, con la Escuela Náutica en pregrado y los estudios superiores en postgrado."),
        TimelineEvent("7 jul. 2000", "Universidad Nacional Experimental Marítima del Caribe", "La institución alcanza el rango de universidad nacional experimental y pasa a formar ingenieros marítimos."),
    )
}
