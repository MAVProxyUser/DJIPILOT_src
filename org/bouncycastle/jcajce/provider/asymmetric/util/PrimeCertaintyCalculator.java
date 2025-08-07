package org.bouncycastle.jcajce.provider.asymmetric.util;

public class PrimeCertaintyCalculator {
    public static int getDefaultCertainty(int v) {
        return v > 0x400 ? (v - 1) / 0x400 * 16 + 0x60 : 80;
    }
}

