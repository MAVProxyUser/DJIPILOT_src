package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.pdf417.PDF417ResultMetadata;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;

final class DecodedBitStreamParser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Mode extends Enum {
        private static final Mode[] $VALUES;
        public static final enum Mode ALPHA;
        public static final enum Mode ALPHA_SHIFT;
        public static final enum Mode LOWER;
        public static final enum Mode MIXED;
        public static final enum Mode PUNCT;
        public static final enum Mode PUNCT_SHIFT;

        static {
            Mode.ALPHA = new Mode("ALPHA", 0);
            Mode.LOWER = new Mode("LOWER", 1);
            Mode.MIXED = new Mode("MIXED", 2);
            Mode.PUNCT = new Mode("PUNCT", 3);
            Mode.ALPHA_SHIFT = new Mode("ALPHA_SHIFT", 4);
            Mode.PUNCT_SHIFT = new Mode("PUNCT_SHIFT", 5);
            Mode.$VALUES = new Mode[]{Mode.ALPHA, Mode.LOWER, Mode.MIXED, Mode.PUNCT, Mode.ALPHA_SHIFT, Mode.PUNCT_SHIFT};
        }

        private Mode(String s, int v) {
        }

        public static Mode valueOf(String s) {
        }

        public static Mode[] values() {
            return (Mode[])Mode.$VALUES.clone();
        }
    }

    private static final int AL;
    private static final int AS;
    private static final int BEGIN_MACRO_PDF417_CONTROL_BLOCK;
    private static final int BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
    private static final int BYTE_COMPACTION_MODE_LATCH;
    private static final int BYTE_COMPACTION_MODE_LATCH_6;
    private static final int ECI_CHARSET;
    private static final int ECI_GENERAL_PURPOSE;
    private static final int ECI_USER_DEFINED;
    private static final BigInteger[] EXP900;
    private static final int LL;
    private static final int MACRO_PDF417_TERMINATOR;
    private static final int MAX_NUMERIC_CODEWORDS;
    private static final char[] MIXED_CHARS;
    private static final int ML;
    private static final int MODE_SHIFT_TO_BYTE_COMPACTION_MODE;
    private static final int NUMBER_OF_SEQUENCE_CODEWORDS;
    private static final int NUMERIC_COMPACTION_MODE_LATCH;
    private static final int PAL;
    private static final int PL;
    private static final int PS;
    private static final char[] PUNCT_CHARS;
    private static final int TEXT_COMPACTION_MODE_LATCH;

    static {
    }

    private static int byteCompaction(int v, int[] arr_v, Charset charset0, int v1, StringBuilder stringBuilder0) {
        int v7;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        switch(v) {
            case 901: {
                int[] arr_v1 = new int[6];
                int v4 = v1 + 1;
                int v5 = arr_v[v1];
                int v6 = 0;
            alab1:
                while(true) {
                    v7 = 0;
                    long v8 = 0L;
                    while(true) {
                    label_11:
                        if(v4 >= arr_v[0] || v6 != 0) {
                            goto label_34;
                        }
                        arr_v1[v7] = v5;
                        v8 = v8 * 900L + ((long)v5);
                        v5 = arr_v[v4];
                        if(v5 == 0x3A0) {
                            v4 = v4;
                            ++v7;
                            v6 = 1;
                            goto label_11;
                        }
                        switch(v5) {
                            case 900: 
                            case 901: 
                            case 902: 
                            case 922: 
                            case 923: 
                            case 924: {
                                v4 = v4;
                                ++v7;
                                v6 = 1;
                                goto label_11;
                            }
                        }
                        if((v7 + 1) % 5 != 0 || v7 + 1 <= 0) {
                            break alab1;
                        }
                        int v9 = 0;
                        while(v9 < 6) {
                            byteArrayOutputStream0.write(((int)(((byte)(((int)(v8 >> (5 - v9) * 8)))))));
                            ++v9;
                            v6 = 0;
                        }
                        ++v4;
                        break;
                    }
                }
                v6 = 0;
                ++v4;
                ++v7;
                goto label_11;
            label_34:
                if(v4 == arr_v[0] && v5 < 900) {
                    arr_v1[v7] = v5;
                    ++v7;
                }
                for(int v2 = 0; v2 < v7; ++v2) {
                    byteArrayOutputStream0.write(((int)(((byte)arr_v1[v2]))));
                }
                stringBuilder0.append(new String(byteArrayOutputStream0.toByteArray(), charset0));
                return v4;
            }
            case 924: {
                v3 = v1;
                int v10 = 0;
            label_45:
                int v11 = 0;
                long v12 = 0L;
                while(v3 < arr_v[0] && v10 == 0) {
                    int v13 = arr_v[v3];
                    if(v13 < 900) {
                        ++v11;
                        v12 = v12 * 900L + ((long)v13);
                        ++v3;
                    }
                    else if(v13 == 0x3A0) {
                    label_59:
                        v3 = v3;
                        v10 = 1;
                    }
                    else {
                        switch(v13) {
                            case 900: 
                            case 901: 
                            case 902: 
                            case 922: 
                            case 923: 
                            case 924: {
                                goto label_59;
                            }
                        }
                        ++v3;
                    }
                    if(v11 % 5 != 0 || v11 <= 0) {
                        continue;
                    }
                    int v14 = 0;
                    while(true) {
                        if(v14 >= 6) {
                            goto label_45;
                        }
                        byteArrayOutputStream0.write(((int)(((byte)(((int)(v12 >> (5 - v14) * 8)))))));
                        ++v14;
                    }
                }
                stringBuilder0.append(new String(byteArrayOutputStream0.toByteArray(), charset0));
                return v3;
            }
            default: {
                stringBuilder0.append(new String(byteArrayOutputStream0.toByteArray(), charset0));
                return v1;
            }
        }
    }

    static DecoderResult decode(int[] arr_v, String s) throws FormatException {
    }

    private static String decodeBase900toBase10(int[] arr_v, int v) throws FormatException {
    }

    private static int decodeMacroBlock(int[] arr_v, int v, PDF417ResultMetadata pDF417ResultMetadata0) throws FormatException {
        if(v + 2 <= arr_v[0]) {
            int[] arr_v1 = new int[2];
            int v1 = v;
            int v2 = 0;
            while(v2 < 2) {
                arr_v1[v2] = arr_v[v1];
                ++v2;
                ++v1;
            }
            pDF417ResultMetadata0.setSegmentIndex(Integer.parseInt(DecodedBitStreamParser.decodeBase900toBase10(arr_v1, 2)));
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = DecodedBitStreamParser.textCompaction(arr_v, v1, stringBuilder0);
            pDF417ResultMetadata0.setFileId(stringBuilder0.toString());
            switch(arr_v[v3]) {
                case 922: {
                    pDF417ResultMetadata0.setLastSegment(true);
                    return v3 + 1;
                }
                case 923: {
                    break;
                }
                default: {
                    return v3;
                }
            }
            ++v3;
            int[] arr_v2 = new int[arr_v[0] - v3];
            int v4 = 0;
            int v5 = 0;
            while(v3 < arr_v[0] && v4 == 0) {
                int v6 = arr_v[v3];
                if(v6 < 900) {
                    arr_v2[v5] = v6;
                    ++v3;
                    ++v5;
                    continue;
                }
                if(v6 == 922) {
                    pDF417ResultMetadata0.setLastSegment(true);
                    v3 += 2;
                    v4 = 1;
                    continue;
                }
                throw FormatException.getFormatInstance();
            }
            pDF417ResultMetadata0.setOptionalData(Arrays.copyOf(arr_v2, v5));
            return v3;
        }
        throw FormatException.getFormatInstance();
    }

    private static void decodeTextCompaction(int[] arr_v, int[] arr_v1, int v, StringBuilder stringBuilder0) {
    }

    private static int numericCompaction(int[] arr_v, int v, StringBuilder stringBuilder0) throws FormatException {
    }

    private static int textCompaction(int[] arr_v, int v, StringBuilder stringBuilder0) {
    }

    class com.google.zxing.pdf417.decoder.DecodedBitStreamParser.1 {
        static final int[] $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode;

        static {
        }
    }

}

