package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ExtractorInput;
import java.io.IOException;

interface EbmlReaderOutput {
    void binaryElement(int arg1, int arg2, ExtractorInput arg3) throws ParserException, IOException, InterruptedException;

    void endMasterElement(int arg1) throws ParserException;

    void floatElement(int arg1, double arg2) throws ParserException;

    int getElementType(int arg1);

    void integerElement(int arg1, long arg2) throws ParserException;

    boolean isLevel1Element(int arg1);

    void startMasterElement(int arg1, long arg2, long arg3) throws ParserException;

    void stringElement(int arg1, String arg2) throws ParserException;
}

