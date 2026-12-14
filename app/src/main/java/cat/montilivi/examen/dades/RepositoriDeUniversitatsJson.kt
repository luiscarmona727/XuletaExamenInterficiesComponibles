package cat.montilivi.examen.dades

import android.content.Context
import cat.montilivi.examen.R
import cat.montilivi.examen.model.Assignatura
import cat.montilivi.examen.model.ConjuntDeDades
import cat.montilivi.examen.model.Facultat
import cat.montilivi.examen.model.Universitat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

/**
 * Implementació de [RepositoriDeUniversitats] que llegeix `res/raw/dades.json`.
 * El fitxer només es llegeix la primera vegada; després les dades es guarden en memòria.
 *
 * @param context qualsevol context; se'n guarda només l'`applicationContext`.
 */
class RepositoriDeUniversitatsJson(context: Context) : RepositoriDeUniversitats {

    private val appContext: Context = context.applicationContext
    private val json = Json { ignoreUnknownKeys = true }
    private val mutex = Mutex()
    private var dadesEnMemoria: ConjuntDeDades? = null

    private suspend fun dades(): ConjuntDeDades = mutex.withLock {
        dadesEnMemoria ?: withContext(Dispatchers.IO) {
            val text = appContext.resources.openRawResource(R.raw.dades)
                .bufferedReader().use { it.readText() }
            json.decodeFromString<ConjuntDeDades>(text)
        }.also { dadesEnMemoria = it }
    }

    override suspend fun obtenirUniversitats(): List<Universitat> = dades().universitats

    override suspend fun obtenirUniversitat(id: String): Universitat? =
        dades().universitats.firstOrNull { it.id == id }

    override suspend fun obtenirFacultats(): List<Facultat> = dades().facultats

    override suspend fun obtenirFacultat(id: String): Facultat? =
        dades().facultats.firstOrNull { it.id == id }

    override suspend fun obtenirFacultatsDeUniversitat(idUniversitat: String): List<Facultat> =
        dades().facultats.filter { it.idUniversitat == idUniversitat }

    override suspend fun obtenirAssignatures(): List<Assignatura> = dades().assignatures

    override suspend fun obtenirAssignatura(id: String): Assignatura? =
        dades().assignatures.firstOrNull { it.id == id }

    override suspend fun obtenirAssignaturesDeFacultat(idFacultat: String): List<Assignatura> =
        dades().assignatures.filter { it.idFacultat == idFacultat }
}
