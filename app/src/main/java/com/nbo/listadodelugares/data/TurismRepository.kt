package com.nbo.listadodelugares.data

import com.nbo.listadodelugares.model.Turism
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.withContext

class TurismRepository {

    private var listTurism = listOf<Turism>()

    suspend fun getTurismList(): Flow<List<Turism>> {

        val response = withContext(Dispatchers.IO) {
            for (i in 0 .. 9){
                delay(100L)
            }

            listOf(
                Turism(
                    id = 1,
                    name = "Pucón",
                    ubication = "Pucon",
                    coord = "Región de La Araucanía, Chile",
                    photo = "https://chile.tur.com/_next/image?url=https%3A%2F%2Fd6myp1633h7qr.cloudfront.net%2Fposts-assets%2F623a2f26-5a50-4a4a-beb3-e9dd1fd293f6.png&w=1200&q=75",
                    description = "Esta zona, abundante en parques y reservas nacionales, lagos, ríos y termas, es el polo turístico por excelencia de La Araucanía y uno de los más importantes del país. Dominada por el lago y el volcán Villarrica, ofrece una gran variedad de actividades, donde destacan los deportes de aventura. Tanto en verano como en invierno podrás descansar y apreciar sus tradiciones y paisajes. "
                ),
                Turism(
                    id = 2,
                    name = "Cartagena de Indias",
                    ubication = "Cartagena de Indias",
                    coord = "Cartagena, Colombia",
                    photo = "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSz_BNgEq5ysRZF0016kSJr2W5VDloFe42BsFuIAJKtzuigOr0CGTFB9ATRyIMfWvNkwwOBuCb3kkydmFO1ilQPfTw57sFVP3X_wCuNEwXJuuhV6eoLpYcVEeQRDyRNA91y9Vx-L=w540-h312-n-k-no",
                    description = "Cartagena es una ciudad portuaria en la costa caribeña de Colombia. Junto al mar, se encuentra la Ciudad Vieja amurallada, que se fundó en el siglo XVI, con plazas, calles de adoquines y edificios coloniales coloridos. Con un clima tropical, la ciudad también es un destino popular por sus playas. Se puede llegar en bote a la Isla de Barú, con playas de arena blanca y palmeras, y a las Islas del Rosario, famosas por sus arrecifes de coral"
                ),
                Turism(
                    id = 3,
                    name = "San Andrés",
                    ubication = "San Andrés, Colombia",
                    coord = "San Andrés, Colombia",
                    photo = "https://encrypted-tbn0.gstatic.com/licensed-image?q=tbn:ANd9GcSjtVLMm0LQdlnocUMotqGfwww5PccRwf6O9Rq-P6xb36GDhYKSm6HknTY2EFLjFewEMhqhPLM8hp33VRTcoar4D74&s=19",
                    description = "San Andrés es una pequeña isla colombiana frente a Nicaragua en el Caribe. Es famosa por sus playas de arena blanca, cocoteros, aguas claras y centros turísticos con todo incluido. Es parte de un archipiélago que incluye Providencia y Santa Catalina, y tiene una mezcla de influencias culturales latinoamericanas, inglesas y criollas. También cuenta con extensos arrecifes de coral y diversas especies de fauna marina."
                ),
                Turism(
                    id = 4,
                    name = "Rocas de Stenness",
                    ubication = "Rocas de Stenness, Escocia",
                    coord = "Escocia, Reino Unido",
                    photo = "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSyAFOHiEvTGr9IyynMQvgErK6Lh9sw_UBICXcc3gTpDznKekDodVhTIXFOT5uPW42quYRYvNMOtd8bIO_EcJ5mkL7Gd-Y-5IgrU20eiS43_pAsBSAizYuQaDHFzVK8mQ2Fy3zJo=w408-h271-k-no",
                    description = "Las Rocas de Stenness, o Piedras de Stenness, son un monumento neolítico situado en las islas Orcadas, en Escocia. Se sitúa en un promontorio en la ribera sur de un río que se conecta con el extremo sur de los lagos Stenness y Harray. El nombre proviene de una palabra en nórdico antiguo que significa \"cabo rocoso\"."
                ),
                Turism(
                    id = 5,
                    name = "Parque nacional Torres del Paine",
                    ubication = "Torres del Paine",
                    coord = "Última Esperanza, Chile",
                    photo = "https://media.traveler.es/photos/654a23adca60e75ccbe0bf03/16:9/w_1920,c_limit/GettyImages-860225676.jpg",
                    description = "El Parque Nacional Torres del Paine es considerado la \"octava maravilla del mundo\" debido a su impresionante belleza natural, reconocida por organizaciones como la UNESCO y destacada por medios como National Geographic."
                ),
                Turism(
                    id = 6,
                    name = "Río Futaleufú",
                    ubication = "Río Futaleufú",
                    coord = "Futaleufú, Chile",
                    photo = "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSwvnArXsMpnHtHAW2JpPeccK2Fa6lfce8TeS1sAJZjb_qP8TpUuljqbTClMHTfKjuuOvtE0z76d5iCld0r2zVEF4PXmDZr6JHyi5AsGtJCYI81NEH9XaQd1gqk0f0hegPLyTYkz=w540-h312-n-k-no",
                    description = "El río Futaleufú (también conocido como Grande) es un cauce fluvial, catalogado como río, alimentado por lagos del parque nacional Los Alerces en la provincia del Chubut, Argentina, atraviesa la cordillera de los Andes hacia Chile, desembocando en el lago Yelcho. Pertenece a la cuenca del río Yelcho que se extiende por 11600 km² entre ambos países: 6788 km²[1]\u200B al este y 3900 km² al oeste del límite internacional."
                ),
                Turism(
                    id = 7,
                    name = "Torre Eiffel",
                    ubication = "Champ de Mars, 5 Avenue Anatole, 75007 Paris, France",
                    coord = "Paris, Francia",
                    photo = "https://es.gizmodo.com/app/uploads/2020/07/xsq3xogpgonjinzvoizj-896x597.jpg",
                    description = "La Torre Eiffel es uno de los monumentos más icónicos del mundo, ubicada en París, Francia. Inaugurada en 1889, originalmente fue concebida como una estructura temporal para la Exposición Universal, pero se ha convertido en el símbolo de la ciudad y uno de los destinos turísticos más visitados del mundo."
                ),
                Turism(
                    id = 8,
                    name = "Gran Muralla China",
                    ubication = "Huairou District, Beijing, China",
                    coord = "Beijing, China",
                    photo = "https://www.unav.edu/documents/10174/16849987/ciberespacio-china-blog.jpg",
                    description = "La Gran Muralla China es una de las maravillas del mundo antiguo. Su construcción comenzó en el siglo VII a.C. y se extendió por más de 20,000 kilómetros a lo largo del país, sirviendo como defensa contra las invasiones. Hoy en día, es un Patrimonio de la Humanidad y una de las principales atracciones turísticas de China."
                ),
                Turism(
                    id = 9,
                    name = "Machu Picchu",
                    ubication = "Aguas Calientes 08680, Peru",
                    coord = "Cusco, Perú",
                    photo = "https://m.ahstatic.com/is/image/accorhotels/machu-picchu-todo-lo-que-necesitas-saber-antes-de-viajar-2024-1:16by9?fmt=webp&op_usm=1.75,0.3,2,0&resMode=sharp2&iccEmbed=true&icc=sRGB&dpr=on,1&wid=1459&hei=820&qlt=80",
                    description = "Machu Picchu es una antigua ciudad Inca ubicada en los Andes, en Perú. Considerada una de las nuevas Siete Maravillas del Mundo, Machu Picchu es famosa por sus impresionantes terrazas y templos. Fue construida en el siglo XV y abandonada en el siglo XVI durante la conquista española, y su redescubrimiento en 1911 ha cautivado a millones de visitantes."
                ),
                Turism(
                    id = 10,
                    name = "Coliseo de Roma",
                    ubication = "Piazza del Colosseo, 1, 00100 Roma, Italy",
                    coord = "Roma, Italia",
                    photo = "https://www.archivoshistoria.com/wp-content/uploads/2016/09/coliseo-romano-wallpaper-hd.jpg?fit=1920%2C1080&ssl=1",
                    description = "El Coliseo de Roma es uno de los monumentos más emblemáticos de la antigua Roma. Fue inaugurado en el año 80 d.C. y servía como un anfiteatro donde se celebraban espectáculos públicos, como gladiadores y batallas. Hoy en día, es un Patrimonio de la Humanidad y una de las principales atracciones turísticas de Italia."
                ),
                Turism(
                    id = 11,
                    name = "Cristo Redentor",
                    ubication = "Parque Nacional de Tijuca, Río de Janeiro, Brazil",
                    coord = "Río de Janeiro, Brasil",
                    photo = "https://www.elimparcial.com/resizer/v2/7U2YHHJVORFTXPIGERK4OCIMFA.jpg?auth=94d842000c67ab3044cc85a2099cd6c4c2131a2d67da5a01dddb6baaabebe6fd&smart=true&width=1200&height=800&quality=70",
                    description = "El Cristo Redentor es una estatua monumental de Jesús Cristo ubicada en la cima del Corcovado, en Río de Janeiro, Brasil. Esta obra maestra del arte moderno fue inaugurada en 1931 y es un símbolo de la fe cristiana. Además, es uno de los puntos turísticos más visitados de Brasil."
                ),
                Turism(
                    id = 12,
                    name = "Taj Mahal",
                    ubication = "Dharmshala, Tajganj, Agra, Uttar Pradesh, India",
                    coord = "Agra, India",
                    photo = "https://media.istockphoto.com/id/495022606/es/foto/taj-mahal-agra-india.jpg?s=612x612&w=0&k=20&c=sxjfwk_tNelcIDv9vxhKmL3f3WoK9qSVrWtJN70oTR0=",
                    description = "El Taj Mahal es un mausoleo situado en Agra, India, y una de las maravillas del mundo moderno. Fue construido entre 1632 y 1653 por el emperador mogol Shah Jahan en memoria de su esposa Mumtaz Mahal. Su arquitectura, que combina elementos islámicos, persas, otomanos e indios, es famosa por su simetría y belleza."
                ),
                Turism(
                    id = 13,
                    name = "Santorini",
                    ubication = "Santorini 847 00, Greece",
                    coord = "Santorini, Grecia",
                    photo = "https://cdn.sanity.io/images/nxpteyfv/goguides/9ca4581e7f31535984243dfa9c08c12c8a30ffeb-1600x1066.jpg",
                    description = "Santorini es una isla volcánica ubicada en el mar Egeo, famosa por sus impresionantes vistas, sus casas blancas con techos azules y sus atardeceres espectaculares. La isla es uno de los destinos turísticos más populares de Grecia, conocida por su belleza natural y su historia única, que se remonta a la antigua civilización minoica."
                ),
                Turism(
                    id = 14,
                    name = "Sydney Opera House",
                    ubication = "Bennelong Point, Sydney NSW 2000, Australia",
                    coord = "Sídney, Australia",
                    photo = "https://ychef.files.bbci.co.uk/1280x720/p0gp95cq.jpg",
                    description = "La Casa de la Ópera de Sídney es uno de los edificios más emblemáticos del mundo y un ícono de la arquitectura contemporánea. Inaugurada en 1973, es conocida por sus distintivas conchas blancas que se asemejan a velas o caparazones. Además de su arquitectura única, es un importante centro cultural y sede de conciertos, obras de teatro y representaciones operísticas."
                ),
            )
        }
        listTurism = response

        return flowOf(response)
    }

    suspend fun getTurismById(id: Int) : StateFlow<Turism?> {
        val data: MutableStateFlow<Turism?> = MutableStateFlow(null)
        getTurismList().collect() {
            list -> val turism = list.find {
                it.id == id
            }
            data.value = turism
        }
        return data
    }
}
