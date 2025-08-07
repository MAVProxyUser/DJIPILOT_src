package org.bouncycastle.crypto.signers;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;

public class DSADigestSigner implements Signer {
    private final Digest digest;
    private final DSA dsaSigner;
    private boolean forSigning;

    public DSADigestSigner(DSA dSA0, Digest digest0) {
    }

    private BigInteger[] derDecode(byte[] arr_b) throws IOException {
    }

    private byte[] derEncode(BigInteger bigInteger0, BigInteger bigInteger1) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] arr_b) {
    }
}

