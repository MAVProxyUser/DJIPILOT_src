package org.bouncycastle.crypto.io;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.Mac;

public class MacOutputStream extends OutputStream {
    protected Mac mac;

    public MacOutputStream(Mac mac0) {
    }

    public byte[] getMac() {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
        this.mac.update(arr_b, v, v1);
    }
}

