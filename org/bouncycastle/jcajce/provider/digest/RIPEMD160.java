package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class RIPEMD160 {
    public static class Digest extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
            Object object0 = (Digest)super.clone();
            object0.digest = new RIPEMD160Digest(((RIPEMD160Digest)this.digest));
            return object0;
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
            configurableProvider0.addAlgorithm("MessageDigest.RIPEMD160", Mappings.PREFIX + "$Digest");
            configurableProvider0.addAlgorithm("Alg.Alias.MessageDigest." + TeleTrusTObjectIdentifiers.ripemd160, "RIPEMD160");
            this.addHMACAlgorithm(configurableProvider0, "RIPEMD160", Mappings.PREFIX + "$HashMac", Mappings.PREFIX + "$KeyGenerator");
            this.addHMACAlias(configurableProvider0, "RIPEMD160", IANAObjectIdentifiers.hmacRIPEMD160);
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHHMACRIPEMD160", Mappings.PREFIX + "$PBEWithHmacKeyFactory");
            configurableProvider0.addAlgorithm("Mac.PBEWITHHMACRIPEMD160", Mappings.PREFIX + "$PBEWithHmac");
        }
    }

    public static class PBEWithHmac extends BaseMac {
    }

    public static class PBEWithHmacKeyFactory extends PBESecretKeyFactory {
    }

}

