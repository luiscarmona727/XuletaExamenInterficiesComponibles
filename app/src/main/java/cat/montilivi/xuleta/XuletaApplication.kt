package cat.montilivi.xuleta

import android.app.Application
import cat.montilivi.xuleta.dades.RepositoriDeUniversitats
import cat.montilivi.xuleta.dades.RepositoriDeUniversitatsJson

/** Classe Application: crea una sola vegada el repositori que comparteixen totes les pantalles. */
class XuletaApplication : Application() {

    /** Repositori únic de l'app, creat la primera vegada que es demana. */
    val repositori: RepositoriDeUniversitats by lazy { RepositoriDeUniversitatsJson(this) }
}
