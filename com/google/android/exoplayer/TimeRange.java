package com.google.android.exoplayer;

import com.google.android.exoplayer.util.Clock;

public interface TimeRange {
    public static final class DynamicTimeRange implements TimeRange {
        private final long bufferDepthUs;
        private final long elapsedRealtimeAtStartUs;
        private final long maxEndTimeUs;
        private final long minStartTimeUs;
        private final Clock systemClock;

        public DynamicTimeRange(long v, long v1, long v2, long v3, Clock clock0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // com.google.android.exoplayer.TimeRange
        public long[] getCurrentBoundsMs(long[] arr_v) {
        }

        @Override  // com.google.android.exoplayer.TimeRange
        public long[] getCurrentBoundsUs(long[] arr_v) {
        }

        @Override
        public int hashCode() {
        }

        @Override  // com.google.android.exoplayer.TimeRange
        public boolean isStatic() {
        }
    }

    public static final class StaticTimeRange implements TimeRange {
        private final long endTimeUs;
        private final long startTimeUs;

        public StaticTimeRange(long v, long v1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // com.google.android.exoplayer.TimeRange
        public long[] getCurrentBoundsMs(long[] arr_v) {
            long[] arr_v1 = this.getCurrentBoundsUs(arr_v);
            arr_v1[0] /= 1000L;
            arr_v1[1] /= 1000L;
            return arr_v1;
        }

        @Override  // com.google.android.exoplayer.TimeRange
        public long[] getCurrentBoundsUs(long[] arr_v) {
            if(arr_v == null || arr_v.length < 2) {
                arr_v = new long[2];
            }
            arr_v[0] = this.startTimeUs;
            arr_v[1] = this.endTimeUs;
            return arr_v;
        }

        @Override
        public int hashCode() {
            return (0x20F + ((int)this.startTimeUs)) * 0x1F + ((int)this.endTimeUs);
        }

        @Override  // com.google.android.exoplayer.TimeRange
        public boolean isStatic() {
            return true;
        }
    }

    long[] getCurrentBoundsMs(long[] arg1);

    long[] getCurrentBoundsUs(long[] arg1);

    boolean isStatic();
}

