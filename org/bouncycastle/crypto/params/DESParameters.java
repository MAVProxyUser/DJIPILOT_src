package org.bouncycastle.crypto.params;

public class DESParameters extends KeyParameter {
    public static final int DES_KEY_LENGTH;
    private static byte[] DES_weak_keys;
    private static final int N_DES_WEAK_KEYS;

    static {
    }

    public DESParameters(byte[] arr_b) {
        super(arr_b);
        if(!DESParameters.isWeakKey(arr_b, 0)) {
            return;
        }
        throw new IllegalArgumentException("attempt to create weak DES key");
    }

    public static boolean isWeakKey(byte[] arr_b, int v) {
    }

    public static void setOddParity(byte[] arr_b) {
    }
}

