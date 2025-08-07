package com.google.android.exoplayer.extractor.flv;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;

abstract class TagPayloadReader {
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String s) {
        }
    }

    private long durationUs;
    protected final TrackOutput output;

    protected TagPayloadReader(TrackOutput trackOutput0) {
    }

    public final void consume(ParsableByteArray parsableByteArray0, long v) throws ParserException {
    }

    public final long getDurationUs() {
    }

    protected abstract boolean parseHeader(ParsableByteArray arg1) throws ParserException;

    protected abstract void parsePayload(ParsableByteArray arg1, long arg2) throws ParserException;

    public abstract void seek();

    public final void setDurationUs(long v) {
    }
}

