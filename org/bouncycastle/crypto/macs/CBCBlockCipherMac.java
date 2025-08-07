package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;

public class CBCBlockCipherMac implements Mac {
    private byte[] buf;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] mac;
    private int macSize;
    private BlockCipherPadding padding;

    public CBCBlockCipherMac(BlockCipher blockCipher0) {
    }

    public CBCBlockCipherMac(BlockCipher blockCipher0, int v) {
    }

    public CBCBlockCipherMac(BlockCipher blockCipher0, int v, BlockCipherPadding blockCipherPadding0) {
    }

    public CBCBlockCipherMac(BlockCipher blockCipher0, BlockCipherPadding blockCipherPadding0) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) {
        this.reset();
        this.cipher.init(true, cipherParameters0);
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) {
    }
}

