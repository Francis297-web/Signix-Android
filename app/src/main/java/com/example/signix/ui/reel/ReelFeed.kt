package com.example.signix.ui.reel

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.signix.model.SignVideo
import com.example.signix.ui.theme.SignixTheme

@Composable
fun ReelFeed(videos: List<SignVideo>) {
    val pagerState = rememberPagerState(pageCount = { videos.size })

    VerticalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        ReelItem(
            video = videos[page],
            isVisible = pagerState.currentPage == page
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ReelFeedPreview() {
    SignixTheme {
        ReelFeed(
            videos = listOf(
                SignVideo("1", "", "Test 1", "User1", "KSL", ""),
                SignVideo("2", "", "Test 2", "User2", "ASL", "")
            )
        )
    }
}
