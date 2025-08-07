package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.SkeinDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein {
    public static class DigestSkein1024 extends BCMessageDigest implements Cloneable {
        public DigestSkein1024(int v) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class DigestSkein256 extends BCMessageDigest implements Cloneable {
        public DigestSkein256(int v) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class DigestSkein512 extends BCMessageDigest implements Cloneable {
        public DigestSkein512(int v) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class Digest_1024_1024 extends DigestSkein1024 {
    }

    public static class Digest_1024_384 extends DigestSkein1024 {
        public Digest_1024_384() {
            super(0x180);
        }
    }

    public static class Digest_1024_512 extends DigestSkein1024 {
    }

    public static class Digest_256_128 extends DigestSkein256 {
    }

    public static class Digest_256_160 extends DigestSkein256 {
    }

    public static class Digest_256_224 extends DigestSkein256 {
        public Digest_256_224() {
            super(0xE0);
        }
    }

    public static class Digest_256_256 extends DigestSkein256 {
    }

    public static class Digest_512_128 extends DigestSkein512 {
    }

    public static class Digest_512_160 extends DigestSkein512 {
    }

    public static class Digest_512_224 extends DigestSkein512 {
    }

    public static class Digest_512_256 extends DigestSkein512 {
    }

    public static class Digest_512_384 extends DigestSkein512 {
    }

    public static class Digest_512_512 extends DigestSkein512 {
    }

    public static class HMacKeyGenerator_1024_1024 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_1024_384 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_1024_512 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_256_128 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_256_160 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_256_224 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_256_256 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_512_128 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_512_160 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_512_224 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_512_256 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_512_384 extends BaseKeyGenerator {
    }

    public static class HMacKeyGenerator_512_512 extends BaseKeyGenerator {
    }

    public static class HashMac_1024_1024 extends BaseMac {
        public HashMac_1024_1024() {
            super(new HMac(new SkeinDigest(0x400, 0x400)));
        }
    }

    public static class HashMac_1024_384 extends BaseMac {
    }

    public static class HashMac_1024_512 extends BaseMac {
    }

    public static class HashMac_256_128 extends BaseMac {
    }

    public static class HashMac_256_160 extends BaseMac {
    }

    public static class HashMac_256_224 extends BaseMac {
    }

    public static class HashMac_256_256 extends BaseMac {
    }

    public static class HashMac_512_128 extends BaseMac {
    }

    public static class HashMac_512_160 extends BaseMac {
        public HashMac_512_160() {
            super(new HMac(new SkeinDigest(0x200, 0xA0)));
        }
    }

    public static class HashMac_512_224 extends BaseMac {
    }

    public static class HashMac_512_256 extends BaseMac {
    }

    public static class HashMac_512_384 extends BaseMac {
    }

    public static class HashMac_512_512 extends BaseMac {
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        private void addSkeinMacAlgorithm(ConfigurableProvider configurableProvider0, int v, int v1) {
            String s = "Skein-MAC-" + v + "-" + v1;
            configurableProvider0.addAlgorithm("Mac." + s, Mappings.PREFIX + "$SkeinMac_" + v + "_" + v1);
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.Skein-MAC" + v + "/" + v1, s);
            configurableProvider0.addAlgorithm("KeyGenerator." + s, Mappings.PREFIX + "$SkeinMacKeyGenerator_" + v + "_" + v1);
            configurableProvider0.addAlgorithm("Alg.Alias.KeyGenerator.Skein-MAC" + v + "/" + v1, s);
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("MessageDigest.Skein-256-128", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_256_128");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-256-160", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_256_160");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-256-224", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_256_224");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-256-256", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_256_256");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-512-128", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_512_128");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-512-160", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_512_160");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-512-224", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_512_224");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-512-256", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_512_256");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-512-384", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_512_384");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-512-512", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_512_512");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-1024-384", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_1024_384");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-1024-512", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_1024_512");
            configurableProvider0.addAlgorithm("MessageDigest.Skein-1024-1024", "org.bouncycastle.jcajce.provider.digest.Skein$Digest_1024_1024");
            this.addHMACAlgorithm(configurableProvider0, "Skein-256-128", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_256_128", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_256_128");
            this.addHMACAlgorithm(configurableProvider0, "Skein-256-160", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_256_160", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_256_160");
            this.addHMACAlgorithm(configurableProvider0, "Skein-256-224", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_256_224", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_256_224");
            this.addHMACAlgorithm(configurableProvider0, "Skein-256-256", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_256_256", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_256_256");
            this.addHMACAlgorithm(configurableProvider0, "Skein-512-128", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_512_128", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_512_128");
            this.addHMACAlgorithm(configurableProvider0, "Skein-512-160", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_512_160", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_512_160");
            this.addHMACAlgorithm(configurableProvider0, "Skein-512-224", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_512_224", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_512_224");
            this.addHMACAlgorithm(configurableProvider0, "Skein-512-256", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_512_256", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_512_256");
            this.addHMACAlgorithm(configurableProvider0, "Skein-512-384", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_512_384", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_512_384");
            this.addHMACAlgorithm(configurableProvider0, "Skein-512-512", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_512_512", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_512_512");
            this.addHMACAlgorithm(configurableProvider0, "Skein-1024-384", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_1024_384", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_1024_384");
            this.addHMACAlgorithm(configurableProvider0, "Skein-1024-512", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_1024_512", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_1024_512");
            this.addHMACAlgorithm(configurableProvider0, "Skein-1024-1024", "org.bouncycastle.jcajce.provider.digest.Skein$HashMac_1024_1024", "org.bouncycastle.jcajce.provider.digest.Skein$HMacKeyGenerator_1024_1024");
            this.addSkeinMacAlgorithm(configurableProvider0, 0x100, 0x80);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x100, 0xA0);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x100, 0xE0);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x100, 0x100);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x200, 0x80);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x200, 0xA0);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x200, 0xE0);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x200, 0x100);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x200, 0x180);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x200, 0x200);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x400, 0x180);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x400, 0x200);
            this.addSkeinMacAlgorithm(configurableProvider0, 0x400, 0x400);
        }
    }

    public static class SkeinMacKeyGenerator_1024_1024 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_1024_1024() {
            super("Skein-MAC-1024-1024", 0x400, new CipherKeyGenerator());
        }
    }

    public static class SkeinMacKeyGenerator_1024_384 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_1024_512 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_256_128 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_256_160 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_256_160() {
            super("Skein-MAC-256-160", 0xA0, new CipherKeyGenerator());
        }
    }

    public static class SkeinMacKeyGenerator_256_224 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_256_256 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_512_128 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_512_160 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_512_224 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_512_256 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_512_384 extends BaseKeyGenerator {
    }

    public static class SkeinMacKeyGenerator_512_512 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_512() {
            super("Skein-MAC-512-512", 0x200, new CipherKeyGenerator());
        }
    }

    public static class SkeinMac_1024_1024 extends BaseMac {
    }

    public static class SkeinMac_1024_384 extends BaseMac {
    }

    public static class SkeinMac_1024_512 extends BaseMac {
        public SkeinMac_1024_512() {
            super(new SkeinMac(0x400, 0x200));
        }
    }

    public static class SkeinMac_256_128 extends BaseMac {
    }

    public static class SkeinMac_256_160 extends BaseMac {
    }

    public static class SkeinMac_256_224 extends BaseMac {
    }

    public static class SkeinMac_256_256 extends BaseMac {
    }

    public static class SkeinMac_512_128 extends BaseMac {
    }

    public static class SkeinMac_512_160 extends BaseMac {
    }

    public static class SkeinMac_512_224 extends BaseMac {
    }

    public static class SkeinMac_512_256 extends BaseMac {
    }

    public static class SkeinMac_512_384 extends BaseMac {
    }

    public static class SkeinMac_512_512 extends BaseMac {
    }

}

