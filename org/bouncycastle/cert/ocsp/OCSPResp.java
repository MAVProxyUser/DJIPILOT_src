package org.bouncycastle.cert.ocsp;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ocsp.OCSPResponse;

public class OCSPResp {
    public static final int INTERNAL_ERROR;
    public static final int MALFORMED_REQUEST;
    public static final int SIG_REQUIRED;
    public static final int SUCCESSFUL;
    public static final int TRY_LATER;
    public static final int UNAUTHORIZED;
    private OCSPResponse resp;

    public OCSPResp(InputStream inputStream0) throws IOException {
        this(new ASN1InputStream(inputStream0));
    }

    private OCSPResp(ASN1InputStream aSN1InputStream0) throws IOException {
    }

    public OCSPResp(OCSPResponse oCSPResponse0) {
    }

    public OCSPResp(byte[] arr_b) throws IOException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public byte[] getEncoded() throws IOException {
    }

    public Object getResponseObject() throws OCSPException {
    }

    public int getStatus() {
    }

    @Override
    public int hashCode() {
    }

    public OCSPResponse toASN1Structure() {
    }
}

