package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.util.Arrays;

public class EAXBlockCipher implements AEADBlockCipher {
    private byte[] associatedTextMac;
    private int blockSize;
    private byte[] bufBlock;
    private int bufOff;
    private static final byte cTAG;
    private SICBlockCipher cipher;
    private boolean cipherInitialized;
    private boolean forEncryption;
    private static final byte hTAG;
    private byte[] initialAssociatedText;
    private Mac mac;
    private byte[] macBlock;
    private int macSize;
    private static final byte nTAG;
    private byte[] nonceMac;

    public EAXBlockCipher(BlockCipher blockCipher0) {
    }

    private void calculateMac() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] arr_b, int v) throws IllegalStateException, InvalidCipherTextException {
        this.initCipher();
        int v1 = this.bufOff;
        byte[] arr_b1 = this.bufBlock;
        byte[] arr_b2 = new byte[arr_b1.length];
        this.bufOff = 0;
        if(this.forEncryption) {
            int v2 = v + v1;
            if(arr_b.length >= this.macSize + v2) {
                this.cipher.processBlock(arr_b1, 0, arr_b2, 0);
                System.arraycopy(arr_b2, 0, arr_b, v, v1);
                this.mac.update(arr_b2, 0, v1);
                this.calculateMac();
                System.arraycopy(this.macBlock, 0, arr_b, v2, this.macSize);
                this.reset(false);
                return v1 + this.macSize;
            }
            throw new OutputLengthException("Output buffer too short");
        }
        int v3 = this.macSize;
        if(v1 >= v3) {
            if(arr_b.length >= v + v1 - v3) {
                if(v1 > v3) {
                    this.mac.update(arr_b1, 0, v1 - v3);
                    this.cipher.processBlock(this.bufBlock, 0, arr_b2, 0);
                    System.arraycopy(arr_b2, 0, arr_b, v, v1 - this.macSize);
                }
                this.calculateMac();
                if(this.verifyMac(this.bufBlock, v1 - this.macSize)) {
                    this.reset(false);
                    return v1 - this.macSize;
                }
                throw new InvalidCipherTextException("mac check in EAX failed");
            }
            throw new OutputLengthException("Output buffer too short");
        }
        throw new InvalidCipherTextException("data too short");
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
    }

    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int getOutputSize(int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.cipher.getUnderlyingCipher();
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int getUpdateOutputSize(int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void initCipher() {
        if(this.cipherInitialized) {
            return;
        }
        this.cipherInitialized = true;
        this.mac.doFinal(this.associatedTextMac, 0);
        int v = this.blockSize;
        byte[] arr_b = new byte[v];
        arr_b[v - 1] = 2;
        this.mac.update(arr_b, 0, v);
    }

    private int process(byte b, byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b) {
        if(!this.cipherInitialized) {
            this.mac.update(b);
            return;
        }
        throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    private void reset(boolean z) {
        this.cipher.reset();
        this.mac.reset();
        this.bufOff = 0;
        Arrays.fill(this.bufBlock, 0);
        if(z) {
            Arrays.fill(this.macBlock, 0);
        }
        int v = this.blockSize;
        byte[] arr_b = new byte[v];
        arr_b[v - 1] = 1;
        this.mac.update(arr_b, 0, v);
        this.cipherInitialized = false;
        byte[] arr_b1 = this.initialAssociatedText;
        if(arr_b1 != null) {
            this.processAADBytes(arr_b1, 0, arr_b1.length);
        }
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void reset() {
    }

    private boolean verifyMac(byte[] arr_b, int v) {
    }
}

