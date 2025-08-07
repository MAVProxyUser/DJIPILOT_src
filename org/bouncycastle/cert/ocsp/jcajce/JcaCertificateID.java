package org.bouncycastle.cert.ocsp.jcajce;

import java.math.BigInteger;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.ocsp.CertificateID;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.operator.DigestCalculator;

public class JcaCertificateID extends CertificateID {
    public JcaCertificateID(DigestCalculator digestCalculator0, X509Certificate x509Certificate0, BigInteger bigInteger0) throws OCSPException, CertificateEncodingException {
    }
}

