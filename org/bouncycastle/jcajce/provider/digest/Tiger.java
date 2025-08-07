package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class Tiger {
    public static class Digest extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class HashMac extends BaseMac {
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACTIGER", 0xC0, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("MessageDigest.TIGER", Mappings.PREFIX + "$Digest");
            configurableProvider0.addAlgorithm("MessageDigest.Tiger", Mappings.PREFIX + "$Digest");
            this.addHMACAlgorithm(configurableProvider0, "TIGER", Mappings.PREFIX + "$HashMac", Mappings.PREFIX + "$KeyGenerator");
            this.addHMACAlias(configurableProvider0, "TIGER", IANAObjectIdentifiers.hmacTIGER);
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHHMACTIGER", Mappings.PREFIX + "$PBEWithMacKeyFactory");
        }
    }

    public static class PBEWithHashMac extends BaseMac {
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
    }

    public static class TigerHmac extends BaseMac {
    }

}

