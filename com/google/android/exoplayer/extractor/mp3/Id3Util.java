package com.google.android.exoplayer.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.GaplessInfo;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.nio.charset.Charset;

final class Id3Util {
    private static final Charset[] CHARSET_BY_ENCODING;
    private static final int ID3_TAG;
    private static final int MAXIMUM_METADATA_SIZE;

    static {
    }

    private static boolean canParseMetadata(int v, int v1, int v2, int v3) {
    }

    private static boolean canUnescapeVersion4(ParsableByteArray parsableByteArray0, boolean z) {
    }

    private static Pair findNextComment(int v, ParsableByteArray parsableByteArray0) {
    }

    private static GaplessInfo parseGaplessInfo(ParsableByteArray parsableByteArray0, int v, int v1) {
    }

    public static GaplessInfo parseId3(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private static boolean unescape(ParsableByteArray parsableByteArray0, int v, int v1) {
    }

    private static void unescapeVersion4(ParsableByteArray parsableByteArray0, boolean z) {
    }

    private static void writeSyncSafeInteger(byte[] arr_b, int v, int v1) {
    }
}

