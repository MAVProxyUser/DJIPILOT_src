package org.bouncycastle.pqc.crypto.xmss;

import java.text.ParseException;

public final class XMSSSignature extends XMSSReducedSignature implements XMSSStoreableObjectInterface {
    public static class Builder extends org.bouncycastle.pqc.crypto.xmss.XMSSReducedSignature.Builder {
        private int index;
        private final XMSSParameters params;
        private byte[] random;

        public Builder(XMSSParameters xMSSParameters0) {
        }

        static int access$000(Builder xMSSSignature$Builder0) {
        }

        static byte[] access$100(Builder xMSSSignature$Builder0) {
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSReducedSignature$Builder
        public XMSSReducedSignature build() throws ParseException {
        }

        public XMSSSignature build() throws ParseException {
        }

        public Builder withIndex(int v) {
        }

        public Builder withRandom(byte[] arr_b) {
        }

        public Builder withSignature(byte[] arr_b) {
        }
    }

    private final int index;
    private final byte[] random;

    private XMSSSignature(Builder xMSSSignature$Builder0) throws ParseException {
        super(xMSSSignature$Builder0);
        this.index = Builder.access$000(xMSSSignature$Builder0);
        int v = this.getParams().getDigestSize();
        byte[] arr_b = Builder.access$100(xMSSSignature$Builder0);
        if(arr_b != null) {
            if(arr_b.length == v) {
                this.random = arr_b;
                return;
            }
            throw new IllegalArgumentException("size of random needs to be equal to size of digest");
        }
        this.random = new byte[v];
    }

    XMSSSignature(Builder xMSSSignature$Builder0, org.bouncycastle.pqc.crypto.xmss.XMSSSignature.1 xMSSSignature$10) throws ParseException {
    }

    public int getIndex() {
    }

    public byte[] getRandom() {
        return XMSSUtil.cloneArray(this.random);
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSReducedSignature, org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.XMSSSignature.1 {
    }

}

