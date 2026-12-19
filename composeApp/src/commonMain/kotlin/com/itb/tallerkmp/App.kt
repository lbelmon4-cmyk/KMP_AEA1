package com.itb.tallerkmp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Composable arrel: compartit per Android i escriptori. */
@Composable
fun App() {
    AppTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground
        ) {
            var currentId by remember { mutableStateOf<String?>(null) }
            val topic = currentId?.let { id -> TOPICS.firstOrNull { it.id == id } }
            if (topic == null) {
                TopicList(onOpen = { currentId = it })
            } else {
                TopicScreen(topic = topic, onBack = { currentId = null })
            }
        }
    }
}

@Composable
private fun TopicList(onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize()) {
        // Capçalera de marca ITB
        Column(
            Modifier.fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Text("Taller KMP", color = MaterialTheme.colorScheme.onPrimary,
                fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text("AEA1 · Kotlin Multiplatform · ITB", color = MaterialTheme.colorScheme.onPrimary, fontSize = 12.sp)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 12.dp)) {
            items(TOPICS.size) { index ->
                val t = TOPICS[index]
                SECTIONS.firstOrNull { it.first == t.id }?.let { sec ->
                    Text(
                        sec.second.uppercase(),
                        fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 10.dp, top = 18.dp, bottom = 4.dp)
                    )
                }
                TopicRow(t, onOpen)
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun TopicRow(t: Topic, onOpen: (String) -> Unit) {
    Row(
        Modifier.fillMaxWidth()
            .padding(vertical = 3.dp)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(10.dp))
            .clickable { onOpen(t.id) }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(t.id, fontFamily = FontFamily.Monospace, fontSize = 12.sp,
            color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold,
            modifier = Modifier.width(28.dp))
        Text(t.title, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f))
        Text("›", fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun TopicScreen(topic: Topic, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp)
    ) {
        Spacer(Modifier.height(10.dp))
        TextButton(onClick = onBack, contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)) {
            Text("‹ Temes", color = MaterialTheme.colorScheme.primary)
        }
        Text("TEMA ${topic.id} · ${topic.section.uppercase()}",
            fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(6.dp))
        Text(topic.title, fontSize = 24.sp, fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
        Spacer(Modifier.height(6.dp))
        Text(topic.subtitle, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

        SectionTitle("Teoria")
        topic.theory.split("\n\n").forEach { para ->
            Text(para, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 21.sp, modifier = Modifier.padding(bottom = 10.dp))
        }
        topic.defs.forEach { (term, desc) -> DefRow(term, desc) }

        SectionTitle("El codi")
        topic.code.forEach { CodeView(it) }

        SectionTitle("Prova-ho")
        TopicDemo(topic.demo)

        Spacer(Modifier.height(60.dp))
    }
}

@Composable
private fun SectionTitle(text: String) {
    Row(
        Modifier.fillMaxWidth().padding(top = 26.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(9.dp).background(MaterialTheme.colorScheme.primary, RoundedCornerShape(50)))
        Spacer(Modifier.width(8.dp))
        Text(text.uppercase(), fontSize = 14.sp, fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun DefRow(term: String, desc: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(11.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Text(term, fontFamily = FontFamily.Monospace, fontSize = 12.5.sp, fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary, modifier = Modifier.width(118.dp))
        Spacer(Modifier.width(10.dp))
        Text(desc, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface,
            lineHeight = 18.sp, modifier = Modifier.weight(1f))
    }
}
