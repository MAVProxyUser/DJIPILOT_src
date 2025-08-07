package com.google.android.exoplayer.upstream;

import java.io.IOException;

public interface DataSource {
    void close() throws IOException;

    long open(DataSpec arg1) throws IOException;

    int read(byte[] arg1, int arg2, int arg3) throws IOException;
}

