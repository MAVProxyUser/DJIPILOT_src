package org.bouncycastle.pqc.crypto.xmss;

import java.text.ParseException;

public final class XMSSMTPublicKeyParameters implements XMSSStoreableObjectInterface {
    public static class Builder {
        private final XMSSMTParameters params;
        private byte[] publicKey;
        private byte[] publicSeed;
        private byte[] root;

        public Builder(XMSSMTParameters xMSSMTParameters0) {
            this.root = null;
            this.publicSeed = null;
            this.publicKey = null;
            this.params = xMSSMTParameters0;
        }

        static XMSSMTParameters access$000(Builder xMSSMTPublicKeyParameters$Builder0) {
            return xMSSMTPublicKeyParameters$Builder0.params;
        }

        static byte[] access$100(Builder xMSSMTPublicKeyParameters$Builder0) {
        }

        static byte[] access$200(Builder xMSSMTPublicKeyParameters$Builder0) {
        }

        static byte[] access$300(Builder xMSSMTPublicKeyParameters$Builder0) {
        }

        public XMSSMTPublicKeyParameters build() throws ParseException {
        }

        public Builder withPublicKey(byte[] arr_b) {
        }

        public Builder withPublicSeed(byte[] arr_b) {
            this.publicSeed = XMSSUtil.cloneArray(arr_b);
            return this;
        }

        public Builder withRoot(byte[] arr_b) {
        }
    }

    private final XMSSMTParameters params;
    private final byte[] publicSeed;
    private final byte[] root;

    private XMSSMTPublicKeyParameters(Builder xMSSMTPublicKeyParameters$Builder0) throws ParseException {
    }

    XMSSMTPublicKeyParameters(Builder xMSSMTPublicKeyParameters$Builder0, org.bouncycastle.pqc.crypto.xmss.XMSSMTPublicKeyParameters.1 xMSSMTPublicKeyParameters$10) throws ParseException {
    }

    public byte[] getPublicSeed() {
    }

    public byte[] getRoot() {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.XMSSMTPublicKeyParameters.1 {
    }

}

