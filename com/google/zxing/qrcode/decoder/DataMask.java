package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.BitMatrix;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
abstract class DataMask extends Enum {
    private static final DataMask[] $VALUES;
    public static final enum DataMask DATA_MASK_000;
    public static final enum DataMask DATA_MASK_001;
    public static final enum DataMask DATA_MASK_010;
    public static final enum DataMask DATA_MASK_011;
    public static final enum DataMask DATA_MASK_100;
    public static final enum DataMask DATA_MASK_101;
    public static final enum DataMask DATA_MASK_110;
    public static final enum DataMask DATA_MASK_111;

    static {
    }

    private DataMask(String s, int v) {
    }

    DataMask(String s, int v, com.google.zxing.qrcode.decoder.DataMask.1 dataMask$10) {
    }

    abstract boolean isMasked(int arg1, int arg2);

    final void unmaskBitMatrix(BitMatrix bitMatrix0, int v) {
        for(int v1 = 0; v1 < v; ++v1) {
            for(int v2 = 0; v2 < v; ++v2) {
                if(this.isMasked(v1, v2)) {
                    bitMatrix0.flip(v2, v1);
                }
            }
        }
    }

    public static DataMask valueOf(String s) {
        return (DataMask)Enum.valueOf(DataMask.class, s);
    }

    public static DataMask[] values() {
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.1 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.1(String s, int v) {
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.2 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.2(String s, int v) {
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.3 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.3(String s, int v) {
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.4 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.4(String s, int v) {
            super(s, v, null);
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.5 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.5(String s, int v) {
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.6 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.6(String s, int v) {
            super(s, v, null);
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.7 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.7(String s, int v) {
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
            return v * v1 % 6 < 3;
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.zxing.qrcode.decoder.DataMask.8 extends DataMask {
        com.google.zxing.qrcode.decoder.DataMask.8(String s, int v) {
        }

        @Override  // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int v, int v1) {
            return (v + v1 + v * v1 % 3 & 1) == 0;
        }
    }

}

