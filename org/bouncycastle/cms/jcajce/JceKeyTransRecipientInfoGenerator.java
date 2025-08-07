package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.cms.KeyTransRecipientInfoGenerator;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyWrapper;

public class JceKeyTransRecipientInfoGenerator extends KeyTransRecipientInfoGenerator {
    public JceKeyTransRecipientInfoGenerator(X509Certificate x509Certificate0) throws CertificateEncodingException {
        super(new IssuerAndSerialNumber(new JcaX509CertificateHolder(x509Certificate0).toASN1Structure()), new JceAsymmetricKeyWrapper(x509Certificate0));
    }

    public JceKeyTransRecipientInfoGenerator(X509Certificate x509Certificate0, AlgorithmIdentifier algorithmIdentifier0) throws CertificateEncodingException {
    }

    public JceKeyTransRecipientInfoGenerator(byte[] arr_b, PublicKey publicKey0) {
    }

    public JceKeyTransRecipientInfoGenerator(byte[] arr_b, AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) {
    }

    public JceKeyTransRecipientInfoGenerator setAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    public JceKeyTransRecipientInfoGenerator setProvider(String s) {
    }

    public JceKeyTransRecipientInfoGenerator setProvider(Provider provider0) {
    }
}

