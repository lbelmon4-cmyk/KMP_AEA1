package com.itb.tallerkmp

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import kotlinx.coroutines.delay

/** Dispatcher: donat l'id d'un tema, mostra el seu demo interactiu. */
@Composable
fun TopicDemo(id: String) {
    when (id) {
        "arch" -> ArchDemo()
        "run" -> RunDemo()
        "hola" -> HolaDemo()
        "recomp" -> RecompDemo()
        "layouts" -> LayoutsDemo()
        "constraint" -> ConstraintDemo()
        "text" -> TextDemo()
        "image" -> ImageDemo()
        "state" -> StateDemo()
        "textfield" -> TextFieldDemo()
        "button" -> ButtonDemo()
        "progress" -> ProgressDemo()
        "selects" -> SelectsDemo()
        "hoisting" -> HoistingDemo()
        "card" -> CardDemo()
        "dropdown" -> DropdownDemo()
        "badge" -> BadgeDemo()
        "slider" -> SliderDemo()
        "dialog" -> DialogDemo()
        "splash" -> SplashDemo()
        "nav" -> NavDemo()
        "viewmodel" -> ViewModelDemo()
        "vmparams" -> VmParamsDemo()
        else -> Readout("(demo no disponible)")
    }
}

@Composable
private fun DemoColumn(content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxWidth()) {
        content()
    }
}

/* ---------- 00 · Arquitectura KMP ---------- */
@Composable
private fun ArchDemo() {
    val parts = listOf(
        Triple("commonMain", "Codi compartit · lògica i UI", "Aquí va el codi que comparteixen TOTES les plataformes: la lògica i, amb Compose MP, la interfície. És l'essència de KMP."),
        Triple("androidMain", "Android", "Codi específic d'Android: l'actual d'un expect, o el punt d'entrada MainActivity."),
        Triple("iosMain", "iOS", "Codi específic d'iOS i el MainViewController."),
        Triple("jvmMain", "Escriptori", "Codi específic de l'app d'escriptori (JVM)."),
        Triple("wasmJsMain", "Web", "Codi específic de la web (WebAssembly).")
    )
    var sel by remember { mutableStateOf(0) }
    DemoColumn {
        parts.forEachIndexed { i, p ->
            val on = i == sel
            Box(
                Modifier.fillMaxWidth()
                    .background(
                        if (on) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                        RoundedCornerShape(10.dp)
                    )
                    .border(
                        1.dp,
                        if (on) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                        RoundedCornerShape(10.dp)
                    )
                    .clickable { sel = i }
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Column {
                    Text(p.first, fontFamily = FontFamily.Monospace, fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (p.first == "commonMain") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
                    Text(p.second, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Readout(parts[sel].third)
    }
}

/* ---------- 01 · Executar ---------- */
@Composable
private fun RunDemo() {
    val rows = listOf(
        Triple("Android", "▶ Run  ·  ./gradlew :composeApp:installDebug", "Windows · Mac · Linux"),
        Triple("Escriptori", "./gradlew :composeApp:run", "Windows · Mac · Linux"),
        Triple("Web", "./gradlew :composeApp:wasmJsBrowserDevelopmentRun", "Java 17+"),
        Triple("iOS", "▶ Run (config. iosApp)", "Només Mac + Xcode")
    )
    var sel by remember { mutableStateOf("Android") }
    val r = rows.first { it.first == sel }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(r.first, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace,
                    color = MaterialTheme.colorScheme.onSurface)
                Readout(r.second)
                Text(r.third, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
        ControlLabel("plataforma")
        SegRow(rows.map { it.first }, sel) { sel = it }
    }
}

/* ---------- 02 · Hola KMP ---------- */
@Composable
private fun HolaDemo() {
    var clicks by remember { mutableStateOf(0) }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { clicks++ }) { Text("Mostra l'hora") }
                Readout(if (clicks == 0) "(prem el botó)" else "App() ha respost · $clicks cops")
            }
        }
        Text("El mateix App() es renderitza igual a Android, iOS, escriptori i web. Només canvia el contenidor que l'arrenca.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 03 · Recomposició ---------- */
@Composable
private fun RecompDemo() {
    var n by remember { mutableStateOf(0) }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { n++ }) { Text("Prem-me") }
                Text("Has premut $n cops", fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface)
            }
        }
        Text("L'estat n canvia → Compose fa una recomposició → torna a executar el Text afectat. La UI és un reflex de l'estat.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 04 · Layouts ---------- */
@Composable
private fun LayoutsDemo() {
    var type by remember { mutableStateOf("Column") }
    var align by remember { mutableStateOf("Center") }
    var arr by remember { mutableStateOf("Top") }
    var weight by remember { mutableStateOf(false) }
    val colors = listOf("A" to Color(0xFFFF0000), "B" to Color(0xFFFFC400), "C" to Color(0xFF1DB954))

    DemoColumn {
        PreviewSurface {
            Box(Modifier.size(width = 220.dp, height = 170.dp)) {
                when (type) {
                    "Box" -> {
                        val a = when (align) {
                            "TopStart" -> Alignment.TopStart; "TopCenter" -> Alignment.TopCenter; "TopEnd" -> Alignment.TopEnd
                            "CenterStart" -> Alignment.CenterStart; "Center" -> Alignment.Center; "CenterEnd" -> Alignment.CenterEnd
                            "BottomStart" -> Alignment.BottomStart; "BottomCenter" -> Alignment.BottomCenter; else -> Alignment.BottomEnd
                        }
                        Box(Modifier.fillMaxWidth().height(170.dp), contentAlignment = a) {
                            LBox("A", Color(0xFFFF0000), 56.dp)
                        }
                    }
                    "Column" -> {
                        val v = when (arr) {
                            "Center" -> Arrangement.Center; "Bottom" -> Arrangement.Bottom
                            "SpaceBetween" -> Arrangement.SpaceBetween; "SpaceAround" -> Arrangement.SpaceAround
                            "SpaceEvenly" -> Arrangement.SpaceEvenly; else -> Arrangement.Top
                        }
                        Column(Modifier.fillMaxWidth().height(170.dp), verticalArrangement = v,
                            horizontalAlignment = Alignment.CenterHorizontally) {
                            colors.forEach { (t, c) ->
                                if (weight) LBox(t, c, 70.dp, Modifier.weight(1f)) else LBox(t, c, 70.dp)
                            }
                        }
                    }
                    else -> {
                        val hArr = when (arr) {
                            "Center" -> Arrangement.Center; "Bottom" -> Arrangement.End
                            "SpaceBetween" -> Arrangement.SpaceBetween; "SpaceAround" -> Arrangement.SpaceAround
                            "SpaceEvenly" -> Arrangement.SpaceEvenly; else -> Arrangement.Start
                        }
                        Row(Modifier.fillMaxWidth().height(170.dp), horizontalArrangement = hArr,
                            verticalAlignment = Alignment.CenterVertically) {
                            colors.forEach { (t, c) ->
                                if (weight) LBox(t, c, 50.dp, Modifier.weight(1f)) else LBox(t, c, 50.dp)
                            }
                        }
                    }
                }
            }
        }
        ControlLabel("contenidor")
        SegRow(listOf("Box", "Column", "Row"), type) { type = it }
        if (type == "Box") {
            ControlLabel("contentAlignment")
            SegRow(listOf("TopStart", "TopCenter", "TopEnd", "CenterStart", "Center", "CenterEnd", "BottomStart", "BottomCenter", "BottomEnd"), align) { align = it }
        } else {
            ControlLabel(if (type == "Column") "verticalArrangement" else "horizontalArrangement")
            SegRow(listOf("Top", "Center", "Bottom", "SpaceBetween", "SpaceAround", "SpaceEvenly"), arr) { arr = it }
            ToggleRow("weight(1f) a cada element", weight) { weight = it }
        }
    }
}

@Composable
private fun LBox(t: String, c: Color, s: androidx.compose.ui.unit.Dp, modifier: Modifier = Modifier) {
    Box(
        modifier.size(width = s, height = 44.dp).padding(2.dp)
            .background(c, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) { Text(t, color = Color.White, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace) }
}

/* ---------- 05 · ConstraintLayout (il·lustratiu) ---------- */
@Composable
private fun ConstraintDemo() {
    DemoColumn {
        PreviewSurface {
            Box(Modifier.size(200.dp)) {
                CBox("Y", Color(0xFFFFC400), Alignment.TopCenter)
                CBox("C", Color(0xFF00BCD4), Alignment.CenterStart)
                CBox("R", Color(0xFFFF0000), Alignment.Center)
                CBox("M", Color(0xFFE91E63), Alignment.CenterEnd)
                CBox("G", Color(0xFF1DB954), Alignment.BottomCenter)
            }
        }
        Text("La boxRed (R) es centra al parent amb centerTo(parent); les altres s'enllacen a les seves vores amb linkTo() i formen una creu.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun CBox(t: String, c: Color, align: Alignment) {
    Box(Modifier.fillMaxWidth().height(200.dp)) {
        Box(Modifier.align(align).size(52.dp).background(c, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center) {
            Text(t, color = Color.White, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
        }
    }
}

/* ---------- 06 · Text ---------- */
@Composable
private fun TextDemo() {
    var colorName by remember { mutableStateOf("Red") }
    var size by remember { mutableStateOf(30f) }
    var align by remember { mutableStateOf("Left") }
    var bold by remember { mutableStateOf(true) }
    var italic by remember { mutableStateOf(false) }
    var underline by remember { mutableStateOf(false) }
    DemoColumn {
        PreviewSurface {
            Text(
                "This is my text example",
                color = colorByName(colorName),
                fontSize = size.sp,
                fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
                fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
                textDecoration = if (underline) TextDecoration.Underline else TextDecoration.None,
                textAlign = when (align) { "Center" -> TextAlign.Center; "Right" -> TextAlign.End; else -> TextAlign.Start },
                modifier = Modifier.fillMaxWidth()
            )
        }
        ControlLabel("color")
        ColorChipsRow(listOf("Red", "Green", "Blue", "Cyan", "Magenta", "Gray"), colorName) { colorName = it }
        LabeledSlider("fontSize", size, { size = it }, 12f..48f, valueText = "${size.toInt()}sp")
        ControlLabel("textAlign")
        SegRow(listOf("Left", "Center", "Right"), align) { align = it }
        ToggleRow("fontWeight = Bold", bold) { bold = it }
        ToggleRow("fontStyle = Italic", italic) { italic = it }
        ToggleRow("textDecoration = Underline", underline) { underline = it }
    }
}

/* ---------- 07 · Image ---------- */
@Composable
private fun ImageDemo() {
    var shapeName by remember { mutableStateOf("Circle") }
    var border by remember { mutableStateOf(false) }
    var a by remember { mutableStateOf(1f) }
    val shape = when (shapeName) { "Circle" -> CircleShape; "Rounded" -> RoundedCornerShape(22.dp); else -> RectangleShape }
    DemoColumn {
        PreviewSurface {
            Canvas(
                Modifier.size(150.dp).clip(shape)
                    .then(if (border) Modifier.border(4.dp, Color(0xFFFF0000), shape) else Modifier)
                    .alpha(a)
            ) {
                drawRect(Color(0xFFBFE3FF))
                drawCircle(Color(0xFFFFD23F), radius = size.minDimension * 0.14f,
                    center = Offset(size.width * 0.74f, size.height * 0.28f))
                val m = Path().apply {
                    moveTo(0f, size.height); lineTo(size.width * 0.38f, size.height * 0.52f)
                    lineTo(size.width * 0.64f, size.height); close()
                }
                drawPath(m, Color(0xFF1F9D57))
                drawRect(Color(0xFF3AA6E0), topLeft = Offset(0f, size.height * 0.76f),
                    size = Size(size.width, size.height * 0.24f))
            }
        }
        ControlLabel("clip (forma)")
        SegRow(listOf("none", "Rounded", "Circle"), shapeName) { shapeName = it }
        LabeledSlider("alpha", a, { a = it }, 0f..1f, valueText = formatF(a))
        ToggleRow("border(4.dp, Red, forma)", border) { border = it }
    }
}

/* ---------- 08 · MutableState ---------- */
@Composable
private fun StateDemo() {
    var counter by remember { mutableStateOf(0) }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { counter++ }) { Text("Push") }
                Text("$counter times clicked", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
            }
        }
        Text("Amb rememberSaveable { mutableStateOf(0) } el valor és observable, es recorda entre recomposicions i sobreviu a la rotació. L'operador by evita escriure .value.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 09 · TextField ---------- */
@Composable
private fun TextFieldDemo() {
    var text by remember { mutableStateOf("") }
    var outlined by remember { mutableStateOf(false) }
    var numeric by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }
    val label = if (password) "Password" else if (numeric) "Year of birth" else "Enter your name"
    val onChange: (String) -> Unit = { v -> text = if (numeric) v.filter { it.isDigit() } else v }
    val kb = KeyboardOptions(keyboardType = if (numeric) KeyboardType.Number else KeyboardType.Text)
    val vt = if (password && !visible) PasswordVisualTransformation() else VisualTransformation.None
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (outlined)
                    OutlinedTextField(value = text, onValueChange = onChange, label = { Text(label) },
                        singleLine = true, keyboardOptions = kb, visualTransformation = vt)
                else
                    TextField(value = text, onValueChange = onChange, label = { Text(label) },
                        singleLine = true, keyboardOptions = kb, visualTransformation = vt)
                Readout("value = \"$text\"")
            }
        }
        ControlLabel("variant")
        SegRow(listOf("TextField", "OutlinedTextField"), if (outlined) "OutlinedTextField" else "TextField") { outlined = it == "OutlinedTextField" }
        ToggleRow("keyboardType = Number (filtra)", numeric) { numeric = it; if (it) text = text.filter { c -> c.isDigit() } }
        ToggleRow("camp de contrasenya", password) { password = it }
        ToggleRow("mostrar contrasenya", visible) { visible = it }
    }
}

/* ---------- 10 · Button ---------- */
@Composable
private fun ButtonDemo() {
    var variant by remember { mutableStateOf("Button") }
    var enabled by remember { mutableStateOf(true) }
    var clicks by remember { mutableStateOf(0) }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                when (variant) {
                    "OutlinedButton" -> OutlinedButton(onClick = { clicks++ }, enabled = enabled) { Text("Push") }
                    "TextButton" -> TextButton(onClick = { clicks++ }, enabled = enabled) { Text("Push") }
                    else -> Button(onClick = { clicks++ }, enabled = enabled) { Text("Push") }
                }
                Readout(if (clicks == 0) "(prem el botó)" else "onClick · $clicks cops")
            }
        }
        ControlLabel("tipus")
        SegRow(listOf("Button", "OutlinedButton", "TextButton"), variant) { variant = it }
        ToggleRow("enabled", enabled) { enabled = it }
    }
}

/* ---------- 11 · ProgressBar ---------- */
@Composable
private fun ProgressDemo() {
    var type by remember { mutableStateOf("Circular") }
    var indet by remember { mutableStateOf(false) }
    var p by remember { mutableStateOf(0.4f) }
    val col = MaterialTheme.colorScheme.primary
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (type == "Circular") {
                    if (indet) CircularProgressIndicator(color = col)
                    else CircularProgressIndicator(progress = { p }, color = col)
                } else {
                    if (indet) LinearProgressIndicator(color = col, modifier = Modifier.fillMaxWidth())
                    else LinearProgressIndicator(progress = { p }, color = col, modifier = Modifier.fillMaxWidth())
                }
                if (!indet) Text("${(p * 100).toInt()}%", fontFamily = FontFamily.Monospace,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        ControlLabel("tipus")
        SegRow(listOf("Circular", "Linear"), type) { type = it }
        ToggleRow("indeterminada (gira sempre)", indet) { indet = it }
        LabeledSlider("progress", p, { p = it; indet = false }, 0f..1f, valueText = "${(p * 100).toInt()}%")
    }
}

/* ---------- 12 · Switch / Checkbox / Radio ---------- */
@Composable
private fun SelectsDemo() {
    var sw by remember { mutableStateOf(true) }
    var c1 by remember { mutableStateOf(false) }
    var c2 by remember { mutableStateOf(true) }
    var radio by remember { mutableStateOf("Option 1") }
    DemoColumn {
        PreviewSurface {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Switch(checked = sw, onCheckedChange = { sw = it }); Text("Switch")
                }
                HorizontalDivider()
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Checkbox(checked = c1, onCheckedChange = { c1 = it }); Text("Accept terms")
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Checkbox(checked = c2, onCheckedChange = { c2 = it }); Text("Subscribe")
                }
                HorizontalDivider()
                listOf("Option 1", "Option 2", "Option 3").forEach { opt ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        RadioButton(selected = radio == opt, onClick = { radio = opt }); Text(opt)
                    }
                }
                Readout("switch=$sw · checks=[$c1,$c2] · radio=\"$radio\"")
            }
        }
        Text("Els RadioButton comparteixen UNA variable (radio): triar-ne un desmarca els altres.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 13 · State Hoisting ---------- */
@Composable
private fun HoistingDemo() {
    var shared by remember { mutableStateOf("") }
    DemoColumn {
        PreviewSurface {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(value = shared, onValueChange = { shared = it },
                    label = { Text("MyTextField #1") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = shared, onValueChange = { shared = it },
                    label = { Text("MyTextField #2") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Readout("estat del pare: myText = \"$shared\"")
            }
        }
        Text("Dos composables germans, cap guarda estat: tots dos reben el mateix myText del pare. Escriu en un i l'altre es reflecteix a l'instant (una font de veritat).",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 14 · Card ---------- */
@Composable
private fun CardDemo() {
    var elev by remember { mutableStateOf(10f) }
    var radius by remember { mutableStateOf(14f) }
    var colorName by remember { mutableStateOf("Cyan") }
    DemoColumn {
        PreviewSurface {
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(radius.dp),
                colors = CardDefaults.cardColors(containerColor = colorByName(colorName)),
                elevation = CardDefaults.cardElevation(defaultElevation = elev.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Title", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1533))
                    Text("Subtitle", fontStyle = FontStyle.Italic, color = Color(0xFF3A4666))
                    Text("Lorem ipsum dolor sit amet.", fontSize = 13.sp, color = Color(0xFF3A4666))
                }
            }
        }
        LabeledSlider("elevation", elev, { elev = it }, 0f..20f, valueText = "${elev.toInt()}.dp")
        LabeledSlider("shape (radi)", radius, { radius = it }, 0f..40f, valueText = "${radius.toInt()}")
        ControlLabel("containerColor")
        ColorChipsRow(listOf("Cyan", "Yellow", "Green", "Gray"), colorName) { colorName = it }
    }
}

/* ---------- 15 · DropdownMenu ---------- */
@Composable
private fun DropdownDemo() {
    val hobbies = listOf("Play music", "Practice sport", "Programming", "Reading", "Other")
    var expanded by remember { mutableStateOf(false) }
    var sel by remember { mutableStateOf("") }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box {
                    OutlinedButton(onClick = { expanded = true }) {
                        Text(if (sel.isEmpty()) "Tria un hobby  ▾" else "$sel  ▾")
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        hobbies.forEach { hob ->
                            DropdownMenuItem(text = { Text(hob) }, onClick = { sel = hob; expanded = false })
                        }
                    }
                }
                Readout("selectedText = \"$sel\" · expanded = $expanded")
            }
        }
        Text("En prémer el camp, expanded passa a true i es desplega el menú. En triar un ítem, s'actualitza selectedText i es tanca.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 16 · BadgedBox i Divider ---------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BadgeDemo() {
    var count by remember { mutableStateOf(10f) }
    var thick by remember { mutableStateOf(2f) }
    DemoColumn {
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                BadgedBox(badge = { Badge { Text("${count.toInt()}") } }) {
                    Icon(Icons.Default.Notifications, contentDescription = "Avisos",
                        modifier = Modifier.size(34.dp), tint = MaterialTheme.colorScheme.onSurface)
                }
                HorizontalDivider(thickness = thick.dp, modifier = Modifier.fillMaxWidth())
                Text("HorizontalDivider", fontSize = 11.sp, fontFamily = FontFamily.Monospace,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        LabeledSlider("Badge · nombre", count, { count = it }, 0f..99f, valueText = "${count.toInt()}")
        LabeledSlider("Divider · thickness", thick, { thick = it }, 1f..10f, valueText = "${thick.toInt()}.dp")
    }
}

/* ---------- 17 · Slider ---------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SliderDemo() {
    var range by remember { mutableStateOf(false) }
    var value by remember { mutableStateOf(4f) }
    var rng by remember { mutableStateOf(2f..5f) }
    var steps by remember { mutableStateOf(true) }
    val stepCount = if (steps) 9 else 0
    DemoColumn {
        PreviewSurface {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                if (!range) {
                    Slider(value = value, onValueChange = { value = it }, valueRange = 0f..10f, steps = stepCount)
                    Readout(if (steps) "${value.toInt()}" else formatF(value))
                } else {
                    RangeSlider(value = rng, onValueChange = { rng = it }, valueRange = 0f..10f, steps = stepCount)
                    Readout(if (steps) "From ${rng.start.toInt()} to ${rng.endInclusive.toInt()}"
                    else "From ${formatF(rng.start)} to ${formatF(rng.endInclusive)}")
                }
            }
        }
        ControlLabel("tipus")
        SegRow(listOf("Slider", "RangeSlider"), if (range) "RangeSlider" else "Slider") { range = it == "RangeSlider" }
        ToggleRow("steps = 9 (valors enters 0–10)", steps) { steps = it }
    }
}

/* ---------- 18 · Dialog ---------- */
@Composable
private fun DialogDemo() {
    var kind by remember { mutableStateOf("AlertDialog") }
    var show by remember { mutableStateOf(false) }
    DemoColumn {
        PreviewSurface {
            Button(onClick = { show = true }) { Text("Show dialog") }
        }
        ControlLabel("tipus")
        SegRow(listOf("Dialog", "AlertDialog"), kind) { kind = it }
        Text("El Dialog es controla amb un Boolean (show) elevat al pare. Prem el botó per obrir-lo.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    if (show) {
        if (kind == "AlertDialog") {
            AlertDialog(
                onDismissRequest = { show = false },
                title = { Text("This is an Alert Dialog") },
                text = { Text("Enjoy the Alert Dialog") },
                confirmButton = { TextButton(onClick = { show = false }) { Text("OK") } },
                dismissButton = { TextButton(onClick = { show = false }) { Text("Cancel") } }
            )
        } else {
            Dialog(onDismissRequest = { show = false }) {
                Card(shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(24.dp)) {
                        Text("This is my dialog", color = MaterialTheme.colorScheme.onSurface)
                        Spacer(Modifier.height(12.dp))
                        TextButton(onClick = { show = false }) { Text("Tanca") }
                    }
                }
            }
        }
    }
}

/* ---------- 19 · Splash ---------- */
@Composable
private fun SplashDemo() {
    var runId by remember { mutableStateOf(0) }
    var loading by remember { mutableStateOf(false) }
    var done by remember { mutableStateOf(false) }
    LaunchedEffect(runId) {
        if (runId > 0) { loading = true; done = false; delay(3000); loading = false; done = true }
    }
    DemoColumn {
        PreviewSurface {
            Box(Modifier.size(width = 200.dp, height = 150.dp), contentAlignment = Alignment.Center) {
                when {
                    loading -> Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        CircularProgressIndicator(); Text("Carregant...", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Readout("isLoading = true")
                    }
                    done -> Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("La meva app", fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.primary)
                        Text("Contingut carregat ✓", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
                        Readout("isLoading = false")
                    }
                    else -> Text("Prem \"Obre l'app\"", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Button(onClick = { runId++ }, enabled = !loading) { Text("Obre l'app") }
        Text("isLoading = true → es mostra la SplashScreen; després del delay, isLoading = false → es mostra MainContent.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 20 · Navegació ---------- */
@Composable
private fun NavDemo() {
    val stack = remember { mutableStateListOf("Pantalla1") }
    var name by remember { mutableStateOf("") }
    val cur = stack.last()
    DemoColumn {
        PreviewSurface {
            Box(Modifier.size(width = 200.dp, height = 170.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    when {
                        cur == "Pantalla1" -> {
                            Text("PANTALLA 1", fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
                            Button(onClick = { stack.add("Pantalla2") }) { Text("Next Screen") }
                        }
                        cur == "Pantalla2" -> {
                            Text("PANTALLA 2", fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
                            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("El teu nom") }, singleLine = true)
                            Button(onClick = { stack.add("Pantalla3") }) { Text("Next") }
                        }
                        else -> {
                            Text("PANTALLA 3", fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
                            Text("Your name is ${name.ifEmpty { "..." }}", color = MaterialTheme.colorScheme.onSurface)
                            OutlinedButton(onClick = { stack.clear(); stack.add("Pantalla1"); name = "" }) { Text("Return") }
                        }
                    }
                }
            }
        }
        Readout("back stack: " + stack.joinToString(" › "))
        Text("La navegació és una pila. Navega endavant apilant destinacions; Return la buida. La Pantalla2 passa el nom a la Pantalla3.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 21 · ViewModel ---------- */
@Composable
private fun ViewModelDemo() {
    var count by remember { mutableStateOf(0) }
    DemoColumn {
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(Modifier.padding(14.dp)) {
                Text("ViewModel", fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text("_count = $count", fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
                Text("increment() / decrement()", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        PreviewSurface {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("View (stateless)", fontFamily = FontFamily.Monospace, fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    OutlinedButton(onClick = { count-- }) { Text("−") }
                    Text("$count", fontSize = 26.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.primary)
                    Button(onClick = { count++ }) { Text("+") }
                }
                Text("count by vm.count.collectAsStateWithLifecycle()", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text("La View només reflecteix l'estat; el guarda i el modifica el ViewModel. StateFlow és l'opció multiplataforma.",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- 22 · ViewModel amb paràmetres ---------- */
@Composable
private fun VmParamsDemo() {
    var difficulty by remember { mutableStateOf("") }
    DemoColumn {
        PreviewSurface {
            if (difficulty.isEmpty()) {
                Text("Tria una dificultat →", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                val desc = when (difficulty) {
                    "Fàcil" -> "10 preguntes · sense temps"
                    "Mitjà" -> "10 preguntes · 30 s"
                    else -> "15 preguntes · 15 s"
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("GameViewModel creat", fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Text("difficulty = \"$difficulty\"", fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
                    Text(desc, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        ControlLabel("difficulty")
        SegRow(listOf("Fàcil", "Mitjà", "Difícil"), difficulty) { difficulty = it }
        Text("viewModel(factory = viewModelFactory { initializer { GameViewModel(difficulty) } })",
            fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/* ---------- utilitat ---------- */
private fun formatF(v: Float): String {
    val r = (v * 10).toInt() / 10.0
    return r.toString()
}
