package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.util.Collection;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.x509.X509StreamParserSpi;
import org.bouncycastle.x509.util.StreamParsingException;

public class X509CRLParser extends X509StreamParserSpi {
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
    }

    @Override  // org.bouncycastle.x509.X509StreamParserSpi
    public Collection engineReadAll() throws StreamParsingException {
    }

    private CRL getCRL() throws CRLException {
    }

    private CRL readDERCRL(InputStream inputStream0) throws IOException, CRLException {
    }

    private CRL readPEMCRL(InputStream inputStream0) throws IOException, CRLException {
    }
}

