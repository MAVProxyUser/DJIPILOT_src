package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;

public final class XMSSNode implements Serializable {
    private final int height;
    private static final long serialVersionUID;
    private final byte[] value;

    protected XMSSNode(int v, byte[] arr_b) {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
    }

    protected XMSSNode clone() {
    }

    public int getHeight() {
    }

    public byte[] getValue() {
    }
}

