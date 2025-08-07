package org.bouncycastle.crypto.tls;

import java.util.Vector;

class DTLSReassembler {
    static class Range {
        private int end;
        private int start;

        Range(int v, int v1) {
        }

        public int getEnd() {
        }

        public int getStart() {
            return this.start;
        }

        public void setEnd(int v) {
        }

        public void setStart(int v) {
        }
    }

    private byte[] body;
    private Vector missing;
    private short msg_type;

    DTLSReassembler(short v, int v1) {
        this.missing = new Vector();
        this.msg_type = v;
        this.body = new byte[v1];
        this.missing.addElement(new Range(0, v1));
    }

    void contributeFragment(short v, int v1, byte[] arr_b, int v2, int v3, int v4) {
    }

    byte[] getBodyIfComplete() {
    }

    short getMsgType() {
    }

    void reset() {
    }
}

