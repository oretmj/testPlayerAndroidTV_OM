package com.example.testdailymotion_om.feed.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import kotlin.collections.toMutableList
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.testdailymotion_om.feed.data.MockData
import com.example.testdailymotion_om.feed.domain.CommentItem

@Composable
fun FeedContainerScreen(
    playerId: String
) {
    val videoFeed = remember { MockData.videoFeed }

    // Maybe move to a specific map on a ViewModel in the domain layer.
    val commentsStateMap = remember {
        mutableStateMapOf<String, MutableList<CommentItem>>().apply {
            MockData.initialComments.forEach { (id, list) ->
                put(id, list.toMutableList())
            }
        }
    }

    var currentVideoIndex by remember { mutableStateOf(0) }
    val currentVideoId = videoFeed[currentVideoIndex]
    val currentComments = commentsStateMap[currentVideoId] ?: remember { mutableListOf() }

    VideoWithCommentsTvScreen(
        currentVideoId = currentVideoId,
        playerId = playerId,
        comments = currentComments.toList(),
        onPlayNextVideo = {
            if (currentVideoIndex < videoFeed.size - 1) {
                currentVideoIndex++
            }
        },
        onPlayPreviousVideo = {
            if (currentVideoIndex > 0) {
                currentVideoIndex--
            }
        },
        onLikeComment = { commentToLike ->
            val list = commentsStateMap[currentVideoId] ?: return@VideoWithCommentsTvScreen
            val index = list.indexOfFirst { it.id == commentToLike.id }
            if (index != -1) {
                list[index] = list[index].copy(likeCount = list[index].likeCount + 1)
                commentsStateMap[currentVideoId] = ArrayList(list)
            }
        }
    )
}