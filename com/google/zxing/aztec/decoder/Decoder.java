package com.google.zxing.aztec.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.aztec.AztecDetectorResult;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;

public final class Decoder {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Table extends Enum {
        private static final Table[] $VALUES;
        public static final enum Table BINARY;
        public static final enum Table DIGIT;
        public static final enum Table LOWER;
        public static final enum Table MIXED;
        public static final enum Table PUNCT;
        public static final enum Table UPPER;

        static {
        }

        private Table(String s, int v) {
        }

        public static Table valueOf(String s) {
        }

        public static Table[] values() {
            return (Table[])Table.$VALUES.clone();
        }
    }

    private static final String[] DIGIT_TABLE;
    private static final String[] LOWER_TABLE;
    private static final String[] MIXED_TABLE;
    private static final String[] PUNCT_TABLE;
    private static final String[] UPPER_TABLE;
    private AztecDetectorResult ddata;

    static {
    }

    static byte[] convertBoolArrayToByteArray(boolean[] arr_z) {
    }

    private boolean[] correctBits(boolean[] arr_z) throws FormatException {
    }

    public DecoderResult decode(AztecDetectorResult aztecDetectorResult0) throws FormatException {
    }

    private boolean[] extractBits(BitMatrix bitMatrix0) {
    }

    private static String getCharacter(Table decoder$Table0, int v) {
    }

    private static String getEncodedData(boolean[] arr_z) {
        Table decoder$Table0 = Table.UPPER;
        StringBuilder stringBuilder0 = new StringBuilder(20);
        Table decoder$Table1 = Table.UPPER;
        int v = 0;
        while(v < arr_z.length) {
            if(decoder$Table0 == Table.BINARY) {
                if(arr_z.length - v < 5) {
                    break;
                }
                int v1 = Decoder.readCode(arr_z, v, 5);
                int v2 = v + 5;
                if(v1 == 0) {
                    if(arr_z.length - v2 < 11) {
                        break;
                    }
                    v1 = Decoder.readCode(arr_z, v2, 11) + 0x1F;
                    v2 += 11;
                }
                int v3 = v2;
                int v4 = 0;
                while(v4 < v1) {
                    if(arr_z.length - v3 < 8) {
                        v = arr_z.length;
                        goto label_39;
                    }
                    stringBuilder0.append(((char)Decoder.readCode(arr_z, v3, 8)));
                    v3 += 8;
                    ++v4;
                }
                v = v3;
            }
            else {
                int v5 = decoder$Table0 == Table.DIGIT ? 4 : 5;
                if(arr_z.length - v < v5) {
                    break;
                }
                int v6 = Decoder.readCode(arr_z, v, v5);
                v += v5;
                String s = Decoder.getCharacter(decoder$Table0, v6);
                if(s.startsWith("CTRL_")) {
                    decoder$Table1 = Decoder.getTable(s.charAt(5));
                    if(s.charAt(6) == 76) {
                        goto label_39;
                    }
                    Table decoder$Table2 = decoder$Table1;
                    decoder$Table1 = decoder$Table0;
                    decoder$Table0 = decoder$Table2;
                    continue;
                }
                stringBuilder0.append(s);
            }
        label_39:
            decoder$Table0 = decoder$Table1;
        }
        return stringBuilder0.toString();
    }

    private static Table getTable(char c) {
    }

    public static String highLevelDecode(boolean[] arr_z) {
    }

    private static byte readByte(boolean[] arr_z, int v) {
    }

    private static int readCode(boolean[] arr_z, int v, int v1) {
    }

    private static int totalBitsInLayer(int v, boolean z) {
    }

    class com.google.zxing.aztec.decoder.Decoder.1 {
        static final int[] $SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table;

        static {
        }
    }

}

