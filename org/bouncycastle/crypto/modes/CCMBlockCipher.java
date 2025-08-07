package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class CCMBlockCipher implements AEADBlockCipher {
    class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream(CCMBlockCipher cCMBlockCipher0) {
        }

        public byte[] getBuffer() {
        }
    }

    private ExposedByteArrayOutputStream associatedText;
    private int blockSize;
    private BlockCipher cipher;
    private ExposedByteArrayOutputStream data;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private CipherParameters keyParam;
    private byte[] macBlock;
    private int macSize;
    private byte[] nonce;

    public CCMBlockCipher(BlockCipher blockCipher0) {
    }

    private int calculateMac(byte[] arr_b, int v, int v1, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] arr_b, int v) throws IllegalStateException, InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/CCM";
    }

    private int getAssociatedTextLength() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
        byte[] arr_b = new byte[this.macSize];
        System.arraycopy(this.macBlock, 0, arr_b, 0, arr_b.length);
        return arr_b;
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int getOutputSize(int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int getUpdateOutputSize(int v) {
    }

    private boolean hasAssociatedText() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException, IllegalStateException {
        if(arr_b.length >= v + v1) {
            this.data.write(arr_b, v, v1);
            return 0;
        }
        throw new DataLengthException("Input buffer too short");
    }

    public int processPacket(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws IllegalStateException, InvalidCipherTextException, DataLengthException {
    }

    public byte[] processPacket(byte[] arr_b, int v, int v1) throws IllegalStateException, InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void reset() {
    }
}

