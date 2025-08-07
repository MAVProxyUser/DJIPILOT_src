package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Sequence;

public class PEMUtil {
    private final String _footer1;
    private final String _footer2;
    private final String _header1;
    private final String _header2;

    PEMUtil(String s) {
        this._header1 = "-----BEGIN " + s + "-----";
        this._header2 = "-----BEGIN X509 " + s + "-----";
        this._footer1 = "-----END " + s + "-----";
        this._footer2 = "-----END X509 " + s + "-----";
    }

    private String readLine(InputStream inputStream0) throws IOException {
    }

    ASN1Sequence readPEMObject(InputStream inputStream0) throws IOException {
    }
}

