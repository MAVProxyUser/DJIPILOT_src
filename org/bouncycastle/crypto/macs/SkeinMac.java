package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.digests.SkeinEngine;

public class SkeinMac implements Mac {
    public static final int SKEIN_1024;
    public static final int SKEIN_256;
    public static final int SKEIN_512;
    private SkeinEngine engine;

    public SkeinMac(int v, int v1) {
    }

    public SkeinMac(SkeinMac skeinMac0) {
        this.engine = new SkeinEngine(skeinMac0.engine);
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
        this.engine.reset();
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) {
        this.engine.update(b);
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) {
    }
}

