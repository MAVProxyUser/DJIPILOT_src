package org.bouncycastle.pqc.crypto;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;

public class DigestingMessageSigner implements Signer {
    private boolean forSigning;
    private final Digest messDigest;
    private final MessageSigner messSigner;

    public DigestingMessageSigner(MessageSigner messageSigner0, Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() {
        if(this.forSigning) {
            byte[] arr_b = new byte[this.messDigest.getDigestSize()];
            this.messDigest.doFinal(arr_b, 0);
            return this.messSigner.generateSignature(arr_b);
        }
        throw new IllegalStateException("DigestingMessageSigner not initialised for signature generation.");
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

