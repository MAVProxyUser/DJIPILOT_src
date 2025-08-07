package org.bouncycastle.pqc.crypto.xmss;

public final class HashTreeAddress extends XMSSAddress {
    public static class Builder extends org.bouncycastle.pqc.crypto.xmss.XMSSAddress.Builder {
        private int treeHeight;
        private int treeIndex;

        protected Builder() {
            super(2);
            this.treeHeight = 0;
            this.treeIndex = 0;
        }

        static int access$000(Builder hashTreeAddress$Builder0) {
            return hashTreeAddress$Builder0.treeHeight;
        }

        static int access$100(Builder hashTreeAddress$Builder0) {
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress$Builder
        protected XMSSAddress build() {
        }

        protected Builder getThis() {
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress$Builder
        protected org.bouncycastle.pqc.crypto.xmss.XMSSAddress.Builder getThis() {
        }

        protected Builder withTreeHeight(int v) {
            this.treeHeight = v;
            return this;
        }

        protected Builder withTreeIndex(int v) {
        }
    }

    private static final int PADDING;
    private static final int TYPE;
    private final int padding;
    private final int treeHeight;
    private final int treeIndex;

    private HashTreeAddress(Builder hashTreeAddress$Builder0) {
    }

    HashTreeAddress(Builder hashTreeAddress$Builder0, org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.1 hashTreeAddress$10) {
    }

    protected int getPadding() {
    }

    protected int getTreeHeight() {
    }

    protected int getTreeIndex() {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress
    protected byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.1 {
    }

}

