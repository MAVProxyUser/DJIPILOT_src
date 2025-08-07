package com.amazonaws.util;

class Base64Codec implements Codec {
    static class LazyHolder {
        private static final byte[] DECODED;

        static {
        }

        static byte[] access$000() {
            return LazyHolder.DECODED;
        }

        private static byte[] decodeTable() {
        }
    }

    private static final int BITS_3;
    private static final int BITS_4;
    private static final int BITS_6;
    private static final int MASK_2BITS;
    private static final int MASK_4BITS;
    private static final int MASK_6BITS;
    private static final int OFFSET_0_VALUE;
    private static final int OFFSET_OF_0;
    private static final int OFFSET_OF_PLUS;
    private static final int OFFSET_OF_SLASH;
    private static final int OFFSET_OF_a;
    private static final int OFFSET_PLUS_VALUE;
    private static final int OFFSET_SLASH_VALUE;
    private static final int OFFSET_a_VALUE;
    private static final byte PAD;
    private final byte[] alpahbets;

    Base64Codec() {
    }

    protected Base64Codec(byte[] arr_b) {
    }

    @Override  // com.amazonaws.util.Codec
    public byte[] decode(byte[] arr_b, int v) {
        if(v % 4 == 0) {
            int v1 = v - 1;
            int v2;
            for(v2 = 0; v2 < 2 && v1 > -1 && arr_b[v1] == 61; ++v2) {
                --v1;
            }
            int v3 = 1;
            switch(v2) {
                case 0: {
                    v3 = 3;
                    break;
                }
                case 1: {
                    v3 = 2;
                    break;
                }
                case 2: {
                    break;
                }
                default: {
                    throw new Error("Impossible");
                }
            }
            byte[] arr_b1 = new byte[v / 4 * 3 - (3 - v3)];
            int v4 = 0;
            int v5;
            for(v5 = 0; v5 < arr_b1.length - v3 % 3; v5 += 3) {
                this.decode4bytes(arr_b, v4, arr_b1, v5);
                v4 += 4;
            }
            if(v3 < 3) {
                this.decode1to3bytes(v3, arr_b, v4, arr_b1, v5);
            }
            return arr_b1;
        }
        throw new IllegalArgumentException("Input is expected to be encoded in multiple of 4 bytes but found: " + v);
    }

    void decode1to3bytes(int v, byte[] arr_b, int v1, byte[] arr_b1, int v2) {
        int v3 = this.pos(arr_b[v1]) << 2;
        int v4 = this.pos(arr_b[v1 + 1]);
        arr_b1[v2] = (byte)(v3 | v4 >>> 4 & 3);
        if(v == 1) {
            CodecUtils.sanityCheckLastPos(v4, 15);
            return;
        }
        int v5 = this.pos(arr_b[v1 + 2]);
        arr_b1[v2 + 1] = (byte)(15 & v5 >>> 2 | (v4 & 15) << 4);
        if(v == 2) {
            CodecUtils.sanityCheckLastPos(v5, 3);
            return;
        }
        arr_b1[v2 + 2] = (byte)((v5 & 3) << 6 | this.pos(arr_b[v1 + 3]));
    }

    void decode4bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // com.amazonaws.util.Codec
    public byte[] encode(byte[] arr_b) {
    }

    void encode1byte(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    void encode2bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    void encode3bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    protected int pos(byte b) {
    }
}

