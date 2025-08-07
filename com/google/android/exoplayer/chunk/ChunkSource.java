package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.MediaFormat;
import java.io.IOException;
import java.util.List;

public interface ChunkSource {
    void continueBuffering(long arg1);

    void disable(List arg1);

    void enable(int arg1);

    void getChunkOperation(List arg1, long arg2, ChunkOperationHolder arg3);

    MediaFormat getFormat(int arg1);

    int getTrackCount();

    void maybeThrowError() throws IOException;

    void onChunkLoadCompleted(Chunk arg1);

    void onChunkLoadError(Chunk arg1, Exception arg2);

    boolean prepare();
}

