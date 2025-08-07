package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.Digest;

public final class WOTSPlusParameters {
    private final Digest digest;
    private final int digestSize;
    private final int len;
    private final int len1;
    private final int len2;
    private final XMSSOid oid;
    private final int winternitzParameter;

    protected WOTSPlusParameters(Digest digest0) {
    }

    protected Digest getDigest() {
    }

    protected int getDigestSize() {
    }

    protected int getLen() {
    }

    protected int getLen1() {
    }

    protected int getLen2() {
    }

    protected XMSSOid getOid() {
    }

    protected int getWinternitzParameter() {
        return this.winternitzParameter;
    }
}

