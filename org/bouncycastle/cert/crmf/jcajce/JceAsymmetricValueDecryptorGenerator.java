package org.bouncycastle.cert.crmf.jcajce;

import java.io.InputStream;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.ValueDecryptorGenerator;
import org.bouncycastle.operator.InputDecryptor;

public class JceAsymmetricValueDecryptorGenerator implements ValueDecryptorGenerator {
    private CRMFHelper helper;
    private Provider provider;
    private String providerName;
    private PrivateKey recipientKey;

    public JceAsymmetricValueDecryptorGenerator(PrivateKey privateKey0) {
    }

    private Key extractSecretKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CRMFException {
    }

    @Override  // org.bouncycastle.cert.crmf.ValueDecryptorGenerator
    public InputDecryptor getValueDecryptor(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CRMFException {

        class org.bouncycastle.cert.crmf.jcajce.JceAsymmetricValueDecryptorGenerator.1 implements InputDecryptor {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Cipher val$dataCipher;

            org.bouncycastle.cert.crmf.jcajce.JceAsymmetricValueDecryptorGenerator.1(JceAsymmetricValueDecryptorGenerator jceAsymmetricValueDecryptorGenerator0, AlgorithmIdentifier algorithmIdentifier0, Cipher cipher0) {
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public InputStream getInputStream(InputStream inputStream0) {
            }
        }

    }

    public JceAsymmetricValueDecryptorGenerator setProvider(String s) {
    }

    public JceAsymmetricValueDecryptorGenerator setProvider(Provider provider0) {
    }
}

