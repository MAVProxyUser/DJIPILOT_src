package org.bouncycastle.crypto.params;

public class DESedeParameters extends DESParameters {
    public static final int DES_EDE_KEY_LENGTH;

    public DESedeParameters(byte[] arr_b) {
    }

    public static boolean isReal2Key(byte[] arr_b, int v) {
    }

    public static boolean isReal3Key(byte[] arr_b, int v) {
    }

    public static boolean isRealEDEKey(byte[] arr_b, int v) {
        return arr_b.length == 16 ? DESedeParameters.isReal2Key(arr_b, v) : DESedeParameters.isReal3Key(arr_b, v);
    }

    @Override  // org.bouncycastle.crypto.params.DESParameters
    public static boolean isWeakKey(byte[] arr_b, int v) {
        return DESedeParameters.isWeakKey(arr_b, v, arr_b.length - v);
    }

    public static boolean isWeakKey(byte[] arr_b, int v, int v1) {
    }
}

