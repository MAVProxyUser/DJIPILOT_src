package com.google.android.exoplayer.util;

import android.widget.MediaController.MediaPlayerControl;
import com.google.android.exoplayer.ExoPlayer;

public class PlayerControl implements MediaController.MediaPlayerControl {
    private final ExoPlayer exoPlayer;

    public PlayerControl(ExoPlayer exoPlayer0) {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public boolean canPause() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public boolean canSeekBackward() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public int getAudioSessionId() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public int getBufferPercentage() {
        return this.exoPlayer.getBufferedPercentage();
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public int getCurrentPosition() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public int getDuration() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public boolean isPlaying() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public void pause() {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public void seekTo(int v) {
    }

    @Override  // android.widget.MediaController$MediaPlayerControl
    public void start() {
    }
}

