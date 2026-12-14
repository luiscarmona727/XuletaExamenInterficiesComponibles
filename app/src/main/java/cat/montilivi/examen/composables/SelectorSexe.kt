package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.Sexe

/**
 * QUÉ ES: Dos selectores de 2 opciones: con casillas y con interruptor.
 * SE USA: Checkbox con selectable y Switch.
 * ORIGEN: componibles-stateless / composables/SelectorSexe.kt
 */
@Composable
fun SelectorSexeCaselles(
    sexe: Sexe,
    onSexeChange: (Sexe) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Sexe.entries.forEach { opcio ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .selectable(
                        selected = (sexe == opcio),
                        onClick = { onSexeChange(opcio) },
                        role = Role.Checkbox
                    )
            ) {
                Checkbox(
                    checked = (sexe == opcio),
                    onCheckedChange = null
                )
                Text(
                    text = opcio.nom,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}

@Composable
fun SelectorSexeSwitch(
    sexe: Sexe,
    onSexeChange: (Sexe) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = Sexe.HOME.nom)
        Switch(
            checked = (sexe == Sexe.DONA),
            onCheckedChange = { isChecked ->
                onSexeChange(if (isChecked) Sexe.DONA else Sexe.HOME)
            }
        )
        Text(text = Sexe.DONA.nom)
    }
}

@Preview(showBackground = true)
@Composable
fun SelectorSexeCasellesPreview() {
    var sexe by remember { mutableStateOf(Sexe.DONA) }
    SelectorSexeCaselles(sexe = sexe, onSexeChange = { sexe = it })
}

@Preview(showBackground = true)
@Composable
fun SelectorSexeSwitchPreview() {
    var sexe by remember { mutableStateOf(Sexe.DONA) }
    SelectorSexeSwitch(sexe = sexe, onSexeChange = { sexe = it })
}
