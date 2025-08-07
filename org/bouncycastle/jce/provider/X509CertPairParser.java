package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bouncycastle.x509.X509CertificatePair;
import org.bouncycastle.x509.X509StreamParserSpi;
import org.bouncycastle.x509.util.StreamParsingException;

public class X509CertPairParser extends X509StreamParserSpi {
    private InputStream currentStream;

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public void engineInit(InputStream inputStream0) {
    }

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public Object engineRead() throws StreamParsingException {
    }

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public Collection engineReadAll() throws StreamParsingException {
        Collection collection0 = new ArrayList();
        while(true) {
            X509CertificatePair x509CertificatePair0 = (X509CertificatePair)this.engineRead();
            if(x509CertificatePair0 == null) {
                return collection0;
            }
            ((List)collection0).add(x509CertificatePair0);
        }
        return collection0;
    }

    private X509CertificatePair readDERCrossCertificatePair(InputStream inputStream0) throws IOException, CertificateParsingException {
    }
}

