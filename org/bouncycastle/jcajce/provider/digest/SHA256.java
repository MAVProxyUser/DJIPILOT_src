package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class SHA256 {
    public static class Digest extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
            Object object0 = (Digest)super.clone();
            object0.digest = new SHA256Digest(((SHA256Digest)this.digest));
            return object0;
        }
    }

    public static class HashMac extends BaseMac {
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA256", 0x100, new CipherKeyGenerator());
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

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
    }

}

