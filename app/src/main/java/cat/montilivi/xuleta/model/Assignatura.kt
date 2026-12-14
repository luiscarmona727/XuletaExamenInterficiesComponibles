package cat.montilivi.xuleta.model

import kotlinx.serialization.Serializable

/**
 * Assignatura (nivell 3 de la jerarquia).
 *
 * Pertany a una [Facultat] (per `idFacultat`); la facultat la referencia a la seva llista `assignatures`.
 *
 * @property id identificador únic, per exemple `"A0062"`.
 * @property codi codi acadèmic de l'assignatura.
 * @property continguts temari, en forma de text lliure.
 * @property idFacultat id de la [Facultat] que la imparteix.
 * @property credits crèdits ECTS (al JSON, de 3.0 a 12.0).
 * @property horesSetmanals hores de classe per setmana (al JSON, de 2 a 8).
 * @property curs curs en què s'imparteix (de 1 a 4).
 * @property dificultat dificultat en una barra percentual, de 0 a 100.
 * @property dataInici data d'inici en format `AAAA-MM-DD`.
 * @property obligatoria `false` si és optativa; per defecte `true`.
 * @property notaMinimaAprovacio nota mínima per aprovar, de 0 a 10 (al JSON, entre 4.0 i 5.0); per defecte 5.0.
 * @property imatge URL d'una imatge de l'assignatura.
 * @property colorIdentificador color en format hexadecimal `#RRGGBB`.
 * @property etiquetes etiquetes temàtiques; buit si no en té.
 * @property competencies competències que desenvolupa; buit si no en té.
 * @property observacions avís o recomanació per a l'alumnat; `null` vol dir que no n'hi ha.
 * @property caracteristiques activitats especials que inclou; buit si no en té.
 */
@Serializable
data class Assignatura(
    val id: String,
    val nom: String,
    val codi: String,
    val descripcio: String,
    val continguts: String,
    val idFacultat: String,
    val credits: Double,
    val horesSetmanals: Int,
    val curs: Int,
    val dificultat: Int,
    val dataInici: String,
    val modalitat: Modalitat,
    val obligatoria: Boolean = true,
    val notaMinimaAprovacio: Double = 5.0,
    val imatge: String,
    val colorIdentificador: String = "#F57C00",
    val etiquetes: List<String> = emptyList(),
    val competencies: List<String> = emptyList(),
    val observacions: String? = null,
    val caracteristiques: Set<Caracteristica> = emptySet(),
) {
    /** Hores totals estimades de dedicació (25 hores per crèdit). */
    val horesTotalsEstimades: Int get() = (credits * 25).toInt()

    /** Forma en què s'imparteix l'assignatura. */
    enum class Modalitat { PRESENCIAL, SEMIPRESENCIAL, EN_LINIA, DUAL }

    /** Activitats especials que pot incloure una assignatura. */
    enum class Caracteristica {
        PROJECTE,
        PRACTIQUES,
        TREBALL_GRUPAL,
        PRESENTACIONS,
    }
}
