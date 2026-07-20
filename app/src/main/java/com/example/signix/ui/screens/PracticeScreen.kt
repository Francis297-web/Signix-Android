package com.example.signix.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.signix.ui.theme.SignixTheme

data class PracticeTool(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val route: String,
)

@Composable
fun PracticeScreen() {
    val tools = listOf(
        PracticeTool(
            "AI Sign Tutor",
            "Get real-time feedback on your signs using AI camera.",
            Icons.Default.AutoAwesome,
            "ai_tutor"
        ),
        PracticeTool(
            "Live Translator",
            "Translate sign language to text in real-time.",
            Icons.Default.Translate,
            "live_translator"
        ),
        PracticeTool(
            "Text to Sign",
            "Type a word or sentence to see its sign.",
            Icons.Default.TextFields,
            "text_to_sign"
        ),
        PracticeTool(
            "Speech to Sign",
            "Speak to see signs in real-time.",
            Icons.Default.Mic,
            "speech_to_sign"
        )
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = "AI & Communication Tools",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        items(tools) { tool ->
            PracticeToolCard(tool)
        }
    }
}

@Composable
fun PracticeToolCard(tool: PracticeTool) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        onClick = { /* Navigate to tool */ }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = tool.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = tool.title, style = MaterialTheme.typography.titleMedium)
                Text(text = tool.description, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Dark Mode")
@Composable
fun PracticeScreenPreview() {
    SignixTheme {
        PracticeScreen()
    }
}
