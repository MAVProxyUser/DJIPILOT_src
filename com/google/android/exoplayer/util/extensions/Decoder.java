package com.google.android.exoplayer.util.extensions;

public interface Decoder {
    Object dequeueInputBuffer() throws Exception;

    Object dequeueOutputBuffer() throws Exception;

    void flush();

    void queueInputBuffer(Object arg1) throws Exception;

    void release();
}

