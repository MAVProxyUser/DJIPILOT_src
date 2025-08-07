package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class TBCPadding implements BlockCipherPadding {
    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] arr_b, int v) {
        int v1 = arr_b.length - v;
        int v2 = 0xFF;
        if(v <= 0) {
            if((arr_b[arr_b.length - 1] & 1) != 0) {
                v2 = 0;
            }
        }
        else if((arr_b[v - 1] & 1) != 0) {
            v2 = 0;
        }
        while(v < arr_b.length) {
            arr_b[v] = (byte)v2;
            ++v;
        }
        return v1;
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] arr_b) throws InvalidCipherTextException {
    }
}

