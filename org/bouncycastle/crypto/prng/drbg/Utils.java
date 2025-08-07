package org.bouncycastle.crypto.prng.drbg;

import java.util.Hashtable;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;

class Utils {
    static final Hashtable maxSecurityStrengths;

    static {
    }

    static int getMaxSecurityStrength(Digest digest0) {
    }

    static int getMaxSecurityStrength(Mac mac0) {
    }

    static byte[] hash_df(Digest digest0, byte[] arr_b, int v) {
        byte[] arr_b1 = new byte[(v + 7) / 8];
        int v1 = digest0.getDigestSize();
        int v2 = arr_b1.length / v1;
        byte[] arr_b2 = new byte[digest0.getDigestSize()];
        int v3 = 0;
        int v5 = 1;
        for(int v4 = 0; v4 <= v2; ++v4) {
            digest0.update(((byte)v5));
            digest0.update(((byte)(v >> 24)));
            digest0.update(((byte)(v >> 16)));
            digest0.update(((byte)(v >> 8)));
            digest0.update(((byte)v));
            digest0.update(arr_b, 0, arr_b.length);
            digest0.doFinal(arr_b2, 0);
            System.arraycopy(arr_b2, 0, arr_b1, arr_b2.length * v4, (arr_b1.length - arr_b2.length * v4 <= arr_b2.length ? arr_b1.length - arr_b2.length * v4 : arr_b2.length));
            ++v5;
        }
        if(v % 8 != 0) {
            int v6 = 8 - v % 8;
            for(int v7 = 0; v3 != arr_b1.length; v7 = v8) {
                int v8 = arr_b1[v3] & 0xFF;
                arr_b1[v3] = (byte)(v7 << 8 - v6 | v8 >>> v6);
                ++v3;
            }
        }
        return arr_b1;
    }

    static boolean isTooLarge(byte[] arr_b, int v) {
    }
}

