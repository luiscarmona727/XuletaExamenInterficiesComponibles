package cat.montilivi.examen.model

import kotlinx.serialization.Serializable

/**
 * Facultat (nivell 2 de la jerarquia).
 *
 * Pertany a una [Universitat] (per `idUniversitat`) i té una llista d'ids d'[Assignatura] (nivell 3),
 * que apunten de tornada a la facultat amb el seu `idFacultat`.
 *
 * @property id identificador únic, per exemple `"F-001"`.
 * @property alias nom alternatiu; `null` si no en té.
 * @property idUniversitat id de la [Universitat] a la qual pertany.
 * @property anyCreacio any de creació (al JSON, entre 2006 i 2020).
 * @property dataCreacio data en format `AAAA-MM-DD`.
 * @property nombreProfessors nombre de professors (enter positiu).
 * @property nombreEstudiants nombre d'estudiants (enter positiu).
 * @property superficieMetresQuadrats superfície en metres quadrats (decimal positiu).
 * @property pressupostMilions pressupost en milions (decimal positiu).
 * @property valoracioDocencia valoració de la docència, de 0 a 100.
 * @property activa `false` si la facultat ja no està en funcionament; per defecte `true`.
 * @property foto URL d'una fotografia de la facultat.
 * @property color color en format hexadecimal `#RRGGBB`.
 * @property titulacions noms de les titulacions que s'hi ofereixen; buit si no n'hi ha.
 * @property assignatures ids de les [Assignatura] que s'hi imparteixen; buit si no en té.
 */
@Serializable
data class Facultat(
    val id: String,
    val nom: String,
    val sigles: String,
    val campus: String,
    val descripcio: String,
    val historia: String,
    val alias: String? = null,
    val idUniversitat: String,
    val anyCreacio: Int,
    val dataCreacio: String,
    val nombreProfessors: Int,
    val nombreEstudiants: Int,
    val superficieMetresQuadrats: Double,
    val pressupostMilions: Double,
    val valoracioDocencia: Int,
    val area: Area,
    val activa: Boolean = true,
    val foto: String,
    val color: String = "#388E3C",
    val titulacions: List<String> = emptyList(),
    val assignatures: List<String> = emptyList(),
) {
    /** Estudiants per professor; 0 si no hi ha professors. */
    val ratioEstudiantsProfessor: Double
        get() = if (nombreProfessors == 0) 0.0 else nombreEstudiants.toDouble() / nombreProfessors

    /** Àrea de coneixement de la facultat. */
    enum class Area { CIENCIES, SALUT, ENGINYERIA, HUMANITATS, CIENCIES_SOCIALS, ARTS }
}
