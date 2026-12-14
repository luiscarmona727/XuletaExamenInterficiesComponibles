package cat.montilivi.xuleta.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * QUÉ ES: Menú principal: una columna de botones con scroll.
 * SE USA: Recibe una lambda por botón; no conoce la navegación.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaInici.kt
 */
@Composable
fun PantallaInici(
    onClickFilaBotons: () -> Unit,
    onClickCalculadora: () -> Unit,
    onClickImatgeText: () -> Unit,
    onClickFormulari: () -> Unit,
    onClickDiccionari: () -> Unit,
    onClickDuesColumnes: () -> Unit,
    onClickMenuSeccions: () -> Unit,
    onClickSexe: () -> Unit,
    onClickNivellAngles: () -> Unit,
    onClickNumero: () -> Unit,
    onClickEdat: () -> Unit,
    onClickPreu: () -> Unit,
    onClickComboBox: () -> Unit,
    onClickMultiSelector: () -> Unit,
    onClickPizza: () -> Unit,
    onClickDades: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onClickFilaBotons, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 1 · Fila de botons")
        }
        Button(onClick = onClickCalculadora, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 2 · Calculadora")
        }
        Button(onClick = onClickImatgeText, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 3 · Imatge i text")
        }
        Button(onClick = onClickFormulari, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 4 · Formulari")
        }
        Button(onClick = onClickDiccionari, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 5 · Diccionari")
        }
        Button(onClick = onClickDuesColumnes, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 6 · Dues columnes")
        }
        Button(onClick = onClickMenuSeccions, modifier = Modifier.fillMaxWidth()) {
            Text("Maqueta 7 · Menú de seccions")
        }
        Button(onClick = onClickSexe, modifier = Modifier.fillMaxWidth()) {
            Text("Selector de sexe")
        }
        Button(onClick = onClickNivellAngles, modifier = Modifier.fillMaxWidth()) {
            Text("Nivell d'anglès")
        }
        Button(onClick = onClickNumero, modifier = Modifier.fillMaxWidth()) {
            Text("Número")
        }
        Button(onClick = onClickEdat, modifier = Modifier.fillMaxWidth()) {
            Text("Edat")
        }
        Button(onClick = onClickPreu, modifier = Modifier.fillMaxWidth()) {
            Text("Preu")
        }
        Button(onClick = onClickComboBox, modifier = Modifier.fillMaxWidth()) {
            Text("ComboBox")
        }
        Button(onClick = onClickMultiSelector, modifier = Modifier.fillMaxWidth()) {
            Text("Selector múltiple")
        }
        Button(onClick = onClickPizza, modifier = Modifier.fillMaxWidth()) {
            Text("Configurador de pizza")
        }
        Button(onClick = onClickDades, modifier = Modifier.fillMaxWidth()) {
            Text("Dades des de JSON")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaIniciPreview() {
    PantallaInici({}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {})
}
