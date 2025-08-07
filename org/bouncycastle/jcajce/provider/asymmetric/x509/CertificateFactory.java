package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.CertificateParsingException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class CertificateFactory extends CertificateFactorySpi {
    class ExCertificateException extends CertificateException {
        private Throwable cause;

        public ExCertificateException(CertificateFactory certificateFactory0, String s, Throwable throwable0) {
        }

        public ExCertificateException(CertificateFactory certificateFactory0, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
        }
    }

    private static final PEMUtil PEM_CERT_PARSER;
    private static final PEMUtil PEM_CRL_PARSER;
    private static final PEMUtil PEM_PKCS7_PARSER;
    private final JcaJceHelper bcHelper;
    private InputStream currentCrlStream;
    private InputStream currentStream;
    private ASN1Set sCrlData;
    private int sCrlDataObjectCount;
    private ASN1Set sData;
    private int sDataObjectCount;

    static {
    }

    protected CRL createCRL(CertificateList certificateList0) throws CRLException {
    }

    @Override
    public CRL engineGenerateCRL(InputStream inputStream0) throws CRLException {
    }

    @Override
    public Collection engineGenerateCRLs(InputStream inputStream0) throws CRLException {
    }

    @Override
    public CertPath engineGenerateCertPath(InputStream inputStream0) throws CertificateException {
    }

    @Override
    public CertPath engineGenerateCertPath(InputStream inputStream0, String s) throws CertificateException {
    }

    @Override
    public CertPath engineGenerateCertPath(List list0) throws CertificateException {
    }

    @Override
    public Certificate engineGenerateCertificate(InputStream inputStream0) throws CertificateException {
    }

    @Override
    public Collection engineGenerateCertificates(InputStream inputStream0) throws CertificateException {
    }

    @Override
    public Iterator engineGetCertPathEncodings() {
    }

    private CRL getCRL() throws CRLException {
        if(this.sCrlData != null && this.sCrlDataObjectCount < this.sCrlData.size()) {
            int v = this.sCrlDataObjectCount;
            this.sCrlDataObjectCount = v + 1;
            return this.createCRL(CertificateList.getInstance(this.sCrlData.getObjectAt(v)));
        }
        return null;
    }

    private CRL getCRL(ASN1Sequence aSN1Sequence0) throws CRLException {
    }

    private Certificate getCertificate() throws CertificateParsingException {
    }

    private Certificate getCertificate(ASN1Sequence aSN1Sequence0) throws CertificateParsingException {
    }

    private CRL readDERCRL(ASN1InputStream aSN1InputStream0) throws IOException, CRLException {
    }

    private Certificate readDERCertificate(ASN1InputStream aSN1InputStream0) throws IOException, CertificateParsingException {
        return this.getCertificate(ASN1Sequence.getInstance(aSN1InputStream0.readObject()));
    }

    private CRL readPEMCRL(InputStream inputStream0) throws IOException, CRLException {
        return this.getCRL(CertificateFactory.PEM_CRL_PARSER.readPEMObject(inputStream0));
    }

    private Certificate readPEMCertificate(InputStream inputStream0) throws IOException, CertificateParsingException {
        return this.getCertificate(CertificateFactory.PEM_CERT_PARSER.readPEMObject(inputStream0));
    }
}

