package cat.montilivi.examen

import android.app.Application
import cat.montilivi.examen.dades.RepositoriDeUniversitats
import cat.montilivi.examen.dades.RepositoriDeUniversitatsJson

/** Classe Application: crea una sola vegada el repositori que comparteixen totes les pantalles. */
class ExamenApplication : Application() {

    /** Repositori únic de l'app, creat la primera vegada que es demana. */
    val repositori: RepositoriDeUniversitats by lazy { RepositoriDeUniversitatsJson(this) }
}
