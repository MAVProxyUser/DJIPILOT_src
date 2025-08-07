package com.vividsolutions.jts.io;

import java.io.IOException;

public class ByteOrderDataInStream {
    private int byteOrder;
    private InStream iFv;
    private byte[] iFw;
    private byte[] iFx;
    private byte[] iFy;

    public ByteOrderDataInStream() {
        this.byteOrder = 1;
        this.iFw = new byte[1];
        this.iFx = new byte[4];
        this.iFy = new byte[8];
        this.iFv = null;
    }

    public ByteOrderDataInStream(InStream inStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InStream inStream0) {
    }

    public byte readByte() throws IOException {
    }

    public double readDouble() throws IOException {
    }

    public int readInt() throws IOException {
    }

    public long readLong() throws IOException {
    }

    public void setOrder(int v) {
    }
}

