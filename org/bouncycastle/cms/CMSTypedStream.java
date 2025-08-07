package org.bouncycastle.cms;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class CMSTypedStream {
    static class FullReaderStream extends FilterInputStream {
        FullReaderStream(InputStream inputStream0) {
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private static final int BUF_SIZ;
    protected InputStream _in;
    private final ASN1ObjectIdentifier _oid;

    public CMSTypedStream(InputStream inputStream0) {
    }

    public CMSTypedStream(String s, InputStream inputStream0) {
        this(new ASN1ObjectIdentifier(s), inputStream0, 0x8000);
    }

    public CMSTypedStream(String s, InputStream inputStream0, int v) {
    }

    protected CMSTypedStream(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public CMSTypedStream(ASN1ObjectIdentifier aSN1ObjectIdentifier0, InputStream inputStream0) {
    }

    public CMSTypedStream(ASN1ObjectIdentifier aSN1ObjectIdentifier0, InputStream inputStream0, int v) {
    }

    public void drain() throws IOException {
    }

    public InputStream getContentStream() {
    }

    public ASN1ObjectIdentifier getContentType() {
    }
}

