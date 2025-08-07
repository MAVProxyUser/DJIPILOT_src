package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class BEROctetStringGenerator extends BERGenerator {
    class BufferedBEROctetStream extends OutputStream {
        private byte[] _buf;
        private DEROutputStream _derOut;
        private int _off;

        BufferedBEROctetStream(BEROctetStringGenerator bEROctetStringGenerator0, byte[] arr_b) {
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public void write(int v) throws IOException {
            byte[] arr_b = this._buf;
            int v1 = this._off;
            this._off = v1 + 1;
            arr_b[v1] = (byte)v;
            if(this._off == arr_b.length) {
                DEROctetString.encode(this._derOut, arr_b);
                this._off = 0;
            }
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    public BEROctetStringGenerator(OutputStream outputStream0) throws IOException {
    }

    public BEROctetStringGenerator(OutputStream outputStream0, int v, boolean z) throws IOException {
    }

    public OutputStream getOctetOutputStream() {
    }

    public OutputStream getOctetOutputStream(byte[] arr_b) {
    }
}

