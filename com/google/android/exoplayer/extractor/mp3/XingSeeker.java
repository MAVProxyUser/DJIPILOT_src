package com.google.android.exoplayer.extractor.mp3;

import com.google.android.exoplayer.util.MpegAudioHeader;
import com.google.android.exoplayer.util.ParsableByteArray;

final class XingSeeker implements Seeker {
    private final long durationUs;
    private final long firstFramePosition;
    private final int headerSize;
    private final long inputLength;
    private final long sizeBytes;
    private final long[] tableOfContents;

    private XingSeeker(long v, long v1, long v2) {
    }

    private XingSeeker(long v, long v1, long v2, long[] arr_v, long v3, int v4) {
    }

    public static XingSeeker create(MpegAudioHeader mpegAudioHeader0, ParsableByteArray parsableByteArray0, long v, long v1) {
    }

    @Override  // com.google.android.exoplayer.extractor.mp3.Mp3Extractor$Seeker
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.mp3.Mp3Extractor$Seeker
    public long getTimeUs(long v) {
    }

    private long getTimeUsForTocPosition(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }
}

