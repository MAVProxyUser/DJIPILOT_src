package com.google.android.exoplayer.dash;

import com.google.android.exoplayer.dash.mpd.RangedUri;

public interface DashSegmentIndex {
    public static final int INDEX_UNBOUNDED;

    long getDurationUs(int arg1, long arg2);

    int getFirstSegmentNum();

    int getLastSegmentNum(long arg1);

    int getSegmentNum(long arg1, long arg2);

    RangedUri getSegmentUrl(int arg1);

    long getTimeUs(int arg1);

    boolean isExplicit();
}

