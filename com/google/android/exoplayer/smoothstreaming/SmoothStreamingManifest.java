package com.google.android.exoplayer.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.chunk.FormatWrapper;
import com.google.android.exoplayer.util.Util;
import java.util.List;
import java.util.UUID;

public class SmoothStreamingManifest {
    public static class ProtectionElement {
        public final byte[] data;
        public final UUID uuid;

        public ProtectionElement(UUID uUID0, byte[] arr_b) {
        }
    }

    public static class StreamElement {
        public static final int TYPE_AUDIO;
        public static final int TYPE_TEXT;
        public static final int TYPE_UNKNOWN;
        public static final int TYPE_VIDEO;
        private static final String URL_PLACEHOLDER_BITRATE;
        private static final String URL_PLACEHOLDER_START_TIME;
        private final String baseUri;
        public final int chunkCount;
        private final List chunkStartTimes;
        private final long[] chunkStartTimesUs;
        private final String chunkTemplate;
        public final int displayHeight;
        public final int displayWidth;
        public final String language;
        private final long lastChunkDurationUs;
        public final int maxHeight;
        public final int maxWidth;
        public final String name;
        public final int qualityLevels;
        public final String subType;
        public final long timescale;
        public final TrackElement[] tracks;
        public final int type;

        public StreamElement(String s, String s1, int v, String s2, long v1, String s3, int v2, int v3, int v4, int v5, int v6, String s4, TrackElement[] arr_smoothStreamingManifest$TrackElement, List list0, long v7) {
        }

        public Uri buildRequestUri(int v, int v1) {
        }

        public long getChunkDurationUs(int v) {
        }

        public int getChunkIndex(long v) {
        }

        public long getStartTimeUs(int v) {
        }
    }

    public static class TrackElement implements FormatWrapper {
        public final byte[][] csd;
        public final Format format;

        public TrackElement(int v, int v1, String s, byte[][] arr2_b, int v2, int v3, int v4, int v5, String s1) {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatWrapper
        public Format getFormat() {
        }
    }

    public final long durationUs;
    public final long dvrWindowLengthUs;
    public final boolean isLive;
    public final int lookAheadCount;
    public final int majorVersion;
    public final int minorVersion;
    public final ProtectionElement protectionElement;
    public final StreamElement[] streamElements;

    public SmoothStreamingManifest(int v, int v1, long v2, long v3, long v4, int v5, boolean z, ProtectionElement smoothStreamingManifest$ProtectionElement0, StreamElement[] arr_smoothStreamingManifest$StreamElement) {
        this.majorVersion = v;
        this.minorVersion = v1;
        this.lookAheadCount = v5;
        this.isLive = z;
        this.protectionElement = smoothStreamingManifest$ProtectionElement0;
        this.streamElements = arr_smoothStreamingManifest$StreamElement;
        long v6 = -1L;
        this.dvrWindowLengthUs = v4 == 0L ? -1L : Util.scaleLargeTimestamp(v4, 1000000L, v2);
        if(v3 != 0L) {
            v6 = Util.scaleLargeTimestamp(v3, 1000000L, v2);
        }
        this.durationUs = v6;
    }
}

