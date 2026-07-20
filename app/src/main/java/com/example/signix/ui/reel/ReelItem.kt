package com.example.signix.ui.reel

import androidx.annotation.OptIn
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.signix.model.SignVideo
import com.example.signix.ui.theme.SignixTheme

@OptIn(UnstableApi::class)
@Composable
fun ReelItem(
    video: SignVideo,
    isVisible: Boolean
) {
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current
    var isLiked by remember { mutableStateOf(video.isFavorite) }
    var likesCount by remember { mutableStateOf(video.likes) }

    val exoPlayer = remember {
        if (!isPreview) {
            ExoPlayer.Builder(context).build().apply {
                repeatMode = Player.REPEAT_MODE_ONE
                setMediaItem(MediaItem.fromUri(video.videoUrl))
                prepare()
            }
        } else null
    }

    LaunchedEffect(isVisible) {
        if (isVisible && !isPreview) {
            exoPlayer?.play()
        } else {
            exoPlayer?.pause()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer?.release()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (isPreview) {
            // Placeholder for preview
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Video Preview Placeholder", color = Color.Gray)
            }
        } else {
            AndroidView(
                factory = {
                    PlayerView(it).apply {
                        player = exoPlayer
                        useController = false
                        resizeMode = androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }

        // Right side buttons
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 80.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconButton(onClick = { 
                isLiked = !isLiked
                likesCount = if (isLiked) likesCount + 1 else likesCount - 1
            }) {
                Icon(
                    Icons.Filled.Favorite, 
                    contentDescription = "Like", 
                    tint = if (isLiked) Color.Red else Color.White, 
                    modifier = Modifier.size(32.dp)
                )
            }
            Text("${likesCount}", color = Color.White, style = MaterialTheme.typography.labelSmall)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            IconButton(onClick = { /* Handle Share */ }) {
                Icon(Icons.Filled.Share, contentDescription = "Share", tint = Color.White, modifier = Modifier.size(32.dp))
            }
            Text("Share", color = Color.White, style = MaterialTheme.typography.labelSmall)

            Spacer(modifier = Modifier.height(16.dp))

            IconButton(onClick = { /* Show info/education */ }) {
                Icon(Icons.Filled.Info, contentDescription = "Info", tint = Color.White, modifier = Modifier.size(32.dp))
            }
            Text("Learn", color = Color.White, style = MaterialTheme.typography.labelSmall)
        }

        // Bottom info overlay
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "@${video.creatorName}",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = video.title,
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Language: ${video.signLanguage}",
                color = Color.Cyan,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReelItemPreview() {
    SignixTheme {
        ReelItem(
            video = SignVideo(
                id = "1",
                videoUrl = "",
                title = "Sample Sign",
                creatorName = "PreviewUser",
                signLanguage = "KSL",
                description = "Sample description"
            ),
            isVisible = true
        )
    }
}
