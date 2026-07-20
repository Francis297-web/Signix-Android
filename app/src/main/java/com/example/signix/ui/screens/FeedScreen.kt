package com.example.signix.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.signix.model.SignVideo
import com.example.signix.ui.reel.ReelFeed
import com.example.signix.ui.theme.SignixTheme

@Composable
fun FeedScreen() {
    val sampleVideos = listOf(
        SignVideo(
            id = "1",
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
            title = "ASL Greeting: Hello",
            creatorName = "SignMaster",
            signLanguage = "ASL",
            description = "Learn the basic greeting in American Sign Language."
        ),
        SignVideo(
            id = "2",
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
            title = "BSL: Numbers 1-10",
            creatorName = "BritishSigner",
            signLanguage = "BSL",
            description = "Counting from 1 to 10 in British Sign Language."
        ),
        SignVideo(
            id = "3",
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            title = "KSL: Common Phrases",
            creatorName = "KenyanSigns",
            signLanguage = "KSL",
            description = "Everyday phrases in Kenyan Sign Language."
        )
    )

    Box(modifier = Modifier.fillMaxSize()) {
        ReelFeed(videos = sampleVideos)
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Dark Mode")
@Composable
fun FeedScreenPreview() {
    SignixTheme {
        FeedScreen()
    }
}
