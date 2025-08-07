package org.bouncycastle.util.encoders;

public class HexTranslator implements Translator {
    private static final byte[] hexTable;

    static {
    }

    @Override  // org.bouncycastle.util.encoders.Translator
    public int decode(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
        for(int v3 = 0; v3 < v1 / 2; ++v3) {
            int v4 = v3 * 2 + v;
            int v5 = arr_b[v4];
            int v6 = arr_b[v4 + 1];
            arr_b1[v2] = v5 < 97 ? ((byte)(v5 - 0x30 << 4)) : ((byte)(v5 - 87 << 4));
            arr_b1[v2] = v6 < 97 ? ((byte)(arr_b1[v2] + ((byte)(v6 - 0x30)))) : ((byte)(arr_b1[v2] + ((byte)(v6 - 87))));
            ++v2;
        }
        return v1 / 2;
    }

    @Override  // org.bouncycastle.util.encoders.Translator
    public int encode(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // org.bouncycastle.util.encoders.Translator
    public int getDecodedBlockSize() {
    }

    @Override  // org.bouncycastle.util.encoders.Translator
    public int getEncodedBlockSize() {
    }
}

