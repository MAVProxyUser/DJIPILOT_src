package com.google.android.exoplayer.extractor.mp3;

final class ConstantBitrateSeeker implements Seeker {
    private static final int BITS_PER_BYTE;
    private final int bitrate;
    private final long durationUs;
    private final long firstFramePosition;

    public ConstantBitrateSeeker(long v, int v1, long v2) {
    }

    @Override  // com.google.android.exoplayer.extractor.mp3.Mp3Extractor$Seeker
    public long getDurationUs() {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.mp3.Mp3Extractor$Seeker
    public long getTimeUs(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
        return this.durationUs != -1L;
    }
}

