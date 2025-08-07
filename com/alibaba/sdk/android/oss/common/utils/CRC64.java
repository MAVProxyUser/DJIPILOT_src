package com.alibaba.sdk.android.oss.common.utils;

import java.util.zip.Checksum;

public class CRC64 implements Checksum {
    private static final long bnh;
    private static final long[][] bni;
    private static final int bnj;
    private long value;

    static {
        CRC64.bni = new long[8][0x100];
        for(int v = 0; v < 0x100; ++v) {
            long v1 = (long)v;
            for(int v2 = 0; v2 < 8; ++v2) {
                v1 = (v1 & 1L) == 1L ? v1 >>> 1 ^ 0xC96C5795D7870F42L : v1 >>> 1;
            }
            CRC64.bni[0][v] = v1;
        }
        for(int v3 = 0; v3 < 0x100; ++v3) {
            long v4 = CRC64.bni[0][v3];
            for(int v5 = 1; v5 < 8; ++v5) {
                v4 = v4 >>> 8 ^ CRC64.bni[0][((int)(0xFFL & v4))];
                CRC64.bni[v5][v3] = v4;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    @Override
    public long getValue() {
    }

    @Override
    public void reset() {
        this.value = 0L;
    }

    @Override
    public void update(int v) {
    }

    @Override
    public void update(byte[] arr_b, int v, int v1) {
        this.value = ~this.value;
        int v2 = v;
        int v3;
        for(v3 = v1; v3 >= 8; v3 += -8) {
            this.value = CRC64.bni[6][((int)(((long)(arr_b[v2 + 1] & 0xFF)) ^ this.value >>> 8 & 0xFFL))] ^ CRC64.bni[7][((int)(this.value & 0xFFL ^ ((long)(arr_b[v2] & 0xFF))))] ^ CRC64.bni[5][((int)(this.value >>> 16 & 0xFFL ^ ((long)(arr_b[v2 + 2] & 0xFF))))] ^ CRC64.bni[4][((int)(this.value >>> 24 & 0xFFL ^ ((long)(arr_b[v2 + 3] & 0xFF))))] ^ CRC64.bni[3][((int)(this.value >>> 0x20 & 0xFFL ^ ((long)(arr_b[v2 + 4] & 0xFF))))] ^ CRC64.bni[2][((int)(this.value >>> 40 & 0xFFL ^ ((long)(arr_b[v2 + 5] & 0xFF))))] ^ CRC64.bni[1][((int)(0xFFL & this.value >>> 0x30 ^ ((long)(arr_b[v2 + 6] & 0xFF))))] ^ CRC64.bni[0][((int)(this.value >>> 56 ^ ((long)(arr_b[v2 + 7] & 0xFF))))];
            v2 += 8;
        }
        while(v3 > 0) {
            this.value = this.value >>> 8 ^ CRC64.bni[0][((int)((((long)arr_b[v2]) ^ this.value) & 0xFFL))];
            ++v2;
            --v3;
        }
        this.value = ~this.value;
    }
}

