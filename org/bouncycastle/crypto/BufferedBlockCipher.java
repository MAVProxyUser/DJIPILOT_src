package org.bouncycastle.crypto;

public class BufferedBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    protected BlockCipher cipher;
    protected boolean forEncryption;
    protected boolean partialBlockOkay;
    protected boolean pgpCFB;

    protected BufferedBlockCipher() {
    }

    public BufferedBlockCipher(BlockCipher blockCipher0) {
        this.cipher = blockCipher0;
        this.buf = new byte[blockCipher0.getBlockSize()];
        boolean z = false;
        this.bufOff = 0;
        String s = blockCipher0.getAlgorithmName();
        int v = s.indexOf(0x2F) + 1;
        this.pgpCFB = v > 0 && (s.startsWith("PGP", v));
        if(!this.pgpCFB && !(blockCipher0 instanceof StreamCipher)) {
            if(v > 0 && (s.startsWith("OpenPGP", v))) {
                z = true;
            }
            this.partialBlockOkay = z;
            return;
        }
        this.partialBlockOkay = true;
    }

    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        int v1;
        try {
            if(this.bufOff + v > arr_b.length) {
                throw new OutputLengthException("output buffer too short for doFinal()");
            }
            if(this.bufOff == 0) {
                goto label_9;
            }
            if(this.partialBlockOkay) {
                this.cipher.processBlock(this.buf, 0, this.buf, 0);
                v1 = this.bufOff;
                this.bufOff = 0;
                System.arraycopy(this.buf, 0, arr_b, v, v1);
                goto label_10;
            }
            throw new DataLengthException("data not block size aligned");
        }
        catch(Throwable throwable0) {
            this.reset();
            throw throwable0;
        }
    label_9:
        v1 = 0;
    label_10:
        this.reset();
        return v1;
    }

    public int getBlockSize() {
    }

    public int getOutputSize(int v) {
        return v + this.bufOff;
    }

    public BlockCipher getUnderlyingCipher() {
    }

    public int getUpdateOutputSize(int v) {
    }

    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException, IllegalStateException {
    }

    public void reset() {
    }
}

