package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class PKCS7Padding implements BlockCipherPadding {
    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] arr_b) throws InvalidCipherTextException {
        int v = arr_b[arr_b.length - 1] & 0xFF;
        int v1 = (v <= arr_b.length ? 0 : 1) | (v == 0 ? 1 : 0);
        for(int v2 = 0; v2 < arr_b.length; ++v2) {
            v1 |= (arr_b.length - v2 > v ? 0 : 1) & (arr_b[v2] == ((byte)v) ? 0 : 1);
        }
        if(v1 == 0) {
            return v;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }
}

