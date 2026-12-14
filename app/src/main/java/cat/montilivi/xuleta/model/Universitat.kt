package cat.montilivi.xuleta.model

import kotlinx.serialization.Serializable

/**
 * Universitat (nivell 1 de la jerarquia).
 *
 * Té una llista d'ids de [Facultat] (nivell 2): cada facultat apunta de tornada a la universitat
 * amb el seu `idUniversitat`.
 *
 * @property id identificador únic, per exemple `"U-01"`.
 * @property email adreça de contacte de la universitat.
 * @property alias nom alternatiu; `null` si no en té.
 * @property anyFundacio any de fundació (al JSON, entre 1284 i 1703).
 * @property dataInauguracio data en format `AAAA-MM-DD`.
 * @property nombreEstudiants nombre d'estudiants matriculats (enter positiu).
 * @property pressupostAnualMilions pressupost anual en milions (decimal positiu).
 * @property puntuacio valoració de la universitat, de 0 a 100.
 * @property teCampusInternacional `true` si té campus a l'estranger; per defecte `false`.
 * @property logo URL d'una imatge quadrada de 200x200 píxels.
 * @property colorCorporatiu color en format hexadecimal `#RRGGBB`.
 * @property idiomes idiomes en què s'hi ensenya; buit si no se n'indiquen.
 * @property facultats ids de les [Facultat] que en depenen; buit si no en té.
 */
@Serializable
data class Universitat(
    val id: String,
    val nom: String,
    val sigles: String,
    val ciutat: String,
    val email: String,
    val descripcio: String,
    val alias: String? = null,
    val anyFundacio: Int,
    val dataInauguracio: String,
    val nombreEstudiants: Int,
    val pressupostAnualMilions: Double,
    val puntuacio: Int,
    val titularitat: Titularitat,
    val teCampusInternacional: Boolean = false,
    val logo: String,
    val colorCorporatiu: String = "#1976D2",
    val idiomes: List<String> = emptyList(),
    val facultats: List<String> = emptyList(),
) {
    /** `true` si la universitat té [alias]. */
    val teAlias: Boolean get() = alias != null

    /** Tipus de titularitat de la universitat. */
    enum class Titularitat { PUBLICA, PRIVADA, CONCERTADA, CONSORCIADA }
}
