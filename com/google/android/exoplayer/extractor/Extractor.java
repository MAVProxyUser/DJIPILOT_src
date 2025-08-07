package com.google.android.exoplayer.extractor;

import java.io.IOException;

public interface Extractor {
    public static final int RESULT_CONTINUE;
    public static final int RESULT_END_OF_INPUT;
    public static final int RESULT_SEEK;

    void init(ExtractorOutput arg1);

    int read(ExtractorInput arg1, PositionHolder arg2) throws IOException, InterruptedException;

    void release();

    void seek();

    boolean sniff(ExtractorInput arg1) throws IOException, InterruptedException;
}

