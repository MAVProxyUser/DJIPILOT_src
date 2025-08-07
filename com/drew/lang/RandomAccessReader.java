package com.drew.lang;

import com.drew.metadata.StringValue;
import java.io.IOException;
import java.nio.charset.Charset;

public abstract class RandomAccessReader {
    private boolean hqD;

    public StringValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Charset charset0) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Charset charset0) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Charset charset0) throws IOException {
    }

    public StringValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Charset charset0) throws IOException {
    }

    protected abstract void aH(int arg1, int arg2) throws IOException;

    protected abstract boolean aI(int arg1, int arg2) throws IOException;

    public abstract byte[] aJ(int arg1, int arg2) throws IOException;

    public byte[] aK(int v, int v1) throws IOException {
    }

    public boolean ccT() {
    }

    public int ee(int v) throws IOException {
    }

    public short ef(int v) throws IOException {
    }

    public abstract byte getByte(int arg1) throws IOException;

    public abstract long getLength() throws IOException;

    public void na(boolean z) {
        this.hqD = z;
    }

    public abstract int zm(int arg1);

    public boolean zo(int v) throws IOException {
        this.aH(v / 8, 1);
        return (this.getByte(v / 8) >> v % 8 & 1) == 1;
    }

    public short zp(int v) throws IOException {
    }

    public byte zq(int v) throws IOException {
    }

    public int zr(int v) throws IOException {
    }

    public int zs(int v) throws IOException {
    }

    public long zt(int v) throws IOException {
    }

    public long zu(int v) throws IOException {
    }

    public float zv(int v) throws IOException {
        int v1;
        float f;
        this.aH(v, 4);
        if(this.hqD) {
            f = (float)((this.getByte(v) & 0xFF) << 8 | this.getByte(v + 1) & 0xFF);
            v1 = (this.getByte(v + 2) & 0xFF) << 8;
            return (float)(((double)f) + ((double)(this.getByte(v + 3) & 0xFF | v1)) / 65536.0);
        }
        f = (float)((this.getByte(v + 3) & 0xFF) << 8 | this.getByte(v + 2) & 0xFF);
        v1 = (this.getByte(v + 1) & 0xFF) << 8;
        return (float)(((double)f) + ((double)(this.getByte(v) & 0xFF | v1)) / 65536.0);
    }

    public float zw(int v) throws IOException {
    }

    public double zx(int v) throws IOException {
        return Double.longBitsToDouble(this.zu(v));
    }
}

