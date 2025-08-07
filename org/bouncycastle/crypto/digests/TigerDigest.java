package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;

public class TigerDigest implements ExtendedDigest, Memoable {
    private static final int BYTE_LENGTH;
    private static final int DIGEST_LENGTH;
    private long a;
    private long b;
    private int bOff;
    private byte[] buf;
    private long byteCount;
    private long c;
    private static final long[] t1;
    private static final long[] t2;
    private static final long[] t3;
    private static final long[] t4;
    private long[] x;
    private int xOff;

    static {
    }

    public TigerDigest() {
    }

    public TigerDigest(TigerDigest tigerDigest0) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
        this.finish();
        this.unpackWord(this.a, arr_b, v);
        this.unpackWord(this.b, arr_b, v + 8);
        this.unpackWord(this.c, arr_b, v + 16);
        this.reset();
        return 24;
    }

    private void finish() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 24;
    }

    private void keySchedule() {
        long[] arr_v = this.x;
        arr_v[0] -= arr_v[7] ^ -6510615555426900571L;
        arr_v[1] ^= arr_v[0];
        arr_v[2] += arr_v[1];
        arr_v[3] -= arr_v[2] ^ ~arr_v[1] << 19;
        arr_v[4] ^= arr_v[3];
        arr_v[5] += arr_v[4];
        arr_v[6] -= ~arr_v[4] >>> 23 ^ arr_v[5];
        arr_v[7] ^= arr_v[6];
        arr_v[0] += arr_v[7];
        arr_v[1] -= ~arr_v[7] << 19 ^ arr_v[0];
        arr_v[2] ^= arr_v[1];
        arr_v[3] += arr_v[2];
        arr_v[4] -= arr_v[3] ^ ~arr_v[2] >>> 23;
        arr_v[5] ^= arr_v[4];
        arr_v[6] += arr_v[5];
        arr_v[7] -= arr_v[6] ^ 0x123456789ABCDEFL;
    }

    private void processBlock() {
        long v = this.a;
        long v1 = this.b;
        long v2 = this.c;
        this.roundABC(this.x[0], 5L);
        this.roundBCA(this.x[1], 5L);
        this.roundCAB(this.x[2], 5L);
        this.roundABC(this.x[3], 5L);
        this.roundBCA(this.x[4], 5L);
        this.roundCAB(this.x[5], 5L);
        this.roundABC(this.x[6], 5L);
        this.roundBCA(this.x[7], 5L);
        this.keySchedule();
        this.roundCAB(this.x[0], 7L);
        this.roundABC(this.x[1], 7L);
        this.roundBCA(this.x[2], 7L);
        this.roundCAB(this.x[3], 7L);
        this.roundABC(this.x[4], 7L);
        this.roundBCA(this.x[5], 7L);
        this.roundCAB(this.x[6], 7L);
        this.roundABC(this.x[7], 7L);
        this.keySchedule();
        this.roundBCA(this.x[0], 9L);
        this.roundCAB(this.x[1], 9L);
        this.roundABC(this.x[2], 9L);
        this.roundBCA(this.x[3], 9L);
        this.roundCAB(this.x[4], 9L);
        this.roundABC(this.x[5], 9L);
        this.roundBCA(this.x[6], 9L);
        this.roundCAB(this.x[7], 9L);
        this.a ^= v;
        this.b -= v1;
        this.c += v2;
        this.xOff = 0;
        for(int v3 = 0; true; ++v3) {
            long[] arr_v = this.x;
            if(v3 == arr_v.length) {
                return;
            }
            arr_v[v3] = 0L;
        }
    }

    private void processLength(long v) {
    }

    private void processWord(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
        this.a = 0x123456789ABCDEFL;
        this.b = 0xFEDCBA9876543210L;
        this.c = -1110518062304271993L;
        this.xOff = 0;
        for(int v = 0; true; ++v) {
            long[] arr_v = this.x;
            if(v == arr_v.length) {
                break;
            }
            arr_v[v] = 0L;
        }
        this.bOff = 0;
        for(int v1 = 0; true; ++v1) {
            byte[] arr_b = this.buf;
            if(v1 == arr_b.length) {
                break;
            }
            arr_b[v1] = 0;
        }
        this.byteCount = 0L;
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private void roundABC(long v, long v1) {
    }

    private void roundBCA(long v, long v1) {
        this.a ^= v;
        long v2 = this.a;
        this.b -= TigerDigest.t1[((int)v2) & 0xFF] ^ TigerDigest.t2[((int)(v2 >> 16)) & 0xFF] ^ TigerDigest.t3[((int)(v2 >> 0x20)) & 0xFF] ^ TigerDigest.t4[((int)(v2 >> 0x30)) & 0xFF];
        this.c += TigerDigest.t4[((int)(v2 >> 8)) & 0xFF] ^ TigerDigest.t3[((int)(v2 >> 24)) & 0xFF] ^ TigerDigest.t2[((int)(v2 >> 40)) & 0xFF] ^ TigerDigest.t1[((int)(v2 >> 56)) & 0xFF];
        this.c *= v1;
    }

    private void roundCAB(long v, long v1) {
    }

    public void unpackWord(long v, byte[] arr_b, int v1) {
        arr_b[v1 + 7] = (byte)(((int)(v >> 56)));
        arr_b[v1 + 6] = (byte)(((int)(v >> 0x30)));
        arr_b[v1 + 5] = (byte)(((int)(v >> 40)));
        arr_b[v1 + 4] = (byte)(((int)(v >> 0x20)));
        arr_b[v1 + 3] = (byte)(((int)(v >> 24)));
        arr_b[v1 + 2] = (byte)(((int)(v >> 16)));
        arr_b[v1 + 1] = (byte)(((int)(v >> 8)));
        arr_b[v1] = (byte)(((int)v));
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
        byte[] arr_b = this.buf;
        int v = this.bOff;
        this.bOff = v + 1;
        arr_b[v] = b;
        if(this.bOff == arr_b.length) {
            this.processWord(arr_b, 0);
        }
        ++this.byteCount;
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }
}

