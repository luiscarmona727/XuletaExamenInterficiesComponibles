package cat.montilivi.xuleta.ui.theme

import cat.montilivi.xuleta.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Lletra per a títols. Només té un gruix. */
val SourceSerif4 = FontFamily(
    Font(R.font.source_serif_4_regular)
)

/** Lletra per als textos. Un fitxer per a cada gruix. */
val SourceSans3 = FontFamily(
    Font(R.font.source_sans_3_regular, FontWeight.Normal),
    Font(R.font.source_sans_3_medium, FontWeight.Medium),
    Font(R.font.source_sans_3_bold, FontWeight.Bold),
)

/**
 * Estils de text de l'app: es manté la mida i el gruix de cada estil de Material 3 i només
 * se'n canvia la font.
 * - display, headline i titleLarge (títols grans): Source Serif 4.
 * - titleMedium, titleSmall, body i label (la resta): Source Sans 3.
 */
private val perDefecte = Typography()
val Typography = Typography(
    displayLarge = perDefecte.displayLarge.copy(fontFamily = SourceSerif4),
    displayMedium = perDefecte.displayMedium.copy(fontFamily = SourceSerif4),
    displaySmall = perDefecte.displaySmall.copy(fontFamily = SourceSerif4),

    headlineLarge = perDefecte.headlineLarge.copy(fontFamily = SourceSerif4),
    headlineMedium = perDefecte.headlineMedium.copy(fontFamily = SourceSerif4),
    headlineSmall = perDefecte.headlineSmall.copy(fontFamily = SourceSerif4),

    titleLarge = perDefecte.titleLarge.copy(fontFamily = SourceSerif4),
    titleMedium = perDefecte.titleMedium.copy(fontFamily = SourceSans3),
    titleSmall = perDefecte.titleSmall.copy(fontFamily = SourceSans3),

    bodyLarge = perDefecte.bodyLarge.copy(fontFamily = SourceSans3),
    bodyMedium = perDefecte.bodyMedium.copy(fontFamily = SourceSans3),
    bodySmall = perDefecte.bodySmall.copy(fontFamily = SourceSans3),

    labelLarge = perDefecte.labelLarge.copy(fontFamily = SourceSans3),
    labelMedium = perDefecte.labelMedium.copy(fontFamily = SourceSans3),
    labelSmall = perDefecte.labelSmall.copy(fontFamily = SourceSans3),
)
