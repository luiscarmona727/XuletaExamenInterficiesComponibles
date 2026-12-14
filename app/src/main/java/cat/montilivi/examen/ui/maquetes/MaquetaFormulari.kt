package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.BotoEnviament
import cat.montilivi.examen.composables.CampFormulari
import cat.montilivi.examen.dades.colors
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Taronja
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Formulario de contacto con campos, checkbox y botones.
 * SE USA: TextField, Checkbox y weight para dar más alto a un campo.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici4
 */
@Composable
fun MaquetaFormulari(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Fosc)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        CampFormulari("Nom (*)", modifier = Modifier.weight(1f))
        CampFormulari("Cognom (*)", modifier = Modifier.weight(1f))
        CampFormulari("Correu electrònic (*)", modifier = Modifier.weight(1f))
        CampFormulari("Missatge (*)", modifier = Modifier.weight(8f))
        Row( modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ){
            var estat = remember() {mutableStateOf(false)}
            Checkbox(
                checked = estat.value,
                onCheckedChange = { estat.value = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Taronja,
                    uncheckedColor = GrisClar,
                    checkmarkColor = Fosc
                )
            )
            Text(
                text="Subscriu-me per correu",
                color = Color.White,
            )
        }
        CampFormulari("Url del servidor (*)", modifier = Modifier.weight(1f))
        Row( modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            BotoEnviament("Confirma", modifier = Modifier.weight(1f))
            BotoEnviament("Rebutja", modifier = Modifier.weight(1f))
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaFormulariPreview(){
    ExamenTheme(){
        MaquetaFormulari()
    }
}
