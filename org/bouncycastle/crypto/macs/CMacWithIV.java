package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class CMacWithIV extends CMac {
    public CMacWithIV(BlockCipher blockCipher0) {
    }

    public CMacWithIV(BlockCipher blockCipher0, int v) {
    }

    @Override  // org.bouncycastle.crypto.macs.CMac
    void validate(CipherParameters cipherParameters0) {
    }
}

