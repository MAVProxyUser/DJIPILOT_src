package com.amazonaws.util;

abstract class AbstractBase32Codec implements Codec {
    private static final int BITS_3;
    private static final int BITS_4;
    private static final int BITS_5;
    private static final int BIT_MULTIPLIER;
    private static final int MASK_2BITS;
    private static final int MASK_3BITS;
    private static final int MASK_4BITS;
    private static final int MASK_5BITS;
    private static final byte PAD;
    private final byte[] alpahbets;

    protected AbstractBase32Codec(byte[] arr_b) {
        this.alpahbets = arr_b;
    }

    @Override  // com.amazonaws.util.Codec
    public final byte[] decode(byte[] arr_b, int v) {
    }

    private final void decode1to4bytes(int v, byte[] arr_b, int v1, byte[] arr_b1, int v2) {
        int v3 = this.pos(arr_b[v1]) << 3;
        int v4 = this.pos(arr_b[v1 + 1]);
        arr_b1[v2] = (byte)(v3 | v4 >>> 2 & 7);
        if(v == 1) {
            CodecUtils.sanityCheckLastPos(v4, 3);
            return;
        }
        int v5 = (v4 & 3) << 6 | this.pos(arr_b[v1 + 2]) << 1;
        int v6 = this.pos(arr_b[v1 + 3]);
        arr_b1[v2 + 1] = (byte)(v5 | v6 >>> 4 & 1);
        if(v == 2) {
            CodecUtils.sanityCheckLastPos(v6, 15);
            return;
        }
        int v7 = this.pos(arr_b[v1 + 4]);
        arr_b1[v2 + 2] = (byte)(15 & v7 >>> 1 | (v6 & 15) << 4);
        if(v == 3) {
            CodecUtils.sanityCheckLastPos(v7, 1);
            return;
        }
        int v8 = (v7 & 1) << 7 | this.pos(arr_b[v1 + 5]) << 2;
        int v9 = this.pos(arr_b[v1 + 6]);
        arr_b1[v2 + 3] = (byte)(v8 | v9 >>> 3 & 3);
        CodecUtils.sanityCheckLastPos(v9, 7);
    }

    private final void decode5bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // com.amazonaws.util.Codec
    public final byte[] encode(byte[] arr_b) {
    }

    private final void encode1byte(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private final void encode2bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private final void encode3bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private final void encode4bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private final void encode5bytes(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    protected abstract int pos(byte arg1);
}

