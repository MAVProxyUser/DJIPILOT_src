package org.bouncycastle.asn1;

import java.io.InputStream;

abstract class LimitedInputStream extends InputStream {
    protected final InputStream _in;
    private int _limit;

    LimitedInputStream(InputStream inputStream0, int v) {
    }

    int getRemaining() {
    }

    protected void setParentEofDetect(boolean z) {
    }
}

