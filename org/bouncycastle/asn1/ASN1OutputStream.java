package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class ASN1OutputStream {
    class ImplicitOutputStream extends ASN1OutputStream {
        private boolean first;

        public ImplicitOutputStream(OutputStream outputStream0) {
            super(outputStream0);
            this.first = true;
        }

        @Override  // org.bouncycastle.asn1.ASN1OutputStream
        public void write(int v) throws IOException {
            if(this.first) {
                this.first = false;
                return;
            }
            super.write(v);
        }
    }

    private OutputStream os;

    public ASN1OutputStream(OutputStream outputStream0) {
    }

    public void close() throws IOException {
    }

    public void flush() throws IOException {
    }

    ASN1OutputStream getDERSubStream() {
        return new DEROutputStream(this.os);
    }

    ASN1OutputStream getDLSubStream() {
        return new DLOutputStream(this.os);
    }

    void write(int v) throws IOException {
    }

    void write(byte[] arr_b) throws IOException {
    }

    void write(byte[] arr_b, int v, int v1) throws IOException {
    }

    void writeEncoded(int v, int v1, byte[] arr_b) throws IOException {
    }

    void writeEncoded(int v, byte[] arr_b) throws IOException {
        this.write(v);
        this.writeLength(arr_b.length);
        this.write(arr_b);
    }

    void writeImplicitObject(ASN1Primitive aSN1Primitive0) throws IOException {
    }

    void writeLength(int v) throws IOException {
    }

    protected void writeNull() throws IOException {
    }

    public void writeObject(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    void writeTag(int v, int v1) throws IOException {
    }
}

