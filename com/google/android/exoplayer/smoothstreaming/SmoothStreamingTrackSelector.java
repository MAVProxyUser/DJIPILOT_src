package com.google.android.exoplayer.smoothstreaming;

import java.io.IOException;

public interface SmoothStreamingTrackSelector {
    public interface Output {
        void adaptiveTrack(SmoothStreamingManifest arg1, int arg2, int[] arg3);

        void fixedTrack(SmoothStreamingManifest arg1, int arg2, int arg3);
    }

    void selectTracks(SmoothStreamingManifest arg1, Output arg2) throws IOException;
}

