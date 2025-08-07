package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.util.Assertions;
import java.util.Comparator;

public class Format {
    public static final class DecreasingBandwidthComparator implements Comparator {
        public int compare(Format format0, Format format1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((Format)object0), ((Format)object1));
        }
    }

    public final int audioChannels;
    public final int audioSamplingRate;
    public final int bitrate;
    public final String codecs;
    public final float frameRate;
    public final int height;
    public final String id;
    public final String language;
    public final String mimeType;
    public final int width;

    public Format(String s, String s1, int v, int v1, float f, int v2, int v3, int v4) {
    }

    public Format(String s, String s1, int v, int v1, float f, int v2, int v3, int v4, String s2) {
        this(s, s1, v, v1, f, v2, v3, v4, s2, null);
    }

    public Format(String s, String s1, int v, int v1, float f, int v2, int v3, int v4, String s2, String s3) {
        this.id = (String)Assertions.checkNotNull(s);
        this.mimeType = s1;
        this.width = v;
        this.height = v1;
        this.frameRate = f;
        this.audioChannels = v2;
        this.audioSamplingRate = v3;
        this.bitrate = v4;
        this.language = s2;
        this.codecs = s3;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
}

