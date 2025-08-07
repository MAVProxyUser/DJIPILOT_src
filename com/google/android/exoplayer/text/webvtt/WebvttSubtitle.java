package com.google.android.exoplayer.text.webvtt;

import com.google.android.exoplayer.text.Subtitle;
import java.util.Arrays;
import java.util.List;

public final class WebvttSubtitle implements Subtitle {
    private final long[] cueTimesUs;
    private final List cues;
    private final int numCues;
    private final long[] sortedCueTimesUs;

    public WebvttSubtitle(List list0) {
        this.cues = list0;
        this.numCues = list0.size();
        this.cueTimesUs = new long[this.numCues * 2];
        for(int v = 0; v < this.numCues; ++v) {
            WebvttCue webvttCue0 = (WebvttCue)list0.get(v);
            this.cueTimesUs[v * 2] = webvttCue0.startTime;
            this.cueTimesUs[v * 2 + 1] = webvttCue0.endTime;
        }
        this.sortedCueTimesUs = Arrays.copyOf(this.cueTimesUs, this.cueTimesUs.length);
        Arrays.sort(this.sortedCueTimesUs);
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
        return this.getEventTimeCount() == 0 ? -1L : this.sortedCueTimesUs[this.sortedCueTimesUs.length - 1];
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getNextEventTimeIndex(long v) {
    }
}

