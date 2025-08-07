package com.google.android.exoplayer.text.webvtt;

import com.google.android.exoplayer.text.Subtitle;
import java.util.List;

final class Mp4WebvttSubtitle implements Subtitle {
    private final List cues;

    public Mp4WebvttSubtitle(List list0) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public List getCues(long v) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public long getEventTime(int v) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public long getLastEventTime() {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getNextEventTimeIndex(long v) {
    }
}

