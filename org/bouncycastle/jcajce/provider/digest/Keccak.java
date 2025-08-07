package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.KeccakDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Keccak {
    public static class Digest224 extends DigestKeccak {
    }

    public static class Digest256 extends DigestKeccak {
        public Digest256() {
            super(0x100);
        }
    }

    public static class Digest288 extends DigestKeccak {
    }

    public static class Digest384 extends DigestKeccak {
        public Digest384() {
            super(0x180);
        }
    }

    public static class Digest512 extends DigestKeccak {
        public Digest512() {
            super(0x200);
        }
    }

    public static class DigestKeccak extends BCMessageDigest implements Cloneable {
        public DigestKeccak(int v) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class HashMac224 extends BaseMac {
    }

    public static class HashMac256 extends BaseMac {
    }

    public static class HashMac288 extends BaseMac {
    }

    public static class HashMac384 extends BaseMac {
    }

    public static class HashMac512 extends BaseMac {
        public HashMac512() {
            super(new HMac(new KeccakDigest(0x200)));
        }
    }

    public static class KeyGenerator224 extends BaseKeyGenerator {
    }

    public static class KeyGenerator256 extends BaseKeyGenerator {
    }

    public static class KeyGenerator288 extends BaseKeyGenerator {
    }

    public static class KeyGenerator384 extends BaseKeyGenerator {
    }

    public static class KeyGenerator512 extends BaseKeyGenerator {
        public KeyGenerator512() {
            super("HMACKECCAK512", 0x200, new CipherKeyGenerator());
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

