package com.example.testdailymotion_om.feed.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testdailymotion_om.feed.presentation.components.CommentCard
import com.example.testdailymotion_om.feed.domain.CommentItem
import com.example.testdailymotion_om.feed.presentation.components.VideoPlayerContainer

@Composable
fun VideoWithCommentsTvScreen(
    currentVideoId: String,
    playerId: String,
    comments: List<CommentItem>,
    onPlayNextVideo: () -> Unit,
    onPlayPreviousVideo: () -> Unit,
    onLikeComment: (CommentItem) -> Unit
) {
    val playerFocusRequester = remember { FocusRequester() }
    val firstCommentFocusRequester = remember { FocusRequester() }
    val listState = rememberLazyListState()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Box(
            modifier = Modifier
                .weight(0.65f)
                .fillMaxHeight()
                .padding(8.dp)
                .onPreviewKeyEvent { keyEvent ->
                    if (keyEvent.type == KeyEventType.KeyDown) {
                        when (keyEvent.key) {
                            Key.DirectionDown -> {
                                onPlayNextVideo()
                                true
                            }
                            Key.DirectionUp -> {
                                onPlayPreviousVideo()
                                true
                            }
                            else -> false
                        }
                    } else false
                }
                .focusProperties { right = firstCommentFocusRequester }
        ) {
            key(currentVideoId) {
                VideoPlayerContainer(
                    playerId = playerId,
                    currentVideoId = currentVideoId,
                    onVideoEnded = onPlayNextVideo,
                    focusRequester = playerFocusRequester,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(0.35f)
                .fillMaxHeight()
                .padding(8.dp)
                .background(Color(0xFF1E1E1E), shape = RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Text(
                text = "Comments",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(comments) { index, comment ->
                    val cardModifier = if (index == 0) {
                        Modifier.focusRequester(firstCommentFocusRequester)
                    } else Modifier

                    CommentCard(
                        comment = comment,
                        onLikeClicked = { onLikeComment(comment) },
                        modifier = cardModifier.focusProperties {
                            left = playerFocusRequester
                        }
                    )
                }
            }
        }
    }
}