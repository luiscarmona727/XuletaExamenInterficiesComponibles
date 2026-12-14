# Chuleta · Diseño de interfaces (Jetpack Compose)

- [1. ¿Qué necesito? → qué maqueta abro](#1-qué-necesito--qué-maqueta-abro)
- [2. Crear el proyecto: plugins y librerías](#2-crear-el-proyecto-plugins-y-librerías)
- [3. Gradle completo que ya compila (para copiar)](#3-gradle-completo-que-ya-compila-para-copiar)
- [4. Estructuras](#4-estructuras)
- [5. Navegación en 4 pasos](#5-navegación-en-4-pasos)
- [6. Datos: JSON → modelo → repositorio → pantalla](#6-datos-json--modelo--repositorio--pantalla)
- [7. Modifier](#7-modifier)
- [8. Spacer, Arrangement, Alignment, unidades y colores](#8-spacer-arrangement-alignment-unidades-y-colores)
- [9. Componentes y sus parámetros](#9-componentes-y-sus-parámetros)
- [10. Estado y Kotlin útil](#10-estado-y-kotlin-útil)
- [11. Código · Maquetas](#11-código--maquetas)
- [12. Código · Composables](#12-código--composables)
- [13. Código · Pantallas](#13-código--pantallas)
- [14. Código · Navegación](#14-código--navegación)
- [15. Código · MainActivity, Application, datos y modelo](#15-código--mainactivity-application-datos-y-modelo)

## 1. ¿Qué necesito? → qué maqueta abro

| Me piden…                               | Abre                                             | Ojo                                             |
|-----------------------------------------|--------------------------------------------------|-------------------------------------------------|
| Fila de botones iguales / centrar algo  | `ui/maquetes/MaquetaFilaBotons`                  | Solo diseño                                     |
| Calculadora, teclado, rejilla           | `ui/maquetes/MaquetaCalculadora`                 | Solo diseño                                     |
| Imagen + texto largo con scroll         | `ui/maquetes/MaquetaImatgeText`                  |                                                 |
| Formulario de contacto                  | `ui/maquetes/MaquetaFormulari`                   | Botones sin acción; el texto se pierde al girar |
| Lista con selección y borrado           | `ui/maquetes/MaquetaDiccionari`                  | Añadir/editar NO está hecho                     |
| Dos columnas de texto                   | `ui/maquetes/MaquetaDuesColumnes`                |                                                 |
| Menú de secciones / pestañas            | `ui/maquetes/MaquetaMenuSeccions`                | No filtra el contenido                          |
| Elegir 1 de 2 (casillas / switch)       | `composables/SelectorSexe`                       |                                                 |
| Elegir 1 de N en línea (píldora)        | `composables/SelectorStateless`                  |                                                 |
| Desplegable                             | `composables/ComboBox`                           |                                                 |
| Elegir varias                           | `composables/MultiSelector`                      | Las dos listas deben medir lo mismo             |
| Slider de niveles                       | `composables/SliderNivellAngles`                 |                                                 |
| Contador + / −                          | `composables/ComptadorAmbLimits`                 |                                                 |
| Campo con validación                    | `composables/CampNumero`, `CampEdat`, `CampPreu` | La validación está en la Pantalla*              |
| Pantalla con varios controles + resumen | `ui/pantalles/PantallaPizza`                     | Usa remember: se pierde al girar                |
| Barra superior                          | `ui/pantalles/ScaffoldPersonalitzat`             |                                                 |
| Menú principal + navegación             | `navegacio/HostNavegacio`, `PantallaInici`       |                                                 |
| Cargar datos de un JSON                 | `dades/`, `model/`, `PantallaDeComprovacio`      |                                                 |

Para probar una sola maqueta, en `MainActivity` deja solo: `setContent { ExamenTheme { MaquetaFormulari() } }`.

Los anexos llevan cada fichero entero (`package`, `import` y previews): pégalos tal cual en la carpeta que indica el título. Falta solo `res/raw/dades.json` (está en el proyecto).

## 2. Crear el proyecto: plugins y librerías

Android Studio → New Project → Empty Activity → Name: Examen · Package name: cat.montilivi.examen (así pegas los ficheros sin tocarlos) → Minimum SDK 28 → Build configuration language: Kotlin DSL. Ya trae Compose y Material 3. Después añade lo que te haga falta y pulsa Sync Now.

### Los 3 plugins

| Plugin (id)                                 | Para qué                                    | ¿Viene ya?  |
|---------------------------------------------|---------------------------------------------|-------------|
| `com.android.application`                   | Compilar una app Android                    | Sí          |
| `org.jetbrains.kotlin.plugin.compose`       | Compilador de Compose                       | Sí          |
| `org.jetbrains.kotlin.plugin.serialization` | `@Serializable`: rutas de navegación y JSON | NO, añádelo |

### Librerías que se añaden a mano

| Si te piden…                           | Librería (alias en libs)                                                            | Plugin serialization |
|----------------------------------------|-------------------------------------------------------------------------------------|----------------------|
| Navegar entre pantallas                | `androidx.navigation.compose` + `kotlinx.serialization.json`                        | Sí                   |
| Leer un JSON                           | `kotlinx.serialization.json`                                                        | Sí                   |
| Iconos (ChildCare, Euro, CheckCircle…) | `androidx.compose.material.icons.extended`                                          | No                   |
| Tamaño de ventana                      | `androidx.compose.adaptive` (declarada, sin código en los repos)                    | No                   |
| Imágenes de Internet                   | `coil.compose` + `coil.network.okhttp` + permiso INTERNET (sin código en los repos) | No                   |

### Añadir algo: 3 sitios, en este orden

1) `gradle/libs.versions.toml`

```toml
[versions]
navigationCompose = "2.9.6"
kotlinxSerializationJson = "1.9.0"
materialIconsExtended = "1.7.8"

[libraries]
androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }
kotlinx-serialization-json = { group = "org.jetbrains.kotlinx", name = "kotlinx-serialization-json", version.ref = "kotlinxSerializationJson" }
androidx-compose-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended", version.ref = "materialIconsExtended" }

[plugins]
kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
```

2) `build.gradle.kts` de la raíz

```kotlin
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}
```

3) `app/build.gradle.kts` (los guiones del toml se escriben como puntos)

```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)   // SIN apply false
}
dependencies {
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.androidx.compose.material.icons.extended)
}
```

OJO: `apply false` solo va en el `build.gradle.kts` de la raíz. Si lo pones también en el de `app`, el plugin no se activa: compila sin errores pero la app se cierra al abrir con `SerializationException: Serializer for class 'DestiInici' is not found`.

Si la app se cierra al abrir, busca `FATAL EXCEPTION` en Logcat: la línea siguiente dice el motivo.

Alternativa del proyecto stateless (mejor la de arriba: el plugin debe ir a la par con la versión de Kotlin):

```kotlin
// raíz: kotlin("plugin.serialization") version "2.0.21"  (dentro de plugins, y también en app)
val nav_version = "2.10.2"
implementation("androidx.navigation:navigation-compose:${nav_version}")
implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
```

### AndroidManifest.xml (solo si hace falta)

```xml
<uses-permission android:name="android.permission.INTERNET" />   <!-- antes de <application> -->
<application android:name=".ExamenApplication" ...>             <!-- si usas clase Application -->
```

## 3. Gradle completo que ya compila (para copiar)

`gradle/libs.versions.toml`

```toml
[versions]
agp = "9.5.1"
coreKtx = "1.17.0"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
lifecycleRuntimeKtx = "2.10.0"
activityCompose = "1.12.2"
kotlin = "2.3.0"
composeBom = "2026.02.01"
navigationCompose = "2.9.6"
kotlinxSerializationJson = "1.9.0"
materialIconsExtended = "1.7.8"
coil = "3.3.0"
adaptive = "1.2.0"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
junit = { group = "junit", name = "junit", version.ref = "junit" }
androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-compose-ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }
androidx-compose-ui-test-junit4 = { group = "androidx.compose.ui", name = "ui-test-junit4" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-compose-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended", version.ref = "materialIconsExtended" }
androidx-compose-adaptive = { group = "androidx.compose.material3.adaptive", name = "adaptive", version.ref = "adaptive" }
androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }
kotlinx-serialization-json = { group = "org.jetbrains.kotlinx", name = "kotlinx-serialization-json", version.ref = "kotlinxSerializationJson" }
coil-compose = { group = "io.coil-kt.coil3", name = "coil-compose", version.ref = "coil" }
coil-network-okhttp = { group = "io.coil-kt.coil3", name = "coil-network-okhttp", version.ref = "coil" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
```

Dependencias de `app/build.gradle.kts`

```kotlin
dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    // Navegación entre pantallas
    implementation(libs.androidx.navigation.compose)
    // Serialización (rutas de navegación y lectura de JSON)
    implementation(libs.kotlinx.serialization.json)
    // Todos los iconos de Material Design
    implementation(libs.androidx.compose.material.icons.extended)
    // Tamaño de la ventana (declarada en el proyecto de datos, aún sin usar)
    implementation(libs.androidx.compose.adaptive)
    // Imágenes de Internet (declaradas en el proyecto de datos, aún sin usar)
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
}
```

## 4. Estructuras

### Esqueleto de MainActivity con Scaffold

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaDeComprovacio(innerPadding)   // ¡usa siempre el padding!
                }
            }
        }
    }
}
```

### Scaffold con barra superior

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable

/**
 * QUÉ ES: Scaffold reutilizable con TopAppBar.
 * SE USA: Recibe composables como parámetro (slots).
 * ORIGEN: componibles-stateless / ui/pantalles/ScaffoldPersonalitzat.kt
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(titol: String) {
    TopAppBar(
        title = { Text(titol) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun ScaffoldPersonalitzat(
    barraNavegacio: @Composable () -> Unit,
    contingut: @Composable (padding: PaddingValues) -> Unit
) {
    Scaffold(
        topBar = barraNavegacio,
    ) { padding ->
        contingut(padding)
    }
}
```

### Column, Row, Box

| Contenedor   | Coloca                 | Alineación                                    |
|--------------|------------------------|-----------------------------------------------|
| `Column`     | de arriba a abajo      | `verticalArrangement` + `horizontalAlignment` |
| `Row`        | de izquierda a derecha | `horizontalArrangement` + `verticalAlignment` |
| `Box`        | uno encima de otro     | `contentAlignment`                            |
| `LazyColumn` | lista larga con scroll | `verticalArrangement`                         |

### Plantilla de pantalla típica

```kotlin
@Composable
fun PantallaX(modifier: Modifier = Modifier) {
    var text by rememberSaveable { mutableStateOf("") }   // estado aquí arriba
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        // componentes stateless: valor hacia abajo, evento hacia arriba
    }
}
```

### Cabecera fija + zona que ocupa el resto

```kotlin
Column(Modifier.fillMaxSize()) {
    Text("Título")                                  // tamaño propio
    Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) { /* contenido */ }
}
```

### Dos columnas iguales

```kotlin
Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
    Column(Modifier.weight(1f)) { }
    Column(Modifier.weight(1f)) { }
}
```

### LazyColumn

```kotlin
LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
    items(entrades, key = { it.id }) { entrada ->      // import androidx.compose.foundation.lazy.items
        ElementDiccionari(entrada, seleccionat = entrada.id == seleccionat, onClick = { })
    }
}
```

No metas un `LazyColumn` dentro de una `Column` con `verticalScroll`: la app se cierra.

## 5. Navegación en 4 pasos

```kotlin
// 1. Destino (una ruta por pantalla)
@Serializable object DestiInici
@Serializable object DestiEdat

// 2. Controlador
val controladorNavegacio = rememberNavController()

// 3. Mapa de pantallas
NavHost(navController = controladorNavegacio, startDestination = DestiInici) {
    composable<DestiInici> { PantallaInici(onClickEdat = { controladorNavegacio.navigate(DestiEdat) }) }
    composable<DestiEdat> { PantallaEdat() }
}

// 4. Título de la barra según la pantalla actual
val entradaActual by controladorNavegacio.currentBackStackEntryAsState()
val titol = when {
    entradaActual?.destination?.hasRoute<DestiEdat>() == true -> "Edat"
    else -> "Inici"
}
```

La pantalla no recibe el NavController: recibe lambdas `onClickX: () -> Unit`.

## 6. Datos: JSON → modelo → repositorio → pantalla

| Paso     | Qué                                                                              | Dónde                   |
|----------|----------------------------------------------------------------------------------|-------------------------|
| 1        | Fichero JSON                                                                     | `res/raw/dades.json`    |
| 2        | `@Serializable data class` con los mismos nombres que las claves                 | `model/`                |
| 3        | `interface` con funciones `suspend` + implementación que lee el fichero          | `dades/`                |
| 4        | Clase `Application` con `val repositori by lazy` + `android:name` en el manifest | `ExamenApplication`     |
| 5        | `LaunchedEffect(Unit)` que carga y guarda en un estado; mientras, 'Carregant...' | `PantallaDeComprovacio` |
| Previews | Objetos fijos de muestra                                                         | `dades/DadesDeMostra`   |

```kotlin
val text = context.resources.openRawResource(R.raw.dades).bufferedReader().use { it.readText() }
val dades = Json { ignoreUnknownKeys = true }.decodeFromString<ConjuntDeDades>(text)
```

```kotlin
val repositori = (LocalContext.current.applicationContext as ExamenApplication).repositori
var linies by remember { mutableStateOf<List<Linia>?>(null) }
LaunchedEffect(Unit) { linies = /* llamadas suspend al repositorio */ }
```

Los iconos de los enums están en `res/drawable` (prefijos `titularitat_`, `area_`, `modalitat_`, `caracteristica_`) y sus textos en `strings.xml`.

## 7. Modifier

| Modifier                                                          | Hace                                                                                        |
|-------------------------------------------------------------------|---------------------------------------------------------------------------------------------|
| `padding(16.dp)`                                                  | Margen por los 4 lados                                                                      |
| `padding(horizontal = 8.dp, vertical = 4.dp)`                     | Margen por ejes                                                                             |
| `padding(start =, top =, end =, bottom =)`                        | Margen por lados                                                                            |
| `fillMaxSize()` / `fillMaxWidth()` / `fillMaxHeight()`            | Ocupa todo / todo el ancho / todo el alto                                                   |
| `width(120.dp)` / `height(4.dp)` / `size(64.dp)`                  | Medida fija                                                                                 |
| `weight(1f)`                                                      | Reparte el espacio sobrante (solo dentro de Row/Column). weight 3 = triple que weight 1     |
| `height(IntrinsicSize.Min)`                                       | La Row mide lo que su hijo más alto; así otro puede usar fillMaxHeight()                    |
| `background(color)` / `background(color, shape)`                  | Fondo (con forma)                                                                           |
| `border(3.dp, Color.White, forma)`                                | Borde                                                                                       |
| `clip(RoundedCornerShape(4.dp))`                                  | Recorta a la forma (50 = píldora)                                                           |
| `clickable { }` / `clickable(enabled = actiu, onClick = onClick)` | Hace pulsable cualquier cosa                                                                |
| `selectable(selected, onClick, role = Role.Checkbox)`             | Fila entera seleccionable                                                                   |
| `verticalScroll(rememberScrollState())`                           | Scroll vertical                                                                             |
| `horizontalScroll(rememberScrollState())`                         | Scroll horizontal                                                                           |
| `systemBarsPadding()`                                             | No tapa las barras del sistema (si ya aplicas el padding del Scaffold, sobra: doble margen) |
| `then(if (x) Modifier.border(...) else Modifier)`                 | Modifier condicional                                                                        |

### El ORDEN importa (se aplica de arriba abajo)

```kotlin
Modifier
    .padding(horizontal = 8.dp)   // antes del fondo = margen EXTERIOR
    .background(Pissarra)
    .padding(8.dp)                // después del fondo = margen INTERIOR

Modifier.clip(forma).background(color).border(2.dp, c, forma).clickable { }.padding(10.dp)
```

### Pasar modifier a tus componentes

```kotlin
@Composable
fun BotoNumero(valor: String, modifier: Modifier = Modifier) {   // siempre con valor por defecto
    Button(onClick = {}, modifier = modifier.fillMaxHeight()) { Text(valor) }  // minúscula: el recibido
}
BotoNumero("1", Modifier.weight(1f))                             // el padre decide el tamaño
```

## 8. Spacer, Arrangement, Alignment, unidades y colores

```kotlin
Spacer(Modifier.height(4.dp))     // hueco vertical (en Column)
Spacer(Modifier.width(8.dp))      // hueco horizontal (en Row)
HorizontalDivider()               // línea separadora
```

| Valor                                    | Efecto                                                      |
|------------------------------------------|-------------------------------------------------------------|
| `Arrangement.spacedBy(8.dp)`             | Mismo hueco entre todos los hijos (en vez de muchos Spacer) |
| `Arrangement.SpaceBetween`               | Primero y último a los extremos                             |
| `Alignment.Center`                       | Centro (Box → contentAlignment)                             |
| `Alignment.CenterVertically`             | Centrado vertical en una Row                                |
| `Alignment.CenterHorizontally` / `Start` | En una Column                                               |

| Unidad | Uso                                            |
|--------|------------------------------------------------|
| `dp`   | Tamaños y márgenes                             |
| `sp`   | Texto                                          |
| `em`   | Texto relativo: `8.em`, `lineHeight = 1.25.em` |

### Colores y formas

```kotlin
val Fosc = Color(0xFF2D3142)      // 0xFF + RRGGBB, en ui/theme/Color.kt
color = Color.White / Color.Gray / Color.Transparent
color = MaterialTheme.colorScheme.primary          // onPrimary, primaryContainer, onPrimaryContainer,
                                                   // surfaceVariant, onSurfaceVariant, onSurface,
                                                   // onBackground, outline, outlineVariant, error
style = MaterialTheme.typography.bodyLarge         // bodyMedium, titleMedium, titleLarge,
                                                   // headlineSmall, displaySmall
shape = RoundedCornerShape(8.dp)   /   MaterialTheme.shapes.medium
```

En `Theme.kt`, `dynamicColor = true` usa los colores del móvil (Android 12+) y tapa los tuyos; en este proyecto está en `false`.

### Recursos

```kotlin
stringResource(R.string.boto_esborra)          // res/values/strings.xml
painterResource(R.drawable.area_salut)         // res/drawable
Font(R.font.source_sans_3_bold, FontWeight.Bold)   // res/font
```

## 9. Componentes y sus parámetros

```kotlin
Text(text = "Hola", color = Taronja, fontSize = 18.sp, fontWeight = FontWeight.Bold,
     textAlign = TextAlign.Center, lineHeight = 18.sp, style = MaterialTheme.typography.bodyLarge,
     modifier = Modifier.fillMaxWidth())            // textAlign necesita ancho

Button(onClick = { }, enabled = true, shape = RoundedCornerShape(8.dp),
       contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
       colors = ButtonDefaults.buttonColors(containerColor = Taronja, contentColor = Pissarra)
) { Text("Botón") }

TextField(value = valor, onValueChange = { if (it.length <= 20) onValorChange(it) },
          placeholder = { Text("Ayuda") }, singleLine = true,
          colors = TextFieldDefaults.colors(focusedContainerColor = Color.White,
                                            unfocusedContainerColor = Color.White))

OutlinedTextField(value = text, onValueChange = onTextChange, label = { Text("Edat") },
                  isError = (error != null), singleLine = true,
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),  // .Decimal
                  trailingIcon = { Icon(Icons.Filled.CheckCircle, contentDescription = "OK") })

Checkbox(checked = x, onCheckedChange = { x = it },
         colors = CheckboxDefaults.colors(checkedColor = Taronja, uncheckedColor = GrisClar, checkmarkColor = Fosc))
Switch(checked = x, onCheckedChange = { x = it })
Slider(value = v, onValueChange = { v = it }, valueRange = 0f..2f, steps = 1)   // steps = puntos intermedios

Icon(imageVector = Icons.Filled.Person, contentDescription = "Persona",
     tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(64.dp))
Image(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription = "Logo",
      contentScale = ContentScale.Fit)

TopAppBar(title = { Text(titol) }, colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.primary,
          titleContentColor = MaterialTheme.colorScheme.onPrimary))   // @OptIn(ExperimentalMaterial3Api::class)
```

## 10. Estado y Kotlin útil

| Código                                       | Cuándo                                                                     |
|----------------------------------------------|----------------------------------------------------------------------------|
| `remember { mutableStateOf(x) }`             | Sobrevive a la recomposición, NO al girar                                  |
| `rememberSaveable { mutableStateOf(x) }`     | También sobrevive al girar                                                 |
| `var t by ...`                               | Se usa `t` directamente. Imports: `runtime.getValue` y `runtime.setValue`  |
| `val e = remember { mutableStateOf(false) }` | Sin `by`: se usa `e.value`                                                 |
| `mutableIntStateOf(0)`                       | Estado Int                                                                 |
| `mutableStateOf<Int?>(null)`                 | Nada seleccionado                                                          |
| Stateless (state hoisting)                   | El componente recibe `valor` y `onValorChange`; el estado vive en el padre |

```kotlin
// LISTAS: nunca modificar; crear una nueva para que se redibuje
entrades = entrades.filter { it.id != id }
seleccions = seleccions.mapIndexed { i, v -> if (i == index) marcat else v }
seleccions = colors.map { true }
pizza = pizza.copy(quantitat = it)                       // data class
val triats = colors.filterIndexed { i, _ -> seleccions[i] }
triats.joinToString(", ")        lista.take(meitat) / lista.drop(meitat)
opcions.forEachIndexed { index, opcio -> }     Sexe.entries.forEach { }
repeat(categoria.simbols) { }    ingredients.count { it }

// VALIDAR
val num = text.toIntOrNull() ?: return "No es un número"
val preu = text.replace(',', '.').toDoubleOrNull()
if (num !in 1..100) return "Fuera de rango"
val etapa = when (num) { in 0..12 -> EtapaVida.NEN; in 13..64 -> EtapaVida.ADULT; else -> EtapaVida.ANCIA }
(1..100).random()          "%.2f".format(preu / 2)          valor.roundToInt().coerceIn(0, 2)
Calendar.getInstance().get(Calendar.DAY_OF_WEEK) - 1       // 0 = domingo
```

### @Preview

```kotlin
@Preview(showSystemUi = true)                                  // pantalla entera
@Preview(showBackground = true)                                // componente
@Preview(showBackground = true, backgroundColor = 0xFF2D3142)  // componente sobre fondo oscuro
@Composable
fun XPreview() { ExamenTheme { X() } }     // una función por caso: normal, vacío, texto largo
```

## 11. Código · Maquetas

### ui/maquetes/MaquetaCalculadora.kt

```kotlin
package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import cat.montilivi.examen.composables.BotoNumero
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Teclado de calculadora con pantalla arriba.
 * SE USA: Column/Row anidados repartidos con weight.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici2
 */
@Composable
fun MaquetaCalculadora(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Fosc)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            modifier = Modifier
                .background(color= Pissarra)
                .fillMaxWidth(),
            textAlign = TextAlign.End,
            text="1.10",
            color = Taronja,
            fontSize = 8.em
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(
                modifier = Modifier.weight(3f).fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("1", Modifier.weight(1f))
                    BotoNumero("2", Modifier.weight(1f))
                    BotoNumero("3", Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("4", Modifier.weight(1f))
                    BotoNumero("5", Modifier.weight(1f))
                    BotoNumero("6", Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("7", Modifier.weight(1f))
                    BotoNumero("8", Modifier.weight(1f))
                    BotoNumero("9", Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("0", Modifier.weight(1f))
                }
            }
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                BotoNumero("C", Modifier.weight(1f).fillMaxWidth())
                BotoNumero("+", Modifier.weight(1f).fillMaxWidth())
                BotoNumero("=", Modifier.weight(1f).fillMaxWidth())
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaCalculadoraPreview(){
    ExamenTheme(){
        MaquetaCalculadora()
    }
}
```

### ui/maquetes/MaquetaDiccionari.kt

```kotlin
package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.R
import cat.montilivi.examen.composables.CampAmbEtiqueta
import cat.montilivi.examen.composables.ElementDiccionari
import cat.montilivi.examen.dades.entrades
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Lista: seleccionar un elemento, verlo en los campos y borrarlo (añadir y editar no están hechos).
 * SE USA: LazyColumn + estado + selección por id.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici5
 */
@Composable
fun MaquetaDiccionari() {
    // Llista immutable: per canviar-la, se'n crea una de nova.
    var entrades by remember { mutableStateOf(entrades) }
    // Selecció guardada com a id (null = cap seleccionat).
    var seleccionat by rememberSaveable { mutableStateOf<Int?>(null) }
    var paraula by rememberSaveable { mutableStateOf("") }
    var traduccio by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fosc)
            .systemBarsPadding()
    ) {
        // Fila superior: camps a l'esquerra, botó gran a la dreta
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(8.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                CampAmbEtiqueta(
                    etiqueta = stringResource(R.string.etiqueta_paraula),
                    valor = paraula,
                    onValorChange = { paraula = it },
                    hint = stringResource(R.string.hint_camp)
                )
                Spacer(Modifier.height(4.dp))
                CampAmbEtiqueta(
                    etiqueta = stringResource(R.string.etiqueta_traduccio),
                    valor = traduccio,
                    onValorChange = { traduccio = it },
                    hint = stringResource(R.string.hint_camp)
                )
            }
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = {
                    val id = seleccionat
                    if (id != null) {
                        entrades = entrades.filter { it.id != id } // llista nova
                        seleccionat = null
                        paraula = ""
                        traduccio = ""
                    }
                },
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight()
            ) {
                Text(stringResource(R.string.boto_esborra), fontSize = 20.sp)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 8.dp)
                .background(Pissarra)
                .padding(8.dp)
        ) {
            Text(
                text = stringResource(R.string.titol_llista),
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                items(entrades, key = { it.id }) { entrada ->
                    ElementDiccionari(
                        entrada = entrada,
                        seleccionat = entrada.id == seleccionat,
                        onClick = {
                            if (seleccionat == entrada.id) {
                                seleccionat = null
                                paraula = ""
                                traduccio = ""
                            } else {
                                seleccionat = entrada.id
                                paraula = entrada.paraula
                                traduccio = entrada.traduccio
                            }
                        }
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaDiccionariPreview() {
    MaquetaDiccionari()
}
```

### ui/maquetes/MaquetaDuesColumnes.kt

```kotlin
package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.R
import cat.montilivi.examen.composables.DuesColumnesLayout
import cat.montilivi.examen.dades.articles
import cat.montilivi.examen.model.Article
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Título y artículos en dos columnas con scroll.
 * SE USA: Row con dos Column de weight(1f) dentro de un verticalScroll.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici6
 */
@Composable
fun MaquetaDuesColumnes(
    llistaArticles: List<Article> = articles
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fosc)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        Text(
            text = stringResource(R.string.titol_dues_columnes),
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        )

        DuesColumnesLayout(llistaArticles = llistaArticles)
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaDuesColumnesPreview() {
    ExamenTheme {
        MaquetaDuesColumnes()
    }
}
```

### ui/maquetes/MaquetaFilaBotons.kt

```kotlin
package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Tres botones iguales en una fila centrada.
 * SE USA: Box centrado + Row + weight(1f).
 * ORIGEN: introduccio-a-compose-1-2 / Exercici1
 */
@Composable
fun MaquetaFilaBotons() {
    Box(
        modifier = Modifier
            .padding(32.dp)
            .background(
                color = Fosc
            )
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .background(GrisClar),
            verticalAlignment= Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick={},
                colors= ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1F)
            ) {
                Text(
                    text="Primer Botó",
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick={},
                colors= ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1F)
            ) {
                Text(
                    text="Segon Botó",
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick={},
                colors= ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1F)
            ) {
                Text(
                    text="Tercer Botó",
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaFilaBotonsPreview(){
    ExamenTheme(){
        MaquetaFilaBotons()
    }
}
```

### ui/maquetes/MaquetaFormulari.kt

```kotlin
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
```

### ui/maquetes/MaquetaImatgeText.kt

```kotlin
package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.R
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Imagen arriba y texto largo con scroll abajo.
 * SE USA: Image + painterResource + verticalScroll. Cambia los weight para repartir la altura.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici3
 */
@Composable
fun MaquetaImatgeText(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Fosc)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Image(
            painter= painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Logo d'android",
            contentScale = ContentScale.Fit,
            modifier= Modifier
                .fillMaxWidth()
                .background(GrisClar)
                .weight(3F)
        )
        Text(
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                    "Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. " +
                    "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris " +
                    "nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in " +
                    "reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. " +
                    "Excepteur sint occaecat cupidatat non proident, sunt in culpa qui " +
                    "officia deserunt mollit anim id est laborum.\n\n" +
                    "Curabitur pretium tiddunt lacus. Nulla gravida orci a odio. " +
                    "Nullam varius, turpis et commodo pharetra, est eros bibendum elit, " +
                    "nec luctus magna felis sollicitudin mauris. Integer in mauris eu " +
                    "nibh euismod gravida. Duis ac tellus et risus vulputate vehicula.",
            color = Pissarra,
            fontSize = 30.sp,
            lineHeight = 1.25.em,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(Taronja)
                .weight(1f)
                .padding(8.dp)
                .verticalScroll(rememberScrollState())
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaImatgeTextPreview(){
    ExamenTheme(){
        MaquetaImatgeText()
    }
}
```

### ui/maquetes/MaquetaMenuSeccions.kt

```kotlin
package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.R
import cat.montilivi.examen.composables.DuesColumnesLayout
import cat.montilivi.examen.composables.MenuSeccions
import cat.montilivi.examen.dades.articles
import cat.montilivi.examen.model.Article
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Menú horizontal de secciones fijo y contenido con scroll.
 * SE USA: horizontalScroll + índice seleccionado guardado con rememberSaveable.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici7
 */
val seccionsResIds = listOf(
    R.string.menu_inici,
    R.string.menu_actualitat,
    R.string.menu_esports,
    R.string.menu_economia,
    R.string.menu_cultura,
    R.string.menu_oci,
)

@Composable
fun MaquetaMenuSeccions(
    llistaArticles: List<Article> = articles
) {
    var seccioSeleccionadaIndex by rememberSaveable { mutableIntStateOf(0) }
    val seccionsNoms = seccionsResIds.map { stringResource(it) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fosc)
            .systemBarsPadding()
    ) {
        Text(
            text = stringResource(R.string.titol_dues_columnes),
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp)
        )

        MenuSeccions(
            seccions = seccionsNoms,
            seccioSeleccionada = seccioSeleccionadaIndex,
            onSeccioSelected = { seccioSeleccionadaIndex = it }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            DuesColumnesLayout(llistaArticles = llistaArticles)
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaMenuSeccionsPreview() {
    ExamenTheme {
        MaquetaMenuSeccions()
    }
}
```

## 12. Código · Composables

### composables/Articles.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.dades.articles
import cat.montilivi.examen.model.Article
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Artículo, columna de artículos y reparto en dos columnas.
 * SE USA: Noticias, blogs, catálogos de texto.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici6
 */
@Composable
fun DuesColumnesLayout(
    llistaArticles: List<Article>,
    modifier: Modifier = Modifier
) {
    val meitat = llistaArticles.size / 2
    val articlesEsquerra = llistaArticles.take(meitat)
    val articlesDreta = llistaArticles.drop(meitat)

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ColumnaArticles(
            articles = articlesEsquerra,
            modifier = Modifier.weight(1f)
        )
        ColumnaArticles(
            articles = articlesDreta,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun ColumnaArticles(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(color = Pissarra, shape = RoundedCornerShape(4.dp))
            .padding(10.dp)
    ) {
        if (articles.isEmpty()) {
            Text(
                text = "Sense articles",
                color = GrisClar,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        } else {
            articles.forEachIndexed { index, article ->
                ElementArticle(article = article)
                if (index < articles.lastIndex) {
                    Text(
                        text = "--------------------",
                        color = Taronja,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ElementArticle(
    article: Article,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = article.titol,
            color = Taronja,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = article.text,
            color = Color.White,
            fontSize = 14.sp,
            lineHeight = 18.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF4F5D75)
@Composable
fun ElementArticlePreview() {
    ElementArticle(
        article = Article(
            id = 1,
            titol = "ARTICLE 1",
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor."
        )
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF4F5D75)
@Composable
fun ElementArticleTextLlargPreview() {
    ElementArticle(
        article = Article(
            id = 99,
            titol = "ARTICLE AMB TEXT MOLT LLARG",
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur."
        )
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun ColumnaArticlesPreview() {
    ColumnaArticles(
        articles = articles.take(3)
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun ColumnaArticlesBuidaPreview() {
    ColumnaArticles(
        articles = emptyList()
    )
}
```

### composables/BotoEnviament.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Botón ancho con los colores de la app.
 * SE USA: Confirmar / rechazar en formularios.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici4
 */
@Composable
fun BotoEnviament(valor: String, modifier: Modifier = Modifier){
    Button(
        onClick = {},
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Taronja,
            contentColor = Pissarra
        ),
        shape = RoundedCornerShape(8.dp),
    ){
        Text(
            text = valor,
            fontSize = 4.em
        )
    }
}
```

### composables/BotoNumero.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Botón cuadrado que llena su hueco.
 * SE USA: Teclados y rejillas; el tamaño se decide desde fuera con modifier.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici2
 */
@Composable
fun BotoNumero(
    valor: String,
    modifier: Modifier = Modifier
){
    Button(
        onClick = {},
        modifier = modifier.fillMaxHeight(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Taronja,
            contentColor = Pissarra
        ),
        shape = RoundedCornerShape(8.dp),
    ){
        Text(
            text = valor,
            fontSize = 8.em
        )
    }
}
```

### composables/CampAmbEtiqueta.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.dades.colors

/**
 * QUÉ ES: Etiqueta + TextField stateless con máximo de 20 caracteres.
 * SE USA: Cuando el padre necesita leer y cambiar el texto.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici5
 */
@Composable
fun CampAmbEtiqueta(
    etiqueta: String,
    valor: String,
    onValorChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = etiqueta, color = Color.White, fontSize = 14.sp)
        TextField(
            value = valor,
            onValueChange = { if (it.length <= 20) onValorChange(it) },
            placeholder = { Text(hint, color = Color.Gray) },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF2B2B3F)
@Composable
fun CampAmbEtiquetaPreview() {
    CampAmbEtiqueta("Paraula", "", {}, "Paraula (max 20 lletres)")
}

@Preview(showBackground = true, backgroundColor = 0xFF2B2B3F)
@Composable
fun CampAmbEtiquetaPlePreview() {
    CampAmbEtiqueta("Traducció", "Sky blue and green", {}, "Paraula (max 20 lletres)")
}
```

### composables/CampEdat.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Elderly
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.EtapaVida

/**
 * QUÉ ES: Campo numérico con icono según la etapa de vida.
 * SE USA: Validación + Icon que cambia con un when.
 * ORIGEN: componibles-stateless / composables/CampEdat.kt
 */
@Composable
fun CampEdat(
    edatText: String,
    onEdatChange: (String) -> Unit,
    etapa: EtapaVida?,
    error: String?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = edatText,
            onValueChange = onEdatChange,
            label = { Text("Edat") },
            isError = (error != null),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f)
        )

        if (etapa != null) {
            val icon = when (etapa) {
                EtapaVida.NEN -> Icons.Filled.ChildCare
                EtapaVida.ADULT -> Icons.Filled.Person
                EtapaVida.ANCIA -> Icons.Filled.Elderly
            }
            Icon(
                imageVector = icon,
                contentDescription = etapa.nom,
                modifier = Modifier.size(64.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CampEdatPreview() {
    CampEdat(
        edatText = "80",
        onEdatChange = {},
        etapa = EtapaVida.ANCIA,
        error = null
    )
}
```

### composables/CampFormulari.kt

```kotlin
package cat.montilivi.examen.composables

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
```

### composables/CampNumero.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview

/**
 * QUÉ ES: Campo numérico con icono de correcto/incorrecto.
 * SE USA: trailingIcon e isError.
 * ORIGEN: componibles-stateless / composables/CampNumero.kt
 */
@Composable
fun CampNumero(
    text: String,
    onTextChange: (String) -> Unit,
    label: String,
    correcte: Boolean?,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = text,
        onValueChange = onTextChange,
        label = { Text(label) },
        isError = (correcte == false),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        trailingIcon = {
            when (correcte) {
                true -> Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Número correcte",
                    tint = Color(0xFF4CAF50)
                )
                false -> Icon(
                    imageVector = Icons.Filled.Error,
                    contentDescription = "Número incorrecte",
                    tint = MaterialTheme.colorScheme.error
                )
                null -> {}
            }
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun CampNumeroPreview() {
    CampNumero(
        text = "42",
        onTextChange = {},
        label = "Número de l'1 al 100",
        correcte = true
    )
}
```

### composables/CampPreu.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Euro
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.CategoriaPreu

/**
 * QUÉ ES: Campo decimal con 1-3 iconos de euro.
 * SE USA: KeyboardType.Decimal y repeat().
 * ORIGEN: componibles-stateless / composables/CampPreu.kt
 */
@Composable
fun CampPreu(
    text: String,
    onTextChange: (String) -> Unit,
    categoria: CategoriaPreu?,
    error: String?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("Preu (euros)") },
            isError = (error != null),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.weight(1f)
        )

        if (categoria != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(categoria.simbols) { index ->
                    Icon(
                        imageVector = Icons.Filled.Euro,
                        contentDescription = if (index == 0) "Preu ${categoria.nom.lowercase()}" else null
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CampPreuPreview() {
    CampPreu(
        text = "37.50",
        onTextChange = {},
        categoria = CategoriaPreu.NORMAL,
        error = null
    )
}
```

### composables/ComboBox.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.diesSetmana

/**
 * QUÉ ES: Desplegable hecho a mano.
 * SE USA: Elegir una opción entre varias.
 * ORIGEN: componibles-stateless / composables/ComboBox.kt
 */
@Composable
fun ComboBox(
    opcions: List<String>,
    seleccionat: Int,
    onSeleccionatChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var desplegat by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = opcions[seleccionat],
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            )
            Button(onClick = { desplegat = !desplegat }) {
                Text(if (desplegat) "Amaga" else "Mostra")
            }
        }

        if (desplegat) {
            opcions.forEachIndexed { index, opcio ->
                val esSeleccionat = index == seleccionat
                Text(
                    text = opcio,
                    color = if (esSeleccionat) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (esSeleccionat) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                        .clickable {
                            onSeleccionatChange(index)
                            desplegat = false
                        }
                        .padding(16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComboBoxPreview() {
    var seleccionat by remember { mutableStateOf(1) }
    ComboBox(
        opcions = diesSetmana,
        seleccionat = seleccionat,
        onSeleccionatChange = { seleccionat = it }
    )
}
```

### composables/ComptadorAmbLimits.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * QUÉ ES: Contador + / − con mínimo y máximo.
 * SE USA: Cantidades.
 * ORIGEN: componibles-stateless / composables/ComptadorPizzes.kt
 */
@Composable
fun ComptadorAmbLimits(
    valor: Int,
    onValorChange: (Int) -> Unit,
    minim: Int,
    maxim: Int,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(8.dp)
    val potSumar = valor < maxim
    val potRestar = valor > minim

    Row(
        modifier = modifier
            .clip(forma)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .border(2.dp, MaterialTheme.colorScheme.primary, forma)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = valor.toString(),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(end = 8.dp)
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            BotoComptador("+", potSumar) { onValorChange(valor + 1) }
            BotoComptador("−", potRestar) { onValorChange(valor - 1) }
        }
    }
}

@Composable
private fun BotoComptador(text: String, actiu: Boolean, onClick: () -> Unit) {
    Text(
        text = text,
        style = MaterialTheme.typography.headlineSmall,
        color = if (actiu) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.outlineVariant,
        modifier = Modifier
            .clickable(enabled = actiu, onClick = onClick)
            .padding(horizontal = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ComptadorAmbLimitsPreview() {
    var valor by remember { mutableStateOf(1) }
    ComptadorAmbLimits(
        valor = valor,
        onValorChange = { valor = it },
        minim = 1,
        maxim = 10
    )
}
```

### composables/ElementDiccionari.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.dades.entrades
import cat.montilivi.examen.model.Diccionari
import cat.montilivi.examen.ui.theme.Fosc

/**
 * QUÉ ES: Fila de lista pulsable con color y borde al seleccionarse.
 * SE USA: Elemento de un LazyColumn.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici5
 */
@Composable
fun ElementDiccionari(
    entrada: Diccionari,
    seleccionat: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(4.dp)
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(entrada.color)
            .then(
                if (seleccionat) Modifier.border(3.dp, Color.White, forma)
                else Modifier
            )
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp)
    ) {
        Text(
            text = entrada.paraula,
            color = Fosc,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ElementDiccionariPreview() {
    ElementDiccionari(entrades[3], seleccionat = false, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun ElementDiccionariSeleccionatPreview() {
    ElementDiccionari(entrades[3], seleccionat = true, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun ElementDiccionariTextLlargPreview() {
    ElementDiccionari(
        Diccionari(id = 99, paraula = "Text llarg de proba a veure que surt d'aqui, realment no tinc clar quant de llarg ha de ser aquest text pero bueno, seguirem, escrivint fins que se m'acabin les idees la veritat", traduccio = "x", color = Color(0xFFFFABE1)),
        seleccionat = false,
        onClick = {}
    )
}
```

### composables/MenuSeccions.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Menú de botones con scroll horizontal y el seleccionado resaltado.
 * SE USA: Pestañas o categorías.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici7
 */
@Composable
fun MenuSeccions(
    seccions: List<String>,
    seccioSeleccionada: Int,
    onSeccioSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        seccions.forEachIndexed { index, nom ->
            BotoMenuSeccio(
                text = nom,
                seleccionat = (index == seccioSeleccionada),
                onClick = { onSeccioSelected(index) }
            )
        }
    }
}

@Composable
fun BotoMenuSeccio(
    text: String,
    seleccionat: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (seleccionat) GrisClar else Taronja,
            contentColor = Pissarra
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Text(
            text = text.uppercase(),
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun BotoMenuSeccioDeseleccionatPreview() {
    BotoMenuSeccio(
        text = "Inici",
        seleccionat = false,
        onClick = {}
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun BotoMenuSeccioSeleccionatPreview() {
    BotoMenuSeccio(
        text = "Inici",
        seleccionat = true,
        onClick = {}
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun BotoMenuSeccioTextLlargPreview() {
    BotoMenuSeccio(
        text = "Secció amb un nom extremadament llarg",
        seleccionat = false,
        onClick = {}
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun MenuSeccionsPreview() {
    MenuSeccions(
        seccions = listOf("INICI", "ACTUALITAT", "ESPORTS", "ECONOMIA", "CULTURA", "OCI"),
        seccioSeleccionada = 0,
        onSeccioSelected = {}
    )
}
```

### composables/MultiSelector.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.colors
import cat.montilivi.examen.dades.colorsInicials

/**
 * QUÉ ES: Lista de Switch con selección múltiple.
 * SE USA: Elegir varias opciones; colores y estilo configurables.
 * ORIGEN: componibles-stateless / composables/MultiSelector.kt
 */
@Composable
fun MultiSelector(
    opcions: List<String>,
    seleccions: List<Boolean>,
    onSeleccionsChange: (List<Boolean>) -> Unit,
    modifier: Modifier = Modifier,
    titol: String? = null,
    colorVora: Color = MaterialTheme.colorScheme.outline,
    colorText: Color = MaterialTheme.colorScheme.onSurface,
    colorTextSeleccionada: Color = MaterialTheme.colorScheme.primary,
    estilText: TextStyle = MaterialTheme.typography.bodyLarge
) {
    require(opcions.size == seleccions.size) {
        "Hi ha d'haver una selecció per cada opció"
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, colorVora, MaterialTheme.shapes.medium)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (titol != null) {
            Text(
                text = titol,
                color = colorText,
                style = MaterialTheme.typography.titleMedium
            )
        }

        opcions.forEachIndexed { index, opcio ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Switch(
                    checked = seleccions[index],
                    onCheckedChange = { marcat ->
                        val novesSeleccions = seleccions.mapIndexed { i, valor ->
                            if (i == index) marcat else valor
                        }
                        onSeleccionsChange(novesSeleccions)
                    }
                )
                Text(
                    text = opcio,
                    color = if (seleccions[index]) colorTextSeleccionada else colorText,
                    fontWeight = if (seleccions[index]) FontWeight.Bold else FontWeight.Normal,
                    style = estilText,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MultiSelectorPreview() {
    var seleccions by remember { mutableStateOf(colorsInicials) }
    MultiSelector(
        opcions = colors,
        seleccions = seleccions,
        onSeleccionsChange = { seleccions = it },
        titol = "Tria els colors preferits"
    )
}
```

### composables/SelectorSexe.kt

```kotlin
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
```

### composables/SelectorStateless.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.MIDES_PIZZA

/**
 * QUÉ ES: Selector segmentado en píldora.
 * SE USA: Elegir un tamaño o categoría.
 * ORIGEN: componibles-stateless / composables/SelectorPizza.kt
 */
@Composable
fun SelectorStateless(
    opcions: List<String>,
    seleccionat: String,
    onSeleccionatChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        verticalAlignment = Alignment.CenterVertically
    ) {
        opcions.forEach { opcio ->
            val esSeleccionat = opcio == seleccionat
            Text(
                text = opcio,
                color = if (esSeleccionat) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (esSeleccionat) FontWeight.Bold else FontWeight.Normal,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .background(
                        if (esSeleccionat) MaterialTheme.colorScheme.primary else Color.Transparent
                    )
                    .clickable { onSeleccionatChange(opcio) }
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectorStatelessPreview() {
    var seleccionat by remember { mutableStateOf(MIDES_PIZZA[1]) }
    SelectorStateless(
        opcions = MIDES_PIZZA,
        seleccionat = seleccionat,
        onSeleccionatChange = { seleccionat = it }
    )
}
```

### composables/SliderNivellAngles.kt

```kotlin
package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.NivellAngles
import kotlin.math.roundToInt

/**
 * QUÉ ES: Slider de 3 posiciones sobre un enum.
 * SE USA: Niveles o valoraciones.
 * ORIGEN: componibles-stateless / composables/SliderNivellAngles.kt
 */
@Composable
fun SliderNivellAngles(
    nivell: NivellAngles,
    onNivellChange: (NivellAngles) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Slider(
            value = nivell.ordinal.toFloat(),
            onValueChange = { valor ->
                val index = valor.roundToInt().coerceIn(0, NivellAngles.entries.lastIndex)
                onNivellChange(NivellAngles.entries[index])
            },
            valueRange = 0f..2f,
            steps = 1
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            NivellAngles.entries.forEach { n ->
                Text(text = n.nom)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SliderNivellAnglesPreview() {
    var nivell by remember { mutableStateOf(NivellAngles.MITJA) }
    SliderNivellAngles(nivell = nivell, onNivellChange = { nivell = it })
}
```

## 13. Código · Pantallas

### ui/pantalles/PantallaComboBox.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.ComboBox
import cat.montilivi.examen.dades.diesSetmana
import java.util.Calendar

/**
 * QUÉ ES: Uso del ComboBox con botones que cambian la selección.
 * SE USA: Índice seleccionado.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaComboBox.kt
 */
@Composable
fun PantallaComboBox(modifier: Modifier = Modifier) {
    var seleccionat by rememberSaveable { mutableStateOf(diesSetmana.indexOf("Dilluns")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Quin dia vols l'entrega?",
            style = MaterialTheme.typography.titleMedium
        )

        ComboBox(
            opcions = diesSetmana,
            seleccionat = seleccionat,
            onSeleccionatChange = { seleccionat = it }
        )

        Text(
            text = "Entrega: ${diesSetmana[seleccionat]}",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    seleccionat = Calendar.getInstance().get(Calendar.DAY_OF_WEEK) - 1
                }
            ) {
                Text("Avui")
            }

            Button(
                onClick = {
                    seleccionat = diesSetmana.indexOf("Diumenge")
                }
            ) {
                Text("Diumenge")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaComboBoxPreview() {
    PantallaComboBox()
}
```

### ui/pantalles/PantallaDeComprovacio.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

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
import cat.montilivi.examen.ExamenApplication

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
    val repositori = (LocalContext.current.applicationContext as ExamenApplication).repositori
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
```

### ui/pantalles/PantallaEdat.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.CampEdat
import cat.montilivi.examen.dades.EtapaVida

/**
 * QUÉ ES: Edad con validación y botones de relleno rápido.
 * SE USA: Constantes, rangos y enum.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaEdat.kt
 */
const val EDAT_MINIMA = 0
const val EDAT_MAX_NEN = 12
const val EDAT_MAX_ADULT = 64
const val EDAT_MAXIMA = 150

fun errorEdatUsuari(edat: String): String? {
    if (edat.isEmpty()) return null
    val num = edat.toIntOrNull() ?: return "L'edat ha de ser un número enter"
    if (num !in EDAT_MINIMA..EDAT_MAXIMA) return "L'edat ha d'estar entre $EDAT_MINIMA i $EDAT_MAXIMA"
    return null
}

fun etapaVida(edat: String): EtapaVida? {
    if (errorEdatUsuari(edat) != null || edat.isEmpty()) return null
    val num = edat.toIntOrNull() ?: return null
    return when (num) {
        in EDAT_MINIMA..EDAT_MAX_NEN -> EtapaVida.NEN
        in (EDAT_MAX_NEN + 1)..EDAT_MAX_ADULT -> EtapaVida.ADULT
        in (EDAT_MAX_ADULT + 1)..EDAT_MAXIMA -> EtapaVida.ANCIA
        else -> null
    }
}

@Composable
fun PantallaEdat(modifier: Modifier = Modifier) {
    var edatText by rememberSaveable { mutableStateOf("") }

    val error = errorEdatUsuari(edatText)
    val etapa = etapaVida(edatText)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CampEdat(
            edatText = edatText,
            onEdatChange = { edatText = it },
            etapa = etapa,
            error = error,
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Text(
            text = "Etapa: ${etapa?.nom ?: "Cap etapa"}",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { edatText = "5" }) {
                Text("5 anys")
            }
            Button(onClick = { edatText = "30" }) {
                Text("30 anys")
            }
            Button(onClick = { edatText = "80" }) {
                Text("80 anys")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaEdatPreview() {
    PantallaEdat()
}
```

### ui/pantalles/PantallaInici.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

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
```

### ui/pantalles/PantallaMultiSelector.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.MultiSelector
import cat.montilivi.examen.dades.colors
import cat.montilivi.examen.dades.colorsInicials

/**
 * QUÉ ES: Uso del MultiSelector con 'Tots' y 'Cap'.
 * SE USA: List<Boolean> y filterIndexed.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaMultiSelector.kt
 */
@Composable
fun PantallaMultiSelector(modifier: Modifier = Modifier) {
    var seleccions by rememberSaveable { mutableStateOf(colorsInicials) }

    val triats = colors.filterIndexed { i, _ -> seleccions[i] }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        MultiSelector(
            opcions = colors,
            seleccions = seleccions,
            onSeleccionsChange = { seleccions = it },
            titol = "Tria els colors preferits"
        )

        Text(
            text = "Colors triats: ${if (triats.isEmpty()) "cap" else triats.joinToString(", ")}",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    seleccions = colors.map { true }
                }
            ) {
                Text("Tots")
            }

            Button(
                onClick = {
                    seleccions = colors.map { false }
                }
            ) {
                Text("Cap")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaMultiSelectorPreview() {
    PantallaMultiSelector()
}
```

### ui/pantalles/PantallaNivellAngles.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.SliderNivellAngles
import cat.montilivi.examen.dades.NivellAngles

/**
 * QUÉ ES: Slider + texto explicativo + botón.
 * SE USA: Estado enum.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaNivellAngles.kt
 */
@Composable
fun PantallaNivellAngles(modifier: Modifier = Modifier) {
    var nivell by rememberSaveable { mutableStateOf(NivellAngles.BAIX) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Quin és el teu nivell d'anglès?",
            style = MaterialTheme.typography.titleLarge
        )

        SliderNivellAngles(
            nivell = nivell,
            onNivellChange = { nivell = it }
        )

        Text(
            text = "Nivell: ${nivell.nom}",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = nivell.descripcio,
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {
                nivell = NivellAngles.ALT
            }
        ) {
            Text("He aprovat l'examen")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaNivellAnglesPreview() {
    PantallaNivellAngles()
}
```

### ui/pantalles/PantallaNumero.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.CampNumero

/**
 * QUÉ ES: Validación de un número de 1 a 100.
 * SE USA: Función de error + when.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaNumero.kt
 */
fun errorNumero(text: String): String? {
    if (text.isEmpty()) return null
    val num = text.toIntOrNull()
    if (num == null) return "Això no és un número enter"
    if(num==10) return "Error, el 10 no pot ser"
    if (num !in 1..100) return "El número ha d'estar entre 1 i 100"
    return null
}

@Composable
fun PantallaNumero(modifier: Modifier = Modifier) {
    var text by rememberSaveable { mutableStateOf("") }

    val errorMsg = errorNumero(text)
    val correcte: Boolean? = when {
        text.isEmpty() -> null
        errorMsg == null -> true
        else -> false
    }

    val explicacio = when {
        text.isEmpty() -> "Escriu un número de l'1 al 100"
        errorMsg != null -> errorMsg
        else -> "Número correcte: $text"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CampNumero(
            text = text,
            onTextChange = { text = it },
            label = "Número de l'1 al 100",
            correcte = correcte,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = explicacio,
            color = if (correcte == false) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {
                text = (1..100).random().toString()
            }
        ) {
            Text("Número a l'atzar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaNumeroPreview() {
    PantallaNumero()
}
```

### ui/pantalles/PantallaPizza.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.ComptadorAmbLimits
import cat.montilivi.examen.composables.MultiSelector
import cat.montilivi.examen.composables.SelectorStateless
import cat.montilivi.examen.dades.INGREDIENTS_PIZZA
import cat.montilivi.examen.dades.MIDES_PIZZA
import cat.montilivi.examen.dades.PIZZA_DE_LA_CASA
import cat.montilivi.examen.dades.Pizza

/**
 * QUÉ ES: Configurador completo con resumen y precio.
 * SE USA: data class como estado + copy().
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaPizza.kt
 */
private val PREUS_BASE = listOf(8, 10, 12)
private const val PREU_EXTRA = 1

fun resum(pizza: Pizza): String {
    val plural = pizza.quantitat > 1
    val nomPizza = if (plural) "pizzes" else "pizza"
    val mida = pizza.mida.lowercase().let { if (plural) "${it}s" else it }
    val extres = INGREDIENTS_PIZZA
        .filterIndexed { i, _ -> pizza.ingredients[i] }
        .map { it.lowercase() }

    val textExtres = when (extres.size) {
        0 -> "sense extres"
        1 -> "amb ${extres[0]}"
        else -> "amb ${extres.dropLast(1).joinToString(", ")} i ${extres.last()}"
    }
    return "${pizza.quantitat} $nomPizza $mida $textExtres"
}

fun preu(pizza: Pizza): Int {
    val extres = pizza.ingredients.count { it }
    val preuBase = PREUS_BASE[MIDES_PIZZA.indexOf(pizza.mida)]
    return (preuBase + extres * PREU_EXTRA) * pizza.quantitat
}

@Composable
fun PantallaPizza(modifier: Modifier = Modifier) {
    var pizza by remember { mutableStateOf(Pizza()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = "Mida", style = MaterialTheme.typography.bodyLarge)
            SelectorStateless(
                opcions = MIDES_PIZZA,
                seleccionat = pizza.mida,
                onSeleccionatChange = { pizza = pizza.copy(mida = it) }
            )
        }

        MultiSelector(
            opcions = INGREDIENTS_PIZZA,
            seleccions = pizza.ingredients,
            onSeleccionsChange = { pizza = pizza.copy(ingredients = it) },
            titol = "Ingredients extra"
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Quantitat", style = MaterialTheme.typography.bodyLarge)
            ComptadorAmbLimits(
                valor = pizza.quantitat,
                onValorChange = { pizza = pizza.copy(quantitat = it) },
                minim = 1,
                maxim = 10
            )
        }

        Text(text = resum(pizza), style = MaterialTheme.typography.bodyLarge)

        Text(
            text = "Preu: ${preu(pizza)} euros",
            style = MaterialTheme.typography.titleLarge
        )

        Button(onClick = { pizza = PIZZA_DE_LA_CASA }) {
            Text("Pizza de la casa")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPizzaPreview() {
    PantallaPizza()
}
```

### ui/pantalles/PantallaPreu.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.CampPreu
import cat.montilivi.examen.dades.CategoriaPreu

/**
 * QUÉ ES: Precio con categoría, rebaja y borrado.
 * SE USA: Double, coma decimal y botón enabled.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaPreu.kt
 */
fun llegeixPreu(text: String): Double? {
    if (text.isEmpty()) return null
    val formatat = text.replace(',', '.')
    val valor = formatat.toDoubleOrNull() ?: return null
    if (valor < 0.0 || !valor.isFinite()) return null
    return valor
}

fun errorPreu(text: String): String? {
    if (text.isEmpty()) return null
    if (llegeixPreu(text) == null) return "Escriu un preu positiu, per exemple 12,50"
    return null
}

fun categoriaPreu(preu: Double): CategoriaPreu {
    return when {
        preu < 10.0 -> CategoriaPreu.BARAT
        preu <= 50.0 -> CategoriaPreu.NORMAL
        else -> CategoriaPreu.CAR
    }
}

@Composable
fun PantallaPreu(modifier: Modifier = Modifier) {
    var text by rememberSaveable { mutableStateOf("") }

    val preu = llegeixPreu(text)
    val error = errorPreu(text)
    val categoria = if (preu != null) categoriaPreu(preu) else null

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CampPreu(
            text = text,
            onTextChange = { text = it },
            categoria = categoria,
            error = error,
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Text(
            text = if (categoria != null) "Categoria: ${categoria.nom}" else "Escriu un preu",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    if (preu != null) {
                        text = "%.2f".format(preu / 2)
                    }
                },
                enabled = (preu != null)
            ) {
                Text("Rebaixa a la meitat")
            }

            Button(
                onClick = {
                    text = ""
                }
            ) {
                Text("Esborra")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPreuPreview() {
    PantallaPreu()
}
```

### ui/pantalles/PantallaSexe.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.SelectorSexeCaselles
import cat.montilivi.examen.composables.SelectorSexeSwitch
import cat.montilivi.examen.dades.Sexe

/**
 * QUÉ ES: Pantalla que comparte un mismo estado entre dos selectores.
 * SE USA: Ejemplo de state hoisting.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaSexe.kt
 */
@Composable
fun PantallaSexe(modifier: Modifier = Modifier) {
    var sexe by rememberSaveable { mutableStateOf(Sexe.DONA) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Amb caselles",
            style = MaterialTheme.typography.titleMedium
        )
        SelectorSexeCaselles(
            sexe = sexe,
            onSexeChange = { sexe = it }
        )

        HorizontalDivider()

        Text(
            text = "Amb interruptor",
            style = MaterialTheme.typography.titleMedium
        )
        SelectorSexeSwitch(
            sexe = sexe,
            onSexeChange = { sexe = it }
        )

        HorizontalDivider()

        Text(
            text = "Sexe seleccionat: ${sexe.nom}",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {
                sexe = if (sexe == Sexe.DONA) Sexe.HOME else Sexe.DONA
            }
        ) {
            Text("Canvia l'opció")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaSexePreview() {
    PantallaSexe()
}
```

### ui/pantalles/ScaffoldPersonalitzat.kt

```kotlin
package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable

/**
 * QUÉ ES: Scaffold reutilizable con TopAppBar.
 * SE USA: Recibe composables como parámetro (slots).
 * ORIGEN: componibles-stateless / ui/pantalles/ScaffoldPersonalitzat.kt
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(titol: String) {
    TopAppBar(
        title = { Text(titol) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun ScaffoldPersonalitzat(
    barraNavegacio: @Composable () -> Unit,
    contingut: @Composable (padding: PaddingValues) -> Unit
) {
    Scaffold(
        topBar = barraNavegacio,
    ) { padding ->
        contingut(padding)
    }
}
```

## 14. Código · Navegación

### navegacio/HostNavegacio.kt

```kotlin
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
```

## 15. Código · MainActivity, Application, datos y modelo

### MainActivity.kt

```kotlin
package cat.montilivi.examen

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
import cat.montilivi.examen.navegacio.HostNavegacio
import cat.montilivi.examen.navegacio.titolPantalla
import cat.montilivi.examen.ui.pantalles.BarraSuperior
import cat.montilivi.examen.ui.pantalles.ScaffoldPersonalitzat
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: punto de entrada de la app: tema + Scaffold + barra superior + navegación.
 * SE USA: para probar una sola maqueta, cambia el contenido de setContent por, p. ej.,
 *         ExamenTheme { MaquetaFormulari() }
 * ORIGEN: componibles-stateless / Aplicacio.kt
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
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
```

### ExamenApplication.kt

```kotlin
package cat.montilivi.examen

import android.app.Application
import cat.montilivi.examen.dades.RepositoriDeUniversitats
import cat.montilivi.examen.dades.RepositoriDeUniversitatsJson

/** Classe Application: crea una sola vegada el repositori que comparteixen totes les pantalles. */
class ExamenApplication : Application() {

    /** Repositori únic de l'app, creat la primera vegada que es demana. */
    val repositori: RepositoriDeUniversitats by lazy { RepositoriDeUniversitatsJson(this) }
}
```

### model/Universitat.kt

```kotlin
package cat.montilivi.examen.model

import kotlinx.serialization.Serializable

/**
 * Universitat (nivell 1 de la jerarquia).
 *
 * Té una llista d'ids de [Facultat] (nivell 2): cada facultat apunta de tornada a la universitat
 * amb el seu `idUniversitat`.
 *
 * @property id identificador únic, per exemple `"U-01"`.
 * @property email adreça de contacte de la universitat.
 * @property alias nom alternatiu; `null` si no en té.
 * @property anyFundacio any de fundació (al JSON, entre 1284 i 1703).
 * @property dataInauguracio data en format `AAAA-MM-DD`.
 * @property nombreEstudiants nombre d'estudiants matriculats (enter positiu).
 * @property pressupostAnualMilions pressupost anual en milions (decimal positiu).
 * @property puntuacio valoració de la universitat, de 0 a 100.
 * @property teCampusInternacional `true` si té campus a l'estranger; per defecte `false`.
 * @property logo URL d'una imatge quadrada de 200x200 píxels.
 * @property colorCorporatiu color en format hexadecimal `#RRGGBB`.
 * @property idiomes idiomes en què s'hi ensenya; buit si no se n'indiquen.
 * @property facultats ids de les [Facultat] que en depenen; buit si no en té.
 */
@Serializable
data class Universitat(
    val id: String,
    val nom: String,
    val sigles: String,
    val ciutat: String,
    val email: String,
    val descripcio: String,
    val alias: String? = null,
    val anyFundacio: Int,
    val dataInauguracio: String,
    val nombreEstudiants: Int,
    val pressupostAnualMilions: Double,
    val puntuacio: Int,
    val titularitat: Titularitat,
    val teCampusInternacional: Boolean = false,
    val logo: String,
    val colorCorporatiu: String = "#1976D2",
    val idiomes: List<String> = emptyList(),
    val facultats: List<String> = emptyList(),
) {
    /** `true` si la universitat té [alias]. */
    val teAlias: Boolean get() = alias != null

    /** Tipus de titularitat de la universitat. */
    enum class Titularitat { PUBLICA, PRIVADA, CONCERTADA, CONSORCIADA }
}
```

### model/Facultat.kt

```kotlin
package cat.montilivi.examen.model

import kotlinx.serialization.Serializable

/**
 * Facultat (nivell 2 de la jerarquia).
 *
 * Pertany a una [Universitat] (per `idUniversitat`) i té una llista d'ids d'[Assignatura] (nivell 3),
 * que apunten de tornada a la facultat amb el seu `idFacultat`.
 *
 * @property id identificador únic, per exemple `"F-001"`.
 * @property alias nom alternatiu; `null` si no en té.
 * @property idUniversitat id de la [Universitat] a la qual pertany.
 * @property anyCreacio any de creació (al JSON, entre 2006 i 2020).
 * @property dataCreacio data en format `AAAA-MM-DD`.
 * @property nombreProfessors nombre de professors (enter positiu).
 * @property nombreEstudiants nombre d'estudiants (enter positiu).
 * @property superficieMetresQuadrats superfície en metres quadrats (decimal positiu).
 * @property pressupostMilions pressupost en milions (decimal positiu).
 * @property valoracioDocencia valoració de la docència, de 0 a 100.
 * @property activa `false` si la facultat ja no està en funcionament; per defecte `true`.
 * @property foto URL d'una fotografia de la facultat.
 * @property color color en format hexadecimal `#RRGGBB`.
 * @property titulacions noms de les titulacions que s'hi ofereixen; buit si no n'hi ha.
 * @property assignatures ids de les [Assignatura] que s'hi imparteixen; buit si no en té.
 */
@Serializable
data class Facultat(
    val id: String,
    val nom: String,
    val sigles: String,
    val campus: String,
    val descripcio: String,
    val historia: String,
    val alias: String? = null,
    val idUniversitat: String,
    val anyCreacio: Int,
    val dataCreacio: String,
    val nombreProfessors: Int,
    val nombreEstudiants: Int,
    val superficieMetresQuadrats: Double,
    val pressupostMilions: Double,
    val valoracioDocencia: Int,
    val area: Area,
    val activa: Boolean = true,
    val foto: String,
    val color: String = "#388E3C",
    val titulacions: List<String> = emptyList(),
    val assignatures: List<String> = emptyList(),
) {
    /** Estudiants per professor; 0 si no hi ha professors. */
    val ratioEstudiantsProfessor: Double
        get() = if (nombreProfessors == 0) 0.0 else nombreEstudiants.toDouble() / nombreProfessors

    /** Àrea de coneixement de la facultat. */
    enum class Area { CIENCIES, SALUT, ENGINYERIA, HUMANITATS, CIENCIES_SOCIALS, ARTS }
}
```

### model/Assignatura.kt

```kotlin
package cat.montilivi.examen.model

import kotlinx.serialization.Serializable

/**
 * Assignatura (nivell 3 de la jerarquia).
 *
 * Pertany a una [Facultat] (per `idFacultat`); la facultat la referencia a la seva llista `assignatures`.
 *
 * @property id identificador únic, per exemple `"A0062"`.
 * @property codi codi acadèmic de l'assignatura.
 * @property continguts temari, en forma de text lliure.
 * @property idFacultat id de la [Facultat] que la imparteix.
 * @property credits crèdits ECTS (al JSON, de 3.0 a 12.0).
 * @property horesSetmanals hores de classe per setmana (al JSON, de 2 a 8).
 * @property curs curs en què s'imparteix (de 1 a 4).
 * @property dificultat dificultat en una barra percentual, de 0 a 100.
 * @property dataInici data d'inici en format `AAAA-MM-DD`.
 * @property obligatoria `false` si és optativa; per defecte `true`.
 * @property notaMinimaAprovacio nota mínima per aprovar, de 0 a 10 (al JSON, entre 4.0 i 5.0); per defecte 5.0.
 * @property imatge URL d'una imatge de l'assignatura.
 * @property colorIdentificador color en format hexadecimal `#RRGGBB`.
 * @property etiquetes etiquetes temàtiques; buit si no en té.
 * @property competencies competències que desenvolupa; buit si no en té.
 * @property observacions avís o recomanació per a l'alumnat; `null` vol dir que no n'hi ha.
 * @property caracteristiques activitats especials que inclou; buit si no en té.
 */
@Serializable
data class Assignatura(
    val id: String,
    val nom: String,
    val codi: String,
    val descripcio: String,
    val continguts: String,
    val idFacultat: String,
    val credits: Double,
    val horesSetmanals: Int,
    val curs: Int,
    val dificultat: Int,
    val dataInici: String,
    val modalitat: Modalitat,
    val obligatoria: Boolean = true,
    val notaMinimaAprovacio: Double = 5.0,
    val imatge: String,
    val colorIdentificador: String = "#F57C00",
    val etiquetes: List<String> = emptyList(),
    val competencies: List<String> = emptyList(),
    val observacions: String? = null,
    val caracteristiques: Set<Caracteristica> = emptySet(),
) {
    /** Hores totals estimades de dedicació (25 hores per crèdit). */
    val horesTotalsEstimades: Int get() = (credits * 25).toInt()

    /** Forma en què s'imparteix l'assignatura. */
    enum class Modalitat { PRESENCIAL, SEMIPRESENCIAL, EN_LINIA, DUAL }

    /** Activitats especials que pot incloure una assignatura. */
    enum class Caracteristica {
        PROJECTE,
        PRACTIQUES,
        TREBALL_GRUPAL,
        PRESENTACIONS,
    }
}
```

### model/ConjuntDeDades.kt

```kotlin
package cat.montilivi.examen.model

import kotlinx.serialization.Serializable

/**
 * Contingut sencer de `res/raw/dades.json`: les tres llistes de la jerarquia.
 *
 * Les relacions entre llistes es fan per id: cada [Facultat] apunta a una [Universitat] i
 * cada [Assignatura] apunta a una [Facultat].
 *
 * @property universitats objectes de nivell 1.
 * @property facultats objectes de nivell 2.
 * @property assignatures objectes de nivell 3.
 */
@Serializable
data class ConjuntDeDades(
    val universitats: List<Universitat>,
    val facultats: List<Facultat>,
    val assignatures: List<Assignatura>,
)
```

### model/Article.kt

```kotlin
package cat.montilivi.examen.model

data class Article(
    val id: Int,
    val titol: String,
    val text: String,
)
```

### model/Diccionari.kt

```kotlin
package cat.montilivi.examen.model

import androidx.compose.ui.graphics.Color

data class Diccionari (
    val id: Int,
    val paraula: String,
    val traduccio: String,
    val color: Color
)
```

### dades/RepositoriDeUniversitats.kt

```kotlin
package cat.montilivi.examen.dades

import cat.montilivi.examen.model.Assignatura
import cat.montilivi.examen.model.Facultat
import cat.montilivi.examen.model.Universitat

/**
 * Origen de dades de l'app. Les pantalles només coneixen aquesta interfície,
 * no saben d'on surten les dades (fitxer JSON, API...).
 */
interface RepositoriDeUniversitats {

    /** Retorna totes les universitats (nivell 1). */
    suspend fun obtenirUniversitats(): List<Universitat>

    /** Retorna la universitat amb l'[id] donat, o `null` si no n'hi ha cap. */
    suspend fun obtenirUniversitat(id: String): Universitat?

    /** Retorna totes les facultats (nivell 2). */
    suspend fun obtenirFacultats(): List<Facultat>

    /** Retorna la facultat amb l'[id] donat, o `null` si no n'hi ha cap. */
    suspend fun obtenirFacultat(id: String): Facultat?

    /** Retorna les facultats que pertanyen a la universitat [idUniversitat]. */
    suspend fun obtenirFacultatsDeUniversitat(idUniversitat: String): List<Facultat>

    /** Retorna totes les assignatures (nivell 3). */
    suspend fun obtenirAssignatures(): List<Assignatura>

    /** Retorna l'assignatura amb l'[id] donat, o `null` si no n'hi ha cap. */
    suspend fun obtenirAssignatura(id: String): Assignatura?

    /** Retorna les assignatures que pertanyen a la facultat [idFacultat]. */
    suspend fun obtenirAssignaturesDeFacultat(idFacultat: String): List<Assignatura>
}
```

### dades/RepositoriDeUniversitatsJson.kt

```kotlin
package cat.montilivi.examen.dades

import android.content.Context
import cat.montilivi.examen.R
import cat.montilivi.examen.model.Assignatura
import cat.montilivi.examen.model.ConjuntDeDades
import cat.montilivi.examen.model.Facultat
import cat.montilivi.examen.model.Universitat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

/**
 * Implementació de [RepositoriDeUniversitats] que llegeix `res/raw/dades.json`.
 * El fitxer només es llegeix la primera vegada; després les dades es guarden en memòria.
 *
 * @param context qualsevol context; se'n guarda només l'`applicationContext`.
 */
class RepositoriDeUniversitatsJson(context: Context) : RepositoriDeUniversitats {

    private val appContext: Context = context.applicationContext
    private val json = Json { ignoreUnknownKeys = true }
    private val mutex = Mutex()
    private var dadesEnMemoria: ConjuntDeDades? = null

    private suspend fun dades(): ConjuntDeDades = mutex.withLock {
        dadesEnMemoria ?: withContext(Dispatchers.IO) {
            val text = appContext.resources.openRawResource(R.raw.dades)
                .bufferedReader().use { it.readText() }
            json.decodeFromString<ConjuntDeDades>(text)
        }.also { dadesEnMemoria = it }
    }

    override suspend fun obtenirUniversitats(): List<Universitat> = dades().universitats

    override suspend fun obtenirUniversitat(id: String): Universitat? =
        dades().universitats.firstOrNull { it.id == id }

    override suspend fun obtenirFacultats(): List<Facultat> = dades().facultats

    override suspend fun obtenirFacultat(id: String): Facultat? =
        dades().facultats.firstOrNull { it.id == id }

    override suspend fun obtenirFacultatsDeUniversitat(idUniversitat: String): List<Facultat> =
        dades().facultats.filter { it.idUniversitat == idUniversitat }

    override suspend fun obtenirAssignatures(): List<Assignatura> = dades().assignatures

    override suspend fun obtenirAssignatura(id: String): Assignatura? =
        dades().assignatures.firstOrNull { it.id == id }

    override suspend fun obtenirAssignaturesDeFacultat(idFacultat: String): List<Assignatura> =
        dades().assignatures.filter { it.idFacultat == idFacultat }
}
```

### dades/Pizza.kt

```kotlin
package cat.montilivi.examen.dades

data class Pizza(
    val mida: String = MIDES_PIZZA[1],
    val ingredients: List<Boolean> = List(INGREDIENTS_PIZZA.size) { false },
    val quantitat: Int = 1
)
```

### dades/NivellAngles.kt

```kotlin
package cat.montilivi.examen.dades

enum class NivellAngles(val nom: String, val descripcio: String) {
    BAIX(
        nom = "Baix",
        descripcio = "Entens frases senzilles i expressions habituals."
    ),
    MITJA(
        nom = "Mitjà",
        descripcio = "Pots mantenir una conversa sobre temes que coneixes."
    ),
    ALT(
        nom = "Alt",
        descripcio = "T'expresses amb fluïdesa en qualsevol situació."
    )
}
```

### dades/Sexe.kt

```kotlin
package cat.montilivi.examen.dades

enum class Sexe(val nom: String) {
    HOME("Home"),
    DONA("Dona")
}
```

### dades/EtapaVida.kt

```kotlin
package cat.montilivi.examen.dades

enum class EtapaVida(val nom: String) {
    NEN("Nen"),
    ADULT("Adult"),
    ANCIA("Ancià")
}
```

### dades/CategoriaPreu.kt

```kotlin
package cat.montilivi.examen.dades

enum class CategoriaPreu(val nom: String, val simbols: Int) {
    BARAT("Barat", 1),
    NORMAL("Normal", 2),
    CAR("Car", 3)
}
```

### dades/Dades.kt

```kotlin
package cat.montilivi.examen.dades

import cat.montilivi.examen.ui.theme.Taronja

val diesSetmana = listOf(
    "Diumenge", "Dilluns", "Dimarts", "Dimecres", "Dijous", "Divendres", "Dissabte"
)

val colors = listOf(
    "Vermell", "Verd", "Blau", "Groc", "Taronja", "Lila", "Rosa", "Negre", "Blanc", "Gris"
)
val colorsInicials = listOf(false, true, false, false, true, false, false, false, true, false)

val MIDES_PIZZA = listOf("Petita", "Mitjana", "Gran")
val INGREDIENTS_PIZZA = listOf("Tonyina", "Olives", "Bolets", "Pernil", "Pinya", "Ceba")

val PIZZA_DE_LA_CASA = Pizza(mida = MIDES_PIZZA[2], ingredients = listOf(false, true, false, true, false, true), quantitat = 1)
```

### ui/theme/Color.kt

```kotlin
package cat.montilivi.examen.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Paleta de introducción a Compose
val Fosc = Color(0xFF2D3142)
val Pissarra = Color(0xFF4F5D75)
val GrisClar= Color(0xFFBFC0C0)
val Taronja = Color(0xFFEF8354)
```

### ui/theme/Type.kt

```kotlin
package cat.montilivi.examen.ui.theme

import cat.montilivi.examen.R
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
```

### ui/theme/Theme.kt

```kotlin
package cat.montilivi.examen.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun ExamenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
```

### dades/EntradesArticles.kt

```kotlin
package cat.montilivi.examen.dades

import cat.montilivi.examen.model.Article

val articles: List<Article> = listOf(
    Article(
        id = 1,
        titol = "ARTICLE 1",
        text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua."
    ),
    Article(
        id = 2,
        titol = "ARTICLE 2",
        text = "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur."
    ),
    Article(
        id = 3,
        titol = "ARTICLE 3",
        text = "Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum. Curabitur pretium tincidunt lacus."
    ),
    Article(
        id = 4,
        titol = "ARTICLE 4",
        text = "Nulla gravida orci a odio. Nullam varius, turpis et commodo pharetra, est eros bibendum elit, nec luctus magna felis sollicitudin mauris."
    ),
    Article(
        id = 5,
        titol = "ARTICLE 5",
        text = "Integer in mauris eu nibh euismod gravida. Duis ac tellus et risus vulputate vehicula. Donec lobortis risus a elit. Etiam tempor."
    ),
    Article(
        id = 6,
        titol = "ARTICLE 6",
        text = "Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam. Maecenas fermentum consequat mi."
    ),
    Article(
        id = 7,
        titol = "ARTICLE 7",
        text = "Donec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus."
    ),
    Article(
        id = 8,
        titol = "ARTICLE 8",
        text = "Nunc feugiat mi a tellus consequat imperdiet. Vestibulum sapien. Proin quam. Etiam ultrices. Suspendisse potenti."
    ),
    Article(
        id = 9,
        titol = "ARTICLE 9",
        text = "Aenean ut eros et nisl sagittis vestibulum. Nullam nulla eros, ultricies sit amet, nonummy id, imperdiet feugiat, pede."
    ),
    Article(
        id = 10,
        titol = "ARTICLE 10",
        text = "Sed lectus. Donec mollis hendrerit risus. Phasellus nec sem in justo pellentesque facilisis. Etiam imperdiet imperdiet orci."
    ),
    Article(
        id = 11,
        titol = "ARTICLE 11",
        text = "Nunc nec neque. Phasellus leo dolor, tempus non, auctor et, hendrerit quis, nisi. Curabitur ligula sapien, tincidunt non, euismod vitae, posueres."
    ),
    Article(
        id = 12,
        titol = "ARTICLE 12",
        text = "Praesent congue erat at massa. Sed cursus turpis vitae tortor. Donec posuere vulputate arcu. Phasellus accumsan cursus velit."
    ),
    Article(
        id = 13,
        titol = "ARTICLE 13",
        text = "Vestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae; Sed aliquam, nisi quis porttitor congue, elit erat euismod orci."
    ),
    Article(
        id = 14,
        titol = "ARTICLE 14",
        text = "Sed nec tellus a dolor tincidunt aliquet. Phasellus magna. In hac habitasse platea dictumst. Curabitur at lacu."
    ),
    Article(
        id = 15,
        titol = "ARTICLE 15",
        text = "Fusce id purus. Ut varius tincidunt libero. Phasellus dolor. Maecenas vestibulum mollis diam. Pellentesque ut neque."
    ),
    Article(
        id = 16,
        titol = "ARTICLE 16",
        text = "Pellentesque habitant morbi tristique senectus et netus et malesuada fames ac turpis egestas. In ac felis quis tortor malesuada pretium."
    ),
    Article(
        id = 17,
        titol = "ARTICLE 17",
        text = "Pellentesque commodo eros a enim. Vestibulum turpis sem, aliquet eget, lobortis pellentesque, et, purus. Ut a nisl id ante tempus hendrerit."
    ),
    Article(
        id = 18,
        titol = "ARTICLE 18",
        text = "Cras id dui. Class aptent taciti sociosqu ad litora torquent per conubia nostra, per inceptos hymenaeos. Nam at tor tincidunt adipiscing elit."
    )
)
```

### dades/EntradesDiccionari.kt

```kotlin
package cat.montilivi.examen.dades

import androidx.compose.ui.graphics.Color
import cat.montilivi.examen.model.Diccionari
import cat.montilivi.examen.ui.theme.Taronja

val entrades: List<Diccionari> = listOf(
    Diccionari(1,  "Rosa",     "Pink",      Color(0xFFFFABE1)),
    Diccionari(2,  "Gris",     "Grey",      Color(0xFF8A98B1)),
    Diccionari(3,  "Blanc",    "White",     Color(0xFFFFFFFF)),
    Diccionari(4,  "Verd",     "Green",     Color(0xFF769A76)),
    Diccionari(5,  "Blau",     "Blue",      Color(0xFF2471E0)),
    Diccionari(6,  "Groc",     "Yellow",    Color(0xFFFEEA2A)),
    Diccionari(7,  "Vermell",  "Red",       Color(0xFFA51E30)),
    Diccionari(8,  "Lila",     "Purple",    Color(0xFF8E549F)),
    Diccionari(9,  "Lavanda",  "Lavender",  Color(0xFFAB86FF)),
    Diccionari(10, "Préssec",  "Peach",     Color(0xFFF6B068)),
    Diccionari(11, "Blau cel", "Sky blue",  Color(0xFF64D0DA)),
    Diccionari(12, "Taronja",  "Orange",    Color(0xFFFF8C1A)),
    Diccionari(13, "Marró",    "Brown",     Color(0xFF8B5A2B)),
    Diccionari(14, "Negre",    "Black",     Color(0xFF1C1C1C)),
    Diccionari(15, "Turquesa", "Turquoise", Color(0xFF30D5C8)),
    Diccionari(16, "Magenta",  "Magenta",   Color(0xFFD6249F)),
    Diccionari(17, "Beix",     "Beige",     Color(0xFFF5E6C8)),
    Diccionari(18, "Maragda",  "Emerald",   Color(0xFF2ECC71)),
    Diccionari(19, "Corall",   "Coral",     Color(0xFFFF7F6B)),
    Diccionari(20, "Marí",     "Navy",      Color(0xFF1F2A6B)),
    Diccionari(21, "Oliva",    "Olive",     Color(0xFF8A8A3B)),
    Diccionari(22, "Bordeus",  "Burgundy",  Color(0xFF6D1A36)),
    Diccionari(23, "Menta",    "Mint",      Color(0xFFA8E6CF)),
    Diccionari(24, "Daurat",   "Gold",      Color(0xFFFFC107)),
    Diccionari(25, "Plata",    "Silver",    Color(0xFFC0C0C0)),
    Diccionari(26, "Violeta",  "Violet",    Color(0xFF7F00FF))
)
```

### dades/DadesDeMostra.kt

```kotlin
package cat.montilivi.examen.dades

import cat.montilivi.examen.model.Assignatura
import cat.montilivi.examen.model.Assignatura.Caracteristica
import cat.montilivi.examen.model.Assignatura.Modalitat
import cat.montilivi.examen.model.Facultat
import cat.montilivi.examen.model.Universitat

/** Objectes fixos, copiats del JSON, per a les `@Preview`. */
object DadesDeMostra {

    /** Universitat (nivell 1) amb `alias` null i un sol idioma. */
    val universitat = Universitat(
        id = "U-01",
        nom = "Universitat Politècnica de Roca Negra",
        sigles = "UPRN",
        ciutat = "Roca Negra",
        email = "info@uprn.cat",
        descripcio = "És coneguda a tot el món per la seva escola de cartografia.",
        alias = null,
        anyFundacio = 1653,
        dataInauguracio = "1653-10-03",
        nombreEstudiants = 25650,
        pressupostAnualMilions = 611.19,
        puntuacio = 19,
        titularitat = Universitat.Titularitat.PUBLICA,
        teCampusInternacional = false,
        logo = "https://placehold.co/200x200/4E342E/FFFFFF/png?text=UPRN",
        colorCorporatiu = "#4E342E",
        idiomes = listOf("Àrab"),
        facultats = listOf("F-001", "F-010", "F-017", "F-018"),
    )

    /** Facultat (nivell 2) de [universitat]. */
    val facultat = Facultat(
        id = "F-001",
        nom = "Institut d'Antropologia",
        sigles = "IA",
        campus = "Campus del Port",
        descripcio = "És el centre de referència en cartografia a Font Gelada.",
        historia = "Va començar amb un grup reduït de professors vinguts de Hyarnustar. " +
            "Va signar un conveni d'intercanvi amb l'acadèmia de Iron Hills. " +
            "Un llegat de Amymone va permetre construir-hi la biblioteca.",
        alias = null,
        idUniversitat = "U-01",
        anyCreacio = 2020,
        dataCreacio = "2020-08-27",
        nombreProfessors = 274,
        nombreEstudiants = 5496,
        superficieMetresQuadrats = 48938.98,
        pressupostMilions = 30.01,
        valoracioDocencia = 8,
        area = Facultat.Area.HUMANITATS,
        activa = true,
        foto = "https://cdn.stocksnap.io/img-thumbs/960w/1D180509DF.jpg",
        color = "#BF4EF2",
        titulacions = listOf("Grau de Filologia", "Doble Grau de Filosofia"),
        assignatures = listOf("A0001", "A0030", "A0049", "A0062", "A0097"),
    )

    /** Assignatura amb tots els camps opcionals plens: observacions, etiquetes i tres característiques. */
    val assignaturaCompleta = Assignatura(
        id = "A0062",
        nom = "Laboratori de Psicologia III",
        codi = "LL0062",
        descripcio = "Es basa en casos pràctics documentats a Vallboira.",
        continguts = "Aplicacions a arquitectura. Mètodes quantitatius i anàlisi de resultats. " +
            "Evolució històrica de la disciplina a Warning beacons of Gondor.",
        idFacultat = "F-001",
        credits = 4.5,
        horesSetmanals = 3,
        curs = 3,
        dificultat = 66,
        dataInici = "2023-02-08",
        modalitat = Modalitat.DUAL,
        obligatoria = true,
        notaMinimaAprovacio = 5.0,
        imatge = "https://cdn.stocksnap.io/img-thumbs/960w/GTWPBBTRRN.jpg",
        colorIdentificador = "#A67BC6",
        etiquetes = listOf("Recerca", "Treball de camp"),
        competencies = listOf("Pensament crític", "Comunicació oral", "Resolució de problemes"),
        observacions = "Es recomana tenir un nivell mitjà d'anglès.",
        caracteristiques = setOf(Caracteristica.PROJECTE, Caracteristica.PRACTIQUES, Caracteristica.TREBALL_GRUPAL),
    )

    /** Assignatura amb els opcionals buits: observacions null, sense etiquetes i una sola característica. */
    val assignaturaBuida = Assignatura(
        id = "A0030",
        nom = "Fonaments de Sociologia III",
        codi = "NK0030",
        descripcio = "Es basa en casos pràctics documentats a Ny Sar.",
        continguts = "Disseny i desenvolupament d'un projecte final. Evolució històrica de la disciplina a Mines of Moria.",
        idFacultat = "F-001",
        credits = 6.0,
        horesSetmanals = 4,
        curs = 4,
        dificultat = 88,
        dataInici = "2022-02-02",
        modalitat = Modalitat.PRESENCIAL,
        obligatoria = true,
        notaMinimaAprovacio = 4.5,
        imatge = "https://cdn.stocksnap.io/img-thumbs/960w/0SP70JWWOK.jpg",
        colorIdentificador = "#7F2DE5",
        etiquetes = emptyList(),
        competencies = listOf("Treball en equip"),
        observacions = null,
        caracteristiques = setOf(Caracteristica.PROJECTE),
    )

    /** Assignatura amb valors límit: 12 crèdits, 8 hores setmanals i dificultat només 7 (barra gairebé buida). */
    val assignaturaLimit = Assignatura(
        id = "A0097",
        nom = "Principis de Sociologia II",
        codi = "SK0097",
        descripcio = "Introdueix els conceptes bàsics i les aplicacions més habituals de la matèria.",
        continguts = "Mètodes quantitatius i anàlisi de resultats. Disseny i desenvolupament d'un projecte final.",
        idFacultat = "F-001",
        credits = 12.0,
        horesSetmanals = 8,
        curs = 1,
        dificultat = 7,
        dataInici = "2025-02-11",
        modalitat = Modalitat.EN_LINIA,
        obligatoria = true,
        notaMinimaAprovacio = 4.5,
        imatge = "https://cdn.stocksnap.io/img-thumbs/960w/3KMIS07MEV.jpg",
        colorIdentificador = "#6EE0E1",
        etiquetes = emptyList(),
        competencies = listOf("Competència digital"),
        observacions = null,
        caracteristiques = setOf(Caracteristica.PRACTIQUES, Caracteristica.TREBALL_GRUPAL),
    )

    /** Les tres assignatures de mostra de [facultat]. */
    val assignatures = listOf(assignaturaCompleta, assignaturaBuida, assignaturaLimit)
}
```

### res/values/strings.xml

```xml
<resources>
    <string name="app_name">Examen</string>

    <string name="etiqueta_paraula">Paraula</string>
    <string name="etiqueta_traduccio">Traducció</string>
    <string name="hint_camp">Paraula (max 20 lletres)</string>
    <string name="boto_esborra">Esborra</string>
    <string name="titol_llista">Afegeix - Edita - Esborra</string>

    <string name="titol_dues_columnes">Dues columnes</string>

    <string name="menu_inici">Inici</string>
    <string name="menu_actualitat">Actualitat</string>
    <string name="menu_esports">Esports</string>
    <string name="menu_economia">Economia</string>
    <string name="menu_cultura">Cultura</string>
    <string name="menu_oci">Oci</string>

    <!-- Titularitat -->
    <string name="titularitat_publica">Pública</string>
    <string name="titularitat_privada">Privada</string>
    <string name="titularitat_concertada">Concertada</string>
    <string name="titularitat_consorciada">Consorciada</string>

    <!-- Area -->
    <string name="area_ciencies">Ciències</string>
    <string name="area_salut">Salut</string>
    <string name="area_enginyeria">Enginyeria</string>
    <string name="area_humanitats">Humanitats</string>
    <string name="area_ciencies_socials">Ciències socials</string>
    <string name="area_arts">Arts</string>

    <!-- Modalitat -->
    <string name="modalitat_presencial">Presencial</string>
    <string name="modalitat_semipresencial">Semipresencial</string>
    <string name="modalitat_en_linia">En línia</string>
    <string name="modalitat_dual">Dual</string>

    <!-- Caracteristica -->
    <string name="caracteristica_projecte">Projecte</string>
    <string name="caracteristica_practiques">Pràctiques</string>
    <string name="caracteristica_treball_grupal">Treball grupal</string>
    <string name="caracteristica_presentacions">Presentacions</string>
</resources>
```
