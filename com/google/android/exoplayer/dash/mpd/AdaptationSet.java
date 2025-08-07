package com.google.android.exoplayer.dash.mpd;

import java.util.Collections;
import java.util.List;

public class AdaptationSet {
    public static final int TYPE_AUDIO;
    public static final int TYPE_TEXT;
    public static final int TYPE_UNKNOWN;
    public static final int TYPE_VIDEO;
    public final List contentProtections;
    public final int id;
    public final List representations;
    public final int type;

    public AdaptationSet(int v, int v1, List list0) {
    }

    public AdaptationSet(int v, int v1, List list0, List list1) {
        this.id = v;
        this.type = v1;
        this.representations = Collections.unmodifiableList(list0);
        if(list1 == null) {
            this.contentProtections = Collections.emptyList();
            return;
        }
        this.contentProtections = Collections.unmodifiableList(list1);
    }

    public boolean hasContentProtection() {
    }
}

