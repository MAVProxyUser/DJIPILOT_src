package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Map;

public final class Code128Writer extends OneDimensionalCodeWriter {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class CType extends Enum {
        private static final CType[] $VALUES;
        public static final enum CType FNC_1;
        public static final enum CType ONE_DIGIT;
        public static final enum CType TWO_DIGITS;
        public static final enum CType UNCODABLE;

        static {
        }

        private CType(String s, int v) {
            super(s, v);
        }

        public static CType valueOf(String s) {
        }

        public static CType[] values() {
        }
    }

    private static final int CODE_CODE_A;
    private static final int CODE_CODE_B;
    private static final int CODE_CODE_C;
    private static final int CODE_FNC_1;
    private static final int CODE_FNC_2;
    private static final int CODE_FNC_3;
    private static final int CODE_FNC_4_A;
    private static final int CODE_FNC_4_B;
    private static final int CODE_START_A;
    private static final int CODE_START_B;
    private static final int CODE_START_C;
    private static final int CODE_STOP;
    private static final char ESCAPE_FNC_1;
    private static final char ESCAPE_FNC_2;
    private static final char ESCAPE_FNC_3;
    private static final char ESCAPE_FNC_4;

    private static int chooseCode(CharSequence charSequence0, int v, int v1) {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
        if(barcodeFormat0 == BarcodeFormat.CODE_128) {
            return super.encode(s, barcodeFormat0, v, v1, map0);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got " + barcodeFormat0);
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(String s) {
        int v = s.length();
        if(v > 0 && v <= 80) {
            int v1 = 0;
            int v2 = 0;
            while(v2 < v) {
                int v3 = s.charAt(v2);
                switch(v3) {
                    case 0xF1: 
                    case 0xF2: 
                    case 0xF3: 
                    case 0xF4: {
                        goto label_10;
                    }
                }
                if(v3 > 0x7F) {
                    throw new IllegalArgumentException("Bad character in input: " + ((char)v3));
                }
            label_10:
                ++v2;
            }
            ArrayList arrayList0 = new ArrayList();
            int v4 = 0;
            int v5 = 0;
            int v6 = 0;
            int v7 = 1;
            while(v4 < v) {
                int v8 = Code128Writer.chooseCode(s, v4, v6);
                int v9 = 100;
                if(v8 == v6) {
                    switch(s.charAt(v4)) {
                        case 0xF1: {
                            v9 = 102;
                            break;
                        }
                        case 0xF2: {
                            v9 = 97;
                            break;
                        }
                        case 0xF3: {
                            v9 = 0x60;
                            break;
                        }
                        case 0xF4: {
                            if(v6 == 101) {
                                v9 = 101;
                            }
                            break;
                        }
                        default: {
                            switch(v6) {
                                case 100: {
                                    v9 = s.charAt(v4) - 0x20;
                                    break;
                                }
                                case 101: {
                                    v9 = s.charAt(v4) - 0x20;
                                    if(v9 < 0) {
                                        v9 += 0x60;
                                    }
                                    break;
                                }
                                default: {
                                    v9 = Integer.parseInt(s.substring(v4, v4 + 2));
                                    ++v4;
                                }
                            }
                        }
                    }
                    ++v4;
                }
                else {
                    if(v6 == 0) {
                        switch(v8) {
                            case 100: {
                                v9 = 104;
                                break;
                            }
                            case 101: {
                                v9 = 103;
                                break;
                            }
                            default: {
                                v9 = 105;
                            }
                        }
                    }
                    else {
                        v9 = v8;
                    }
                    v6 = v8;
                }
                arrayList0.add(Code128Reader.CODE_PATTERNS[v9]);
                v5 += v9 * v7;
                if(v4 == 0) {
                    continue;
                }
                ++v7;
            }
            arrayList0.add(Code128Reader.CODE_PATTERNS[v5 % 103]);
            arrayList0.add(Code128Reader.CODE_PATTERNS[106]);
            int v10 = 0;
            for(Object object0: arrayList0) {
                int[] arr_v = (int[])object0;
                int v11 = v10;
                for(int v12 = 0; v12 < arr_v.length; ++v12) {
                    v11 += arr_v[v12];
                }
                v10 = v11;
            }
            boolean[] arr_z = new boolean[v10];
            for(Object object1: arrayList0) {
                v1 += Code128Writer.appendPattern(arr_z, v1, ((int[])object1), true);
            }
            return arr_z;
        }
        throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + v);
    }

    private static CType findCType(CharSequence charSequence0, int v) {
    }
}

