package com.example.testdailymotion_om.feed.presentation.player

import android.util.Log
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.dailymotion.nativeplayer.android.sdk.Dailymotion
import com.dailymotion.nativeplayer.android.sdk.PlayerError
import com.dailymotion.nativeplayer.android.sdk.views.tv.TvPlayerView
import com.example.testdailymotion_om.feed.presentation.components.PlayerErrorView
import com.example.testdailymotion_om.feed.presentation.listener.CustomVideoListener

@Composable
fun TvPlayerImpl(
    playerId: String,
    videoId: String,
    onVideoEnded: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var playerView by remember { mutableStateOf<TvPlayerView?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val focusRequester = remember { FocusRequester() }

    val videoListener = remember(videoId) {
        CustomVideoListener(
            onVideoEnded = onVideoEnded,
            onErrorEncountered = { error ->
                Log.e("DailymotionPlayer", "Runtime error: ${error.message}")
                errorMessage = "Playback Error: ${error.message}"
            }
        )
    }

    DisposableEffect(playerId, videoId) {
        errorMessage = null

        Dailymotion.createTvPlayer(
            context = context,
            playerId = playerId,
            videoId = videoId,
            videoListener = videoListener,
            playerSetupListener = object : Dailymotion.PlayerSetupListener<TvPlayerView> {
                override fun onPlayerSetupSuccess(player: TvPlayerView) {
                    playerView = player
                }

                override fun onPlayerSetupFailed(error: PlayerError) {
                    Log.e("DailymotionPlayer", "Setup failed: ${error.message}")
                    errorMessage = "Setup Error: ${error.message}"
                }
            }
        )

        onDispose {
            playerView = null
        }
    }

    LaunchedEffect(playerView) {
        if (playerView != null) {
            focusRequester.requestFocus()
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            errorMessage != null -> {
                PlayerErrorView(errorMessage = errorMessage!!)
            }
            playerView != null -> {
                AndroidView(
                    modifier = Modifier
                        .fillMaxSize()
                        .focusRequester(focusRequester)
                        .focusable(),
                    factory = {
                        playerView!!.apply {
                            isFocusable = true
                            isFocusableInTouchMode = true
                            requestFocus()
                        }
                    }
                )
            }
            else -> {
                CircularProgressIndicator(color = Color(0xFF90CAF9))
            }
        }
    }
}