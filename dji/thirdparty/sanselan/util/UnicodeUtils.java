package dji.thirdparty.sanselan.util;

import dji.thirdparty.sanselan.common.BinaryConstants;

public abstract class UnicodeUtils implements BinaryConstants {
    public static class UnicodeException extends Exception {
        public UnicodeException(String s) {
        }
    }

    static class UnicodeMetricsASCII extends UnicodeUtils {
        private UnicodeMetricsASCII() {
        }

        UnicodeMetricsASCII(dji.thirdparty.sanselan.util.UnicodeUtils.1 unicodeUtils$10) {
        }

        @Override  // dji.thirdparty.sanselan.util.UnicodeUtils
        public int findEnd(byte[] arr_b, int v, boolean z) throws UnicodeException {
        }
    }

    static abstract class UnicodeMetricsUTF16 extends UnicodeUtils {
        protected static final int BYTE_ORDER_BIG_ENDIAN;
        protected static final int BYTE_ORDER_LITTLE_ENDIAN;
        protected int byteOrder;

        public UnicodeMetricsUTF16(int v) {
        }

        @Override  // dji.thirdparty.sanselan.util.UnicodeUtils
        public int findEnd(byte[] arr_b, int v, boolean z) throws UnicodeException {
        }

        public boolean isValid(byte[] arr_b, int v, boolean z, boolean z1) throws UnicodeException {
        }
    }

    static class UnicodeMetricsUTF16NoBOM extends UnicodeMetricsUTF16 {
        public UnicodeMetricsUTF16NoBOM(int v) {
            super(v);
        }
    }

    static class UnicodeMetricsUTF16WithBOM extends UnicodeMetricsUTF16 {
        public UnicodeMetricsUTF16WithBOM() {
            super(0);
        }

        @Override  // dji.thirdparty.sanselan.util.UnicodeUtils$UnicodeMetricsUTF16
        public int findEnd(byte[] arr_b, int v, boolean z) throws UnicodeException {
        }
    }

    static class UnicodeMetricsUTF8 extends UnicodeUtils {
        private UnicodeMetricsUTF8() {
        }

        UnicodeMetricsUTF8(dji.thirdparty.sanselan.util.UnicodeUtils.1 unicodeUtils$10) {
        }

        @Override  // dji.thirdparty.sanselan.util.UnicodeUtils
        public int findEnd(byte[] arr_b, int v, boolean z) throws UnicodeException {
        }
    }

    public static final int CHAR_ENCODING_CODE_AMBIGUOUS;
    public static final int CHAR_ENCODING_CODE_ISO_8859_1;
    public static final int CHAR_ENCODING_CODE_UTF_16_BIG_ENDIAN_NO_BOM;
    public static final int CHAR_ENCODING_CODE_UTF_16_BIG_ENDIAN_WITH_BOM;
    public static final int CHAR_ENCODING_CODE_UTF_16_LITTLE_ENDIAN_NO_BOM;
    public static final int CHAR_ENCODING_CODE_UTF_16_LITTLE_ENDIAN_WITH_BOM;
    public static final int CHAR_ENCODING_CODE_UTF_8;

    private UnicodeUtils() {
    }

    UnicodeUtils(dji.thirdparty.sanselan.util.UnicodeUtils.1 unicodeUtils$10) {
    }

    protected abstract int findEnd(byte[] arg1, int arg2, boolean arg3) throws UnicodeException;

    public final int findEndWithTerminator(byte[] arr_b, int v) throws UnicodeException {
    }

    public final int findEndWithoutTerminator(byte[] arr_b, int v) throws UnicodeException {
    }

    private static int findFirstDoubleByteTerminator(byte[] arr_b, int v) {
        for(int v1 = v; v1 < arr_b.length - 1; v1 += 2) {
            if((arr_b[v] & 0xFF) == 0 && (arr_b[v + 1] & 0xFF) == 0) {
                return v1;
            }
        }
        return -1;
    }

    public static UnicodeUtils getInstance(int v) throws UnicodeException {
        switch(v) {
            case 0: {
                return new UnicodeMetricsASCII(null);
            }
            case 1: 
            case 2: {
                return new UnicodeMetricsUTF16WithBOM();
            }
            case 3: {
                return new UnicodeMetricsUTF16NoBOM(77);
            }
            case 4: {
                return new UnicodeMetricsUTF16NoBOM(73);
            }
            case 5: {
                return new UnicodeMetricsUTF8(null);
            }
            default: {
                throw new UnicodeException("Unknown char encoding code: " + v);
            }
        }
    }

    public static final boolean isValidISO_8859_1(String s) {
    }

    class dji.thirdparty.sanselan.util.UnicodeUtils.1 {
    }

}

