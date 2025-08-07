package org.bouncycastle.cert.bc;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.util.SubjectPublicKeyInfoFactory;

public class BcX509v3CertificateBuilder extends X509v3CertificateBuilder {
    public BcX509v3CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name1, AsymmetricKeyParameter asymmetricKeyParameter0) throws IOException {
        super(x500Name0, bigInteger0, date0, date1, x500Name1, SubjectPublicKeyInfoFactory.createSubjectPublicKeyInfo(asymmetricKeyParameter0));
    }

    public BcX509v3CertificateBuilder(X509CertificateHolder x509CertificateHolder0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name0, AsymmetricKeyParameter asymmetricKeyParameter0) throws IOException {
    }
}

