package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.util.Pack;

public class SipHash implements Mac {
    protected final int c;
    protected final int d;
    protected long k0;
    protected long k1;
    protected long m;
    protected long v0;
    protected long v1;
    protected long v2;
    protected long v3;
    protected int wordCount;
    protected int wordPos;

    public SipHash() {
    }

    public SipHash(int v, int v1) {
    }

    protected void applySipRounds(int v) {
        long v1 = this.v0;
        long v2 = this.v1;
        long v3 = this.v2;
        long v4 = this.v3;
        for(int v5 = 0; v5 < v; ++v5) {
            long v6 = v1 + v2;
            long v7 = v3 + v4;
            long v8 = SipHash.rotateLeft(v2, 13) ^ v6;
            long v9 = SipHash.rotateLeft(v4, 16) ^ v7;
            long v10 = v7 + v8;
            v1 = SipHash.rotateLeft(v6, 0x20) + v9;
            v2 = SipHash.rotateLeft(v8, 17) ^ v10;
            v4 = SipHash.rotateLeft(v9, 21) ^ v1;
            v3 = SipHash.rotateLeft(v10, 0x20);
        }
        this.v0 = v1;
        this.v1 = v2;
        this.v2 = v3;
        this.v3 = v4;
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    public long doFinal() throws DataLengthException, IllegalStateException {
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

    protected void processMessageWord() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
        this.v0 = 0x736F6D6570736575L ^ this.k0;
        this.v1 = 0x646F72616E646F6DL ^ this.k1;
        this.v2 = this.k0 ^ 0x6C7967656E657261L;
        this.v3 = 8387220255154660723L ^ this.k1;
        this.m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
    }

    protected static long rotateLeft(long v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) throws IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalStateException {
        int v2 = this.wordPos;
        int v3 = 0;
        if(v2 == 0) {
            while(v3 < (v1 & -8)) {
                this.m = Pack.littleEndianToLong(arr_b, v + v3);
                this.processMessageWord();
                v3 += 8;
            }
            while(v3 < v1) {
                this.m >>>= 8;
                this.m |= (((long)arr_b[v + v3]) & 0xFFL) << 56;
                ++v3;
            }
            this.wordPos = v1 - (v1 & -8);
            return;
        }
        int v4;
        for(v4 = 0; v4 < (v1 & -8); v4 += 8) {
            long v5 = Pack.littleEndianToLong(arr_b, v + v4);
            this.m = this.m >>> -(v2 << 3) | v5 << (v2 << 3);
            this.processMessageWord();
            this.m = v5;
        }
        while(v4 < v1) {
            this.m >>>= 8;
            this.m |= (((long)arr_b[v + v4]) & 0xFFL) << 56;
            int v6 = this.wordPos + 1;
            this.wordPos = v6;
            if(v6 == 8) {
                this.processMessageWord();
                this.wordPos = 0;
            }
            ++v4;
        }
    }
}

