package org.bouncycastle.pqc.crypto.xmss;

import java.text.ParseException;
import java.util.List;

public class XMSSReducedSignature implements XMSSStoreableObjectInterface {
    public static class Builder {
        private List authPath;
        private final XMSSParameters params;
        private byte[] reducedSignature;
        private WOTSPlusSignature wotsPlusSignature;

        public Builder(XMSSParameters xMSSParameters0) {
            this.wotsPlusSignature = null;
            this.authPath = null;
            this.reducedSignature = null;
            this.params = xMSSParameters0;
        }

        static XMSSParameters access$000(Builder xMSSReducedSignature$Builder0) {
        }

        static byte[] access$100(Builder xMSSReducedSignature$Builder0) {
        }

        static WOTSPlusSignature access$200(Builder xMSSReducedSignature$Builder0) {
        }

        static List access$300(Builder xMSSReducedSignature$Builder0) {
        }

        public XMSSReducedSignature build() throws ParseException {
        }

        public Builder withAuthPath(List list0) {
        }

        public Builder withReducedSignature(byte[] arr_b) {
        }

        public Builder withWOTSPlusSignature(WOTSPlusSignature wOTSPlusSignature0) {
        }
    }

    private final List authPath;
    private final XMSSParameters params;
    private final WOTSPlusSignature wotsPlusSignature;

    protected XMSSReducedSignature(Builder xMSSReducedSignature$Builder0) throws ParseException {
    }

    public List getAuthPath() {
        return this.authPath;
    }

    public XMSSParameters getParams() {
    }

    public WOTSPlusSignature getWOTSPlusSignature() {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSStoreableObjectInterface
    public byte[] toByteArray() {
    }
}

