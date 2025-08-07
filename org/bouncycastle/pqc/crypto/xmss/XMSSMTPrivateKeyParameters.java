package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.text.ParseException;
import java.util.Map;

public final class XMSSMTPrivateKeyParameters implements XMSSStoreableObjectInterface {
    public static class Builder {
        private Map bdsState;
        private long index;
        private final XMSSMTParameters params;
        private byte[] privateKey;
        private byte[] publicSeed;
        private byte[] root;
        private byte[] secretKeyPRF;
        private byte[] secretKeySeed;
        private XMSS xmss;

        public Builder(XMSSMTParameters xMSSMTParameters0) {
        }

        static XMSSMTParameters access$000(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        static byte[] access$100(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        static XMSS access$200(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        static long access$300(Builder xMSSMTPrivateKeyParameters$Builder0) {
            return xMSSMTPrivateKeyParameters$Builder0.index;
        }

        static byte[] access$400(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        static byte[] access$500(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        static byte[] access$600(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        static byte[] access$700(Builder xMSSMTPrivateKeyParameters$Builder0) {
            return xMSSMTPrivateKeyParameters$Builder0.root;
        }

        static Map access$800(Builder xMSSMTPrivateKeyParameters$Builder0) {
        }

        public XMSSMTPrivateKeyParameters build() throws ParseException, ClassNotFoundException, IOException {
        }

        public Builder withBDSState(Map map0) {
        }

        public Builder withIndex(long v) {
        }

        public Builder withPrivateKey(byte[] arr_b, XMSS xMSS0) {
        }

        public Builder withPublicSeed(byte[] arr_b) {
        }

        public Builder withRoot(byte[] arr_b) {
        }

        public Builder withSecretKeyPRF(byte[] arr_b) {
        }

        public Builder withSecretKeySeed(byte[] arr_b) {
        }
    }

    private final Map bdsState;
    private final long index;
    private final XMSSMTParameters params;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;

    private XMSSMTPrivateKeyParameters(Builder xMSSMTPrivateKeyParameters$Builder0) throws ParseException, ClassNotFoundException, IOException {
    }

    XMSSMTPrivateKeyParameters(Builder xMSSMTPrivateKeyParameters$Builder0, org.bouncycastle.pqc.crypto.xmss.XMSSMTPrivateKeyParameters.1 xMSSMTPrivateKeyParameters$10) throws ParseException, ClassNotFoundException, IOException {
    }

    public Map getBDSState() {
    }

    public long getIndex() {
        return this.index;
    }

    public byte[] getPublicSeed() {
    }

    public byte[] getRoot() {
    }

    public byte[] getSecretKeyPRF() {
    }

    public byte[] getSecretKeySeed() {
        return XMSSUtil.cloneArray(this.secretKeySeed);
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.XMSSMTPrivateKeyParameters.1 {
    }

}

