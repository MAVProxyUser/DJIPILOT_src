package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public interface TrackOutput {
    void format(MediaFormat arg1);

    int sampleData(ExtractorInput arg1, int arg2, boolean arg3) throws IOException, InterruptedException;

    void sampleData(ParsableByteArray arg1, int arg2);

    void sampleMetadata(long arg1, int arg2, int arg3, int arg4, byte[] arg5);
}

