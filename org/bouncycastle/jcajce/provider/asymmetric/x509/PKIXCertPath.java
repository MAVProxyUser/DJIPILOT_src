package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.InputStream;
import java.security.cert.CertPath;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final JcaJceHelper helper;

    static {
    }

    PKIXCertPath(InputStream inputStream0, String s) throws CertificateException {
    }

    PKIXCertPath(List list0) {
    }

    @Override
    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    @Override
    public byte[] getEncoded() throws CertificateEncodingException {
    }

    @Override
    public byte[] getEncoded(String s) throws CertificateEncodingException {
    }

    @Override
    public Iterator getEncodings() {
        return PKIXCertPath.certPathEncodings.iterator();
    }

    private List sortCerts(List list0) {
    }

    private ASN1Primitive toASN1Object(X509Certificate x509Certificate0) throws CertificateEncodingException {
    }

    private byte[] toDEREncoded(ASN1Encodable aSN1Encodable0) throws CertificateEncodingException {
    }
}

