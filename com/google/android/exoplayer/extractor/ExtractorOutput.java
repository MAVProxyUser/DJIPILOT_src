package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.drm.DrmInitData;

public interface ExtractorOutput {
    void drmInitData(DrmInitData arg1);

    void endTracks();

    void seekMap(SeekMap arg1);

    TrackOutput track(int arg1);
}

