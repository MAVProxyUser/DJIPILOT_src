package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ExtractorInput;
import java.io.IOException;

interface EbmlReader {
    public static final int TYPE_BINARY;
    public static final int TYPE_FLOAT;
    public static final int TYPE_MASTER;
    public static final int TYPE_STRING;
    public static final int TYPE_UNKNOWN;
    public static final int TYPE_UNSIGNED_INT;

    void init(EbmlReaderOutput arg1);

    boolean read(ExtractorInput arg1) throws ParserException, IOException, InterruptedException;

    void reset();
}

