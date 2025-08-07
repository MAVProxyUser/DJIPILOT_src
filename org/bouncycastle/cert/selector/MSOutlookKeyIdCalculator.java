package org.bouncycastle.cert.selector;

import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

class MSOutlookKeyIdCalculator {
    static abstract class GeneralDigest {
        private static final int BYTE_LENGTH;
        private long byteCount;
        private byte[] xBuf;
        private int xBufOff;

        protected GeneralDigest() {
        }

        protected GeneralDigest(GeneralDigest mSOutlookKeyIdCalculator$GeneralDigest0) {
            this.xBuf = new byte[mSOutlookKeyIdCalculator$GeneralDigest0.xBuf.length];
            this.copyIn(mSOutlookKeyIdCalculator$GeneralDigest0);
        }

        protected void copyIn(GeneralDigest mSOutlookKeyIdCalculator$GeneralDigest0) {
        }

        public void finish() {
        }

        protected abstract void processBlock();

        protected abstract void processLength(long arg1);

        protected abstract void processWord(byte[] arg1, int arg2);

        public void reset() {
        }

        public void update(byte b) {
        }

        public void update(byte[] arr_b, int v, int v1) {
        }
    }

    static class SHA1Digest extends GeneralDigest {
        private static final int DIGEST_LENGTH;
        private int H1;
        private int H2;
        private int H3;
        private int H4;
        private int H5;
        private int[] X;
        private static final int Y1;
        private static final int Y2;
        private static final int Y3;
        private static final int Y4;
        private int xOff;

        public int doFinal(byte[] arr_b, int v) {
        }

        private int f(int v, int v1, int v2) {
        }

        private int g(int v, int v1, int v2) {
        }

        public String getAlgorithmName() {
        }

        public int getDigestSize() {
        }

        private int h(int v, int v1, int v2) {
        }

        @Override  // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator$GeneralDigest
        protected void processBlock() {
        }

        @Override  // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator$GeneralDigest
        protected void processLength(long v) {
        }

        @Override  // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator$GeneralDigest
        protected void processWord(byte[] arr_b, int v) {
            int v1 = v + 2;
            int v2 = this.xOff;
            this.X[v2] = arr_b[v1 + 1] & 0xFF | (arr_b[v] << 24 | (arr_b[v + 1] & 0xFF) << 16 | (arr_b[v1] & 0xFF) << 8);
            this.xOff = v2 + 1;
            if(v2 + 1 == 16) {
                this.processBlock();
            }
        }

        @Override  // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator$GeneralDigest
        public void reset() {
        }
    }

    static byte[] calculateKeyId(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }
}

