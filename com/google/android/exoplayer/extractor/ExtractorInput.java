package com.google.android.exoplayer.extractor;

import java.io.IOException;

public interface ExtractorInput {
    void advancePeekPosition(int arg1) throws IOException, InterruptedException;

    boolean advancePeekPosition(int arg1, boolean arg2) throws IOException, InterruptedException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] arg1, int arg2, int arg3) throws IOException, InterruptedException;

    boolean peekFully(byte[] arg1, int arg2, int arg3, boolean arg4) throws IOException, InterruptedException;

    int read(byte[] arg1, int arg2, int arg3) throws IOException, InterruptedException;

    void readFully(byte[] arg1, int arg2, int arg3) throws IOException, InterruptedException;

    boolean readFully(byte[] arg1, int arg2, int arg3, boolean arg4) throws IOException, InterruptedException;

    void resetPeekPosition();

    int skip(int arg1) throws IOException, InterruptedException;

    void skipFully(int arg1) throws IOException, InterruptedException;

    boolean skipFully(int arg1, boolean arg2) throws IOException, InterruptedException;
}

