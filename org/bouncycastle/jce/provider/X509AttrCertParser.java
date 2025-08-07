package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509StreamParserSpi;
import org.bouncycastle.x509.util.StreamParsingException;

public class X509AttrCertParser extends X509StreamParserSpi {
    private static final PEMUtil PEM_PARSER;
    private InputStream currentStream;
    private ASN1Set sData;
    private int sDataObjectCount;

    static {
    }

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public void engineInit(InputStream inputStream0) {
    }

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public Object engineRead() throws StreamParsingException {
        try {
            if(this.sData != null) {
                if(this.sDataObjectCount != this.sData.size()) {
                    return this.getCertificate();
                }
                this.sData = null;
                this.sDataObjectCount = 0;
                return null;
            }
            this.currentStream.mark(10);
            int v = this.currentStream.read();
            if(v == -1) {
                return null;
            }
            if(v != 0x30) {
                this.currentStream.reset();
                return this.readPEMCertificate(this.currentStream);
            }
            this.currentStream.reset();
            return this.readDERCertificate(this.currentStream);
        }
        catch(Exception exception0) {
            throw new StreamParsingException(exception0.toString(), exception0);
        }
    }

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public Collection engineReadAll() throws StreamParsingException {
    }

    private X509AttributeCertificate getCertificate() throws IOException {
    }

    private X509AttributeCertificate readDERCertificate(InputStream inputStream0) throws IOException {
    }

    private X509AttributeCertificate readPEMCertificate(InputStream inputStream0) throws IOException {
    }
}

