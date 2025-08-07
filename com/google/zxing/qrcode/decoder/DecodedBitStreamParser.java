package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import java.util.Collection;
import java.util.Map;

final class DecodedBitStreamParser {
    private static final char[] ALPHANUMERIC_CHARS;
    private static final int GB2312_SUBSET;

    static {
    }

    static DecoderResult decode(byte[] arr_b, Version version0, ErrorCorrectionLevel errorCorrectionLevel0, Map map0) throws FormatException {
    }

    private static void decodeAlphanumericSegment(BitSource bitSource0, StringBuilder stringBuilder0, int v, boolean z) throws FormatException {
        int v1 = stringBuilder0.length();
        while(v > 1) {
            if(bitSource0.available() >= 11) {
                int v2 = bitSource0.readBits(11);
                stringBuilder0.append(DecodedBitStreamParser.toAlphaNumericChar(v2 / 45));
                stringBuilder0.append(DecodedBitStreamParser.toAlphaNumericChar(v2 % 45));
                v += -2;
                continue;
            }
            throw FormatException.getFormatInstance();
        }
        if(v == 1) {
            if(bitSource0.available() >= 6) {
                stringBuilder0.append(DecodedBitStreamParser.toAlphaNumericChar(bitSource0.readBits(6)));
                goto label_14;
            }
            throw FormatException.getFormatInstance();
        }
    label_14:
        if(z) {
            while(v1 < stringBuilder0.length()) {
                if(stringBuilder0.charAt(v1) == 37) {
                    if(v1 < stringBuilder0.length() - 1 && stringBuilder0.charAt(v1 + 1) == 37) {
                        stringBuilder0.deleteCharAt(v1 + 1);
                    }
                    else {
                        stringBuilder0.setCharAt(v1, '\u001D');
                    }
                }
                ++v1;
            }
        }
    }

    private static void decodeByteSegment(BitSource bitSource0, StringBuilder stringBuilder0, int v, CharacterSetECI characterSetECI0, Collection collection0, Map map0) throws FormatException {
    }

    private static void decodeHanziSegment(BitSource bitSource0, StringBuilder stringBuilder0, int v) throws FormatException {
    }

    private static void decodeKanjiSegment(BitSource bitSource0, StringBuilder stringBuilder0, int v) throws FormatException {
    }

    private static void decodeNumericSegment(BitSource bitSource0, StringBuilder stringBuilder0, int v) throws FormatException {
    }

    private static int parseECIValue(BitSource bitSource0) throws FormatException {
    }

    private static char toAlphaNumericChar(int v) throws FormatException {
        char[] arr_c = DecodedBitStreamParser.ALPHANUMERIC_CHARS;
        if(v < arr_c.length) {
            return arr_c[v];
        }
        throw FormatException.getFormatInstance();
    }

    class com.google.zxing.qrcode.decoder.DecodedBitStreamParser.1 {
        static final int[] $SwitchMap$com$google$zxing$qrcode$decoder$Mode;

        static {
        }
    }

}

