package com.google.android.exoplayer.extractor.mp3;

import com.google.android.exoplayer.util.MpegAudioHeader;
import com.google.android.exoplayer.util.ParsableByteArray;

final class VbriSeeker implements Seeker {
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] arr_v, long[] arr_v1, long v) {
    }

    public static VbriSeeker create(MpegAudioHeader mpegAudioHeader0, ParsableByteArray parsableByteArray0, long v, long v1) {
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

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }
}

