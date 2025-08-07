package com.google.android.exoplayer.hls;

import java.io.IOException;

public interface HlsTrackSelector {
    public interface Output {
        void adaptiveTrack(HlsMasterPlaylist arg1, Variant[] arg2);

        void fixedTrack(HlsMasterPlaylist arg1, Variant arg2);
    }

    void selectTracks(HlsMasterPlaylist arg1, Output arg2) throws IOException;
}

