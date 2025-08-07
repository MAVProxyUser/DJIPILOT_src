package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA512tDigest;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA512 {
    public static class Digest extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class DigestT224 extends DigestT {
    }

    public static class DigestT256 extends DigestT {
    }

    public static class DigestT extends BCMessageDigest implements Cloneable {
        public DigestT(int v) {
            super(new SHA512tDigest(v));
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class HashMac extends BaseMac {
    }

    public static class HashMacT224 extends BaseMac {
    }

    public static class HashMacT256 extends BaseMac {
    }

    public static class KeyGenerator extends BaseKeyGenerator {
    }

    public static class KeyGeneratorT224 extends BaseKeyGenerator {
    }

    public static class KeyGeneratorT256 extends BaseKeyGenerator {
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class OldSHA512 extends BaseMac {
    }

}

