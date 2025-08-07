package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.encoders.Base64;

class PEMUtil {
    private final String _footer1;
    private final String _footer2;
    private final String _footer3;
    private final String _header1;
    private final String _header2;
    private final String _header3;

    PEMUtil(String s) {
        this._header1 = "-----BEGIN " + s + "-----";
        this._header2 = "-----BEGIN X509 " + s + "-----";
        this._header3 = "-----BEGIN PKCS7-----";
        this._footer1 = "-----END " + s + "-----";
        this._footer2 = "-----END X509 " + s + "-----";
        this._footer3 = "-----END PKCS7-----";
    }

    private String readLine(InputStream inputStream0) throws IOException {
    }

    ASN1Sequence readPEMObject(InputStream inputStream0) throws IOException {
        StringBuffer stringBuffer0 = new StringBuffer();
        do {
            String s = this.readLine(inputStream0);
        }
        while(s != null && !s.startsWith(this._header1) && !s.startsWith(this._header2) && !s.startsWith(this._header3));
        while(true) {
            String s1 = this.readLine(inputStream0);
            if(s1 == null || (s1.startsWith(this._footer1)) || (s1.startsWith(this._footer2)) || (s1.startsWith(this._footer3))) {
                break;
            }
            stringBuffer0.append(s1);
        }
        if(stringBuffer0.length() != 0) {
            try {
                return ASN1Sequence.getInstance(Base64.decode(stringBuffer0.toString()));
            }
            catch(Exception unused_ex) {
                throw new IOException("malformed PEM data encountered");
            }
        }
        return null;
    }
}

