package com.amazonaws.util;

class Base16Codec implements Codec {
    static class LazyHolder {
        private static final byte[] DECODED;

        static {
        }

        static byte[] access$000() {
        }

        private static byte[] decodeTable() {
        }
    }

    private static final int BITS_4;
    private static final int MASK_4BITS;
    private static final int OFFSET_OF_A;
    private static final int OFFSET_OF_a;
    private static final int OFFSET_VALUE;
    private final byte[] alpahbets;

    @Override  // com.amazonaws.util.Codec
    public byte[] decode(byte[] arr_b, int v) {
    }

    @Override  // com.amazonaws.util.Codec
    public byte[] encode(byte[] arr_b) {
    }

    protected int pos(byte b) {
        int v = LazyHolder.access$000()[b];
        if(v > -1) {
            return v;
        }
        throw new IllegalArgumentException("Invalid base 16 character: \'" + ((char)b) + "\'");
    }
}

