package com.google.android.exoplayer.hls;

import java.util.List;

public final class HlsMediaPlaylist extends HlsPlaylist {
    public static final class Segment implements Comparable {
        public final long byterangeLength;
        public final long byterangeOffset;
        public final int discontinuitySequenceNumber;
        public final double durationSecs;
        public final String encryptionIV;
        public final String encryptionKeyUri;
        public final boolean isEncrypted;
        public final long startTimeUs;
        public final String url;

        public Segment(String s, double f, int v, long v1, boolean z, String s1, String s2, long v2, long v3) {
            this.url = s;
            this.durationSecs = f;
            this.discontinuitySequenceNumber = v;
            this.startTimeUs = v1;
            this.isEncrypted = z;
            this.encryptionKeyUri = s1;
            this.encryptionIV = s2;
            this.byterangeOffset = v2;
            this.byterangeLength = v3;
        }

        public int compareTo(Long long0) {
        }

        @Override
        public int compareTo(Object object0) {
        }
    }

    public static final String ENCRYPTION_METHOD_AES_128;
    public static final String ENCRYPTION_METHOD_NONE;
    public final long durationUs;
    public final boolean live;
    public final int mediaSequence;
    public final List segments;
    public final int targetDurationSecs;
    public final int version;

    public HlsMediaPlaylist(String s, int v, int v1, int v2, boolean z, List list0) {
    }
}

