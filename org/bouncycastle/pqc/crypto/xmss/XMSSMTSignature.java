package org.bouncycastle.pqc.crypto.xmss;

import java.text.ParseException;
import java.util.List;

public final class XMSSMTSignature implements XMSSStoreableObjectInterface {
    public static class Builder {
        private long index;
        private final XMSSMTParameters params;
        private byte[] random;
        private List reducedSignatures;
        private byte[] signature;

        public Builder(XMSSMTParameters xMSSMTParameters0) {
        }

        static XMSSMTParameters access$000(Builder xMSSMTSignature$Builder0) {
        }

        static byte[] access$100(Builder xMSSMTSignature$Builder0) {
        }

        static long access$200(Builder xMSSMTSignature$Builder0) {
        }

        static byte[] access$300(Builder xMSSMTSignature$Builder0) {
        }

        static List access$400(Builder xMSSMTSignature$Builder0) {
        }

        public XMSSMTSignature build() throws ParseException {
        }

        public Builder withIndex(long v) {
        }

        public Builder withRandom(byte[] arr_b) {
        }

        public Builder withReducedSignatures(List list0) {
        }

        public Builder withSignature(byte[] arr_b) {
        }
    }

    private final long index;
    private final XMSSMTParameters params;
    private final byte[] random;
    private final List reducedSignatures;

    private XMSSMTSignature(Builder xMSSMTSignature$Builder0) throws ParseException {
    }

    XMSSMTSignature(Builder xMSSMTSignature$Builder0, org.bouncycastle.pqc.crypto.xmss.XMSSMTSignature.1 xMSSMTSignature$10) throws ParseException {
    }

    public long getIndex() {
        return this.index;
    }

    public byte[] getRandom() {
    }

    public List getReducedSignatures() {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }

    class org.bouncycastle.pqc.crypto.xmss.XMSSMTSignature.1 {
    }

}

