package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class ISO7816d4Padding implements BlockCipherPadding {
    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "ISO7816-4";
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] arr_b) throws InvalidCipherTextException {
    }
}

