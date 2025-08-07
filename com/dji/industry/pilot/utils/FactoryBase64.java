package com.dji.industry.pilot.utils;

public final class FactoryBase64 {
    static abstract class Coder {
        byte[] gDf;
        int gDg;

        protected abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arg1, int arg2, int arg3, boolean arg4);

        protected abstract int xi(int arg1);
    }

    static class Decoder extends Coder {
        private static final int[] gDh;
        private static final int[] gDi;
        private static final int gDj;
        private static final int gDk;
        private final int[] gDl;
        private int state;
        private int value;

        static {
        }

        private Decoder(int v, byte[] arr_b) {
        }

        Decoder(int v, byte[] arr_b, com.dji.industry.pilot.utils.FactoryBase64.1 factoryBase64$10) {
        }

        @Override  // com.dji.industry.pilot.utils.FactoryBase64$Coder
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z) {
        }

        @Override  // com.dji.industry.pilot.utils.FactoryBase64$Coder
        public int xi(int v) {
        }
    }

    static class Encoder extends Coder {
        private int count;
        static final int gDm;
        private static final byte[] gDn;
        private static final byte[] gDo;
        private final byte[] gDp;
        int gDq;
        final boolean gDr;
        final boolean gDs;
        final boolean gDt;
        private final byte[] gDu;

        static {
            Encoder.gDn = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 0x4F, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 0x6F, 0x70, 0x71, 0x72, 0x73, 0x74, 0x75, 0x76, 0x77, 120, 0x79, 0x7A, 0x30, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 0x2F};
            Encoder.gDo = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 0x4F, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 0x6F, 0x70, 0x71, 0x72, 0x73, 0x74, 0x75, 0x76, 0x77, 120, 0x79, 0x7A, 0x30, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 0x5F};
        }

        private Encoder(int v, byte[] arr_b) {
        }

        Encoder(int v, byte[] arr_b, com.dji.industry.pilot.utils.FactoryBase64.1 factoryBase64$10) {
        }

        @Override  // com.dji.industry.pilot.utils.FactoryBase64$Coder
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z) {
        }

        @Override  // com.dji.industry.pilot.utils.FactoryBase64$Coder
        public int xi(int v) {
        }
    }

    private static final int CRLF;
    public static final int DEFAULT;
    public static final int NO_PADDING;
    public static final int NO_WRAP;
    private static final int URL_SAFE;

    public static byte[] Kkkkkkk(String s, int v) {
    }

    public static byte[] decode(String s, int v) {
        return FactoryBase64.decode(s.getBytes(), v);
    }

    public static byte[] decode(byte[] arr_b, int v) {
    }

    private static byte[] decode(byte[] arr_b, int v, int v1, int v2) {
        Decoder factoryBase64$Decoder0 = new Decoder(v2, new byte[v1 * 3 / 4], null);
        if(factoryBase64$Decoder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1, true)) {
            if(factoryBase64$Decoder0.gDg == factoryBase64$Decoder0.gDf.length) {
                return factoryBase64$Decoder0.gDf;
            }
            byte[] arr_b1 = new byte[factoryBase64$Decoder0.gDg];
            System.arraycopy(factoryBase64$Decoder0.gDf, 0, arr_b1, 0, factoryBase64$Decoder0.gDg);
            return arr_b1;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    public static byte[] encode(byte[] arr_b, int v) {
        return FactoryBase64.encode(arr_b, 0, arr_b.length, v);
    }

    private static byte[] encode(byte[] arr_b, int v, int v1, int v2) {
    }

    class com.dji.industry.pilot.utils.FactoryBase64.1 {
    }

}

