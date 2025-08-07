package com.google.zxing.maxicode.decoder;

import com.google.zxing.common.DecoderResult;
import java.text.DecimalFormat;

final class DecodedBitStreamParser {
    private static final char ECI;
    private static final char FS;
    private static final char GS;
    private static final char LATCHA;
    private static final char LATCHB;
    private static final char LOCK;
    private static final char NS;
    private static final char PAD;
    private static final char RS;
    private static final String[] SETS;
    private static final char SHIFTA;
    private static final char SHIFTB;
    private static final char SHIFTC;
    private static final char SHIFTD;
    private static final char SHIFTE;
    private static final char THREESHIFTA;
    private static final char TWOSHIFTA;

    static {
    }

    static DecoderResult decode(byte[] arr_b, int v) {
    }

    private static int getBit(int v, byte[] arr_b) {
    }

    private static int getCountry(byte[] arr_b) {
    }

    private static int getInt(byte[] arr_b, byte[] arr_b1) {
    }

    private static String getMessage(byte[] arr_b, int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        int v2 = v;
        int v3 = 0;
        int v5 = 0;
        for(int v4 = -1; v2 < v + v1; --v4) {
            int v6 = DecodedBitStreamParser.SETS[v3].charAt(((int)arr_b[v2]));
            switch(v6) {
                case 0xFFF0: 
                case 0xFFF1: 
                case 0xFFF2: 
                case 0xFFF3: 
                case 0xFFF4: {
                    v5 = v3;
                    v3 = v6 - 0xFFF0;
                    v4 = 1;
                    break;
                }
                case 0xFFF5: {
                    v4 = 2;
                    v5 = v3;
                    v3 = 0;
                    break;
                }
                case 0xFFF6: {
                    v4 = 3;
                    v5 = v3;
                    v3 = 0;
                    break;
                }
                case 0xFFF7: {
                    v3 = 0;
                    v4 = -1;
                    break;
                }
                case 0xFFF8: {
                    v3 = 1;
                    v4 = -1;
                    break;
                }
                case 0xFFF9: {
                    v4 = -1;
                    break;
                }
                case 0xFFFB: {
                    int v7 = v2 + 2;
                    int v8 = (arr_b[v2 + 1] << 24) + (arr_b[v7] << 18) + (arr_b[v7 + 1] << 12) + (arr_b[v7 + 2] << 6);
                    v2 = v7 + 3;
                    int v9 = v8 + arr_b[v2];
                    stringBuilder0.append(new DecimalFormat("000000000").format(((long)v9)));
                    break;
                }
                default: {
                    stringBuilder0.append(((char)v6));
                }
            }
            if(v4 == 0) {
                v3 = v5;
            }
            ++v2;
        }
        while(stringBuilder0.length() > 0 && stringBuilder0.charAt(stringBuilder0.length() - 1) == 0xFFFC) {
            stringBuilder0.setLength(stringBuilder0.length() - 1);
        }
        return stringBuilder0.toString();
    }

    private static int getPostCode2(byte[] arr_b) {
    }

    private static int getPostCode2Length(byte[] arr_b) {
        return DecodedBitStreamParser.getInt(arr_b, new byte[]{39, 40, 41, 42, 0x1F, 0x20});
    }

    private static String getPostCode3(byte[] arr_b) {
    }

    private static int getServiceClass(byte[] arr_b) {
    }
}

