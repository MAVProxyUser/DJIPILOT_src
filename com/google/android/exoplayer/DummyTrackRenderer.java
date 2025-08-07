package com.google.android.exoplayer;

public final class DummyTrackRenderer extends TrackRenderer {
    @Override  // com.google.android.exoplayer.TrackRenderer
    protected boolean doPrepare(long v) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void doSomeWork(long v, long v1) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected long getBufferedPositionUs() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected long getDurationUs() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected MediaFormat getFormat(int v) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected int getTrackCount() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected boolean isEnded() {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected boolean isReady() {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void maybeThrowError() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void seekTo(long v) {
    }
}

