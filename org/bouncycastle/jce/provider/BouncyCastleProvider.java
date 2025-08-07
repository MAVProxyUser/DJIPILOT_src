package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;

public final class BouncyCastleProvider extends Provider implements ConfigurableProvider {
    private static final String[] ASYMMETRIC_CIPHERS;
    private static final String[] ASYMMETRIC_GENERIC;
    private static final String ASYMMETRIC_PACKAGE;
    public static final ProviderConfiguration CONFIGURATION;
    private static final String[] DIGESTS;
    private static final String DIGEST_PACKAGE;
    private static final String[] KEYSTORES;
    private static final String KEYSTORE_PACKAGE;
    public static final String PROVIDER_NAME;
    private static final String[] SECURE_RANDOMS;
    private static final String SECURE_RANDOM_PACKAGE;
    private static final String[] SYMMETRIC_CIPHERS;
    private static final String[] SYMMETRIC_GENERIC;
    private static final String[] SYMMETRIC_MACS;
    private static final String SYMMETRIC_PACKAGE;
    private static String info;
    private static final Map keyInfoConverters;

    static {
    }

    static void access$000(BouncyCastleProvider bouncyCastleProvider0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String s, String s1) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s1) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAttributes(String s, Map map0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addKeyInfoConverter(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter0) {
    }

    private static AsymmetricKeyInfoConverter getAsymmetricKeyInfoConverter(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static PrivateKey getPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    public static PublicKey getPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws IOException {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public boolean hasAlgorithm(String s, String s1) {
        return (this.containsKey(s + "." + s1)) || (this.containsKey("Alg.Alias." + s + "." + s1));
    }

    private void loadAlgorithms(String s, String[] arr_s) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void setParameter(String s, Object object0) {
    }

    private void setup() {
    }
}

