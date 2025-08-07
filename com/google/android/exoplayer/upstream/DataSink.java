package com.google.android.exoplayer.upstream;

import java.io.IOException;

public interface DataSink {
    void close() throws IOException;

    DataSink open(DataSpec arg1) throws IOException;

    void write(byte[] arg1, int arg2, int arg3) throws IOException;
}

