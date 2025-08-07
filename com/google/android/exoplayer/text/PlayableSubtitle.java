package com.google.android.exoplayer.text;

import java.util.List;

final class PlayableSubtitle implements Subtitle {
    private final long offsetUs;
    public final long startTimeUs;
    private final Subtitle subtitle;

    public PlayableSubtitle(Subtitle subtitle0, boolean z, long v, long v1) {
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
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getNextEventTimeIndex(long v) {
    }
}

