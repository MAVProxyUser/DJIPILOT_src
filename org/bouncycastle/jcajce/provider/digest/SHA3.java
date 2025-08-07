package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA3 {
    public static class Digest224 extends DigestSHA3 {
    }

    public static class Digest256 extends DigestSHA3 {
    }

    public static class Digest384 extends DigestSHA3 {
    }

    public static class Digest512 extends DigestSHA3 {
    }

    public static class DigestSHA3 extends BCMessageDigest implements Cloneable {
        public DigestSHA3(int v) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class HashMac224 extends HashMacSHA3 {
    }

    public static class HashMac256 extends HashMacSHA3 {
    }

    public static class HashMac384 extends HashMacSHA3 {
    }

    public static class HashMac512 extends HashMacSHA3 {
    }

    public static class HashMacSHA3 extends BaseMac {
        public HashMacSHA3(int v) {
        }
    }

    public static class KeyGenerator224 extends KeyGeneratorSHA3 {
    }

    public static class KeyGenerator256 extends KeyGeneratorSHA3 {
    }

    public static class KeyGenerator384 extends KeyGeneratorSHA3 {
        public KeyGenerator384() {
            super(0x180);
        }
    }

    public static class KeyGenerator512 extends KeyGeneratorSHA3 {
    }

    public static class KeyGeneratorSHA3 extends BaseKeyGenerator {
        public KeyGeneratorSHA3(int v) {
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

}

