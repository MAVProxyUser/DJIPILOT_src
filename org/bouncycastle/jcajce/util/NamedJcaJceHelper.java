package org.bouncycastle.jcajce.util;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;

public class NamedJcaJceHelper implements JcaJceHelper {
    protected final String providerName;

    public NamedJcaJceHelper(String s) {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public AlgorithmParameterGenerator createAlgorithmParameterGenerator(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public AlgorithmParameters createAlgorithmParameters(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
        return AlgorithmParameters.getInstance(s, this.providerName);
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public CertificateFactory createCertificateFactory(String s) throws CertificateException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public Cipher createCipher(String s) throws NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public MessageDigest createDigest(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public KeyAgreement createKeyAgreement(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public KeyFactory createKeyFactory(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public KeyGenerator createKeyGenerator(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
        return KeyGenerator.getInstance(s, this.providerName);
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public KeyPairGenerator createKeyPairGenerator(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public Mac createMac(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public SecretKeyFactory createSecretKeyFactory(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public SecureRandom createSecureRandom(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // org.bouncycastle.jcajce.util.JcaJceHelper
    public Signature createSignature(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }
}

