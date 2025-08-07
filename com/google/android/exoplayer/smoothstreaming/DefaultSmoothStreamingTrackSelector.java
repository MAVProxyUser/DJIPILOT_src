package com.google.android.exoplayer.smoothstreaming;

import android.content.Context;
import java.io.IOException;

public final class DefaultSmoothStreamingTrackSelector implements SmoothStreamingTrackSelector {
    private final Context context;
    private final boolean filterProtectedHdContent;
    private final boolean filterVideoRepresentations;
    private final int streamElementType;

    private DefaultSmoothStreamingTrackSelector(int v, Context context0, boolean z, boolean z1) {
        this.context = context0;
        this.streamElementType = v;
        this.filterVideoRepresentations = z;
        this.filterProtectedHdContent = z1;
    }

    public static DefaultSmoothStreamingTrackSelector newAudioInstance() {
    }

    public static DefaultSmoothStreamingTrackSelector newTextInstance() {
    }

    public static DefaultSmoothStreamingTrackSelector newVideoInstance(Context context0, boolean z, boolean z1) {
    }

    @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingTrackSelector
    public void selectTracks(SmoothStreamingManifest smoothStreamingManifest0, Output smoothStreamingTrackSelector$Output0) throws IOException {
    }
}

