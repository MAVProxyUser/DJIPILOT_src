package org.bouncycastle.openssl.jcajce;

import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.openssl.PEMKeyPair;

public class JcaPEMKeyConverter {
    private static final Map algorithms;
    private JcaJceHelper helper;

    static {
    }

    private KeyFactory getKeyFactory(AlgorithmIdentifier algorithmIdentifier0) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    public KeyPair getKeyPair(PEMKeyPair pEMKeyPair0) throws PEMException {
        try {
            KeyFactory keyFactory0 = this.getKeyFactory(pEMKeyPair0.getPrivateKeyInfo().getPrivateKeyAlgorithm());
            return new KeyPair(keyFactory0.generatePublic(new X509EncodedKeySpec(pEMKeyPair0.getPublicKeyInfo().getEncoded())), keyFactory0.generatePrivate(new PKCS8EncodedKeySpec(pEMKeyPair0.getPrivateKeyInfo().getEncoded())));
        }
        catch(Exception exception0) {
            throw new PEMException("unable to convert key pair: " + exception0.getMessage(), exception0);
        }
    }

    public PrivateKey getPrivateKey(PrivateKeyInfo privateKeyInfo0) throws PEMException {
        try {
            PKCS8EncodedKeySpec pKCS8EncodedKeySpec0 = new PKCS8EncodedKeySpec(privateKeyInfo0.getEncoded());
            return this.getKeyFactory(privateKeyInfo0.getPrivateKeyAlgorithm()).generatePrivate(pKCS8EncodedKeySpec0);
        }
        catch(Exception exception0) {
            throw new PEMException("unable to convert key pair: " + exception0.getMessage(), exception0);
        }
    }

    public PublicKey getPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws PEMException {
    }

    public JcaPEMKeyConverter setProvider(String s) {
    }

    public JcaPEMKeyConverter setProvider(Provider provider0) {
    }
}

