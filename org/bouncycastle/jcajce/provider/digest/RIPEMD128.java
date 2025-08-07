package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RIPEMD128 {
    public static class Digest extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class HashMac extends BaseMac {
    }

    public static class KeyGenerator extends BaseKeyGenerator {
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("MessageDigest.RIPEMD128", Mappings.PREFIX + "$Digest");
            configurableProvider0.addAlgorithm("Alg.Alias.MessageDigest." + TeleTrusTObjectIdentifiers.ripemd128, "RIPEMD128");
            this.addHMACAlgorithm(configurableProvider0, "RIPEMD128", Mappings.PREFIX + "$HashMac", Mappings.PREFIX + "$KeyGenerator");
        }
    }

}

