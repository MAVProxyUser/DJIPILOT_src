package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.modes.gcm.GCMExponentiator;
import org.bouncycastle.crypto.modes.gcm.GCMMultiplier;
import org.bouncycastle.crypto.modes.gcm.GCMUtil;
import org.bouncycastle.crypto.modes.gcm.Tables1kGCMExponentiator;
import org.bouncycastle.crypto.modes.gcm.Tables8kGCMMultiplier;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

public class GCMBlockCipher implements AEADBlockCipher {
    private static final int BLOCK_SIZE;
    private byte[] H;
    private byte[] J0;
    private byte[] S;
    private byte[] S_at;
    private byte[] S_atPre;
    private byte[] atBlock;
    private int atBlockPos;
    private long atLength;
    private long atLengthPre;
    private int blocksRemaining;
    private byte[] bufBlock;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] counter;
    private GCMExponentiator exp;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private boolean initialised;
    private byte[] lastKey;
    private byte[] macBlock;
    private int macSize;
    private GCMMultiplier multiplier;
    private byte[] nonce;
    private long totalLength;

    public GCMBlockCipher(BlockCipher blockCipher0) {
    }

    public GCMBlockCipher(BlockCipher blockCipher0, GCMMultiplier gCMMultiplier0) {
        if(blockCipher0.getBlockSize() == 16) {
            if(gCMMultiplier0 == null) {
                gCMMultiplier0 = new Tables8kGCMMultiplier();
            }
            this.cipher = blockCipher0;
            this.multiplier = gCMMultiplier0;
            return;
        }
        throw new IllegalArgumentException("cipher required with a block size of 16.");
    }

    private void checkStatus() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] arr_b, int v) throws IllegalStateException, InvalidCipherTextException {
        this.checkStatus();
        if(this.totalLength == 0L) {
            this.initCipher();
        }
        int v1 = this.bufOff;
        if(this.forEncryption) {
            if(arr_b.length >= v + v1 + this.macSize) {
                goto label_11;
            }
            throw new OutputLengthException("Output buffer too short");
        }
        int v2 = this.macSize;
        if(v1 >= v2) {
            v1 -= v2;
            if(arr_b.length >= v + v1) {
            label_11:
                if(v1 > 0) {
                    this.gCTRPartial(this.bufBlock, 0, v1, arr_b, v);
                }
                int v3 = this.atBlockPos;
                this.atLength += (long)v3;
                if(this.atLength > this.atLengthPre) {
                    if(v3 > 0) {
                        this.gHASHPartial(this.S_at, this.atBlock, 0, v3);
                    }
                    if(this.atLengthPre > 0L) {
                        GCMUtil.xor(this.S_at, this.S_atPre);
                    }
                    long v4 = this.totalLength * 8L + 0x7FL >>> 7;
                    byte[] arr_b1 = new byte[16];
                    if(this.exp == null) {
                        this.exp = new Tables1kGCMExponentiator();
                        this.exp.init(this.H);
                    }
                    this.exp.exponentiateX(v4, arr_b1);
                    GCMUtil.multiply(this.S_at, arr_b1);
                    GCMUtil.xor(this.S, this.S_at);
                }
                byte[] arr_b2 = new byte[16];
                Pack.longToBigEndian(this.atLength * 8L, arr_b2, 0);
                Pack.longToBigEndian(this.totalLength * 8L, arr_b2, 8);
                this.gHASHBlock(this.S, arr_b2);
                byte[] arr_b3 = new byte[16];
                this.cipher.processBlock(this.J0, 0, arr_b3, 0);
                GCMUtil.xor(arr_b3, this.S);
                int v5 = this.macSize;
                this.macBlock = new byte[v5];
                System.arraycopy(arr_b3, 0, this.macBlock, 0, v5);
                if(this.forEncryption) {
                    System.arraycopy(this.macBlock, 0, arr_b, v + this.bufOff, this.macSize);
                    v1 += this.macSize;
                    this.reset(false);
                    return v1;
                }
                int v6 = this.macSize;
                byte[] arr_b4 = new byte[v6];
                System.arraycopy(this.bufBlock, v1, arr_b4, 0, v6);
                if(Arrays.constantTimeAreEqual(this.macBlock, arr_b4)) {
                    this.reset(false);
                    return v1;
                }
                throw new InvalidCipherTextException("mac check in GCM failed");
            }
            throw new OutputLengthException("Output buffer too short");
        }
        throw new InvalidCipherTextException("data too short");
    }

    private void gCTRBlock(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private void gCTRPartial(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    private void gHASH(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private void gHASHBlock(byte[] arr_b, byte[] arr_b1) {
    }

    private void gHASHPartial(byte[] arr_b, byte[] arr_b1, int v, int v1) {
        GCMUtil.xor(arr_b, arr_b1, v, v1);
        this.multiplier.multiplyH(arr_b);
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
    }

    private byte[] getNextCounterBlock() {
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

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void initCipher() {
    }

    private void outputBlock(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException {
        this.checkStatus();
        byte[] arr_b1 = this.bufBlock;
        int v1 = this.bufOff;
        arr_b1[v1] = b;
        this.bufOff = v1 + 1;
        if(v1 + 1 == arr_b1.length) {
            this.outputBlock(arr_b, v);
            return 16;
        }
        return 0;
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    private void reset(boolean z) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void reset() {
    }
}

