package org.apache.commons.net.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

public final class FromNetASCIIInputStream extends PushbackInputStream {
    private int __length;
    static final String _lineSeparator;
    static final byte[] _lineSeparatorBytes;
    static final boolean _noConversionRequired;

    static {
    }

    public FromNetASCIIInputStream(InputStream inputStream0) {
    }

    private int __read() throws IOException {
        int v = super.read();
        if(v == 13) {
            int v1 = super.read();
            if(v1 == 10) {
                this.unread(FromNetASCIIInputStream._lineSeparatorBytes);
                v = super.read();
                --this.__length;
                return v;
            }
            if(v1 != -1) {
                this.unread(v1);
            }
            return 13;
        }
        return v;
    }

    @Override
    public int available() throws IOException {
    }

    public static final boolean isConversionRequired() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

