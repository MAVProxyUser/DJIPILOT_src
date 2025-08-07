package com.google.android.exoplayer.extractor.mp4;

import com.google.android.exoplayer.MediaFormat;

public final class Track {
    public static final int TYPE_sbtl;
    public static final int TYPE_soun;
    public static final int TYPE_subt;
    public static final int TYPE_text;
    public static final int TYPE_vide;
    public final long durationUs;
    public final long[] editListDurations;
    public final long[] editListMediaTimes;
    public final int id;
    public final MediaFormat mediaFormat;
    public final long movieTimescale;
    public final int nalUnitLengthFieldLength;
    public final TrackEncryptionBox[] sampleDescriptionEncryptionBoxes;
    public final long timescale;
    public final int type;

    static {
    }

    public Track(int v, int v1, long v2, long v3, long v4, MediaFormat mediaFormat0, TrackEncryptionBox[] arr_trackEncryptionBox, int v5, long[] arr_v, long[] arr_v1) {
    }
}

