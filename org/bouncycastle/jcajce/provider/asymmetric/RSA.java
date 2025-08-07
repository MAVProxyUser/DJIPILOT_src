package org.bouncycastle.jcajce.provider.asymmetric;

import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class RSA {
    public static class Mappings extends AsymmetricAlgorithmProvider {
        private void addDigestSignature(ConfigurableProvider configurableProvider0, String s, String s1, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        }

        private void addISO9796Signature(ConfigurableProvider configurableProvider0, String s, String s1) {
        }

        private void addPSSSignature(ConfigurableProvider configurableProvider0, String s, String s1) {
        }

        private void addX931Signature(ConfigurableProvider configurableProvider0, String s, String s1) {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    private static final String PREFIX;
    private static final Map generalRsaAttributes;

    static {
    }

    static Map access$000() {
    }
}

