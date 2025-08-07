package com.drew.lang;

import com.drew.metadata.StringValue;
import java.io.IOException;
import java.nio.charset.Charset;

public abstract class SequentialReader {
    private boolean hqD;

    public int CH() throws IOException {
    }

    public short CI() throws IOException {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwww(byte[] arg1, int arg2, int arg3) throws IOException;

    public StringValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Charset charset0) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Charset charset0) throws IOException {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, charset0).toString();
    }

    public StringValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Charset charset0) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Charset charset0) throws IOException {
    }

    public abstract boolean Xx(long arg1) throws IOException;

    public abstract int available();

    public boolean ccT() {
    }

    public byte ccU() throws IOException {
    }

    public short ccV() throws IOException {
    }

    public long ccW() throws IOException {
    }

    public int ccX() throws IOException {
    }

    public long ccY() throws IOException {
    }

    public float ccZ() throws IOException {
    }

    public float cda() throws IOException {
        return Float.intBitsToFloat(this.ccX());
    }

    public double cdb() throws IOException {
    }

    public abstract byte getByte() throws IOException;

    public abstract byte[] getBytes(int arg1) throws IOException;

    public abstract long getPosition() throws IOException;

    public String getString(int v) throws IOException {
    }

    public String getString(int v, String s) throws IOException {
    }

    public void na(boolean z) {
    }

    public abstract void skip(long arg1) throws IOException;

    public byte[] zy(int v) throws IOException {
    }
}

