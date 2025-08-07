package com.google.android.exoplayer.extractor.flv;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

final class ScriptTagPayloadReader extends TagPayloadReader {
    private static final int AMF_TYPE_BOOLEAN;
    private static final int AMF_TYPE_DATE;
    private static final int AMF_TYPE_ECMA_ARRAY;
    private static final int AMF_TYPE_END_MARKER;
    private static final int AMF_TYPE_NUMBER;
    private static final int AMF_TYPE_OBJECT;
    private static final int AMF_TYPE_STRICT_ARRAY;
    private static final int AMF_TYPE_STRING;
    private static final String KEY_DURATION;
    private static final String NAME_METADATA;

    public ScriptTagPayloadReader(TrackOutput trackOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray parsableByteArray0) {
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray parsableByteArray0, long v) throws ParserException {
    }

    private static Boolean readAmfBoolean(ParsableByteArray parsableByteArray0) {
    }

    private static Object readAmfData(ParsableByteArray parsableByteArray0, int v) {
    }

    private static Date readAmfDate(ParsableByteArray parsableByteArray0) {
    }

    private static Double readAmfDouble(ParsableByteArray parsableByteArray0) {
        return Double.longBitsToDouble(parsableByteArray0.readLong());
    }

    private static HashMap readAmfEcmaArray(ParsableByteArray parsableByteArray0) {
        int v = parsableByteArray0.readUnsignedIntToInt();
        HashMap hashMap0 = new HashMap(v);
        for(int v1 = 0; v1 < v; ++v1) {
            hashMap0.put(ScriptTagPayloadReader.readAmfString(parsableByteArray0), ScriptTagPayloadReader.readAmfData(parsableByteArray0, ScriptTagPayloadReader.readAmfType(parsableByteArray0)));
        }
        return hashMap0;
    }

    private static HashMap readAmfObject(ParsableByteArray parsableByteArray0) {
    }

    private static ArrayList readAmfStrictArray(ParsableByteArray parsableByteArray0) {
        int v = parsableByteArray0.readUnsignedIntToInt();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(ScriptTagPayloadReader.readAmfData(parsableByteArray0, ScriptTagPayloadReader.readAmfType(parsableByteArray0)));
        }
        return arrayList0;
    }

    private static String readAmfString(ParsableByteArray parsableByteArray0) {
    }

    private static int readAmfType(ParsableByteArray parsableByteArray0) {
        return parsableByteArray0.readUnsignedByte();
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    public void seek() {
    }
}

