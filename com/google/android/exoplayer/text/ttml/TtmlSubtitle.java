package com.google.android.exoplayer.text.ttml;

import com.google.android.exoplayer.text.Subtitle;
import java.util.List;
import java.util.Map;

public final class TtmlSubtitle implements Subtitle {
    private final long[] eventTimesUs;
    private final Map globalStyles;
    private final TtmlNode root;

    public TtmlSubtitle(TtmlNode ttmlNode0, Map map0) {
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

    Map getGlobalStyles() {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public long getLastEventTime() {
    }

    @Override  // com.google.android.exoplayer.text.Subtitle
    public int getNextEventTimeIndex(long v) {
    }

    TtmlNode getRoot() {
    }
}

