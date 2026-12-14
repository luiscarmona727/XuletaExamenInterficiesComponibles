package cat.montilivi.examen.navegacio

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cat.montilivi.examen.ui.maquetes.MaquetaCalculadora
import cat.montilivi.examen.ui.maquetes.MaquetaDiccionari
import cat.montilivi.examen.ui.maquetes.MaquetaDuesColumnes
import cat.montilivi.examen.ui.maquetes.MaquetaFilaBotons
import cat.montilivi.examen.ui.maquetes.MaquetaFormulari
import cat.montilivi.examen.ui.maquetes.MaquetaImatgeText
import cat.montilivi.examen.ui.maquetes.MaquetaMenuSeccions
import cat.montilivi.examen.ui.pantalles.PantallaComboBox
import cat.montilivi.examen.ui.pantalles.PantallaDeComprovacio
import cat.montilivi.examen.ui.pantalles.PantallaEdat
import cat.montilivi.examen.ui.pantalles.PantallaInici
import cat.montilivi.examen.ui.pantalles.PantallaMultiSelector
import cat.montilivi.examen.ui.pantalles.PantallaNivellAngles
import cat.montilivi.examen.ui.pantalles.PantallaNumero
import cat.montilivi.examen.ui.pantalles.PantallaPizza
import cat.montilivi.examen.ui.pantalles.PantallaPreu
import cat.montilivi.examen.ui.pantalles.PantallaSexe
import kotlinx.serialization.Serializable

/**
 * QUÉ ES: Navegación con rutas tipadas (@Serializable).
 * SE USA: 1) crea el object Destí, 2) añade composable<Destí>, 3) navigate(Destí).
 * ORIGEN: componibles-stateless / navegacio/HostNavegacio.kt
 */
fun titolPantalla(desti: NavDestination?): String? = when {
    desti == null -> null
    desti.hasRoute<DestiFilaBotons>() -> "Maqueta 1 · Fila de botons"
    desti.hasRoute<DestiCalculadora>() -> "Maqueta 2 · Calculadora"
    desti.hasRoute<DestiImatgeText>() -> "Maqueta 3 · Imatge i text"
    desti.hasRoute<DestiFormulari>() -> "Maqueta 4 · Formulari"
    desti.hasRoute<DestiDiccionari>() -> "Maqueta 5 · Diccionari"
    desti.hasRoute<DestiDuesColumnes>() -> "Maqueta 6 · Dues columnes"
    desti.hasRoute<DestiMenuSeccions>() -> "Maqueta 7 · Menú de seccions"
    desti.hasRoute<DestiSexe>() -> "Selector de sexe"
    desti.hasRoute<DestiNivellAngles>() -> "Nivell d'anglès"
    desti.hasRoute<DestiNumero>() -> "Número"
    desti.hasRoute<DestiEdat>() -> "Edat"
    desti.hasRoute<DestiPreu>() -> "Preu"
    desti.hasRoute<DestiComboBox>() -> "ComboBox"
    desti.hasRoute<DestiMultiSelector>() -> "Selector múltiple"
    desti.hasRoute<DestiPizza>() -> "Configurador de pizza"
    desti.hasRoute<DestiDades>() -> "Dades des de JSON"
    else -> null
}

@Composable
fun HostNavegacio(controladorNavegacio: NavHostController) {
    NavHost(
        navController = controladorNavegacio,
        startDestination = DestiInici
    ) {
        composable<DestiInici> {
            PantallaInici(
                onClickFilaBotons = { controladorNavegacio.navigate(DestiFilaBotons) },
                onClickCalculadora = { controladorNavegacio.navigate(DestiCalculadora) },
                onClickImatgeText = { controladorNavegacio.navigate(DestiImatgeText) },
                onClickFormulari = { controladorNavegacio.navigate(DestiFormulari) },
                onClickDiccionari = { controladorNavegacio.navigate(DestiDiccionari) },
                onClickDuesColumnes = { controladorNavegacio.navigate(DestiDuesColumnes) },
                onClickMenuSeccions = { controladorNavegacio.navigate(DestiMenuSeccions) },
                onClickSexe = { controladorNavegacio.navigate(DestiSexe) },
                onClickNivellAngles = { controladorNavegacio.navigate(DestiNivellAngles) },
                onClickNumero = { controladorNavegacio.navigate(DestiNumero) },
                onClickEdat = { controladorNavegacio.navigate(DestiEdat) },
                onClickPreu = { controladorNavegacio.navigate(DestiPreu) },
                onClickComboBox = { controladorNavegacio.navigate(DestiComboBox) },
                onClickMultiSelector = { controladorNavegacio.navigate(DestiMultiSelector) },
                onClickPizza = { controladorNavegacio.navigate(DestiPizza) },
                onClickDades = { controladorNavegacio.navigate(DestiDades) },
            )
        }
        composable<DestiFilaBotons> { MaquetaFilaBotons() }
        composable<DestiCalculadora> { MaquetaCalculadora() }
        composable<DestiImatgeText> { MaquetaImatgeText() }
        composable<DestiFormulari> { MaquetaFormulari() }
        composable<DestiDiccionari> { MaquetaDiccionari() }
        composable<DestiDuesColumnes> { MaquetaDuesColumnes() }
        composable<DestiMenuSeccions> { MaquetaMenuSeccions() }
        composable<DestiSexe> { PantallaSexe() }
        composable<DestiNivellAngles> { PantallaNivellAngles() }
        composable<DestiNumero> { PantallaNumero() }
        composable<DestiEdat> { PantallaEdat() }
        composable<DestiPreu> { PantallaPreu() }
        composable<DestiComboBox> { PantallaComboBox() }
        composable<DestiMultiSelector> { PantallaMultiSelector() }
        composable<DestiPizza> { PantallaPizza() }
        composable<DestiDades> { PantallaDeComprovacio(PaddingValues(0.dp)) }
    }
}

@Serializable
object DestiInici

@Serializable
object DestiFilaBotons

@Serializable
object DestiCalculadora

@Serializable
object DestiImatgeText

@Serializable
object DestiFormulari

@Serializable
object DestiDiccionari

@Serializable
object DestiDuesColumnes

@Serializable
object DestiMenuSeccions

@Serializable
object DestiSexe

@Serializable
object DestiNivellAngles

@Serializable
object DestiNumero

@Serializable
object DestiEdat

@Serializable
object DestiPreu

@Serializable
object DestiComboBox

@Serializable
object DestiMultiSelector

@Serializable
object DestiPizza

@Serializable
object DestiDades
