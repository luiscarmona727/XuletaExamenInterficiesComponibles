package cat.montilivi.xuleta.ui.pantalles

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.XuletaApplication

/**
 * QUÉ ES: Carga un JSON en segundo plano y lo muestra como jerarquía.
 * SE USA: LaunchedEffect + suspend + LazyColumn + 'Carregant...'.
 * ORIGEN: carregadedadesdelsguerrers / PantallaDeComprovacio.kt
 */
/** Línia de la llista: el nivell (1, 2 o 3) decideix el marge i l'estil del text. */
private class Linia(val nivell: Int, val text: String)

/**
 * Pantalla de text que mostra tota la jerarquia (universitats > facultats > assignatures)
 * llegida del repositori, per comprovar que les dades i les relacions són correctes.
 */
@Composable
fun PantallaDeComprovacio(padding: PaddingValues, modifier: Modifier = Modifier) {
    val repositori = (LocalContext.current.applicationContext as XuletaApplication).repositori
    var linies by remember { mutableStateOf<List<Linia>?>(null) }

    LaunchedEffect(Unit) {
        val resultat = mutableListOf<Linia>()
        repositori.obtenirUniversitats().forEach { u ->
            resultat += Linia(1, "${u.nom} (${u.sigles} · ${u.titularitat} · ${u.ciutat})")
            repositori.obtenirFacultatsDeUniversitat(u.id).forEach { f ->
                val assignatures = repositori.obtenirAssignaturesDeFacultat(f.id)
                resultat += Linia(
                    2,
                    "${f.nom} (${f.sigles} · ${f.area} · ${assignatures.size} assignatures)",
                )
                assignatures.forEach { a ->
                    val marca = if (!a.obligatoria) " · OPTATIVA" else ""
                    resultat += Linia(
                        3,
                        "${a.nom} (${a.codi} · ${a.modalitat} · ${a.credits} cr)$marca",
                    )
                }
            }
        }
        linies = resultat
    }

    val llista = linies
    if (llista == null) {
        Box(modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text("Carregant les dades...")
        }
    } else {
        LazyColumn(modifier.fillMaxSize().padding(padding)) {
            items(llista) { linia ->
                val estil = when (linia.nivell) {
                    1 -> MaterialTheme.typography.titleLarge
                    2 -> MaterialTheme.typography.titleMedium
                    else -> MaterialTheme.typography.bodyMedium
                }
                Text(
                    text = linia.text,
                    style = estil,
                    modifier = Modifier.padding(start = (24 * (linia.nivell - 1)).dp, top = 4.dp, bottom = 4.dp, end = 8.dp),
                )
            }
        }
    }
}
