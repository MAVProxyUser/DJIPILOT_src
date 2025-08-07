package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;

public class CMac implements Mac {
    private byte[] Lu;
    private byte[] Lu2;
    private byte[] ZEROES;
    private byte[] buf;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] mac;
    private int macSize;
    private byte[] poly;

    public CMac(BlockCipher blockCipher0) {
    }

    public CMac(BlockCipher blockCipher0, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) {
    }

    private byte[] doubleLu(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName();
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
        return this.macSize;
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) {
        this.validate(cipherParameters0);
        this.cipher.init(true, cipherParameters0);
        byte[] arr_b = this.ZEROES;
        byte[] arr_b1 = new byte[arr_b.length];
        this.cipher.processBlock(arr_b, 0, arr_b1, 0);
        this.Lu = this.doubleLu(arr_b1);
        this.Lu2 = this.doubleLu(this.Lu);
        this.reset();
    }

    private static byte[] lookupPoly(int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    private static int shiftLeft(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) {
    }

    void validate(CipherParameters cipherParameters0) {
        if(cipherParameters0 != null && !(cipherParameters0 instanceof KeyParameter)) {
            throw new IllegalArgumentException("CMac mode only permits key to be set.");
        }
    }
}

