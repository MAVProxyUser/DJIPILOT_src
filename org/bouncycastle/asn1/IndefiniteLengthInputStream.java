package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

class IndefiniteLengthInputStream extends LimitedInputStream {
    private int _b1;
    private int _b2;
    private boolean _eofOn00;
    private boolean _eofReached;

    IndefiniteLengthInputStream(InputStream inputStream0, int v) throws IOException {
        super(inputStream0, v);
        this._eofReached = false;
        this._eofOn00 = true;
        this._b1 = inputStream0.read();
        this._b2 = inputStream0.read();
        if(this._b2 >= 0) {
            this.checkForEof();
            return;
        }
        throw new EOFException();
    }

    private boolean checkForEof() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    void setEofOn00(boolean z) {
    }
}

