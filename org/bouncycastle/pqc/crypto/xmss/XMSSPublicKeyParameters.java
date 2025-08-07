package org.bouncycastle.pqc.crypto.xmss;

import java.text.ParseException;

public final class XMSSPublicKeyParameters implements XMSSStoreableObjectInterface {
    public static class Builder {
        private final XMSSParameters params;
        private byte[] publicKey;
        private byte[] publicSeed;
        private byte[] root;

        public Builder(XMSSParameters xMSSParameters0) {
        }

        static XMSSParameters access$000(Builder xMSSPublicKeyParameters$Builder0) {
        }

        static byte[] access$200(Builder xMSSPublicKeyParameters$Builder0) {
        }

        static byte[] access$300(Builder xMSSPublicKeyParameters$Builder0) {
        }

        public XMSSPublicKeyParameters build() throws ParseException {
        }

        public Builder withPublicKey(byte[] arr_b) {
        }

        public Builder withPublicSeed(byte[] arr_b) {
        }

        public Builder withRoot(byte[] arr_b) {
        }
    }

    private final XMSSParameters params;
    private final byte[] publicSeed;
    private final byte[] root;

    private XMSSPublicKeyParameters(Builder xMSSPublicKeyParameters$Builder0) throws ParseException {
        this.params = Builder.access$000(xMSSPublicKeyParameters$Builder0);
        XMSSParameters xMSSParameters0 = this.params;
        if(xMSSParameters0 != null) {
            int v = xMSSParameters0.getDigestSize();
            byte[] arr_b = xMSSPublicKeyParameters$Builder0.publicKey;
            if(arr_b != null) {
                if(arr_b.length == v + v) {
                    this.root = XMSSUtil.extractBytesAtOffset(arr_b, 0, v);
                    this.publicSeed = XMSSUtil.extractBytesAtOffset(arr_b, v, v);
                    return;
                }
                throw new ParseException("public key has wrong size", 0);
            }
            byte[] arr_b1 = Builder.access$200(xMSSPublicKeyParameters$Builder0);
            if(arr_b1 != null) {
                if(arr_b1.length == v) {
                    this.root = arr_b1;
                    goto label_19;
                }
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.root = new byte[v];
        label_19:
            byte[] arr_b2 = Builder.access$300(xMSSPublicKeyParameters$Builder0);
            if(arr_b2 != null) {
                if(arr_b2.length == v) {
                    this.publicSeed = arr_b2;
                    return;
                }
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.publicSeed = new byte[v];
            return;
        }
        throw new NullPointerException("params == null");
    }

    XMSSPublicKeyParameters(Builder xMSSPublicKeyParameters$Builder0, org.bouncycastle.pqc.crypto.xmss.XMSSPublicKeyParameters.1 xMSSPublicKeyParameters$10) throws ParseException {
    }

    public byte[] getPublicSeed() {
    }

    public byte[] getRoot() {
        return XMSSUtil.cloneArray(this.root);
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.XMSSPublicKeyParameters.1 {
    }

}

