package vista;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaBiblioteca extends JPanel {

    private final String[] nombreCartas = {
        "mamut","danzaFolklor","guachimontones","momia",
        "maya","charro","olmecas","danzaAzteca","diaMuertos","comida" };

    // === DESCRIPCIONES POR CARTA (MISMO ORDEN QUE nombreCartas[]) ===
    private final String[] descripcionCartas = {
        "Mamut\r\n"
        + "Historia, contexto y relevancia del Mamut de Catarina\r\n"
        + "Introducción\r\n"
        + "El llamado Mamut de Catarina es uno de los descubrimientos paleontológicos más emblemáticos de Jalisco y hoy constituye una pieza central del Museo Regional de Guadalajara (MRG). Su historia inicia con un hallazgo fortuito en 1962 y se extiende hasta su consolidación como un referente científico, cultural y museístico. El caso permite entender no sólo la megafauna que habitó el occidente de México durante el Pleistoceno, sino también la relación de la sociedad jalisciense con su patrimonio.\r\n"
        + "\r\n"
        + "1. Contexto geológico e histórico\r\n"
        + " El Pleistoceno en la región de Jalisco\r\n"
        + "Mamut Columbi\r\n"
        + "Bisonte\r\n"
        + "Perezoso gigante\r\n"
        + "Gonfoterio\r\n"
        + "Camello y caballo americanos\r\n"
        + "Jaguar, lobo, coyote y tigre dientes de sable\r\n"
        + "Las regiones lacustres de Zacoalco y Chapala resaltan por la abundancia de fósiles documentados.\r\n"
        + "\r\n"
        + "2. El hallazgo (1962): Una mañana que cambió la historia\r\n"
        + "El 11 de febrero de 1962, un grupo encabezado por Luis Larios Ocampo (escultor) y Diego Delgado (arquitecto) exploraba áreas donde se rumoraba la existencia de “huesos de gigantes”. En un pozo del potrero El Tule, cerca de Santa Catarina, se encontraron con una osamenta sorprendentemente íntegra: el mamut que más tarde se conocería como Mamut de Catarina.\r\n"
        + "\r\n"
        + "Este hallazgo generó un enorme interés social y mediático; al mismo tiempo, provocó el saqueo de otros pozos por personas que buscaban fósiles para comerciar.\r\n"
        + "\r\n"
        + "3. Intervención institucional y rescate\r\n"
        + "El Instituto Nacional de Antropología e Historia (INAH), alertado por el saqueo, envió al arqueólogo José Luis Lorenzo para evaluar la situación. Su diagnóstico fue claro:\r\n"
        + "Era necesario proteger la zona.\r\n"
        + "Debía completarse la extracción del mamut ya iniciado por Larios.\r\n"
        + "Se cerrarían los demás pozos abiertos ilegalmente.\r\n"
        + "Al finalizar el rescate, el INAH acordó que Luis Larios conservaría la osamenta temporalmente y realizaría su restauración.\r\n"
        + "\r\n"
        + "\r\n"
        + "4. Restauración y primera exhibición\r\n"
        + "Larios dedicó un año completo a consolidar y restaurar los huesos. Diseñó:\r\n"
        + "Una estructura metálica externa para sostener al animal.\r\n"
        + "Una réplica museográfica del entorno natural del mamut.\r\n"
        + "Una escultura en yeso representando la caza paleolítica.\r\n"
        + "El 7 de marzo de 1963, el mamut fue inaugurado en el Museo de Guadalajara (hoy MRG), convirtiéndose en una atracción central para la población, especialmente para niños.\r\n"
        + "\r\n"
        + "El Mamut de Catarina no es sólo un fósil exhibido; es un punto de convergencia entre ciencia, historia local y construcción de identidad. Desde su descubrimiento fortuito en 1962, pasando por procesos complejos de restauración y debates institucionales, hasta convertirse en un ícono del Museo Regional de Guadalajara, este mamut refleja cómo un hallazgo puede transformar la relación de una comunidad con su propio pasado.\r\n"
        + "Su historia demuestra que el patrimonio no sólo se conserva: también se narra, se discute, se restaura y se convierte en un símbolo cultural vivo.\r\n"
        + "\r\n"
        + "	\r\n"
        + "Datos curiosos del Mamut de Catarina\r\n"
        + "1. Fue encontrado por casualidad\r\n"
        + "El hallazgo de 1962 ocurrió mientras un escultor y un arquitecto exploraban un pozo donde la gente aseguraba haber visto “huesos gigantes”. No era una excavación científica formal: fue un descubrimiento accidental que desencadenó uno de los hallazgos paleontológicos más importantes de Jalisco.\r\n"
        + "\r\n"
        + "2. La comunidad comenzó a buscar más fósiles\r\n"
        + "Tras el descubrimiento, habitantes de la zona empezaron a abrir pozos para encontrar más huesos y venderlos. Esto obligó al INAH a intervenir para evitar el saqueo.\r\n"
        + "\r\n"
        + "3. Su primer montaje fue hecho por un escultor, no por un paleontólogo\r\n"
        + "Luis Larios, escultor de formación, restauró el mamut de manera casi artesanal durante un año entero. Creó incluso una escena de caza prehistórica en yeso, que acompañaba al esqueleto.\r\n"
        + "\r\n"
        + "4. El primer soporte era externo y “visible”\r\n"
        + "La estructura metálica que lo sostenía originalmente rodeaba al esqueleto por fuera, como una gran armazón. Con el tiempo se modificó por una estructura interna perforada dentro de los huesos (1975–1976).\r\n"
        + "\r\n"
        + "5. El traslado a Ciudad de México fue polémico\r\n"
        + "El director del museo se opuso abiertamente al traslado por temor a que se dañara. Finalmente se realizó, y la restauración duró ocho meses completos.\r\n"
        + "\r\n"
        + "6. Sus defensas NO son originales\r\n"
        + "Las defensas reales eran demasiado pesadas para el montaje. Por ello, los restauradores hicieron réplicas, aunque el resto del esqueleto sí pertenece al mamut auténtico.\r\n"
        + "\r\n"
        + "7. La estructura actual hace casi imposible moverlo\r\n"
        + "Después de la restauración de 1976, el armazón interno y el peso total del montaje hacen que desmontarlo o trasladarlo sea extremadamente difícil sin dañarlo. Por eso el mamut permanece fijo en su sala desde hace décadas.\r\n"
        + "\r\n"
        + "8. Fue durante años el mayor atractivo del museo\r\n"
        + "En Guadalajara, muchas personas crecieron llamando al Museo Regional simplemente “el museo del mamut”, porque era la pieza favorita del público, especialmente de los niños.\r\n"
        + "\r\n",

        
     
        "Danza Folklorica\r\n"
        + "\r\n"
        + "A lo largo de la historia de México, la danza ha sido una de las expresiones culturales más significativas, no solo como una actividad artística, sino también como un medio de comunicación, identidad y resistencia.\r\n"
        + "\r\n"
        + "\r\n"
        + "La danza en México antes de la llegada de los españoles\r\n"
        + "los pueblos originarios consideraban la danza como una práctica profundamente espiritual. No se realizaba únicamente para acompañar celebraciones, sino que tenía un propósito religioso, educativo y social. En los cuicacalli, las escuelas indígenas, los jóvenes aprendían música, canto, poesía y danza como parte integral de su formación. Las coreografías, los trajes y los instrumentos estaban cargados de simbolismos relacionados con la naturaleza y los dioses.\r\n"
        + "\r\n"
        + "Conquista: intento de prohibición y resistencia cultural\r\n"
        + "Con la llegada de los españoles en el siglo XVI, la visión de la danza cambió radicalmente. Muchas danzas indígenas fueron calificadas como paganas e inmorales, y se intentó prohibirlas. Sin embargo, los pueblos originarios encontraron formas sutiles de conservar sus prácticas. Adaptaron los nombres de las danzas (Cambiaron nombres indígenas por nombres cristianos.), incorporaron símbolos cristianos, Modificaron pasos o vestuarios superficialmente y realizaron sus celebraciones en espacios permitidos, como los atrios de las iglesias.\r\n"
        + "Aun así, en el fondo, continuaban dedicándolas a sus propias deidades. Esta adaptación estratégica se convirtió en una forma clara de resistencia cultural y de preservación de su identidad.\r\n"
        + "\r\n"
        + "Siglos XVI–XVIII: Jarabes y bailes como burla y crítica social\r\n"
        + "Con el paso del tiempo y el contacto entre culturas, surgieron nuevas expresiones mestizas. De esta mezcla nacieron géneros como los sones, los jarabes, los huapangos y las jaranas, que integraron elementos indígenas, africanos y europeos. Durante los siglos XVII y XVIII, algunas formas como el jarabe adquirieron un carácter crítico y satírico. Mediante copias y movimientos, se ridiculizaban autoridades políticas o religiosas, lo que llevó a que ciertos bailes fueran prohibidos, aunque continuaron practicándose en ámbitos populares.\r\n",

        "Guachimontones\r\n/n"
        + "El sitio arqueológico de Los Guachimontones, ubicado en el municipio de Teuchitlán, Jalisco, representa uno de los complejos más singulares del occidente de México. Integrado por pirámides circulares y estructuras concéntricas, forma parte del Paisaje Agavero y las antiguas instalaciones industriales de Tequila, declarado Patrimonio Mundial por la UNESCO en 2006\r\n"
        + "Su historia está vinculada a la llamada Cultura Teuchitlán, una sociedad compleja que se desarrolló durante más de un milenio en la región de los Valles de Jalisco.\r\n"
        + "Este reporte describe su origen, desarrollo cultural, características arquitectónicas, descubrimiento moderno y su impacto en la región.\r\n"
        + "Contexto geográfico y cultural\r\n"
        + "El sitio se encuentra en un entorno agrícola fértil caracterizado por cultivos de agave, maíz y caña de azúcar, además de la presencia de manantiales, ríos y la Presa La Vega. Este ambiente permitió el establecimiento temprano de sociedades sedentarias en la región, las cuales progresivamente dieron origen al sistema cultural característico del occidente: el tradicional estilo funerario de tumbas de tiro y posteriormente el complejo monumental de estructuras circulares.\r\n"
        + "Teuchitlán se ubica a 50 km de Guadalajara, lo cual ha influido en su integración regional moderna y en los procesos de conservación y turismo actuales del sitio.\r\n"
        + "\r\n"
        + "Origen y desarrollo de la Cultura Teuchitlán\r\n"
        + "La Cultura Teuchitlán se desarrolló aproximadamente entre 300 a.C. y 900 d.C., abarcando el periodo Preclásico Tardío hasta el Epiclásico. Su identidad se reconoce por:\r\n"
        + "Arquitectura circular única en Mesoamérica\r\n"
        + "Montículos concéntricos\r\n"
        + "Patios ceremoniales\r\n"
        + "Tumbas de tiro con ofrendas cerámicas\r\n"
        + "Elaborada iconografía ligada al movimiento, el fuego y elciclo solar\r\n"
        + "Esta cultura no fue un estado centralizado sino una red de entidades políticas regionales conectadas por tradiciones rituales y económicas similares.\r\n"
        + "\r\n"
        + "Características arquitectónicas de los Guachimontones\r\n"
        + "Los guachimontones son estructuras circulares compuestas por:\r\n"
        + "Un altar o pirámide circular central, generalmente de varias plataformas.\r\n"
        + "Plataformas rectangulares dispuestas de forma concéntrica.\r\n"
        + "Caminos radiales que conectaban las plataformas al centro.\r\n"
        + "Patios ceremoniales diseñados para actividades rituales\r\n"
        + "Cada conjunto formaba una especie de “rueda” simbólica. Su diseño refleja conceptos cosmológicos asociados al movimiento circular, la renovación y el ciclo solar.\r\n"
        + "Las estructuras mayores, como el Guachimontón I, alcanzaron diámetros superiores a 100 metros y posiblemente alturas cercanas a 20 metros.\r\n"
        + "\r\n"
        + "Vida ceremonial y prácticas culturales\r\n"
        + "Diversas evidencias sugieren que las estructuras circulares estuvieron asociadas con:\r\n"
        + "• Rituales agrícolas\r\n"
        + "El occidente de México dependía de la agricultura del maíz; los guachimontones funcionaban como centros ceremoniales para pedir lluvias, fertilidad y protección del ciclo agrícola.\r\n"
        + "• Ceremonias del fuego y del sol\r\n"
        + "El diseño radial y la iconografía sugieren ritos relacionados con el movimiento del sol y la renovación de energía.\r\n"
        + "• Danzas y rituales con postes\r\n"
        + "Algunas figuras en cerámica muestran individuos atados con cuerdas descendiendo de postes colocados en plataformas circulares. Estos ritos han sido comparados —solo parcialmente— con los voladores, aunque son una tradición distinta del occidente.\r\n"
        + "• Organización social estratificada\r\n"
        + "Las tumbas de tiro y ofrendas revelan diferencias de estatus, roles de élite y linajes gobernantes vinculados a la autoridad ritual.\r\n"
        + "",

        "Historia\r\n"
        + "\r\n"
        + "La historia de las momias de Guanajuato comienza en la segunda mitad del siglo XIX, cuando en el panteón municipal de Guanajuato se aplicaba un impuesto conocido como el derecho de perpetuidad. Si la familia no pagaba la cuota para mantener la sepultura, los cuerpos eran exhumados para liberar espacio. Durante estas exhumaciones, iniciadas alrededor de 1865, los trabajadores del panteón descubrieron que algunos cuerpos estaban sorprendentemente conservados. Nadie esperaba encontrar cadáveres deshidratados y casi intactos, por lo que el hallazgo llamó rápidamente la atención de los habitantes. Con el paso de las décadas se encontraron más cuerpos en el mismo estado, lo que llevó a crear una colección que más tarde dio origen al Museo de las Momias. Estas momias no fueron preparadas de manera ritual; su preservación fue un proceso natural provocado por las condiciones particulares del lugar, y su descubrimiento transformó la percepción cultural y turística de la ciudad.\r\n"
        + "\r\n"
        + "Características\r\n"
        + "\r\n"
        + "Las momias de Guanajuato se caracterizan por su momificación natural, un proceso poco común que ocurre cuando el cuerpo se deshidrata de forma tan rápida que evita la descomposición tradicional. El clima seco, la ventilación de las criptas y la composición mineral del suelo del panteón fueron decisivos para lograr este efecto. Muchas de las momias conservan tejidos como piel, cabello, uñas y en algunos casos incluso pestañas y cejas, algo que no suele verse en otros procesos naturales de preservación. Varias mantienen la ropa original con la que fueron enterradas, lo que proporciona información valiosa sobre la moda y las telas del siglo XIX. Las expresiones faciales marcadas son una de las características más llamativas; aunque parecen gestos de miedo o dolor, en realidad se deben a la rigidez que ocurre durante la deshidratación. La colección incluye cuerpos de hombres, mujeres, niños, bebés e incluso un feto momificado, lo que la convierte en un conjunto diverso y único en su tipo.\r\n"
        + "\r\n"
        + "Datos curiosos\r\n"
        + "\r\n"
        + "Las momias de Guanajuato atraen la atención mundial por detalles únicos y poco comunes. Una de ellas es considerada la momia más pequeña del mundo, ya que corresponde a un feto naturalmente momificado, un caso extremadamente raro en procesos no rituales. Muchas momias conservan prendas completas como botas, cinturones o vestidos cuyos colores aún se observan a pesar del paso del tiempo. Varias muestran detalles tan nítidos que permiten ver bigotes, mechones de cabello y marcas en la piel. Durante décadas, algunos visitantes aseguraban que las momias cambiaban de posición, lo que generó leyendas populares, aunque realmente las variaciones se debían a los cambios en iluminación y acomodo del museo. Otra curiosidad es que, en los primeros años, las momias se exhibían a la intemperie dentro del mismo panteón y los visitantes podían tocarlas libremente, algo impensable con los estándares actuales. Con el tiempo la colección se volvió un ícono de la ciudad y es hoy una de las exhibiciones más famosas de México.",

        "Pirámides Mayas\r\n\n"
        + "\r\n"
        + "Las pirámides mayas se distinguían por su función principalmente ceremonial y astronómica, más que funeraria. La mayoría eran templos elevados dedicados a deidades específicas y servían como centros de observación del cielo. Muchas estaban alineadas con fenómenos como equinoccios, solsticios y los ciclos del planeta Venus, lo que demuestra el profundo conocimiento matemático y astronómico de los sacerdotes. Varias pirámides estaban originalmente cubiertas de colores intensos como el rojo y el azul maya, muy diferente a su aspecto gris actual. En muchos casos se construían nuevas pirámides encima de estructuras más antiguas, creando capas internas que hoy pueden verse con tecnología moderna. Algunas ciudades, como Uxmal, tenían una acústica diseñada para amplificar el sonido, produciendo ecos que imitaban aves sagradas como el quetzal. Las escalinatas solían ser empinadas para simbolizar el ascenso hacia lo divino, y en la cima se encontraba el templo donde solo los gobernantes y sacerdotes podían entrar.\r\n"
        + "\r\n"
        + "Historia de las Pirámides Mayas\r\n"
        + "\r\n"
        + "La historia de las pirámides mayas comienza en el periodo Preclásico, cuando los primeros asentamientos erigieron plataformas ceremoniales que poco a poco evolucionaron hacia templos más complejos. En sitios como El Mirador surgieron estructuras monumentales como La Danta, consideradas de las construcciones más grandes del mundo antiguo. Durante este periodo, la función de los templos era principalmente religiosa, agrícola y política, pues representaban el poder divino de los gobernantes.\r\n"
        + "\r\n"
        + "En el periodo Clásico la civilización alcanzó su apogeo. Las ciudades crecieron en complejidad y prestigio, y con ellas sus pirámides. En lugares como Tikal, Palenque y otras capitales regionales se elevaron templos con cámaras interiores, cresterías ornamentadas y fachadas decoradas con símbolos del inframundo, del cielo y del mundo terrenal. Las pirámides también se convirtieron en centros de observación astronómica y en puntos donde se realizaban ceremonias importantes, como el fin o inicio de ciclos calendáricos. En este periodo, los reyes mayas utilizaban estas construcciones para demostrar poder, legitimidad y conexión con los dioses.\r\n"
        + "\r\n"
        + "Durante el periodo Posclásico el poder se movió hacia el norte de Yucatán. Ciudades como Chichén Itzá se volvieron centros ceremoniales de gran influencia. La pirámide de Kukulkán es uno de los templos más precisos en términos astronómicos, ya que funciona como un calendario tridimensional donde la luz crea la figura de una serpiente descendiendo por la escalinata durante el equinoccio. En este periodo se mezclaron elementos mayas y toltecas, visibles en la iconografía y en el estilo de los templos.\r\n"
        + "\r\n"
        + "Con la llegada de los españoles muchas ciudades ya estaban abandonadas y cubiertas por la selva, pero las comunidades mayas locales siguieron considerando las pirámides como lugares sagrados. Aunque se dejó de construir nueva arquitectura monumental, la tradición espiritual continuó mediante ofrendas y ceremonias que persisten hasta la actualidad.\r\n"
        + "\r\n"
        + "Importancia Cultural y Espiritual\r\n"
        + "\r\n"
        + "Las pirámides mayas representan una combinación excepcional de ciencia, religión, política y arte. Para los mayas, estas estructuras eran la conexión entre el mundo humano y el cosmos, lugares donde los sacerdotes interpretaban los mensajes de los dioses mediante observaciones astronómicas. También funcionaban como centros de legitimación para los gobernantes, quienes afirmaban descender de linajes divinos. La arquitectura era entendida como una forma de ordenar el mundo y de mantener el equilibrio entre las fuerzas del cielo, la tierra y el inframundo.",

        "Traje de charro mexicano\r\n\n"
        + "Introducción\r\n"
        + "El traje de charro se ha convertido en un símbolo icónico de la identidad mexicana. Su fama trasciende fronteras: al verlo, muchas personas asocian inmediatamente su imagen con México. Pero este traje no surgió de la noche a la mañana: tiene una larga historia, raíces sociales complejas, y varias transformaciones a lo largo del tiempo. El presente reporte analiza su origen, su evolución histórica, sus componentes, sus variaciones, su significado cultural y algunas curiosidades destacadas.\r\n"
        + "________________________________________\r\n\n"
        + "1. Orígenes históricos y evolución\r\n"
        + "Orígenes: los “chinacos” y los jinetes coloniales\r\n"
        + "Una de las teorías sobre el origen del traje de charro remonta su antecedente a los llamados chinacos, guerrilleros liberales desde el siglo XVI, quienes, por estar prohibido vestirse como españoles, adoptaron indumentarias más rústicas: manta y sobre ella piel o cuero para protección. \r\n"
        + "Otra vertiente relaciona la influencia con los jinetes españoles o con la indumentaria ecuestre traída durante la colonia, combinando elementos europeos con las tradiciones localesSiglos XIX – A finales del siglo XIX: consolidación del traje\r\n"
        + "Durante la época del Segundo Imperio y los años posteriores, la vestimenta de los jinetes se transformó: mezcló la tradición campesina con influencias de la monta inglesa\r\n"
        + "A finales del siglo XIX aparece formalmente lo que podría considerarse “el primer charro”: Ponciano Díaz Salinas (primo de Porfirio Díaz) — él porta un atuendo que empieza a asemejarse al traje de charro definido. \r\n"
        + "En esa época ya existían diferencias marcadas en la indumentaria según posición social: los terratenientes usaban trajes lujosos con adornos de plata u oro, telas finas, mientras que los campesinos adoptaban versiones más sencillas, con telas rústicas o gamuza. Siglo XX – Democratización y difusión nacional\r\n"
        + "Tras la Revolución Mexicana, el traje de charro se “democratiza”: deja de ser exclusivo de hacendados o clases altas y comienza a representar al campesinado, al jinete, al trabajador rural, al charro tradicional. \r\n"
        + "La aparición del mariachi populariza aún más el traje: los músicos adoptan el traje de charro como su vestimenta representativa, y junto con el cine nacional en su época dorada, el traje se vuelve ícono cultural de México en el mundo. \r\n"
        + "Así, con el tiempo, el traje de charro dejó de ser una prenda local o de clase particular, para transformarse en un símbolo nacional de identidad, tradición y orgullo mexicano. \r\n"
        + "________________________________________\r\n\n"
        + "2. Componentes y estructura del traje de charro\r\n"
        + "Según el documento “El Traje de Charro” que me compartiste, y respaldado por fuentes especializadas, un traje típico consta de los siguientes elementos: sombrero, camisa, chaquetín (o chaqueta corta), corbata de moño, faja o ceñidor, cinturón, pantalón, botines; y en algunos usos también chaparreras y espuelas. \r\n"
        + "Además, hay variaciones dependiendo del uso, del estatus social, de la ocasión, y del nivel del traje. Por ejemplo:\r\n"
        + "•	Traje de faena: sencillo, funcional, pensado para trabajo del campo o actividades “a caballo”. \r\n"
        + "•	Traje de media gala: un término medio, más decorado, con mejores materiales, para eventos sociales o funciones intermedias. \r\n"
        + "•	Traje de gala: con materiales finos, adornos elegantes (botones metálicos, bordados, detalles en plata u otros metales), pensado para celebraciones, ceremonias o eventos importantes. \r\n"
        + "•	Traje de gran gala / etiqueta: el más formal de todos, con acabados refinados, ideal para ceremonias, festividades, representación, etc. \r\n"
        + "Los materiales van desde telas sencillas, gamuza, hasta paños finos, cuero, adornos metálicos. Las botonaduras, por ejemplo, en trajes de gala suelen ser de plata u otros metales, mientras que en versiones “populares” se utilizan materiales menos costosos o incluso imitación. \r\n"
        + "El sombrero — otra pieza emblemática — típicamente tiene copa alta y ala ancha, con ciertas características técnicas: cuatro “pedradas” en la copa para resistencia, ala proporcional a la estatura y contextura del charro, y un “barboquejo” (correa de sujeción) que asegura el sombrero al montar a caballo. \r\n"
        + "Las chaparreras, botines, cinturón, faja, espuelas y demás accesorios completan el atuendo, especialmente cuando se utiliza para trabajo rural, montar a caballo o en competencias de la tradición de la charrería. 2\r\n"
        + "________________________________________\r\n"
        + "3. Significado cultural y social del traje de charro\r\n"
        + "•	El traje de charro representa un fuerte vínculo con la tradición rural, la charrería, la hacienda, el campo y la equitación — símbolos de labor, destreza, honor y orgullo campesino. \r\n"
        + "•	A lo largo del siglo XX, con la popularización del mariachi y del cine mexicano, pasó a simbolizar la mexicanidad — una identidad nacional reconocible internacionalmente. \r\n"
        + "•	Su uso refleja distinción social: las diferencias en materiales y detalles entre trajes señalan posición social, recursos económicos, lujo o sencillez — una herencia de la época colonial y porfirista. \r\n"
        + "•	Además, funge como “uniforme cultural”: en fiestas, eventos, ceremonias, desfiles, representaciones artísticas. El traje permite manifestar identidad regional, carácter tradicional, orgullo por raíces campesinas y mexicanas. \r\n"
        + "",

        " Los Olmecas\r\n\n"
        + "1. Localización geográfica — ¿Dónde vivieron los Olmecas?\r\n"
        + "\r\n"
        + "Los Olmecas se desarrollaron principalmente en la costa sur del Golfo de México, en la región que actualmente comprende partes de Veracruz y Tabasco. Esta zona es conocida como la “tierra madre” o “zona nuclear olmeca”, también llamada por algunos investigadores “Olman”, palabra que hace referencia al lugar donde se originó esta civilización. Su entorno natural estaba compuesto por extensas llanuras costeras, pantanos, ríos caudalosos como el Coatzacoalcos y el Tonalá, además de selvas tropicales y tierras fértiles. Gracias a la presencia de estos recursos, pudieron desarrollar una economía que combinaba agricultura, pesca, recolección y caza, lo que permitió la aparición de aldeas permanentes y posteriormente de grandes centros ceremoniales.\r\n"
        + "\r\n"
        + "Dentro de esta región surgieron importantes ciudades olmecas. San Lorenzo Tenochtitlán fue uno de los primeros y más influyentes centros políticos y rituales. Más tarde, La Venta se convirtió en el corazón de la civilización, destacando por su compleja planificación urbana y su monumental pirámide de arcilla. Tres Zapotes y Laguna de los Cerros también fueron asentamientos clave en la expansión y evolución cultural de este pueblo. Desde esta región, los Olmecas extendieron su influencia hacia el resto de Mesoamérica mediante el comercio, el intercambio religioso y la difusión de estilos artísticos.\r\n"
        + "\r\n"
        + "2. Historia y cronología general\r\n"
        + "\r\n"
        + "Los orígenes de la civilización olmeca se remontan aproximadamente al año 1600 a.C., cuando diversas comunidades agrícolas empezaron a asentarse en el golfo de México aprovechando la fertilidad de los suelos. Con el paso del tiempo, estas aldeas se transformaron en sociedades más complejas que dieron origen a los primeros centros urbanos.\r\n"
        + "\r\n"
        + "Alrededor de 1200 a.C., San Lorenzo se consolidó como la primera gran ciudad olmeca. Durante esta etapa alcanzaron un notable desarrollo en arquitectura, arte y organización social. Sin embargo, hacia los años 900–800 a.C., este centro sufrió un declive posiblemente provocado por cambios en el cauce de los ríos, factores ambientales o transformaciones internas que aún son debatidos por la arqueología.\r\n"
        + "\r\n"
        + "Tras la decadencia de San Lorenzo, La Venta tomó el papel de capital religiosa y política. Entre 900 y 400 a.C., este centro vivió su máximo esplendor. Allí se construyeron complejos rituales, plataformas, esculturas monumentales y una de las pirámides más antiguas de Mesoamérica. Este periodo es considerado el apogeo olmeca.\r\n"
        + "\r\n"
        + "La cultura como tal comenzó a fragmentarse hacia el año 400 a.C., aunque algunos sitios como Tres Zapotes sobrevivieron por más tiempo. A pesar de que dejaron de ser una civilización dominante, su influencia persistió en muchos pueblos posteriores, lo que demuestra la enorme fuerza de su legado.\r\n"
        + "\r\n"
        + "3. Cultura, sociedad y características de los Olmecas\r\n"
        + "Urbanismo, arquitectura y ciudades ceremoniales\r\n"
        + "\r\n"
        + "Los Olmecas fueron pioneros en la construcción de centros ceremoniales organizados con plazas, montículos y plataformas de arcilla, muchas alineadas astronómicamente. En La Venta se edificó una de las primeras pirámides mesoamericanas, hecha completamente de tierra. Sus ciudades funcionaban como centros de poder donde vivían las élites gobernantes, conformadas por sacerdotes y líderes políticos que administraban los rituales y el control social.\r\n"
        + "\r\n"
        + "Arte, escultura y simbolismo\r\n"
        + "\r\n"
        + "Una de sus mayores contribuciones es su impresionante producción artística. Las cabezas colosales, talladas en enormes bloques de basalto, destacan por su tamaño y detalle: pueden medir más de tres metros y pesar varias toneladas. Se cree que representan a gobernantes con cascos ceremoniales. Además, realizaron esculturas de jade, obsidiana y serpentina con el estilo característico “baby-face” y figuras del jaguar-hombre, símbolo importante en su cosmovisión. Sus obras no eran decorativas; tenían profundo significado ritual, religioso y político.\r\n"
        + "\r\n"
        + "Religión, rituales y cosmovisión\r\n"
        + "\r\n"
        + "La religión olmeca giraba en torno a fuerzas naturales como la lluvia, la tierra, la fertilidad y los ciclos agrícolas. El jaguar era uno de los animales más sagrados, representando poder, realeza y conexión con el mundo espiritual. Los chamanes o sacerdotes realizaban ceremonias con ofrendas, sangre ritual y posiblemente sacrificios, buscando mantener el equilibrio entre los seres humanos, la naturaleza y los dioses. También se considera que desarrollaron una versión temprana del juego de pelota, que más tarde se volvió central en otras culturas mesoamericanas.\r\n"
        + "\r\n"
        + "4. Datos curiosos sobre los Olmecas\r\n"
        + "\r\n"
        + "El término “Olmeca” no era el nombre original de este pueblo. Fue asignado por los mexicas miles de años después y significa “habitantes de la región del hule”, debido a que en esa zona se recolectaba látex para fabricar pelotas y varios objetos.\r\n"
        + "\r\n"
        + "Para tallar las cabezas colosales, los Olmecas trasladaban bloques de basalto desde canteras lejanas, algunas ubicadas a más de 80 kilómetros. Esto sugiere una organización avanzada y conocimiento de ingeniería y logística impresionante para su época.\r\n"
        + "\r\n"
        + "El “Bloque de Cascajal”, encontrado en Veracruz, contiene una serie de símbolos que podrían ser una de las escrituras más antiguas de América. Aunque su interpretación no está completamente confirmada, su existencia sugiere que desarrollaron un sistema gráfico complejo.\r\n"
        + "\r\n"
        + "Muchos elementos de culturas posteriores tienen origen olmeca: desde la iconografía del jaguar-hombre hasta algunos estilos arquitectónicos y patrones rituales. De hecho, por su impacto, a los Olmecas se les conoce como la “cultura madre” de Mesoamérica.\r\n"
        + "\r\n"
        + "A pesar de su grandeza, no se sabe con certeza cómo se autodenominaban ni cuántos idiomas hablaban. Tampoco se han descifrado completamente sus símbolos, lo que convierte a esta civilización en un misterio fascinante.",

        "La Danza Azteca\r\n\n"
        + "1. La Danza Azteca: significado y elementos principales\r\n"
        + "\r\n"
        + "La Danza Azteca no era simplemente un baile: era un acto ceremonial y espiritual en el que cada movimiento tenía un propósito. Los pasos representaban fuerzas de la naturaleza, el camino del sol, la vida, la guerra, la fertilidad o el agradecimiento a la tierra. Para los mexicas, danzar era orar con el cuerpo.\r\n"
        + "\r\n"
        + "Los danzantes utilizaban instrumentos simbólicos: sonajas, ayoyotes (semillas secas en los tobillos), tambores como el huehuetl y el teponaztli. Los sonidos marcaban el ritmo del cosmos; para ellos, el tambor representaba el latido del universo y establecía la comunicación con lo divino.\r\n"
        + "\r\n"
        + "La formación circular en la que bailan es fundamental. Este círculo representa el movimiento eterno del cosmos, el equilibrio y el ciclo de la vida. Las plumas, especialmente las de quetzal, simbolizaban sabiduría, elevación espiritual y conexión con los dioses.\r\n"
        + "\r\n"
        + "Muchas danzas eran verdaderos cálculos astronómicos: pasos sincronizados con ciclos lunares, fechas rituales y ritmos sagrados. Cada coreografía tenía una intención específica, como pedir lluvia, preparar a los guerreros, agradecer las cosechas o celebrar el año nuevo mexica. Para los danzantes, al bailar dejaban de ser individuos para convertirse en ofrendas vivas.\r\n"
        + "\r\n"
        + "2. Historia de la Danza Azteca (explicada corto y claro)\r\n"
        + "Origen antiguo (antes de los mexicas)\r\n"
        + "\r\n"
        + "La danza ritual es mucho más antigua que el Imperio Mexica. Civilizaciones previas como los olmecas, mayas, zapotecas y teotihuacanos utilizaban el baile para invocar a los dioses, asegurar la fertilidad de la tierra, acompañar ceremonias agrícolas y preparar espiritualmente a los guerreros. Los mexicas heredaron estas tradiciones y las adaptaron a su propio sistema religioso y astronómico.\r\n"
        + "\r\n"
        + "Época mexica (Tenochtitlan)\r\n"
        + "\r\n"
        + "Para los aztecas, la danza era una manera de dialogar con los dioses y mantener el equilibrio del universo. Muchas ceremonias se realizaban en recintos sagrados como el Templo Mayor y eran dirigidas por sacerdotes especializados. Existían varios tipos de danzas según su propósito:\r\n"
        + "\r\n"
        + "Danza guerrera: fortalecía el espíritu y el valor antes de la batalla.\r\n"
        + "\r\n"
        + "Danza solar: dedicada a Huitzilopochtli, dios del sol y la guerra.\r\n"
        + "\r\n"
        + "Danza agrícola: ritual para pedir la lluvia a Tláloc.\r\n"
        + "\r\n"
        + "Danza de iniciación: enseñada a jóvenes que empezaban su vida ritual.\r\n"
        + "\r\n"
        + "Los pasos eran exactos, simbólicos y transmitidos de generación en generación.\r\n"
        + "\r\n"
        + "3. Conquista y prohibición\r\n"
        + "\r\n"
        + "Tras la llegada de los españoles, la mayoría de los rituales mexicas fueron prohibidos por considerarse “idólatras”. Sin embargo, los pueblos indígenas lograron mantener viva la danza al mezclarla con festividades católicas como Corpus Christi o celebraciones a santos. Esta combinación dio origen a la Danza Conchera, una tradición que permitió que los movimientos, ritmos y simbolismos ancestrales sobrevivieran durante siglos.\r\n"
        + "\r\n"
        + "4. Siglos XX–XXI: renacimiento y recuperación\r\n"
        + "\r\n"
        + "A mediados del siglo XX, surgieron movimientos culturales indígenas y urbanos que buscaron recuperar las raíces prehispánicas de la danza. Con este renacimiento aparecieron dos grandes formas contemporáneas:\r\n"
        + "\r\n"
        + "Danza Conchera: mantiene un carácter sincrético, mezcla elementos indígenas y católicos.\r\n"
        + "\r\n"
        + "Danza Azteca o Mexica: se centra en los símbolos, ritmos y espiritualidad prehispánica, con un enfoque más directo en la cosmovisión mexica.\r\n"
        + "\r\n"
        + "Aunque diferentes, ambas corrientes conservan la música tradicional, la estructura del círculo, la disciplina espiritual y el respeto profundo hacia los elementos naturales.",

        "Dia de Muertos\n\n"
        + "Historia\r\n"
        + "\r\n"
        + "El Día de Muertos es una de las tradiciones más antiguas y representativas de México, con orígenes que se remontan a las culturas prehispánicas como los mexicas, mayas y purépechas. Para estos pueblos, la muerte no era el final, sino una etapa más del ciclo de la existencia. Creían que el espíritu de las personas continuaba su camino en distintos niveles del inframundo, y por eso realizaban ceremonias, ofrendas y rituales dedicados a sus ancestros. Con la llegada de los españoles en el siglo XVI, las prácticas indígenas se mezclaron con celebraciones católicas como el Día de Todos los Santos y el Día de los Fieles Difuntos. Esta fusión dio origen a la celebración actual, que combina elementos prehispánicos con símbolos cristianos. A lo largo del tiempo, la tradición se extendió por todo el país, adaptándose a cada región y conservando su esencia: honrar a quienes ya no están mediante la memoria, la comida y el amor familiar.\r\n"
        + "\r\n"
        + "Características\r\n"
        + "\r\n"
        + "El Día de Muertos se caracteriza por la creación de ofrendas llenas de simbolismo, donde se colocan fotografías de los difuntos, flores de cempasúchil, velas, papel picado, agua, sal, pan de muerto y los platillos favoritos de quienes se recuerda. La creencia central es que las almas regresan durante la noche del 1 y 2 de noviembre para convivir espiritualmente con sus familias. Muchas comunidades decoran los panteones con velas y flores, creando un ambiente colorido y solemne al mismo tiempo. En lugares como Pátzcuaro, la tradición incluye rituales en las islas del lago, donde las familias pasan la noche velando a sus seres queridos entre cantos y ofrendas. Las calaveras de azúcar y las figuras de catrinas representan la idea de que la muerte no debe temerse, sino comprenderse como parte natural de la vida. La festividad tiene un profundo significado espiritual que une a las familias y fortalece la identidad cultural mexicana.\r\n"
        + "\r\n"
        + "Datos curiosos\r\n"
        + "\r\n"
        + "El Día de Muertos fue declarado Patrimonio Cultural Inmaterial de la Humanidad por la UNESCO debido a su importancia histórica y su riqueza simbólica. El camino de pétalos de cempasúchil que se coloca en las ofrendas tiene el propósito de guiar a las almas hacia su hogar gracias a su color intenso y su aroma. El pan de muerto, uno de los elementos más representativos, simboliza el ciclo de vida y muerte a través de su forma y decoraciones que evocan huesos y lágrimas. En varias regiones se cree que, si el agua de la ofrenda amanece con menos volumen, es porque el alma la tomó para refrescarse después de su largo viaje. En lugares como Mixquic, las celebraciones incluyen la famosa Alumbrada, donde miles de velas iluminan el panteón creando un paisaje único. Aunque la tradición es muy antigua, su presencia en el cine, la música y la cultura moderna la ha convertido en un símbolo mundial de la identidad mexicana y del amor por los ancestros..",

        "Comida mexicana\r\n\n"
        + "Historia\r\n"
        + "\r\n"
        + "La comida mexicana tiene una historia milenaria que se remonta a las culturas originarias de Mesoamérica. Ingredientes como el maíz, el frijol, la calabaza, el chile y el cacao formaban la base de la alimentación desde tiempos preclásicos. El maíz fue considerado un regalo divino, y muchas culturas, como los mayas, creían que el ser humano fue creado a partir de él. La llegada de los españoles en el siglo XVI introdujo ingredientes europeos como el trigo, el cerdo, la res, el pollo, la leche y diversas especias, lo que dio lugar a una mezcla culinaria única. Esta fusión transformó recetas ancestrales y creó nuevas combinaciones que hoy son parte fundamental de la gastronomía mexicana.\r\n"
        + "\r\n"
        + "Con el paso de los siglos, cada región desarrolló platillos propios basados en su clima, sus recursos naturales y su historia. La cocina mexicana se volvió tan rica y diversa que en 2010 fue declarada Patrimonio Cultural Inmaterial de la Humanidad por la UNESCO, reconociendo su complejidad, su valor histórico y sus técnicas tradicionales como el nixtamal, la molienda en metate y la preparación de salsas con molcajete.\r\n"
        + "\r\n"
        + "Características\r\n"
        + "\r\n"
        + "La comida mexicana se caracteriza por su equilibrio entre sabores intensos, aromas profundos y una gran variedad de colores y texturas. El chile es uno de los ingredientes más importantes, utilizado tanto para dar picor como para aportar sabor, aroma y personalidad. La nixtamalización del maíz permite hacer tortillas, tamales, atoles y otros alimentos que forman parte de la vida cotidiana desde hace miles de años. Las salsas, preparadas en molcajete o licuadora, mezclan jitomate, cebolla, ajo, chiles y especias, y son parte esencial de casi todos los platillos. La cocina mexicana también utiliza técnicas como la barbacoa bajo tierra, el mole elaborado con más de veinte ingredientes, y la mezcla de frutas, semillas y chiles para crear contrastes dulces, salados y picantes.\r\n"
        + "\r\n"
        + "Datos curiosos\r\n"
        + "\r\n"
        + "Uno de los datos más sorprendentes es que existen más de sesenta razas de maíz nativo en México, cada una con colores y usos distintos. El chocolate, que hoy se consume en todo el mundo, tiene origen mesoamericano y era considerado sagrado por los mayas y los mexicas. El mole poblano nació como resultado de un accidente culinario en el que se mezclaron especias, chiles y chocolate en un convento del siglo XVII. El chile no solo da sabor: al comerlo, libera endorfinas que producen una sensación de placer, por lo que muchas personas disfrutan del picante aunque les haga llorar. En estados como Oaxaca existen siete moles tradicionales, cada uno con su propio sabor, color y preparación. La cocina mexicana es tan rica que incluso los platillos de calle, como los tacos o las tlayudas, tienen técnicas y tradiciones que se transmiten de generación en generación."
    };

    int filas = 2;
    int columnas = 5;
    int anchoCarta = 200;
    int altoCarta = 290;

    private static class CartaId2{
        String nombre;
        ImageIcon imgCarta;
        String descripcion;

        CartaId2(String nombre, ImageIcon imgCarta, String descripcion){
            this.nombre = nombre;
            this.imgCarta = imgCarta;
            this.descripcion = descripcion;
        }

        @Override
        public String toString() { return nombre; }
    }

    private final List<CartaId2> mazoCartas = new ArrayList<>();
    private final List<JButton> botonesTablero = new ArrayList<>();

    Image fondoImgBiblio;

    private CardLayout layoutMenu;
    private JPanel contenedor2;

    private CardLayout layoutInfo;
    private JPanel contenedorInfo;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fondoImgBiblio != null) {
            g.drawImage(fondoImgBiblio, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public VentanaBiblioteca(CardLayout layoutMenu, JPanel contenedor2) {
        this.layoutMenu = layoutMenu;
        this.contenedor2 = contenedor2;

        setLayout(new BorderLayout());

        layoutInfo = new CardLayout();
        contenedorInfo = new JPanel(layoutInfo);
        add(contenedorInfo, BorderLayout.CENTER);

        cargarRecursosBiblio();
        interfazBiblio();

        layoutInfo.show(contenedorInfo, "biblioteca");
    }

    private void cargarRecursosBiblio() {

        for(int i = 0; i < nombreCartas.length; i++) {

            String nombre = nombreCartas[i];
            String descripcion = descripcionCartas[i];

            Image img = new ImageIcon(getClass().getResource("/media/" + nombre + ".jpg")).getImage();
            ImageIcon tamanoImg = new ImageIcon(img.getScaledInstance(anchoCarta, altoCarta, Image.SCALE_SMOOTH));

            mazoCartas.add(new CartaId2(nombre, tamanoImg, descripcion));
        }

        fondoImgBiblio = new ImageIcon(getClass().getResource("/media/fondoBiblioteca.jpg")).getImage();
    }

    private void interfazBiblio() {

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setOpaque(false);

        JButton regresar = new JButton("Regresar");
        regresar.addActionListener(e -> layoutMenu.show(contenedor2,"Menu"));
        panelSuperior.add(regresar, BorderLayout.WEST);

        JPanel panelTablero = new JPanel(new GridLayout(filas,columnas,50,60));
        panelTablero.setOpaque(false);

        JPanel contenedorCentral = new JPanel(new GridBagLayout());
        contenedorCentral.add(panelTablero);
        contenedorCentral.setOpaque(false);

        JPanel panelBiblioteca = new JPanel(new BorderLayout());
        panelBiblioteca.setOpaque(false);
        panelBiblioteca.add(panelSuperior, BorderLayout.NORTH);
        panelBiblioteca.add(contenedorCentral, BorderLayout.CENTER);

        contenedorInfo.add(panelBiblioteca, "biblioteca");
        contenedorInfo.setOpaque(false);

        for(int i = 0; i < filas * columnas; i++ ) {

            CartaId2 carta = mazoCartas.get(i);
            JButton boton = new JButton(carta.imgCarta);
            boton.setPreferredSize(new Dimension(anchoCarta, altoCarta));

            boton.addActionListener(e -> {
                crearPanelInfo(carta.nombre);
                layoutInfo.show(contenedorInfo, carta.nombre);
            });

            boton.setBorderPainted(false);
            boton.setContentAreaFilled(false);
            boton.setFocusPainted(false);

            botonesTablero.add(boton);
            panelTablero.add(boton);
        }
    }

    private void crearPanelInfo(String nombreCarta) {

        CartaId2 carta = mazoCartas.stream()
                .filter(c -> c.nombre.equals(nombreCarta))
                .findFirst()
                .orElse(null);

        if(carta == null) return;

        JButton regresarBiblio = new JButton("Regresar");
        regresarBiblio.setOpaque(false);
        regresarBiblio.addActionListener(e -> layoutInfo.show(contenedorInfo, "biblioteca"));

        JPanel panelPrincipal =  new JPanel ();
        panelPrincipal.setLayout(new BorderLayout());

        // PANEL SUPERIOR
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Color.decode("#DA1040"));
        panelSuperior.setPreferredSize(new Dimension(0, 80));
        panelSuperior.add(regresarBiblio, BorderLayout.WEST);
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

        // IMAGEN IZQUIERDA
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setPreferredSize(new Dimension(550, 0));
        panelIzquierdo.setBackground(Color.decode("#F58A33"));

        JLabel etiquetaImagen = new JLabel(carta.imgCarta);
        etiquetaImagen.setHorizontalAlignment(SwingConstants.CENTER);

        panelIzquierdo.add(etiquetaImagen, BorderLayout.CENTER);
        panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);

        // DESCRIPCIÓN CON SCROLL A LA DERECHA
        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setBackground(Color.decode("#0B8CAC"));
        panelDerecho.setPreferredSize(new Dimension(300, 0));

        JTextArea textoDescripcion = new JTextArea(carta.descripcion);
        textoDescripcion.setLineWrap(true);
        textoDescripcion.setWrapStyleWord(true);
        textoDescripcion.setEditable(false);
        textoDescripcion.setOpaque(false);

        // ARIAL 18
        textoDescripcion.setFont(new Font("Arial", Font.PLAIN, 18));


        JScrollPane scroll = new JScrollPane(textoDescripcion);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.getViewport().setOpaque(false);
        scroll.setOpaque(false);

        panelDerecho.add(scroll, BorderLayout.CENTER);

        panelPrincipal.add(panelDerecho, BorderLayout.CENTER);

        contenedorInfo.add(panelPrincipal, nombreCarta);
    }
}


  
