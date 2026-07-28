package com.example.testdailymotion_om.feed.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UserAvatar(
    authorName: String,
    avatarUrl: String?,
    size: Dp = 32.dp,
    modifier: Modifier = Modifier
) {
    val initial = authorName.trim().firstOrNull()?.uppercase() ?: "?"

    val initialFallback = @Composable {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(Color(0xFF1565C0)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initial,
                color = Color.White,
                fontSize = (size.value * 0.45).sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    if (!avatarUrl.isNullOrEmpty()) {
        SubcomposeAsyncImage(
            model = avatarUrl,
            contentDescription = "$authorName's avatar",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(size)
                .clip(CircleShape),
            loading = { initialFallback() },
            error = { initialFallback() }
        )
    } else {
        initialFallback()
    }
}

@Composable
fun SubcomposeAsyncImage(
    model: String?,
    contentDescription: String,
    contentScale: ContentScale,
    modifier: Modifier,
    loading: @Composable () -> Unit,
    error: @Composable () -> Unit
) {
    // TODO
}