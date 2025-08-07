package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;

public class GMac implements Mac {
    private final GCMBlockCipher cipher;
    private final int macSizeBits;

    public GMac(GCMBlockCipher gCMBlockCipher0) {
    }

    public GMac(GCMBlockCipher gCMBlockCipher0, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) throws IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalStateException {
        this.cipher.processAADBytes(arr_b, v, v1);
    }
}

