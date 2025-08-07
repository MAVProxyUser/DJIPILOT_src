package org.bouncycastle.pqc.crypto.xmss;

public final class LTreeAddress extends XMSSAddress {
    public static class Builder extends org.bouncycastle.pqc.crypto.xmss.XMSSAddress.Builder {
        private int lTreeAddress;
        private int treeHeight;
        private int treeIndex;

        protected Builder() {
            super(1);
            this.lTreeAddress = 0;
            this.treeHeight = 0;
            this.treeIndex = 0;
        }

        static int access$000(Builder lTreeAddress$Builder0) {
        }

        static int access$100(Builder lTreeAddress$Builder0) {
        }

        static int access$200(Builder lTreeAddress$Builder0) {
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress$Builder
        protected XMSSAddress build() {
        }

        protected Builder getThis() {
            return this;
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress$Builder
        protected org.bouncycastle.pqc.crypto.xmss.XMSSAddress.Builder getThis() {
        }

        protected Builder withLTreeAddress(int v) {
        }

        protected Builder withTreeHeight(int v) {
        }

        protected Builder withTreeIndex(int v) {
            this.treeIndex = v;
            return this;
        }
    }

    private static final int TYPE;
    private final int lTreeAddress;
    private final int treeHeight;
    private final int treeIndex;

    private LTreeAddress(Builder lTreeAddress$Builder0) {
        super(lTreeAddress$Builder0);
        this.lTreeAddress = Builder.access$000(lTreeAddress$Builder0);
        this.treeHeight = Builder.access$100(lTreeAddress$Builder0);
        this.treeIndex = Builder.access$200(lTreeAddress$Builder0);
    }

    LTreeAddress(Builder lTreeAddress$Builder0, org.bouncycastle.pqc.crypto.xmss.LTreeAddress.1 lTreeAddress$10) {
    }

    protected int getLTreeAddress() {
    }

    protected int getTreeHeight() {
    }

    protected int getTreeIndex() {
        return this.treeIndex;
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress
    protected byte[] toByteArray() {
        byte[] arr_b = super.toByteArray();
        XMSSUtil.intToBytesBigEndianOffset(arr_b, this.lTreeAddress, 16);
        XMSSUtil.intToBytesBigEndianOffset(arr_b, this.treeHeight, 20);
        XMSSUtil.intToBytesBigEndianOffset(arr_b, this.treeIndex, 24);
        return arr_b;
    }

    class org.bouncycastle.pqc.crypto.xmss.LTreeAddress.1 {
    }

}

