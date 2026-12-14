package cat.montilivi.xuleta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cat.montilivi.xuleta.navegacio.HostNavegacio
import cat.montilivi.xuleta.navegacio.titolPantalla
import cat.montilivi.xuleta.ui.pantalles.BarraSuperior
import cat.montilivi.xuleta.ui.pantalles.ScaffoldPersonalitzat
import cat.montilivi.xuleta.ui.theme.XuletaTheme

/**
 * QUÉ ES: punto de entrada de la app: tema + Scaffold + barra superior + navegación.
 * SE USA: para probar una sola maqueta, cambia el contenido de setContent por, p. ej.,
 *         XuletaTheme { MaquetaFormulari() }
 * ORIGEN: componibles-stateless / Aplicacio.kt
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            XuletaTheme {
                val controladorNavegacio = rememberNavController()
                val entradaActual by controladorNavegacio.currentBackStackEntryAsState()
                val titol = titolPantalla(entradaActual?.destination)
                    ?: stringResource(R.string.app_name)
                ScaffoldPersonalitzat(
                    barraNavegacio = { BarraSuperior(titol) },
                    contingut = { padding ->
                        Column(Modifier.padding(padding)) {
                            HostNavegacio(controladorNavegacio = controladorNavegacio)
                        }
                    })
            }
        }
    }
}
