package org.bouncycastle.crypto.commitments;

import java.security.SecureRandom;
import org.bouncycastle.crypto.Commitment;
import org.bouncycastle.crypto.Committer;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.ExtendedDigest;

public class GeneralHashCommitter implements Committer {
    private final int byteLength;
    private final Digest digest;
    private final SecureRandom random;

    public GeneralHashCommitter(ExtendedDigest extendedDigest0, SecureRandom secureRandom0) {
    }

    private byte[] calculateCommitment(byte[] arr_b, byte[] arr_b1) {
        byte[] arr_b2 = new byte[this.digest.getDigestSize()];
        this.digest.update(arr_b, 0, arr_b.length);
        this.digest.update(arr_b1, 0, arr_b1.length);
        this.digest.update(((byte)(arr_b1.length >>> 8)));
        this.digest.update(((byte)arr_b1.length));
        this.digest.doFinal(arr_b2, 0);
        return arr_b2;
    }

    @Override  // org.bouncycastle.crypto.Committer
    public Commitment commit(byte[] arr_b) {
        int v = this.byteLength;
        if(arr_b.length <= v / 2) {
            byte[] arr_b1 = new byte[v - arr_b.length];
            this.random.nextBytes(arr_b1);
            return new Commitment(arr_b1, this.calculateCommitment(arr_b1, arr_b));
        }
        throw new DataLengthException("Message to be committed to too large for digest.");
    }

    @Override  // org.bouncycastle.crypto.Committer
    public boolean isRevealed(Commitment commitment0, byte[] arr_b) {
    }
}

