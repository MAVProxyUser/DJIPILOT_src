package org.bouncycastle.jcajce;

import javax.crypto.interfaces.PBEKey;
import org.bouncycastle.crypto.CharToByteConverter;

public class PBKDF1KeyWithParameters extends PBKDF1Key implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public PBKDF1KeyWithParameters(char[] arr_c, CharToByteConverter charToByteConverter0, byte[] arr_b, int v) {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
    }
}

