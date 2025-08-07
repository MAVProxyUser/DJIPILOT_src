package com.google.android.exoplayer.dash.mpd;

import java.util.List;

public abstract class SegmentBase {
    public static abstract class MultiSegmentBase extends SegmentBase {
        final long duration;
        final List segmentTimeline;
        final int startNumber;

        public MultiSegmentBase(RangedUri rangedUri0, long v, long v1, int v2, long v3, List list0) {
        }

        public int getFirstSegmentNum() {
        }

        public abstract int getLastSegmentNum(long arg1);

        public final long getSegmentDurationUs(int v, long v1) {
        }

        public int getSegmentNum(long v, long v1) {
        }

        public final long getSegmentTimeUs(int v) {
        }

        public abstract RangedUri getSegmentUrl(Representation arg1, int arg2);

        public boolean isExplicit() {
        }
    }

    public static class SegmentList extends MultiSegmentBase {
        final List mediaSegments;

        public SegmentList(RangedUri rangedUri0, long v, long v1, int v2, long v3, List list0, List list1) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.SegmentBase$MultiSegmentBase
        public int getLastSegmentNum(long v) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.SegmentBase$MultiSegmentBase
        public RangedUri getSegmentUrl(Representation representation0, int v) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.SegmentBase$MultiSegmentBase
        public boolean isExplicit() {
            return true;
        }
    }

    public static class SegmentTemplate extends MultiSegmentBase {
        private final String baseUrl;
        final UrlTemplate initializationTemplate;
        final UrlTemplate mediaTemplate;

        public SegmentTemplate(RangedUri rangedUri0, long v, long v1, int v2, long v3, List list0, UrlTemplate urlTemplate0, UrlTemplate urlTemplate1, String s) {
            super(rangedUri0, v, v1, v2, v3, list0);
            this.initializationTemplate = urlTemplate0;
            this.mediaTemplate = urlTemplate1;
            this.baseUrl = s;
        }

        @Override  // com.google.android.exoplayer.dash.mpd.SegmentBase
        public RangedUri getInitialization(Representation representation0) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.SegmentBase$MultiSegmentBase
        public int getLastSegmentNum(long v) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.SegmentBase$MultiSegmentBase
        public RangedUri getSegmentUrl(Representation representation0, int v) {
        }
    }

    public static class SegmentTimelineElement {
        long duration;
        long startTime;

        public SegmentTimelineElement(long v, long v1) {
        }
    }

    public static class SingleSegmentBase extends SegmentBase {
        final long indexLength;
        final long indexStart;
        public final String uri;

        public SingleSegmentBase(RangedUri rangedUri0, long v, long v1, String s, long v2, long v3) {
        }

        public SingleSegmentBase(String s) {
            this(null, 1L, 0L, s, 0L, -1L);
        }

        public RangedUri getIndex() {
        }
    }

    final RangedUri initialization;
    final long presentationTimeOffset;
    final long timescale;

    public SegmentBase(RangedUri rangedUri0, long v, long v1) {
    }

    public RangedUri getInitialization(Representation representation0) {
    }

    public long getPresentationTimeOffsetUs() {
    }
}

