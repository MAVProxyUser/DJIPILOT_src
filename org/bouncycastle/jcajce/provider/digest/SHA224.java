package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA224 {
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
            configurableProvider0.addAlgorithm("MessageDigest.SHA-224", Mappings.PREFIX + "$Digest");
            configurableProvider0.addAlgorithm("Alg.Alias.MessageDigest.SHA224", "SHA-224");
            configurableProvider0.addAlgorithm("Alg.Alias.MessageDigest." + NISTObjectIdentifiers.id_sha224, "SHA-224");
            configurableProvider0.addAlgorithm("Mac.PBEWITHHMACSHA224", Mappings.PREFIX + "$HashMac");
            this.addHMACAlgorithm(configurableProvider0, "SHA224", Mappings.PREFIX + "$HashMac", Mappings.PREFIX + "$KeyGenerator");
            this.addHMACAlias(configurableProvider0, "SHA224", PKCSObjectIdentifiers.id_hmacWithSHA224);
        }
    }

}

