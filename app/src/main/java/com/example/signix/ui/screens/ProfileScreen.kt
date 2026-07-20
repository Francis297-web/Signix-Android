package com.example.signix.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.signix.ui.theme.SignixTheme

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "My Progress", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        // Stats Row
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Card(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🔥 7", style = MaterialTheme.typography.headlineMedium)
                    Text(text = "Day Streak", style = MaterialTheme.typography.labelSmall)
                }
            }
            Card(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "✨ 1,250", style = MaterialTheme.typography.headlineMedium)
                    Text(text = "Total XP", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Achievements", style = MaterialTheme.typography.titleLarge)
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            AchievementIcon("First Lesson", Icons.Default.EmojiEvents, Color(0xFFFFD700))
            AchievementIcon("7-Day Streak", Icons.Default.EmojiEvents, Color(0xFFC0C0C0))
            AchievementIcon("Master Signer", Icons.Default.EmojiEvents, Color(0xFFCD7F32))
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Course Progress", style = MaterialTheme.typography.titleLarge)
        
        // Signs Learned
        ProgressCard(title = "KSL Basics", progress = 0.75f, label = "75/100 signs learned")
        ProgressCard(title = "Medical Terms", progress = 0.20f, label = "10/50 signs learned")
        ProgressCard(title = "Emergency", progress = 0.90f, label = "18/20 signs learned")
    }
}

@Composable
fun AchievementIcon(name: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = name, tint = color, modifier = Modifier.size(48.dp))
        Text(text = name, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
fun ProgressCard(title: String, progress: Float, label: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Dark Mode")
@Composable
fun ProfileScreenPreview() {
    SignixTheme {
        ProfileScreen()
    }
}
