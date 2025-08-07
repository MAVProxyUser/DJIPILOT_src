package org.bouncycastle.crypto;

public interface Committer {
    Commitment commit(byte[] arg1);

    boolean isRevealed(Commitment arg1, byte[] arg2);
}

