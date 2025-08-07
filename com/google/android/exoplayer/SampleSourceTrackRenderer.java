package com.google.android.exoplayer;

public abstract class SampleSourceTrackRenderer extends TrackRenderer {
    private long durationUs;
    private SampleSourceReader enabledSource;
    private int enabledSourceTrackIndex;
    private int[] handledSourceIndices;
    private int[] handledSourceTrackIndices;
    private final SampleSourceReader[] sources;

    public SampleSourceTrackRenderer(SampleSource[] arr_sampleSource) {
    }

    private long checkForDiscontinuity(long v) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected final boolean doPrepare(long v) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected final void doSomeWork(long v, long v1) throws ExoPlaybackException {
    }

    protected abstract void doSomeWork(long arg1, long arg2, boolean arg3) throws ExoPlaybackException;

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected long getBufferedPositionUs() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected long getDurationUs() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected final MediaFormat getFormat(int v) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected final int getTrackCount() {
    }

    protected abstract boolean handlesTrack(MediaFormat arg1) throws DecoderQueryException;

    private void maybeThrowError(SampleSourceReader sampleSource$SampleSourceReader0) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void maybeThrowError() throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void onDisabled() throws ExoPlaybackException {
        this.enabledSource.disable(this.enabledSourceTrackIndex);
        this.enabledSource = null;
    }

    protected abstract void onDiscontinuity(long arg1) throws ExoPlaybackException;

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void onEnabled(int v, long v1, boolean z) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void onReleased() throws ExoPlaybackException {
        for(int v = 0; v < this.sources.length; ++v) {
            this.sources[v].release();
        }
    }

    protected final int readSource(long v, MediaFormatHolder mediaFormatHolder0, SampleHolder sampleHolder0) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected final void seekTo(long v) throws ExoPlaybackException {
    }

    protected long shiftInputPosition(long v) {
    }
}

