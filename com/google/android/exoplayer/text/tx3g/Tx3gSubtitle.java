package com.google.android.exoplayer.text.tx3g;

import com.google.android.exoplayer.text.Cue;
import com.google.android.exoplayer.text.Subtitle;
import com.google.android.exoplayer.util.Assertions;
import java.util.List;

final class Tx3gSubtitle implements Subtitle {
    private final List cues;

    public Tx3gSubtitle(Cue cue0) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public List getCues(long v) {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public long getEventTime(int v) {
        Assertions.checkArgument(v == 0);
        return 0L;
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

