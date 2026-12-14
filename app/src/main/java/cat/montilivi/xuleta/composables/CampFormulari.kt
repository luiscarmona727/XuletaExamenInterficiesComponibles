package cat.montilivi.xuleta.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

/**
 * QUÉ ES: TextField con placeholder que guarda su propio texto (stateful).
 * SE USA: Formularios rápidos en los que no necesitas leer el valor desde fuera.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici4
 */
@Composable
fun CampFormulari(
    placeholderText: String,
    modifier: Modifier = Modifier
){
    var entrada = remember() {mutableStateOf("")}
    TextField(
        value = entrada.value,
        onValueChange = { entrada.value = it },
        placeholder = { Text(text = placeholderText) },
        modifier = modifier.fillMaxWidth()
    )
}
