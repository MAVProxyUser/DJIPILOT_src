package com.google.android.exoplayer;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArraySet;

final class ExoPlayerImpl implements ExoPlayer {
    private static final String TAG;
    private final Handler eventHandler;
    private final ExoPlayerImplInternal internalPlayer;
    private final CopyOnWriteArraySet listeners;
    private int pendingPlayWhenReadyAcks;
    private boolean playWhenReady;
    private int playbackState;
    private final int[] selectedTrackIndices;
    private final MediaFormat[][] trackFormats;

    public ExoPlayerImpl(int v, int v1, int v2) {

        class com.google.android.exoplayer.ExoPlayerImpl.1 extends Handler {
            com.google.android.exoplayer.ExoPlayerImpl.1(ExoPlayerImpl exoPlayerImpl0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                ExoPlayerImpl.this.handleEvent(message0);
            }
        }

    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void addListener(Listener exoPlayer$Listener0) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void blockingSendMessage(ExoPlayerComponent exoPlayer$ExoPlayerComponent0, int v, Object object0) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public int getBufferedPercentage() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public long getBufferedPosition() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public long getCurrentPosition() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public long getDuration() {
        return this.internalPlayer.getDuration();
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public Looper getPlaybackLooper() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public int getPlaybackState() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public int getSelectedTrack(int v) {
        return this.selectedTrackIndices[v];
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public int getTrackCount(int v) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public MediaFormat getTrackFormat(int v, int v1) {
    }

    void handleEvent(Message message0) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public boolean isPlayWhenReadyCommitted() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void prepare(TrackRenderer[] arr_trackRenderer) {
        Arrays.fill(this.trackFormats, null);
        this.internalPlayer.prepare(arr_trackRenderer);
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void release() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void removeListener(Listener exoPlayer$Listener0) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void seekTo(long v) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void sendMessage(ExoPlayerComponent exoPlayer$ExoPlayerComponent0, int v, Object object0) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void setPlayWhenReady(boolean z) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void setSelectedTrack(int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer
    public void stop() {
    }
}

