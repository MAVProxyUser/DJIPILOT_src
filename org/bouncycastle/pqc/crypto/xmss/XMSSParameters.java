package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;

public final class XMSSParameters {
    private final int height;
    private final int k;
    private final XMSSOid oid;
    private final SecureRandom prng;
    private final WOTSPlus wotsPlus;

    public XMSSParameters(int v, Digest digest0, SecureRandom secureRandom0) {
        if(v >= 2) {
            if(digest0 != null) {
                if(secureRandom0 != null) {
                    this.wotsPlus = new WOTSPlus(new WOTSPlusParameters(digest0));
                    this.prng = secureRandom0;
                    this.height = v;
                    this.k = this.determineMinK();
                    this.oid = DefaultXMSSOid.lookup(this.getDigest().getAlgorithmName(), this.getDigestSize(), this.getWinternitzParameter(), this.wotsPlus.getParams().getLen(), v);
                    return;
                }
                throw new NullPointerException("prng == null");
            }
            throw new NullPointerException("digest == null");
        }
        throw new IllegalArgumentException("height must be >= 2");
    }

    private int determineMinK() {
        for(int v = 2; true; ++v) {
            int v1 = this.height;
            if(v > v1) {
                throw new IllegalStateException("should never happen...");
            }
            if((v1 - v) % 2 == 0) {
                return v;
            }
        }
        throw new IllegalStateException("should never happen...");
    }

    protected Digest getDigest() {
        return this.wotsPlus.getParams().getDigest();
    }

    public int getDigestSize() {
        return this.wotsPlus.getParams().getDigestSize();
    }

    public int getHeight() {
    }

    protected int getK() {
    }

    protected SecureRandom getPRNG() {
    }

    protected WOTSPlus getWOTSPlus() {
        return this.wotsPlus;
    }

    public int getWinternitzParameter() {
    }
}

