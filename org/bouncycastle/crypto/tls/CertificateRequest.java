package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class CertificateRequest {
    protected Vector certificateAuthorities;
    protected short[] certificateTypes;
    protected Vector supportedSignatureAlgorithms;

    public CertificateRequest(short[] arr_v, Vector vector0, Vector vector1) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public Vector getCertificateAuthorities() {
    }

    public short[] getCertificateTypes() {
    }

    public Vector getSupportedSignatureAlgorithms() {
    }

    public static CertificateRequest parse(TlsContext tlsContext0, InputStream inputStream0) throws IOException {
    }
}

