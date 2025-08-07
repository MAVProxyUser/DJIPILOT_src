package org.bouncycastle.crypto.commitments;

import java.security.SecureRandom;
import org.bouncycastle.crypto.Commitment;
import org.bouncycastle.crypto.Committer;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.ExtendedDigest;

public class HashCommitter implements Committer {
    private final int byteLength;
    private final Digest digest;
    private final SecureRandom random;

    public HashCommitter(ExtendedDigest extendedDigest0, SecureRandom secureRandom0) {
    }

    private byte[] calculateCommitment(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Committer
    public Commitment commit(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Committer
    public boolean isRevealed(Commitment commitment0, byte[] arr_b) {
    }
}

