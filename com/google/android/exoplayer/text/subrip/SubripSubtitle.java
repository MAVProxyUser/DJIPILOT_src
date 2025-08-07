package com.google.android.exoplayer.text.subrip;

import com.google.android.exoplayer.text.Cue;
import com.google.android.exoplayer.text.Subtitle;
import com.google.android.exoplayer.util.Util;
import java.util.List;

final class SubripSubtitle implements Subtitle {
    private final long[] cueTimesUs;
    private final Cue[] cues;

    public SubripSubtitle(Cue[] arr_cue, long[] arr_v) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public List getCues(long v) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public long getEventTime(int v) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getEventTimeCount() {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public long getLastEventTime() {
        return this.getEventTimeCount() == 0 ? -1L : this.cueTimesUs[this.cueTimesUs.length - 1];
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getNextEventTimeIndex(long v) {
        int v1 = Util.binarySearchCeil(this.cueTimesUs, v, false, false);
        return v1 < this.cueTimesUs.length ? v1 : -1;
    }
}

