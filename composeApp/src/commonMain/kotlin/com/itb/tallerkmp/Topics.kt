package com.itb.tallerkmp

/** Un bloc de codi que es mostra a la pantalla del tema. */
data class CodeBlock(val caption: String, val code: String)

/** Un tema de l'AEA1: teoria, definicions, codi i l'id del demo interactiu. */
data class Topic(
    val id: String,
    val section: String,
    val title: String,
    val subtitle: String,
    val theory: String,
    val defs: List<Pair<String, String>>,
    val code: List<CodeBlock>,
    val demo: String
)

/** Les quatre seccions en què s'agrupen els temes a la llista. */
val SECTIONS = listOf(
    "00" to "Fonaments de KMP",
    "04" to "Layouts",
    "06" to "Components",
    "19" to "Arquitectura i pantalles"
)

val TOPICS: List<Topic> = listOf(
    Topic("00", "Fonaments", "Desenvolupament multiplataforma KMP",
        "Un sol codi base en Kotlin per a Android, iOS, escriptori i web amb Compose Multiplatform.",
        "Kotlin Multiplatform (KMP) permet compartir codi entre plataformes a partir d'una única base en Kotlin: escrius la lògica una vegada i es compila a binaris natius.\n\nNo s'ha de confondre KMP amb Compose Multiplatform: són peces complementàries de JetBrains.",
        listOf(
            "KMP" to "Comparteix la lògica (dades, xarxa, BD, regles de negoci). Viu a commonMain.",
            "Compose MP" to "Comparteix la interfície d'usuari amb un sol codi declaratiu.",
            "expect / actual" to "El codi comú declara què espera; cada plataforma dóna la implementació real."
        ),
        listOf(CodeBlock("expect / actual",
"""// commonMain — el codi "espera" aquesta funció
expect fun plataforma(): String

// androidMain — la implementació real
actual fun plataforma(): String =
   "Android ${'$'}{Build.VERSION.SDK_INT}"   // p. ex. Android 35""")),
        "arch"),

    Topic("01", "Fonaments", "Crear i executar un projecte KMP",
        "Generem el projecte amb l'assistent i l'executem a cada plataforma.",
        "La via més senzilla és l'assistent oficial a kmp.jetbrains.com: poses el nom, tries les plataformes i obres el projecte a Android Studio. iOS només es pot compilar en un Mac amb Xcode.",
        listOf(
            "androidTarget()" to "Activa la compilació per a Android.",
            "jvm(\"desktop\")" to "Activa l'app d'escriptori (JVM).",
            "iosArm64()" to "Activa iOS (necessita Mac).",
            "wasmJs { }" to "Activa la web (WebAssembly)."
        ),
        listOf(CodeBlock("composeApp/build.gradle.kts",
"""kotlin {
   androidTarget()        // Android
   jvm("desktop")         // escriptori
   iosArm64()             // iPhone (Mac)
   wasmJs { browser() }   // web
}""")),
        "run"),

    Topic("02", "Fonaments", "Hola, KMP",
        "La plantilla inicial: el composable App() i com l'arrenca cada plataforma.",
        "L'assistent obre App.kt a commonMain, amb el composable arrel dins d'un MaterialTheme. Aquesta funció es renderitza igual a totes les plataformes; el que canvia és el contenidor que l'arrenca (MainActivity a Android, main() a escriptori).",
        listOf(
            "App()" to "El composable arrel, compartit. No coneix Activity ni Manifest.",
            "MainActivity" to "Android: crida setContent { App() }.",
            "main()" to "Escriptori: obre una Window { App() }."
        ),
        listOf(CodeBlock("commonMain/App.kt",
"""@Composable
fun App() {
   MaterialTheme {
      Text("Hola, KMP!")
   }
}""")),
        "hola"),

    Topic("03", "Fonaments", "Compose Multiplatform",
        "Interfícies declaratives en Kotlin. La UI és una funció de l'estat.",
        "Compose és declaratiu: descrius QUÈ vols veure per a un estat determinat, i el framework regenera la UI sol quan les dades canvien. Quan l'estat canvia, Compose fa una recomposició i torna a executar només les funcions afectades.",
        listOf(
            "Imperatiu" to "Descrius cada pas per canviar la UI (findViewById, setText...).",
            "Declaratiu" to "Descrius l'estat i la UI es regenera sola.",
            "Recomposició" to "En canviar l'estat, es redibuixa només el que depèn d'ell."
        ),
        listOf(CodeBlock("commonMain/Comptador.kt",
"""@Composable
fun Comptador() {
   var n by remember { mutableStateOf(0) }
   Button(onClick = { n++ }) {
      Text("Has premut ${'$'}n cops")
   }
}""")),
        "recomp"),

    Topic("04", "Layouts", "Layouts: Box, Column i Row",
        "Organitzem els components amb els tres contenidors bàsics.",
        "Un layout és un contenidor que alinea els components. Sense layout, tots es col·locarien un sobre l'altre. Prova els tres al panell interactiu.",
        listOf(
            "Box" to "Apila i alinea amb contentAlignment (Center, TopStart...).",
            "Column" to "Vertical. weight reparteix l'alçada; verticalArrangement la distribueix.",
            "Row" to "Horitzontal. Mateixes opcions; scroll amb horizontalScroll."
        ),
        listOf(CodeBlock("commonMain",
"""Column(
   verticalArrangement = Arrangement.SpaceBetween
) {
   Text("L1"); Text("L2"); Text("L3")
}""")),
        "layouts"),

    Topic("05", "Layouts", "ConstraintLayout",
        "Posicionem els components en relació els uns amb els altres, sense anidar vistes.",
        "El ConstraintLayout serveix per a dissenys complexos: col·loques cada element en relació al parent o als altres. No ve inclòs a Compose MP; s'afegeix amb una llibreria multiplataforma de la comunitat. L'exemple clàssic: cinc Box formant una creu.",
        listOf(
            "createRefs()" to "Crea una referència per a cada element.",
            "constrainAs()" to "Assigna la referència a un element.",
            "linkTo()" to "Enllaça una vora a una vora d'un altre element o del parent.",
            "Chains" to "Distribueixen elements enllaçats: Spread, SpreadInside o Packed."
        ),
        listOf(CodeBlock("centrar un element al parent",
"""ConstraintLayout(Modifier.fillMaxSize()) {
   val red = createRef()
   Box(Modifier.size(120.dp)
      .constrainAs(red) { centerTo(parent) })
}""")),
        "constraint"),

    Topic("06", "Components", "Component Text",
        "Mostrem text i en controlem l'aparença: color, mida, pes i decoració.",
        "El Text és una caixa de text no editable. La mida sempre va en sp (scalable pixels), no en dp, perquè respecta la mida de lletra configurada al sistema.",
        listOf(
            "color" to "Color del text.",
            "fontSize" to "Mida de la lletra, en sp.",
            "fontWeight" to "Gruix: Normal, Bold...",
            "textDecoration" to "Underline, LineThrough..."
        ),
        listOf(CodeBlock("commonMain",
"""Text(
   "This is my text example",
   color = Color.Red,
   fontSize = 30.sp,
   fontWeight = FontWeight.Bold
)""")),
        "text"),

    Topic("07", "Components", "Component Image",
        "Mostrem imatges i en controlem la forma, la vora i l'escalat.",
        "A KMP les imatges es desen a commonMain/composeResources/drawable/ i s'hi accedeix amb la classe generada Res (l'equivalent de la R d'Android). Amb clip li donem forma, amb border una vora i amb contentScale controlem com s'ajusta.",
        listOf(
            "clip" to "RoundedCornerShape / CircleShape per retallar la forma.",
            "border" to "Vora; passa la MATEIXA forma que el clip.",
            "ContentScale.Crop" to "Retalla al centre per omplir l'espai.",
            "alpha" to "Transparència: 1f opac, 0f transparent."
        ),
        listOf(CodeBlock("commonMain",
"""Image(
   painter = painterResource(Res.drawable.exemple),
   contentDescription = "Example",
   contentScale = ContentScale.Crop,
   modifier = Modifier.clip(CircleShape)
)""")),
        "image"),

    Topic("08", "Components", "MutableState i remember",
        "Guardem l'estat perquè la UI reaccioni als canvis i els recordi.",
        "Perquè la UI reaccioni, l'estat ha de ser observable (mutableStateOf) i recordar-se entre recomposicions (remember). Amb rememberSaveable també sobreviu a la rotació, i amb l'operador by hi accedeixes sense .value.",
        listOf(
            "mutableStateOf" to "Crea un estat observable: en canviar, dispara la recomposició.",
            "remember" to "Conserva el valor entre recomposicions.",
            "rememberSaveable" to "A més, sobreviu a canvis de configuració (rotació).",
            "by" to "Accedeix al valor sense escriure .value."
        ),
        listOf(CodeBlock("versió final, neta",
"""var counter by rememberSaveable { mutableStateOf(0) }
Button(onClick = { counter++ }) { Text("Push") }
Text("${'$'}counter times clicked")""")),
        "state"),

    Topic("09", "Components", "Component TextField",
        "El camp on l'usuari introdueix text, connectat a l'estat.",
        "Un TextField sempre treballa amb l'estat: una variable guarda el valor i onValueChange l'actualitza a cada canvi. Amb keyboardOptions tries el teclat i pots filtrar el que s'escriu.",
        listOf(
            "value" to "El valor actual del camp (la variable d'estat).",
            "onValueChange" to "S'executa quan l'usuari escriu; el text nou arriba a it.",
            "label" to "Etiqueta que es desplaça a dalt en escriure.",
            "visualTransformation" to "PasswordVisualTransformation amaga el text."
        ),
        listOf(CodeBlock("commonMain",
"""var myText by remember { mutableStateOf("") }
TextField(
   value = myText,
   onValueChange = { myText = it },
   label = { Text("Enter your name") }
)""")),
        "textfield"),

    Topic("10", "Components", "Component Button",
        "El botó que executa accions. En controlem contingut, colors i estat.",
        "El Button té un onClick amb la funció que s'executa en prémer-lo. A dins hi va el contingut. Amb enabled el pots activar/desactivar, i hi ha variants visuals (OutlinedButton, TextButton).",
        listOf(
            "onClick" to "La funció amb les accions a fer en prémer.",
            "containerColor" to "Color de fons del botó.",
            "enabled" to "Quan és false, s'atenua i deixa de respondre.",
            "variants" to "OutlinedButton i TextButton per a accions secundàries."
        ),
        listOf(CodeBlock("commonMain",
"""var enabled by remember { mutableStateOf(true) }
Button(onClick = { enabled = false }, enabled = enabled) {
   Text("Push")
}""")),
        "button"),

    Topic("11", "Components", "Component ProgressBar",
        "Feedback mentre l'app fa una tasca que requereix espera.",
        "N'hi ha de dos tipus: circular i lineal. Si li passes el paràmetre progress (de 0f a 1f) és determinada; sense ell, gira indefinidament (indeterminada).",
        listOf(
            "CircularProgressIndicator" to "Un cercle. color i strokeWidth.",
            "LinearProgressIndicator" to "Una barra horitzontal. color i trackColor.",
            "progress = { ... }" to "Valor de 0f a 1f: quant s'omple."
        ),
        listOf(CodeBlock("commonMain",
"""var p by remember { mutableStateOf(0.4f) }
CircularProgressIndicator(progress = { p })
LinearProgressIndicator(progress = { p })""")),
        "progress"),

    Topic("12", "Components", "Switch, CheckBox i RadioButton",
        "Tres controls de selecció connectats a l'estat.",
        "Tots tres treballen amb un valor (checked / selected) i una funció de canvi. El RadioButton mai va sol: els d'un grup comparteixen UNA variable d'estat.",
        listOf(
            "Switch" to "Activar/desactivar un ajust (mode fosc, notificacions).",
            "CheckBox" to "Marcar diverses opcions independents.",
            "RadioButton" to "Triar només UNA opció excloent d'un grup."
        ),
        listOf(CodeBlock("commonMain",
"""var checked by remember { mutableStateOf(true) }
Switch(checked = checked, onCheckedChange = { checked = it })
Checkbox(checked = checked, onCheckedChange = { checked = it })""")),
        "selects"),

    Topic("13", "Components", "State Hoisting",
        "Elevem l'estat fora dels composables per fer-los reutilitzables.",
        "El millor és que els composables siguin stateless. L'State Hoisting treu l'estat cap al pare: el fill rep el valor (value) i notifica els canvis amb una funció (onValueChange). L'estat puja, els esdeveniments baixen. Al demo, dos camps comparteixen el mateix estat.",
        listOf(
            "Fill (stateless)" to "Rep value i crida onValueChange. Reutilitzable.",
            "Pare" to "Guarda l'estat amb remember i el passa al fill.",
            "Font de veritat" to "L'estat viu en un sol lloc; sense duplicar."
        ),
        listOf(CodeBlock("commonMain",
"""@Composable
fun MyTextField(name: String, onValueChange: (String) -> Unit) {
   TextField(value = name, onValueChange = onValueChange)
}
// el pare guarda myText i el passa a dos fills""")),
        "hoisting"),

    Topic("14", "Components", "Component Card",
        "Una targeta amb cantonades arrodonides com a contenidor.",
        "Una Card és un contenidor amb vores arrodonides. L'elevation controla l'ombra: com més alta, més 'amunt' sembla la targeta.",
        listOf(
            "shape" to "Forma i arrodoniment de les cantonades.",
            "containerColor" to "Color de fons de la targeta.",
            "elevation" to "Ombra al voltant: pista visual de jerarquia.",
            "border" to "Vora opcional (gruix i color)."
        ),
        listOf(CodeBlock("commonMain",
"""Card(
   elevation = CardDefaults.cardElevation(
      defaultElevation = 10.dp)
) {
   Text("Title")
}""")),
        "card"),

    Topic("15", "Components", "Component DropdownMenu",
        "El desplegable típic dels formularis: tria una opció d'un llistat.",
        "Necessita tres variables: selectedText (l'opció triada), expanded (si es mostra el llistat) i la llista d'opcions. En prémer el camp, expanded passa a true i es desplega el menú.",
        listOf(
            "selectedText" to "L'opció seleccionada actualment.",
            "expanded" to "Si s'ha de mostrar el llistat o no.",
            "onDismissRequest" to "Amaga les opcions en tocar fora.",
            "DropdownMenuItem" to "Un ítem per opció; en prémer-lo, tria i tanca."
        ),
        listOf(CodeBlock("commonMain",
"""var expanded by remember { mutableStateOf(false) }
DropdownMenu(expanded = expanded,
   onDismissRequest = { expanded = false }) {
   DropdownMenuItem(text = { Text("Reading") },
      onClick = { expanded = false })
}""")),
        "dropdown"),

    Topic("16", "Components", "BadgedBox i Divider",
        "La insígnia amb comptador i la línia separadora.",
        "Un BadgedBox mostra una insígnia (Badge, amb un número) lligada a una icona: el típic comptador de notificacions. Un Divider és una línia que separa continguts.",
        listOf(
            "badge" to "La insígnia: un Badge que pot contenir un Text.",
            "containerColor" to "Color de fons del badge.",
            "HorizontalDivider" to "Línia horitzontal; thickness i color.",
            "VerticalDivider" to "Línia vertical; mateixos paràmetres."
        ),
        listOf(CodeBlock("commonMain",
"""BadgedBox(badge = { Badge { Text("10") } }) {
   Icon(Icons.Default.Notifications,
      contentDescription = "Avisos")
}
HorizontalDivider(thickness = 2.dp)""")),
        "badge"),

    Topic("17", "Components", "Component Slider",
        "Una barra amb un punter per seleccionar un valor d'un interval.",
        "Per defecte el Slider va de 0f a 1f. Amb valueRange canvies els límits i amb steps fas que només accepti valors concrets. El RangeSlider té dos punters per seleccionar un rang.",
        listOf(
            "value / onValueChange" to "El valor actual i la funció que l'actualitza.",
            "valueRange" to "Els valors mínim i màxim (p. ex. 0f..10f).",
            "steps" to "Valors intermedis. Posa'n dos menys que el total (0–10 → 9)."
        ),
        listOf(CodeBlock("commonMain",
"""var value by remember { mutableStateOf(0f) }
Slider(
   value = value, onValueChange = { value = it },
   valueRange = 0f..10f, steps = 9
)""")),
        "slider"),

    Topic("18", "Components", "Dialogs",
        "Finestres superposades sobre la vista, després d'una acció.",
        "Un Dialog es controla amb un Boolean d'estat (state hoisting): un botó el mostra i onDismissRequest el tanca. L'AlertDialog ja ve estructurat amb títol, text i botons.",
        listOf(
            "onDismissRequest" to "Què passa quan es toca fora o es prem enrere.",
            "AlertDialog" to "Porta title, text, confirmButton i dismissButton.",
            "DialogProperties" to "dismissOnBackPress / dismissOnClickOutside."
        ),
        listOf(CodeBlock("commonMain",
"""var show by remember { mutableStateOf(false) }
if (show) AlertDialog(
   onDismissRequest = { show = false },
   title = { Text("Alert") },
   confirmButton = {
      TextButton(onClick = { show = false }) { Text("OK") } }
)""")),
        "dialog"),

    Topic("19", "Arquitectura", "Splash screen",
        "La primera pantalla en obrir l'app, feta amb un composable comú.",
        "A KMP no fem servir l'API de splash d'Android, sinó una pantalla condicional: mentre isLoading és cert, mostrem la splash; quan acaba la càrrega, el posem a fals i mostrem l'app. És el patró declaratiu de sempre.",
        listOf(
            "isLoading" to "Estat que indica si l'app encara carrega.",
            "delay(...)" to "Simula les crides a API/BD dins d'una corrutina.",
            "UI condicional" to "if (isLoading) SplashScreen() else MainContent()."
        ),
        listOf(CodeBlock("commonMain",
"""var isLoading by remember { mutableStateOf(true) }
LaunchedEffect(Unit) {
   delay(3000)         // simulem la càrrega
   isLoading = false
}
if (isLoading) CircularProgressIndicator() else MainContent()""")),
        "splash"),

    Topic("20", "Arquitectura", "Navegació entre pantalles",
        "Movem l'usuari entre pantalles manipulant la pila de destinacions.",
        "La navegació és una pila (LIFO): cada pantalla nova s'apila a sobre; en tornar enrere, es treu la de dalt. Amb Navigation 3 manipules el back stack directament. Les pantalles reben funcions de navegació (state hoisting aplicat a la navegació).",
        listOf(
            "Routes : NavKey" to "Les destinacions. data object si no rep paràmetres; data class si en rep.",
            "rememberNavBackStack" to "Crea la pila amb la destinació inicial.",
            "NavDisplay" to "Renderitza la pila; onBack treu l'última.",
            "entryProvider" to "Connecta cada clau amb la seva pantalla."
        ),
        listOf(CodeBlock("commonMain",
"""sealed class Routes : NavKey {
   @Serializable data object Pantalla1 : Routes()
   @Serializable data class Pantalla3(val name: String) : Routes()
}
// backStack.add(...) apila; onBack treu l'última""")),
        "nav"),

    Topic("21", "Arquitectura", "ViewModel · State i StateFlow",
        "Separem l'estat de la UI amb MVVM. A KMP, StateFlow és multiplataforma.",
        "MVVM separa Model (dades), View (UI stateless) i ViewModel (estat + lògica). L'estat viu al ViewModel, que sobreviu als canvis de configuració; la UI només el reflecteix. A KMP fem servir StateFlow (State és només Android).",
        listOf(
            "MutableStateFlow" to "Privat i mutable, dins del ViewModel (_count).",
            "StateFlow" to "Públic i immutable, que la vista observa (count).",
            "collectAsStateWithLifecycle()" to "Converteix el flux en estat de Compose.",
            "viewModel()" to "Proporciona la instància del ViewModel a la vista."
        ),
        listOf(CodeBlock("CounterViewModel.kt",
"""class CounterViewModel : ViewModel() {
   private val _count = MutableStateFlow(0)
   val count: StateFlow<Int> = _count.asStateFlow()
   fun increment() { _count.value++ }
}""")),
        "viewmodel"),

    Topic("22", "Arquitectura", "ViewModel amb paràmetres",
        "Inicialitzem un ViewModel amb dades específiques.",
        "De vegades cal crear un ViewModel amb paràmetres (l'id d'un element, la dificultat d'un joc...). A KMP fem servir un ViewModelFactory; la forma més neta és el bloc viewModelFactory { initializer { ... } } a la vista.",
        listOf(
            "viewModelFactory { }" to "La via recomanada a KMP per passar paràmetres.",
            "key" to "Una clau única (l'id) evita reutilitzar una instància antiga.",
            "LaunchedEffect(id)" to "Executa codi en aparèixer i quan canvia la clau."
        ),
        listOf(CodeBlock("commonMain",
"""val vm: GameViewModel = viewModel(
   factory = viewModelFactory {
      initializer { GameViewModel(difficulty) }
   }
)""")),
        "vmparams")
)
