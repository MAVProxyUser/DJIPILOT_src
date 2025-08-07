package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.x509.X509StreamParserSpi;
import org.bouncycastle.x509.util.StreamParsingException;

public class X509CertParser extends X509StreamParserSpi {
    private static final PEMUtil PEM_PARSER;
    private InputStream currentStream;
    private ASN1Set sData;
    private int sDataObjectCount;

    static {
        X509CertParser.PEM_PARSER = new PEMUtil("CERTIFICATE");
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
        Collection collection0 = new ArrayList();
        while(true) {
            Certificate certificate0 = (Certificate)this.engineRead();
            if(certificate0 == null) {
                return collection0;
            }
            ((List)collection0).add(certificate0);
        }
        return collection0;
    }

    private Certificate getCertificate() throws CertificateParsingException {
    }

    private Certificate readDERCertificate(InputStream inputStream0) throws IOException, CertificateParsingException {
    }

    private Certificate readPEMCertificate(InputStream inputStream0) throws IOException, CertificateParsingException {
        ASN1Sequence aSN1Sequence0 = X509CertParser.PEM_PARSER.readPEMObject(inputStream0);
        return aSN1Sequence0 != null ? new X509CertificateObject(org.bouncycastle.asn1.x509.Certificate.getInstance(aSN1Sequence0)) : null;
    }
}

