package com.google.android.exoplayer.chunk;

import java.io.IOException;

public interface BaseChunkSampleSourceEventListener {
    void onDownstreamFormatChanged(int arg1, Format arg2, int arg3, long arg4);

    void onLoadCanceled(int arg1, long arg2);

    void onLoadCompleted(int arg1, long arg2, int arg3, int arg4, Format arg5, long arg6, long arg7, long arg8, long arg9);

    void onLoadError(int arg1, IOException arg2);

    void onLoadStarted(int arg1, long arg2, int arg3, int arg4, Format arg5, long arg6, long arg7);

    void onUpstreamDiscarded(int arg1, long arg2, long arg3);
}

