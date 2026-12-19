package com.itb.tallerkmp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/* ---------- Identitat ITB ---------- */
private val ItbBlue = Color(0xFF0040F8)
private val ItbBlueLt = Color(0xFF6E86FF)

private val LightColors = lightColorScheme(
    primary = ItbBlue,
    onPrimary = Color.White,
    secondary = Color(0xFF4E68C4),
    background = Color(0xFFF4F6FD),
    onBackground = Color(0xFF0B1533),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0B1533),
    surfaceVariant = Color(0xFFE8EEFF),
    onSurfaceVariant = Color(0xFF3A4666),
    outline = Color(0xFFBFCBEC)
)

private val DarkColors = darkColorScheme(
    primary = ItbBlueLt,
    onPrimary = Color(0xFF07122E),
    secondary = Color(0xFF9DB4FF),
    background = Color(0xFF070C1C),
    onBackground = Color(0xFFEAEFFF),
    surface = Color(0xFF0E162E),
    onSurface = Color(0xFFEAEFFF),
    surfaceVariant = Color(0xFF172350),
    onSurfaceVariant = Color(0xFFB7C1E4),
    outline = Color(0xFF2B3B66)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}

/* ---------- Colors "de Compose" per als demos ---------- */
val composeColors: List<Pair<String, Color>> = listOf(
    "Red" to Color(0xFFFF0000),
    "Green" to Color(0xFF1DB954),
    "Blue" to Color(0xFF0040F8),
    "Cyan" to Color(0xFF00BCD4),
    "Yellow" to Color(0xFFFFC400),
    "Magenta" to Color(0xFFE91E63),
    "Gray" to Color(0xFF8A93A6)
)

fun colorByName(name: String): Color = composeColors.firstOrNull { it.first == name }?.second ?: Color.Gray

/* ---------- Controls reutilitzables ---------- */

@Composable
fun ControlLabel(text: String) {
    Text(
        text,
        fontFamily = FontFamily.Monospace,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

/** Fila de "chips" per triar una opció (com un segmented control). */
@Composable
fun SegRow(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(
        Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        options.forEach { opt ->
            FilterChip(
                selected = opt == selected,
                onClick = { onSelect(opt) },
                label = { Text(opt, fontSize = 12.sp) }
            )
        }
    }
}

/** Interruptor amb etiqueta. */
@Composable
fun ToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

/** Slider amb etiqueta i valor actual. */
@Composable
fun LabeledSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int = 0,
    valueText: String
) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            ControlLabel(label)
            Text(valueText, fontFamily = FontFamily.Monospace, fontSize = 12.sp,
                fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
        Slider(value = value, onValueChange = onValueChange, valueRange = valueRange, steps = steps)
    }
}

/** Fila de mostres de color seleccionables. */
@Composable
fun ColorChipsRow(names: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        names.forEach { name ->
            val c = colorByName(name)
            Box(
                Modifier
                    .size(26.dp)
                    .background(c, RoundedCornerShape(7.dp))
                    .border(
                        2.dp,
                        if (name == selected) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                        RoundedCornerShape(7.dp)
                    )
                    .clickable { onSelect(name) }
            )
        }
    }
}

/** Petita caixa que mostra l'estat actual (com una consola). */
@Composable
fun Readout(text: String) {
    Box(
        Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(9.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(text, fontFamily = FontFamily.Monospace, fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/** Bloc de codi: fons fosc, monospace i scroll horitzontal. */
@Composable
fun CodeView(block: CodeBlock) {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0C1330)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(block.caption, fontFamily = FontFamily.Monospace, fontSize = 10.sp,
                color = Color(0xFF6B7494))
            Spacer(Modifier.width(0.dp))
            Box(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(top = 8.dp)) {
                Text(block.code, fontFamily = FontFamily.Monospace, fontSize = 12.5.sp,
                    color = Color(0xFFD6DEF5), lineHeight = 19.sp)
            }
        }
    }
}

/** Marc per a la previsualització d'un demo. */
@Composable
fun PreviewSurface(content: @Composable () -> Unit) {
    Card(
        Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shape = RoundedCornerShape(14.dp)
    ) {
        Box(Modifier.fillMaxWidth().padding(20.dp), contentAlignment = Alignment.Center) {
            content()
        }
    }
}
