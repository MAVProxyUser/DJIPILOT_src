package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.bouncycastle.util.Memoable;

public class SkeinDigest implements ExtendedDigest, Memoable {
    public static final int SKEIN_1024;
    public static final int SKEIN_256;
    public static final int SKEIN_512;
    private SkeinEngine engine;

    public SkeinDigest(int v, int v1) {
        this.engine = new SkeinEngine(v, v1);
        this.init(null);
    }

    public SkeinDigest(SkeinDigest skeinDigest0) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    public void init(SkeinParameters skeinParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
        this.engine.update(arr_b, v, v1);
    }
}

