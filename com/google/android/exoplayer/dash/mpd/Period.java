package com.google.android.exoplayer.dash.mpd;

import java.util.Collections;
import java.util.List;

public class Period {
    public final List adaptationSets;
    public final String id;
    public final long startMs;

    public Period(String s, long v, List list0) {
        this.id = s;
        this.startMs = v;
        this.adaptationSets = Collections.unmodifiableList(list0);
    }

    public int getAdaptationSetIndex(int v) {
    }
}

