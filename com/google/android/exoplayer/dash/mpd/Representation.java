package com.google.android.exoplayer.dash.mpd;

import android.net.Uri;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.chunk.FormatWrapper;
import com.google.android.exoplayer.dash.DashSegmentIndex;

public abstract class Representation implements FormatWrapper {
    public static class MultiSegmentRepresentation extends Representation implements DashSegmentIndex {
        private final MultiSegmentBase segmentBase;

        public MultiSegmentRepresentation(String s, long v, Format format0, MultiSegmentBase segmentBase$MultiSegmentBase0, String s1) {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public long getDurationUs(int v, long v1) {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public int getFirstSegmentNum() {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.Representation
        public DashSegmentIndex getIndex() {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.Representation
        public RangedUri getIndexUri() {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public int getLastSegmentNum(long v) {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public int getSegmentNum(long v, long v1) {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public RangedUri getSegmentUrl(int v) {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public long getTimeUs(int v) {
        }

        @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
        public boolean isExplicit() {
        }
    }

    public static class SingleSegmentRepresentation extends Representation {
        public final long contentLength;
        private final RangedUri indexUri;
        private final DashSingleSegmentIndex segmentIndex;
        public final Uri uri;

        public SingleSegmentRepresentation(String s, long v, Format format0, SingleSegmentBase segmentBase$SingleSegmentBase0, String s1, long v1) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.Representation
        public DashSegmentIndex getIndex() {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.Representation
        public RangedUri getIndexUri() {
            return this.indexUri;
        }

        public static SingleSegmentRepresentation newInstance(String s, long v, Format format0, String s1, long v1, long v2, long v3, long v4, String s2, long v5) {
            return new SingleSegmentRepresentation(s, v, format0, new SingleSegmentBase(new RangedUri(s1, null, v1, v2 - v1 + 1L), 1L, 0L, s1, v3, v4 - v3 + 1L), s2, v5);
        }
    }

    private final String cacheKey;
    public final String contentId;
    public final Format format;
    private final RangedUri initializationUri;
    public final long presentationTimeOffsetUs;
    public final long revisionId;

    private Representation(String s, long v, Format format0, SegmentBase segmentBase0, String s1) {
    }

    Representation(String s, long v, Format format0, SegmentBase segmentBase0, String s1, com.google.android.exoplayer.dash.mpd.Representation.1 representation$10) {
        this(s, v, format0, segmentBase0, s1);
    }

    public String getCacheKey() {
    }

    @Override  // com.google.android.exoplayer.chunk.FormatWrapper
    public Format getFormat() {
    }

    public abstract DashSegmentIndex getIndex();

    public abstract RangedUri getIndexUri();

    public RangedUri getInitializationUri() {
    }

    public static Representation newInstance(String s, long v, Format format0, SegmentBase segmentBase0) {
    }

    public static Representation newInstance(String s, long v, Format format0, SegmentBase segmentBase0, String s1) {
    }

    class com.google.android.exoplayer.dash.mpd.Representation.1 {
    }

}

