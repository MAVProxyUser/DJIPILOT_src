package org.bouncycastle.crypto.modes;

import java.util.Vector;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.util.Arrays;

public class OCBBlockCipher implements AEADBlockCipher {
    private static final int BLOCK_SIZE;
    private byte[] Checksum;
    private byte[] KtopInput;
    private Vector L;
    private byte[] L_Asterisk;
    private byte[] L_Dollar;
    private byte[] OffsetHASH;
    private byte[] OffsetMAIN;
    private byte[] OffsetMAIN_0;
    private byte[] Stretch;
    private byte[] Sum;
    private boolean forEncryption;
    private byte[] hashBlock;
    private long hashBlockCount;
    private int hashBlockPos;
    private BlockCipher hashCipher;
    private byte[] initialAssociatedText;
    private byte[] macBlock;
    private int macSize;
    private byte[] mainBlock;
    private long mainBlockCount;
    private int mainBlockPos;
    private BlockCipher mainCipher;

    public OCBBlockCipher(BlockCipher blockCipher0, BlockCipher blockCipher1) {
    }

    protected static byte[] OCB_double(byte[] arr_b) {
    }

    protected static void OCB_extend(byte[] arr_b, int v) {
    }

    protected static int OCB_ntz(long v) {
        if(v == 0L) {
            return 0x40;
        }
        int v1 = 0;
        while((1L & v) == 0L) {
            ++v1;
            v >>>= 1;
        }
        return v1;
    }

    protected void clear(byte[] arr_b) {
        if(arr_b != null) {
            Arrays.fill(arr_b, 0);
        }
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] arr_b, int v) throws IllegalStateException, InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
    }

    protected byte[] getLSub(int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int getOutputSize(int v) {
        int v1 = v + this.mainBlockPos;
        if(this.forEncryption) {
            return v1 + this.macSize;
        }
        return v1 >= this.macSize ? v1 - this.macSize : 0;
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

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
        if(arr_b.length >= v + v1) {
            int v4 = 0;
            for(int v3 = 0; v3 < v1; ++v3) {
                byte[] arr_b2 = this.mainBlock;
                int v5 = this.mainBlockPos;
                arr_b2[v5] = arr_b[v + v3];
                this.mainBlockPos = v5 + 1;
                if(v5 + 1 == arr_b2.length) {
                    this.processMainBlock(arr_b1, v2 + v4);
                    v4 += 16;
                }
            }
            return v4;
        }
        throw new DataLengthException("Input buffer too short");
    }

    protected void processHashBlock() {
    }

    protected void processMainBlock(byte[] arr_b, int v) {
        if(arr_b.length >= v + 16) {
            if(this.forEncryption) {
                OCBBlockCipher.xor(this.Checksum, this.mainBlock);
                this.mainBlockPos = 0;
            }
            long v1 = this.mainBlockCount + 1L;
            this.mainBlockCount = v1;
            OCBBlockCipher.xor(this.OffsetMAIN, this.getLSub(OCBBlockCipher.OCB_ntz(v1)));
            OCBBlockCipher.xor(this.mainBlock, this.OffsetMAIN);
            this.mainCipher.processBlock(this.mainBlock, 0, this.mainBlock, 0);
            OCBBlockCipher.xor(this.mainBlock, this.OffsetMAIN);
            System.arraycopy(this.mainBlock, 0, arr_b, v, 16);
            if(!this.forEncryption) {
                OCBBlockCipher.xor(this.Checksum, this.mainBlock);
                System.arraycopy(this.mainBlock, 16, this.mainBlock, 0, this.macSize);
                this.mainBlockPos = this.macSize;
            }
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    protected int processNonce(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.modes.AEADBlockCipher
    public void reset() {
    }

    protected void reset(boolean z) {
    }

    protected static int shiftLeft(byte[] arr_b, byte[] arr_b1) {
    }

    protected void updateHASH(byte[] arr_b) {
    }

    protected static void xor(byte[] arr_b, byte[] arr_b1) {
    }
}

