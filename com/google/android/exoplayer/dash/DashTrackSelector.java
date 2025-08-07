package com.google.android.exoplayer.dash;

import com.google.android.exoplayer.dash.mpd.MediaPresentationDescription;
import java.io.IOException;

public interface DashTrackSelector {
    public interface Output {
        void adaptiveTrack(MediaPresentationDescription arg1, int arg2, int arg3, int[] arg4);

        void fixedTrack(MediaPresentationDescription arg1, int arg2, int arg3, int arg4);
    }

    void selectTracks(MediaPresentationDescription arg1, int arg2, Output arg3) throws IOException;
}

