package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.KeyTransRecipientInfoGenerator;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyWrapper;
import org.bouncycastle.operator.jcajce.JceKTSKeyWrapper;

public class JceKTSKeyTransRecipientInfoGenerator extends KeyTransRecipientInfoGenerator {
    private static final byte[] ANONYMOUS_SENDER;

    static {
    }

    public JceKTSKeyTransRecipientInfoGenerator(X509Certificate x509Certificate0, String s, int v) throws CertificateEncodingException {
    }

    private JceKTSKeyTransRecipientInfoGenerator(X509Certificate x509Certificate0, IssuerAndSerialNumber issuerAndSerialNumber0, String s, int v) throws CertificateEncodingException {
    }

    public JceKTSKeyTransRecipientInfoGenerator(X509Certificate x509Certificate0, AlgorithmIdentifier algorithmIdentifier0) throws CertificateEncodingException {
    }

    public JceKTSKeyTransRecipientInfoGenerator(byte[] arr_b, PublicKey publicKey0, String s, int v) {
        byte[] arr_b1 = JceKTSKeyTransRecipientInfoGenerator.getEncodedSubKeyId(arr_b);
        super(arr_b, new JceKTSKeyWrapper(publicKey0, s, v, JceKTSKeyTransRecipientInfoGenerator.ANONYMOUS_SENDER, arr_b1));
    }

    public JceKTSKeyTransRecipientInfoGenerator(byte[] arr_b, AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) {
        super(arr_b, new JceAsymmetricKeyWrapper(algorithmIdentifier0, publicKey0));
    }

    private static byte[] getEncodedRecipID(IssuerAndSerialNumber issuerAndSerialNumber0) throws CertificateEncodingException {

        final class org.bouncycastle.cms.jcajce.JceKTSKeyTransRecipientInfoGenerator.1 extends CertificateEncodingException {
            final IOException val$e;

            org.bouncycastle.cms.jcajce.JceKTSKeyTransRecipientInfoGenerator.1(String s, IOException iOException0) {
            }

            @Override
            public Throwable getCause() {
            }
        }

    }

    private static byte[] getEncodedSubKeyId(byte[] arr_b) {

        final class org.bouncycastle.cms.jcajce.JceKTSKeyTransRecipientInfoGenerator.2 extends IllegalArgumentException {
            final IOException val$e;

            org.bouncycastle.cms.jcajce.JceKTSKeyTransRecipientInfoGenerator.2(String s, IOException iOException0) {
            }

            @Override
            public Throwable getCause() {
            }
        }

    }

    public JceKTSKeyTransRecipientInfoGenerator setProvider(String s) {
        ((JceKTSKeyWrapper)this.wrapper).setProvider(s);
        return this;
    }

    public JceKTSKeyTransRecipientInfoGenerator setProvider(Provider provider0) {
        ((JceKTSKeyWrapper)this.wrapper).setProvider(provider0);
        return this;
    }
}

