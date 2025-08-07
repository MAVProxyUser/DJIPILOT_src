package com.google.zxing.pdf417.encoder;

import com.google.zxing.WriterException;
import java.nio.charset.Charset;

final class PDF417HighLevelEncoder {
    private static final int BYTE_COMPACTION;
    private static final Charset DEFAULT_ENCODING;
    private static final int ECI_CHARSET;
    private static final int ECI_GENERAL_PURPOSE;
    private static final int ECI_USER_DEFINED;
    private static final int LATCH_TO_BYTE;
    private static final int LATCH_TO_BYTE_PADDED;
    private static final int LATCH_TO_NUMERIC;
    private static final int LATCH_TO_TEXT;
    private static final byte[] MIXED;
    private static final int NUMERIC_COMPACTION;
    private static final byte[] PUNCTUATION;
    private static final int SHIFT_TO_BYTE;
    private static final int SUBMODE_ALPHA;
    private static final int SUBMODE_LOWER;
    private static final int SUBMODE_MIXED;
    private static final int SUBMODE_PUNCTUATION;
    private static final int TEXT_COMPACTION;
    private static final byte[] TEXT_MIXED_RAW;
    private static final byte[] TEXT_PUNCTUATION_RAW;

    static {
    }

    private static int determineConsecutiveBinaryCount(String s, int v, Charset charset0) throws WriterException {
    }

    private static int determineConsecutiveDigitCount(CharSequence charSequence0, int v) {
    }

    private static int determineConsecutiveTextCount(CharSequence charSequence0, int v) {
    }

    private static void encodeBinary(byte[] arr_b, int v, int v1, int v2, StringBuilder stringBuilder0) {
    }

    static String encodeHighLevel(String s, Compaction compaction0, Charset charset0) throws WriterException {
    }

    private static void encodeNumeric(String s, int v, int v1, StringBuilder stringBuilder0) {
    }

    private static int encodeText(CharSequence charSequence0, int v, int v1, StringBuilder stringBuilder0, int v2) {
    }

    private static void encodingECI(int v, StringBuilder stringBuilder0) throws WriterException {
    }

    private static boolean isAlphaLower(char c) {
    }

    private static boolean isAlphaUpper(char c) {
        return c == 0x20 || c >= 65 && c <= 90;
    }

    private static boolean isDigit(char c) {
    }

    private static boolean isMixed(char c) {
    }

    private static boolean isPunctuation(char c) {
        return PDF417HighLevelEncoder.PUNCTUATION[c] != -1;
    }

    private static boolean isText(char c) {
    }

    class com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.1 {
        static final int[] $SwitchMap$com$google$zxing$pdf417$encoder$Compaction;

        static {
        }
    }

}

