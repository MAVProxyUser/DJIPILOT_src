package org.bouncycastle.crypto;

public class BufferedAsymmetricBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    private final AsymmetricBlockCipher cipher;

    public BufferedAsymmetricBlockCipher(AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    public byte[] doFinal() throws InvalidCipherTextException {
    }

    public int getBufferPosition() {
    }

    public int getInputBlockSize() {
    }

    public int getOutputBlockSize() {
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
    }

    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    public void processByte(byte b) {
    }

    public void processBytes(byte[] arr_b, int v, int v1) {
    }

    public void reset() {
    }
}

