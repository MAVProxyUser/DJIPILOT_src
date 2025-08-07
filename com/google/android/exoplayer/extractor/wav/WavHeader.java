package com.google.android.exoplayer.extractor.wav;

final class WavHeader {
    private final int averageBytesPerSecond;
    private final int bitsPerSample;
    private final int blockAlignment;
    private long dataSize;
    private long dataStartPosition;
    private final int numChannels;
    private final int sampleRateHz;

    public WavHeader(int v, int v1, int v2, int v3, int v4) {
        this.numChannels = v;
        this.sampleRateHz = v1;
        this.averageBytesPerSecond = v2;
        this.blockAlignment = v3;
        this.bitsPerSample = v4;
    }

    public int getBitrate() {
    }

    public int getBytesPerFrame() {
    }

    public int getBytesPerSample() {
    }

    public long getDurationUs() {
    }

    public int getNumChannels() {
    }

    public long getNumFrames() {
    }

    public long getNumSamples() {
        return this.dataSize / ((long)this.getBytesPerSample());
    }

    public long getPosition(long v) {
    }

    public int getSampleRateHz() {
    }

    public long getTimeUs(long v) {
    }

    public boolean hasDataBounds() {
    }

    public void setDataBounds(long v, long v1) {
    }
}

