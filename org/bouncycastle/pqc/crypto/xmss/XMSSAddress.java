package org.bouncycastle.pqc.crypto.xmss;

public abstract class XMSSAddress {
    public static abstract class Builder {
        private int keyAndMask;
        private int layerAddress;
        private long treeAddress;
        private final int type;

        protected Builder(int v) {
            this.layerAddress = 0;
            this.treeAddress = 0L;
            this.keyAndMask = 0;
            this.type = v;
        }

        static int access$000(Builder xMSSAddress$Builder0) {
        }

        static long access$100(Builder xMSSAddress$Builder0) {
        }

        static int access$200(Builder xMSSAddress$Builder0) {
        }

        static int access$300(Builder xMSSAddress$Builder0) {
        }

        protected abstract XMSSAddress build();

        protected abstract Builder getThis();

        protected Builder withKeyAndMask(int v) {
        }

        protected Builder withLayerAddress(int v) {
        }

        protected Builder withTreeAddress(long v) {
        }
    }

    private final int keyAndMask;
    private final int layerAddress;
    private final long treeAddress;
    private final int type;

    protected XMSSAddress(Builder xMSSAddress$Builder0) {
        this.layerAddress = Builder.access$000(xMSSAddress$Builder0);
        this.treeAddress = Builder.access$100(xMSSAddress$Builder0);
        this.type = Builder.access$200(xMSSAddress$Builder0);
        this.keyAndMask = Builder.access$300(xMSSAddress$Builder0);
    }

    public final int getKeyAndMask() {
    }

    protected final int getLayerAddress() {
    }

    protected final long getTreeAddress() {
    }

    public final int getType() {
    }

    protected byte[] toByteArray() {
    }
}

