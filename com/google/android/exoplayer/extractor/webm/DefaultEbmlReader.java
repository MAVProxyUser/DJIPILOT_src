package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.extractor.ExtractorInput;
import java.io.EOFException;
import java.io.IOException;
import java.util.Stack;

final class DefaultEbmlReader implements EbmlReader {
    static final class MasterElement {
        private final long elementEndPosition;
        private final int elementId;

        private MasterElement(int v, long v1) {
        }

        MasterElement(int v, long v1, com.google.android.exoplayer.extractor.webm.DefaultEbmlReader.1 defaultEbmlReader$10) {
            this(v, v1);
        }

        static long access$000(MasterElement defaultEbmlReader$MasterElement0) {
        }

        static int access$100(MasterElement defaultEbmlReader$MasterElement0) {
        }
    }

    private static final int ELEMENT_STATE_READ_CONTENT;
    private static final int ELEMENT_STATE_READ_CONTENT_SIZE;
    private static final int ELEMENT_STATE_READ_ID;
    private static final int MAX_ID_BYTES;
    private static final int MAX_INTEGER_ELEMENT_SIZE_BYTES;
    private static final int MAX_LENGTH_BYTES;
    private static final int VALID_FLOAT32_ELEMENT_SIZE_BYTES;
    private static final int VALID_FLOAT64_ELEMENT_SIZE_BYTES;
    private long elementContentSize;
    private int elementId;
    private int elementState;
    private final Stack masterElementsStack;
    private EbmlReaderOutput output;
    private final byte[] scratch;
    private final VarintReader varintReader;

    @Override  // com.google.android.exoplayer.extractor.webm.EbmlReader
    public void init(EbmlReaderOutput ebmlReaderOutput0) {
    }

    private long maybeResyncToNextLevel1Element(ExtractorInput extractorInput0) throws EOFException, IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.webm.EbmlReader
    public boolean read(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private double readFloat(ExtractorInput extractorInput0, int v) throws IOException, InterruptedException {
    }

    private long readInteger(ExtractorInput extractorInput0, int v) throws IOException, InterruptedException {
    }

    private String readString(ExtractorInput extractorInput0, int v) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.webm.EbmlReader
    public void reset() {
    }

    class com.google.android.exoplayer.extractor.webm.DefaultEbmlReader.1 {
    }

}

