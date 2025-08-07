package org.bouncycastle.crypto;

public interface Xof extends ExtendedDigest {
    int doFinal(byte[] arg1, int arg2, int arg3);

    int doOutput(byte[] arg1, int arg2, int arg3);
}

