package org.bouncycastle.crypto.macs;

import java.util.Hashtable;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.util.Memoable;

public class HMac implements Mac {
    private static final byte IPAD;
    private static final byte OPAD;
    private int blockLength;
    private static Hashtable blockLengths;
    private Digest digest;
    private int digestSize;
    private byte[] inputPad;
    private Memoable ipadState;
    private Memoable opadState;
    private byte[] outputBuf;

    static {
    }

    public HMac(Digest digest0) {
    }

    private HMac(Digest digest0, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    private static int getByteLength(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    public Digest getUnderlyingDigest() {
        return this.digest;
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) {
    }

    private static void xorPad(byte[] arr_b, int v, byte b) {
    }
}

