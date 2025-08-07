package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Pack;

public class Poly1305 implements Mac {
    private static final int BLOCK_SIZE;
    private final BlockCipher cipher;
    private final byte[] currentBlock;
    private int currentBlockOffset;
    private int h0;
    private int h1;
    private int h2;
    private int h3;
    private int h4;
    private int k0;
    private int k1;
    private int k2;
    private int k3;
    private int r0;
    private int r1;
    private int r2;
    private int r3;
    private int r4;
    private int s1;
    private int s2;
    private int s3;
    private int s4;
    private final byte[] singleByte;

    public Poly1305() {
    }

    public Poly1305(BlockCipher blockCipher0) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
        if(v + 16 <= arr_b.length) {
            if(this.currentBlockOffset > 0) {
                this.processBlock();
            }
            this.h1 += this.h0 >>> 26;
            this.h0 &= 0x3FFFFFF;
            this.h2 += this.h1 >>> 26;
            this.h1 &= 0x3FFFFFF;
            this.h3 += this.h2 >>> 26;
            this.h2 &= 0x3FFFFFF;
            this.h4 += this.h3 >>> 26;
            this.h3 &= 0x3FFFFFF;
            this.h0 += (this.h4 >>> 26) * 5;
            this.h4 &= 0x3FFFFFF;
            this.h1 += this.h0 >>> 26;
            this.h0 &= 0x3FFFFFF;
            int v1 = (this.h0 + 5 >>> 26) + this.h1;
            int v2 = (v1 >>> 26) + this.h2;
            int v3 = (v2 >>> 26) + this.h3;
            int v4 = (v3 >>> 26) + this.h4 - 0x4000000;
            int v5 = (v4 >>> 0x1F) - 1;
            this.h0 = this.h0 & ~v5 | this.h0 + 5 & 0x3FFFFFF & v5;
            this.h1 = this.h1 & ~v5 | v1 & 0x3FFFFFF & v5;
            this.h2 = this.h2 & ~v5 | v2 & 0x3FFFFFF & v5;
            this.h3 = 0x3FFFFFF & v3 & v5 | this.h3 & ~v5;
            this.h4 = this.h4 & ~v5 | v4 & v5;
            long v6 = (((long)(this.h0 | this.h1 << 26)) & 0xFFFFFFFFL) + (((long)this.k0) & 0xFFFFFFFFL);
            long v7 = (((long)(this.h1 >>> 6 | this.h2 << 20)) & 0xFFFFFFFFL) + (((long)this.k1) & 0xFFFFFFFFL);
            long v8 = (((long)(this.h2 >>> 12 | this.h3 << 14)) & 0xFFFFFFFFL) + (((long)this.k2) & 0xFFFFFFFFL);
            long v9 = (((long)(this.h3 >>> 18 | this.h4 << 8)) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)this.k3));
            Pack.intToLittleEndian(((int)v6), arr_b, v);
            long v10 = v7 + (v6 >>> 0x20);
            Pack.intToLittleEndian(((int)v10), arr_b, v + 4);
            long v11 = v8 + (v10 >>> 0x20);
            Pack.intToLittleEndian(((int)v11), arr_b, v + 8);
            Pack.intToLittleEndian(((int)(v9 + (v11 >>> 0x20))), arr_b, v + 12);
            this.reset();
            return 16;
        }
        throw new DataLengthException("Output buffer is too short.");
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
        byte[] arr_b;
        if(this.cipher == null) {
            arr_b = null;
        }
        else {
            if((cipherParameters0 instanceof ParametersWithIV)) {
                arr_b = ((ParametersWithIV)cipherParameters0).getIV();
                cipherParameters0 = ((ParametersWithIV)cipherParameters0).getParameters();
                goto label_7;
            }
            throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
        }
    label_7:
        if((cipherParameters0 instanceof KeyParameter)) {
            this.setKey(((KeyParameter)cipherParameters0).getKey(), arr_b);
            this.reset();
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a key.");
    }

    private static final long mul32x32_64(int v, int v1) {
    }

    private void processBlock() {
        int v = this.currentBlockOffset;
        if(v < 16) {
            this.currentBlock[v] = 1;
            for(int v1 = v + 1; v1 < 16; ++v1) {
                this.currentBlock[v1] = 0;
            }
        }
        long v2 = ((long)Pack.littleEndianToInt(this.currentBlock, 0)) & 0xFFFFFFFFL;
        long v3 = ((long)Pack.littleEndianToInt(this.currentBlock, 4)) & 0xFFFFFFFFL;
        long v4 = ((long)Pack.littleEndianToInt(this.currentBlock, 8)) & 0xFFFFFFFFL;
        long v5 = 0xFFFFFFFFL & ((long)Pack.littleEndianToInt(this.currentBlock, 12));
        this.h0 = (int)(((long)this.h0) + (v2 & 0x3FFFFFFL));
        this.h1 = (int)(((long)this.h1) + ((v3 << 0x20 | v2) >>> 26 & 0x3FFFFFFL));
        this.h2 = (int)(((long)this.h2) + ((v3 | v4 << 0x20) >>> 20 & 0x3FFFFFFL));
        this.h3 = (int)(((long)this.h3) + ((v5 << 0x20 | v4) >>> 14 & 0x3FFFFFFL));
        this.h4 = (int)(((long)this.h4) + (v5 >>> 8));
        if(this.currentBlockOffset == 16) {
            this.h4 += 0x1000000;
        }
        long v6 = Poly1305.mul32x32_64(this.h0, this.r0) + Poly1305.mul32x32_64(this.h1, this.s4) + Poly1305.mul32x32_64(this.h2, this.s3) + Poly1305.mul32x32_64(this.h3, this.s2) + Poly1305.mul32x32_64(this.h4, this.s1);
        long v7 = Poly1305.mul32x32_64(this.h0, this.r1) + Poly1305.mul32x32_64(this.h1, this.r0) + Poly1305.mul32x32_64(this.h2, this.s4) + Poly1305.mul32x32_64(this.h3, this.s3) + Poly1305.mul32x32_64(this.h4, this.s2);
        long v8 = Poly1305.mul32x32_64(this.h0, this.r2) + Poly1305.mul32x32_64(this.h1, this.r1) + Poly1305.mul32x32_64(this.h2, this.r0) + Poly1305.mul32x32_64(this.h3, this.s4) + Poly1305.mul32x32_64(this.h4, this.s3);
        long v9 = Poly1305.mul32x32_64(this.h0, this.r3) + Poly1305.mul32x32_64(this.h1, this.r2) + Poly1305.mul32x32_64(this.h2, this.r1) + Poly1305.mul32x32_64(this.h3, this.r0) + Poly1305.mul32x32_64(this.h4, this.s4);
        long v10 = Poly1305.mul32x32_64(this.h0, this.r4) + Poly1305.mul32x32_64(this.h1, this.r3) + Poly1305.mul32x32_64(this.h2, this.r2) + Poly1305.mul32x32_64(this.h3, this.r1) + Poly1305.mul32x32_64(this.h4, this.r0);
        this.h0 = ((int)v6) & 0x3FFFFFF;
        long v11 = v7 + (v6 >>> 26);
        this.h1 = ((int)v11) & 0x3FFFFFF;
        long v12 = v8 + (v11 >>> 26);
        this.h2 = ((int)v12) & 0x3FFFFFF;
        long v13 = v9 + (v12 >>> 26);
        this.h3 = ((int)v13) & 0x3FFFFFF;
        long v14 = v10 + (v13 >>> 26);
        this.h4 = ((int)v14) & 0x3FFFFFF;
        this.h0 += ((int)(v14 >>> 26)) * 5;
        this.h1 += this.h0 >>> 26;
        this.h0 &= 0x3FFFFFF;
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    private void setKey(byte[] arr_b, byte[] arr_b1) {
        if(arr_b.length == 0x20) {
            if(this.cipher != null && (arr_b1 == null || arr_b1.length != 16)) {
                throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
            }
            int v = 0;
            int v1 = Pack.littleEndianToInt(arr_b, 0);
            int v2 = Pack.littleEndianToInt(arr_b, 4);
            int v3 = Pack.littleEndianToInt(arr_b, 8);
            int v4 = Pack.littleEndianToInt(arr_b, 12);
            this.r0 = 0x3FFFFFF & v1;
            this.r1 = (v1 >>> 26 | v2 << 6) & 0x3FFFF03;
            this.r2 = (v2 >>> 20 | v3 << 12) & 0x3FFC0FF;
            this.r3 = (v3 >>> 14 | v4 << 18) & 0x3F03FFF;
            this.r4 = v4 >>> 8 & 0xFFFFF;
            this.s1 = this.r1 * 5;
            this.s2 = this.r2 * 5;
            this.s3 = this.r3 * 5;
            this.s4 = this.r4 * 5;
            BlockCipher blockCipher0 = this.cipher;
            if(blockCipher0 == null) {
                v = 16;
            }
            else {
                byte[] arr_b2 = new byte[16];
                blockCipher0.init(true, new KeyParameter(arr_b, 16, 16));
                this.cipher.processBlock(arr_b1, 0, arr_b2, 0);
                arr_b = arr_b2;
            }
            this.k0 = Pack.littleEndianToInt(arr_b, v);
            this.k1 = Pack.littleEndianToInt(arr_b, v + 4);
            this.k2 = Pack.littleEndianToInt(arr_b, v + 8);
            this.k3 = Pack.littleEndianToInt(arr_b, v + 12);
            return;
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) throws IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalStateException {
    }
}

