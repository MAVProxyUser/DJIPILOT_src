package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.DecoderResult;
import java.io.UnsupportedEncodingException;
import java.util.Collection;

final class DecodedBitStreamParser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Mode extends Enum {
        private static final Mode[] $VALUES;
        public static final enum Mode ANSIX12_ENCODE;
        public static final enum Mode ASCII_ENCODE;
        public static final enum Mode BASE256_ENCODE;
        public static final enum Mode C40_ENCODE;
        public static final enum Mode EDIFACT_ENCODE;
        public static final enum Mode PAD_ENCODE;
        public static final enum Mode TEXT_ENCODE;

        static {
        }

        private Mode(String s, int v) {
        }

        public static Mode valueOf(String s) {
        }

        public static Mode[] values() {
            return (Mode[])Mode.$VALUES.clone();
        }
    }

    private static final char[] C40_BASIC_SET_CHARS;
    private static final char[] C40_SHIFT2_SET_CHARS;
    private static final char[] TEXT_BASIC_SET_CHARS;
    private static final char[] TEXT_SHIFT2_SET_CHARS;
    private static final char[] TEXT_SHIFT3_SET_CHARS;

    static {
    }

    static DecoderResult decode(byte[] arr_b) throws FormatException {
    }

    private static void decodeAnsiX12Segment(BitSource bitSource0, StringBuilder stringBuilder0) throws FormatException {
    }

    private static Mode decodeAsciiSegment(BitSource bitSource0, StringBuilder stringBuilder0, StringBuilder stringBuilder1) throws FormatException {
        int v = 0;
        do {
            int v1 = bitSource0.readBits(8);
            if(v1 == 0) {
                throw FormatException.getFormatInstance();
            }
            if(v1 <= 0x80) {
                if(v != 0) {
                    v1 += 0x80;
                }
                stringBuilder0.append(((char)(v1 - 1)));
                return Mode.ASCII_ENCODE;
            }
            if(v1 == 0x81) {
                return Mode.PAD_ENCODE;
            }
            if(v1 <= 0xE5) {
                if(v1 - 130 < 10) {
                    stringBuilder0.append('0');
                }
                stringBuilder0.append(v1 - 130);
            }
            else {
                switch(v1) {
                    case 230: {
                        return Mode.C40_ENCODE;
                    }
                    case 0xE7: {
                        return Mode.BASE256_ENCODE;
                    }
                    case 0xE8: {
                        stringBuilder0.append('\u001D');
                        break;
                    }
                    case 0xEB: {
                        v = 1;
                        break;
                    }
                    case 0xEC: {
                        stringBuilder0.append("[)>\u001E05\u001D");
                        stringBuilder1.insert(0, "\u001E\u0004");
                        break;
                    }
                    case 0xED: {
                        stringBuilder0.append("[)>\u001E06\u001D");
                        stringBuilder1.insert(0, "\u001E\u0004");
                        break;
                    }
                    case 0xEE: {
                        return Mode.ANSIX12_ENCODE;
                    }
                    case 0xEF: {
                        return Mode.TEXT_ENCODE;
                    }
                    case 0xF0: {
                        return Mode.EDIFACT_ENCODE;
                    }
                    case 0xE9: 
                    case 0xEA: 
                    case 0xF1: {
                        break;
                    }
                    default: {
                        if(v1 >= 0xF2 && (v1 != 0xFE || bitSource0.available() != 0)) {
                            throw FormatException.getFormatInstance();
                        }
                    }
                }
            }
        }
        while(bitSource0.available() > 0);
        return Mode.ASCII_ENCODE;
    }

    private static void decodeBase256Segment(BitSource bitSource0, StringBuilder stringBuilder0, Collection collection0) throws FormatException {
        int v = bitSource0.getByteOffset() + 1;
        int v1 = v + 1;
        int v2 = DecodedBitStreamParser.unrandomize255State(bitSource0.readBits(8), v);
        if(v2 == 0) {
            v2 = bitSource0.available() / 8;
        }
        else if(v2 >= 0xFA) {
            v2 = (v2 - 0xF9) * 0xFA + DecodedBitStreamParser.unrandomize255State(bitSource0.readBits(8), v1);
            ++v1;
        }
        if(v2 >= 0) {
            byte[] arr_b = new byte[v2];
            int v3 = 0;
            while(v3 < v2) {
                if(bitSource0.available() >= 8) {
                    arr_b[v3] = (byte)DecodedBitStreamParser.unrandomize255State(bitSource0.readBits(8), v1);
                    ++v3;
                    ++v1;
                    continue;
                }
                throw FormatException.getFormatInstance();
            }
            collection0.add(arr_b);
            try {
                stringBuilder0.append(new String(arr_b, "ISO8859_1"));
                return;
            }
            catch(UnsupportedEncodingException unsupportedEncodingException0) {
                throw new IllegalStateException("Platform does not support required encoding: " + unsupportedEncodingException0);
            }
        }
        throw FormatException.getFormatInstance();
    }

    private static void decodeC40Segment(BitSource bitSource0, StringBuilder stringBuilder0) throws FormatException {
        int[] arr_v = new int[3];
        int v1 = 0;
        for(int v = 0; true; v = v3) {
            if(bitSource0.available() == 8) {
                return;
            }
            int v2 = bitSource0.readBits(8);
            if(v2 == 0xFE) {
                return;
            }
            DecodedBitStreamParser.parseTwoBytes(v2, bitSource0.readBits(8), arr_v);
            int v3 = v;
            for(int v4 = 0; v4 < 3; ++v4) {
                int v5 = arr_v[v4];
                switch(v1) {
                    case 0: {
                        if(v5 < 3) {
                            v1 = v5 + 1;
                        }
                        else {
                            char[] arr_c = DecodedBitStreamParser.C40_BASIC_SET_CHARS;
                            if(v5 >= arr_c.length) {
                                throw FormatException.getFormatInstance();
                            }
                            int v6 = arr_c[v5];
                            if(v3 == 0) {
                                stringBuilder0.append(((char)v6));
                            }
                            else {
                                stringBuilder0.append(((char)(v6 + 0x80)));
                                v3 = 0;
                            }
                        }
                        break;
                    }
                    case 1: {
                        if(v3 == 0) {
                            stringBuilder0.append(((char)v5));
                        }
                        else {
                            stringBuilder0.append(((char)(v5 + 0x80)));
                            v3 = 0;
                        }
                        v1 = 0;
                        break;
                    }
                    case 2: {
                        char[] arr_c1 = DecodedBitStreamParser.C40_SHIFT2_SET_CHARS;
                        if(v5 < arr_c1.length) {
                            int v7 = arr_c1[v5];
                            if(v3 == 0) {
                                stringBuilder0.append(((char)v7));
                            }
                            else {
                                stringBuilder0.append(((char)(v7 + 0x80)));
                                v3 = 0;
                            }
                        }
                        else {
                            switch(v5) {
                                case 27: {
                                    stringBuilder0.append('\u001D');
                                    break;
                                }
                                case 30: {
                                    v3 = 1;
                                    break;
                                }
                                default: {
                                    throw FormatException.getFormatInstance();
                                }
                            }
                        }
                        v1 = 0;
                        break;
                    }
                    case 3: {
                        if(v3 == 0) {
                            stringBuilder0.append(((char)(v5 + 0x60)));
                        }
                        else {
                            stringBuilder0.append(((char)(v5 + 0xE0)));
                            v3 = 0;
                        }
                        v1 = 0;
                        break;
                    }
                    default: {
                        throw FormatException.getFormatInstance();
                    }
                }
            }
            if(bitSource0.available() <= 0) {
                return;
            }
        }
    }

    private static void decodeEdifactSegment(BitSource bitSource0, StringBuilder stringBuilder0) {
        do {
            if(bitSource0.available() <= 16) {
                return;
            }
            for(int v = 0; v < 4; ++v) {
                int v1 = bitSource0.readBits(6);
                if(v1 == 0x1F) {
                    int v2 = 8 - bitSource0.getBitOffset();
                    if(v2 != 8) {
                        bitSource0.readBits(v2);
                    }
                    return;
                }
                if((v1 & 0x20) == 0) {
                    v1 |= 0x40;
                }
                stringBuilder0.append(((char)v1));
            }
        }
        while(bitSource0.available() > 0);
    }

    private static void decodeTextSegment(BitSource bitSource0, StringBuilder stringBuilder0) throws FormatException {
    }

    private static void parseTwoBytes(int v, int v1, int[] arr_v) {
    }

    private static int unrandomize255State(int v, int v1) {
    }

    class com.google.zxing.datamatrix.decoder.DecodedBitStreamParser.1 {
        static final int[] $SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode;

        static {
        }
    }

}

