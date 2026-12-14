package cat.montilivi.examen.dades

import cat.montilivi.examen.model.Assignatura
import cat.montilivi.examen.model.Facultat
import cat.montilivi.examen.model.Universitat

/**
 * Origen de dades de l'app. Les pantalles només coneixen aquesta interfície,
 * no saben d'on surten les dades (fitxer JSON, API...).
 */
interface RepositoriDeUniversitats {

    /** Retorna totes les universitats (nivell 1). */
    suspend fun obtenirUniversitats(): List<Universitat>

    /** Retorna la universitat amb l'[id] donat, o `null` si no n'hi ha cap. */
    suspend fun obtenirUniversitat(id: String): Universitat?

    /** Retorna totes les facultats (nivell 2). */
    suspend fun obtenirFacultats(): List<Facultat>

    /** Retorna la facultat amb l'[id] donat, o `null` si no n'hi ha cap. */
    suspend fun obtenirFacultat(id: String): Facultat?

    /** Retorna les facultats que pertanyen a la universitat [idUniversitat]. */
    suspend fun obtenirFacultatsDeUniversitat(idUniversitat: String): List<Facultat>

    /** Retorna totes les assignatures (nivell 3). */
    suspend fun obtenirAssignatures(): List<Assignatura>

    /** Retorna l'assignatura amb l'[id] donat, o `null` si no n'hi ha cap. */
    suspend fun obtenirAssignatura(id: String): Assignatura?

    /** Retorna les assignatures que pertanyen a la facultat [idFacultat]. */
    suspend fun obtenirAssignaturesDeFacultat(idFacultat: String): List<Assignatura>
}
