package com.google.android.exoplayer.dash.mpd;

import com.google.android.exoplayer.util.ManifestFetcher.RedirectingManifest;
import java.util.List;

public class MediaPresentationDescription implements RedirectingManifest {
    public final long availabilityStartTime;
    public final long duration;
    public final boolean dynamic;
    public final String location;
    public final long minBufferTime;
    public final long minUpdatePeriod;
    private final List periods;
    public final long timeShiftBufferDepth;
    public final UtcTimingElement utcTiming;

    public MediaPresentationDescription(long v, long v1, long v2, boolean z, long v3, long v4, UtcTimingElement utcTimingElement0, String s, List list0) {
    }

    @Override  // com.google.android.exoplayer.util.ManifestFetcher$RedirectingManifest
    public final String getNextManifestUri() {
    }

    public final Period getPeriod(int v) {
        return (Period)this.periods.get(v);
    }

    public final int getPeriodCount() {
        return this.periods.size();
    }

    public final long getPeriodDuration(int v) {
    }
}

