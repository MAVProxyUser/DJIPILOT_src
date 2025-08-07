package org.bouncycastle.pqc.jcajce.provider;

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

public class BouncyCastlePQCProvider extends Provider implements ConfigurableProvider {
    private static final String[] ALGORITHMS;
    private static final String ALGORITHM_PACKAGE;
    public static final ProviderConfiguration CONFIGURATION;
    public static String PROVIDER_NAME;
    private static String info;
    private static final Map keyInfoConverters;

    static {
    }

    static void access$000(BouncyCastlePQCProvider bouncyCastlePQCProvider0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String s, String s1) {
        if(!this.containsKey(s)) {
            this.put(s, s1);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + s + ") found");
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s1) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAttributes(String s, Map map0) {
        for(Object object0: map0.keySet()) {
            String s1 = s + " " + ((String)object0);
            if(!this.containsKey(s1)) {
                this.put(s1, map0.get(((String)object0)));
                continue;
            }
            throw new IllegalStateException("duplicate provider attribute key (" + s1 + ") found");
        }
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

