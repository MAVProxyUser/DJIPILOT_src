package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;

public class ByteQueue {
    private static final int DEFAULT_CAPACITY;
    private int available;
    private byte[] databuf;
    private boolean readOnlyBuf;
    private int skipped;

    public ByteQueue() {
    }

    public ByteQueue(int v) {
    }

    public ByteQueue(byte[] arr_b, int v, int v1) {
    }

    public void addData(byte[] arr_b, int v, int v1) {
    }

    public int available() {
        return this.available;
    }

    public void copyTo(OutputStream outputStream0, int v) throws IOException {
    }

    public static int nextTwoPow(int v) {
    }

    public void read(byte[] arr_b, int v, int v1, int v2) {
    }

    public ByteArrayInputStream readFrom(int v) {
        int v1 = this.available;
        if(v <= v1) {
            int v2 = this.skipped;
            this.available = v1 - v;
            this.skipped = v2 + v;
            return new ByteArrayInputStream(this.databuf, v2, v);
        }
        throw new IllegalStateException("Cannot read " + v + " bytes, only got " + this.available);
    }

    public void removeData(int v) {
    }

    public void removeData(byte[] arr_b, int v, int v1, int v2) {
        this.read(arr_b, v, v1, v2);
        this.removeData(v2 + v1);
    }

    public byte[] removeData(int v, int v1) {
        byte[] arr_b = new byte[v];
        this.removeData(arr_b, 0, v, v1);
        return arr_b;
    }

    public void shrink() {
        int v = this.available;
        if(v == 0) {
            this.databuf = TlsUtils.EMPTY_BYTES;
            this.skipped = 0;
            return;
        }
        int v1 = ByteQueue.nextTwoPow(v);
        byte[] arr_b = this.databuf;
        if(v1 < arr_b.length) {
            byte[] arr_b1 = new byte[v1];
            System.arraycopy(arr_b, this.skipped, arr_b1, 0, this.available);
            this.databuf = arr_b1;
            this.skipped = 0;
            return;
        }
    }
}

