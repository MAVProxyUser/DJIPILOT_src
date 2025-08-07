package com.google.android.exoplayer;

import com.google.android.exoplayer.util.Assertions;

public abstract class TrackRenderer implements ExoPlayerComponent {
    public static final long END_OF_TRACK_US;
    public static final long MATCH_LONGEST_US;
    protected static final int STATE_ENABLED;
    protected static final int STATE_PREPARED;
    protected static final int STATE_RELEASED;
    protected static final int STATE_STARTED;
    protected static final int STATE_UNPREPARED;
    public static final long UNKNOWN_TIME_US;
    private int state;

    final void disable() throws ExoPlaybackException {
        Assertions.checkState(this.state == 2);
        this.state = 1;
        this.onDisabled();
    }

    protected abstract boolean doPrepare(long arg1) throws ExoPlaybackException;

    protected abstract void doSomeWork(long arg1, long arg2) throws ExoPlaybackException;

    final void enable(int v, long v1, boolean z) throws ExoPlaybackException {
    }

    protected abstract long getBufferedPositionUs();

    protected abstract long getDurationUs();

    protected abstract MediaFormat getFormat(int arg1);

    protected MediaClock getMediaClock() {
    }

    protected final int getState() {
    }

    protected abstract int getTrackCount();

    @Override  // com.google.android.exoplayer.ExoPlayer$ExoPlayerComponent
    public void handleMessage(int v, Object object0) throws ExoPlaybackException {
    }

    protected abstract boolean isEnded();

    protected abstract boolean isReady();

    protected abstract void maybeThrowError() throws ExoPlaybackException;

    protected void onDisabled() throws ExoPlaybackException {
    }

    protected void onEnabled(int v, long v1, boolean z) throws ExoPlaybackException {
    }

    protected void onReleased() throws ExoPlaybackException {
    }

    protected void onStarted() throws ExoPlaybackException {
    }

    protected void onStopped() throws ExoPlaybackException {
    }

    final int prepare(long v) throws ExoPlaybackException {
    }

    final void release() throws ExoPlaybackException {
    }

    protected abstract void seekTo(long arg1) throws ExoPlaybackException;

    final void start() throws ExoPlaybackException {
    }

    final void stop() throws ExoPlaybackException {
        Assertions.checkState(this.state == 3);
        this.state = 2;
        this.onStopped();
    }
}

