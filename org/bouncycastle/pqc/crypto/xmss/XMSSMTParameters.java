package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;

public final class XMSSMTParameters {
    private final int height;
    private final int layers;
    private final XMSSOid oid;
    private final XMSS xmss;

    public XMSSMTParameters(int v, int v1, Digest digest0, SecureRandom secureRandom0) {
    }

    protected Digest getDigest() {
    }

    public int getDigestSize() {
    }

    public int getHeight() {
        return this.height;
    }

    public int getLayers() {
    }

    protected int getLen() {
    }

    protected WOTSPlus getWOTSPlus() {
        return this.xmss.getWOTSPlus();
    }

    public int getWinternitzParameter() {
    }

    protected XMSS getXMSS() {
    }

    private static int xmssTreeHeight(int v, int v1) throws IllegalArgumentException {
    }
}

