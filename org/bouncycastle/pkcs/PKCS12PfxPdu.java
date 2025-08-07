package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.asn1.pkcs.Pfx;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PKCS12PfxPdu {
    private Pfx pfx;

    public PKCS12PfxPdu(Pfx pfx0) {
    }

    public PKCS12PfxPdu(byte[] arr_b) throws IOException {
    }

    public ContentInfo[] getContentInfos() {
    }

    public byte[] getEncoded() throws IOException {
        return this.toASN1Structure().getEncoded();
    }

    public byte[] getEncoded(String s) throws IOException {
        return this.toASN1Structure().getEncoded(s);
    }

    public AlgorithmIdentifier getMacAlgorithmID() {
    }

    public boolean hasMac() {
        return this.pfx.getMacData() != null;
    }

    public boolean isMacValid(PKCS12MacCalculatorBuilderProvider pKCS12MacCalculatorBuilderProvider0, char[] arr_c) throws PKCSException {
    }

    private static Pfx parseBytes(byte[] arr_b) throws IOException {
    }

    public Pfx toASN1Structure() {
    }
}

