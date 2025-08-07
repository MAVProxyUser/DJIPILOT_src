package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.text.ParseException;

public final class XMSSPrivateKeyParameters implements XMSSStoreableObjectInterface {
    public static class Builder {
        private BDS bdsState;
        private int index;
        private final XMSSParameters params;
        private byte[] privateKey;
        private byte[] publicSeed;
        private byte[] root;
        private byte[] secretKeyPRF;
        private byte[] secretKeySeed;
        private XMSS xmss;

        public Builder(XMSSParameters xMSSParameters0) {
        }

        static XMSSParameters access$000(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static byte[] access$100(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static XMSS access$200(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static int access$300(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static byte[] access$400(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static byte[] access$500(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static byte[] access$600(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static byte[] access$700(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        static BDS access$800(Builder xMSSPrivateKeyParameters$Builder0) {
        }

        public XMSSPrivateKeyParameters build() throws ParseException, ClassNotFoundException, IOException {
            return new XMSSPrivateKeyParameters(this, null);
        }

        public Builder withBDSState(BDS bDS0) {
        }

        public Builder withIndex(int v) {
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

    private final BDS bdsState;
    private final int index;
    private final XMSSParameters params;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;

    private XMSSPrivateKeyParameters(Builder xMSSPrivateKeyParameters$Builder0) throws ParseException, ClassNotFoundException, IOException {
    }

    XMSSPrivateKeyParameters(Builder xMSSPrivateKeyParameters$Builder0, org.bouncycastle.pqc.crypto.xmss.XMSSPrivateKeyParameters.1 xMSSPrivateKeyParameters$10) throws ParseException, ClassNotFoundException, IOException {
    }

    public BDS getBDSState() {
    }

    public int getIndex() {
    }

    public byte[] getPublicSeed() {
    }

    public byte[] getRoot() {
    }

    public byte[] getSecretKeyPRF() {
        return XMSSUtil.cloneArray(this.secretKeyPRF);
    }

    public byte[] getSecretKeySeed() {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.XMSSPrivateKeyParameters.1 {
    }

}

