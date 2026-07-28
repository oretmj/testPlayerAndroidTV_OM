package com.example.testdailymotion_om.feed.presentation.listener

import android.util.Log
import com.dailymotion.nativeplayer.android.sdk.PlayerError
import com.dailymotion.nativeplayer.android.sdk.models.TvVideoListener
import com.dailymotion.nativeplayer.android.sdk.views.tv.TvPlayerView

class CustomVideoListener(
    private val onVideoEnded: () -> Unit,
    private val onErrorEncountered: ((PlayerError) -> Unit)? = null
) : TvVideoListener {

    override fun onVideoReady(playerView: TvPlayerView) {
        super.onVideoReady(playerView)
        Log.d("TvPlayer", "Stream ready, starting playback")
        playerView.play()
    }

    override fun onVideoEnd(playerView: TvPlayerView) {
        super.onVideoEnd(playerView)
        onVideoEnded()
    }

    override fun onVideoError(playerView: TvPlayerView, error: PlayerError) {
        super.onVideoError(playerView, error)
        Log.e("TvPlayer", "Playback error: ${error.message}")
        onErrorEncountered?.invoke(error)
    }

    override fun onVideoStart(playerView: TvPlayerView) {
        super.onVideoStart(playerView)
        Log.d("TvPlayer", "Video playback started")
    }

    override fun onVideoPlay(playerView: TvPlayerView) {
        super.onVideoPlay(playerView)
        Log.d("TvPlayer", "Video playing")
    }

    override fun onVideoPause(playerView: TvPlayerView) {
        super.onVideoPause(playerView)
        Log.d("TvPlayer", "Video paused")
    }

    override fun onVideoBuffering(playerView: TvPlayerView) {
        super.onVideoBuffering(playerView)
        Log.d("TvPlayer", "Video buffering...")
    }

}