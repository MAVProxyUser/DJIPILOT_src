package org.bouncycastle.pqc.crypto.xmss;

public final class OTSHashAddress extends XMSSAddress {
    public static class Builder extends org.bouncycastle.pqc.crypto.xmss.XMSSAddress.Builder {
        private int chainAddress;
        private int hashAddress;
        private int otsAddress;

        static int access$000(Builder oTSHashAddress$Builder0) {
        }

        static int access$100(Builder oTSHashAddress$Builder0) {
        }

        static int access$200(Builder oTSHashAddress$Builder0) {
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress$Builder
        protected XMSSAddress build() {
        }

        protected Builder getThis() {
        }

        @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress$Builder
        protected org.bouncycastle.pqc.crypto.xmss.XMSSAddress.Builder getThis() {
        }

        protected Builder withChainAddress(int v) {
        }

        protected Builder withHashAddress(int v) {
        }

        protected Builder withOTSAddress(int v) {
        }
    }

    private static final int TYPE;
    private final int chainAddress;
    private final int hashAddress;
    private final int otsAddress;

    private OTSHashAddress(Builder oTSHashAddress$Builder0) {
    }

    OTSHashAddress(Builder oTSHashAddress$Builder0, org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.1 oTSHashAddress$10) {
    }

    protected int getChainAddress() {
    }

    protected int getHashAddress() {
    }

    protected int getOTSAddress() {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSAddress
    protected byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.1 {
    }

}

