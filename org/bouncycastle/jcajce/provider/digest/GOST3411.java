package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.digests.GOST3411_2012_512Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class GOST3411 {
    public static class Digest2012_256 extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class Digest2012_512 extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
            Object object0 = (Digest2012_512)super.clone();
            object0.digest = new GOST3411_2012_512Digest(((GOST3411_2012_512Digest)this.digest));
            return object0;
        }
    }

    public static class Digest extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class HashMac2012_256 extends BaseMac {
    }

    public static class HashMac2012_512 extends BaseMac {
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super(new HMac(new GOST3411Digest()));
        }
    }

    public static class KeyGenerator2012_256 extends BaseKeyGenerator {
    }

    public static class KeyGenerator2012_512 extends BaseKeyGenerator {
        public KeyGenerator2012_512() {
            super("HMACGOST3411", 0x200, new CipherKeyGenerator());
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
            Mappings.PREFIX = GOST3411.class.getName();
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
    }

}

