package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.Blake2bDigest;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public class Blake2b {
    public static class Blake2b160 extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class Blake2b256 extends BCMessageDigest implements Cloneable {
        public Blake2b256() {
            super(new Blake2bDigest(0x100));
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class Blake2b384 extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class Blake2b512 extends BCMessageDigest implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX;

        static {
            Mappings.PREFIX = Blake2b.class.getName();
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

}

