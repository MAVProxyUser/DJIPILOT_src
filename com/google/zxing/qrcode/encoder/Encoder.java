package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import java.io.UnsupportedEncodingException;
import java.util.Map;

public final class Encoder {
    private static final int[] ALPHANUMERIC_TABLE;
    static final String DEFAULT_BYTE_MODE_ENCODING;

    static {
    }

    static void append8BitBytes(String s, BitArray bitArray0, String s1) throws WriterException {
        byte[] arr_b;
        try {
            arr_b = s.getBytes(s1);
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new WriterException(unsupportedEncodingException0);
        }
        for(int v = 0; v < arr_b.length; ++v) {
            bitArray0.appendBits(((int)arr_b[v]), 8);
        }
    }

    static void appendAlphanumericBytes(CharSequence charSequence0, BitArray bitArray0) throws WriterException {
        int v = charSequence0.length();
        int v1 = 0;
        while(v1 < v) {
            int v2 = Encoder.getAlphanumericCode(charSequence0.charAt(v1));
            if(v2 != -1) {
                if(v1 + 1 < v) {
                    int v3 = Encoder.getAlphanumericCode(charSequence0.charAt(v1 + 1));
                    if(v3 != -1) {
                        bitArray0.appendBits(v2 * 45 + v3, 11);
                        v1 += 2;
                        continue;
                    }
                    throw new WriterException();
                }
                bitArray0.appendBits(v2, 6);
                ++v1;
                continue;
            }
            throw new WriterException();
        }
    }

    static void appendBytes(String s, Mode mode0, BitArray bitArray0, String s1) throws WriterException {
        switch(com.google.zxing.qrcode.encoder.Encoder.1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[mode0.ordinal()]) {
            case 1: {
                Encoder.appendNumericBytes(s, bitArray0);
                return;
            }
            case 2: {
                Encoder.appendAlphanumericBytes(s, bitArray0);
                return;
            }
            case 3: {
                Encoder.append8BitBytes(s, bitArray0, s1);
                return;
            }
            case 4: {
                Encoder.appendKanjiBytes(s, bitArray0);
                return;
            }
            default: {
                throw new WriterException("Invalid mode: " + mode0);
            }
        }
    }

    private static void appendECI(CharacterSetECI characterSetECI0, BitArray bitArray0) {
    }

    static void appendKanjiBytes(String s, BitArray bitArray0) throws WriterException {
    }

    static void appendLengthInfo(int v, Version version0, Mode mode0, BitArray bitArray0) throws WriterException {
    }

    static void appendModeInfo(Mode mode0, BitArray bitArray0) {
    }

    static void appendNumericBytes(CharSequence charSequence0, BitArray bitArray0) {
    }

    private static int calculateBitsNeeded(Mode mode0, BitArray bitArray0, BitArray bitArray1, Version version0) {
    }

    private static int calculateMaskPenalty(ByteMatrix byteMatrix0) {
    }

    private static int chooseMaskPattern(BitArray bitArray0, ErrorCorrectionLevel errorCorrectionLevel0, Version version0, ByteMatrix byteMatrix0) throws WriterException {
    }

    public static Mode chooseMode(String s) {
    }

    private static Mode chooseMode(String s, String s1) {
    }

    private static Version chooseVersion(int v, ErrorCorrectionLevel errorCorrectionLevel0) throws WriterException {
    }

    public static QRCode encode(String s, ErrorCorrectionLevel errorCorrectionLevel0) throws WriterException {
    }

    public static QRCode encode(String s, ErrorCorrectionLevel errorCorrectionLevel0, Map map0) throws WriterException {
    }

    static byte[] generateECBytes(byte[] arr_b, int v) {
    }

    static int getAlphanumericCode(int v) {
        return v >= Encoder.ALPHANUMERIC_TABLE.length ? -1 : Encoder.ALPHANUMERIC_TABLE[v];
    }

    static void getNumDataBytesAndNumECBytesForBlockID(int v, int v1, int v2, int v3, int[] arr_v, int[] arr_v1) throws WriterException {
    }

    static BitArray interleaveWithECBytes(BitArray bitArray0, int v, int v1, int v2) throws WriterException {
    }

    private static boolean isOnlyDoubleByteKanji(String s) {
    }

    private static Version recommendVersion(ErrorCorrectionLevel errorCorrectionLevel0, Mode mode0, BitArray bitArray0, BitArray bitArray1) throws WriterException {
    }

    static void terminateBits(int v, BitArray bitArray0) throws WriterException {
    }

    private static boolean willFit(int v, Version version0, ErrorCorrectionLevel errorCorrectionLevel0) {
    }

    class com.google.zxing.qrcode.encoder.Encoder.1 {
        static final int[] $SwitchMap$com$google$zxing$qrcode$decoder$Mode;

        static {
        }
    }

}

