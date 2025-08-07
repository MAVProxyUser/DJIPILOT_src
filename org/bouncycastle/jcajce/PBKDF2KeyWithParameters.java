package org.bouncycastle.jcajce;

import javax.crypto.interfaces.PBEKey;
import org.bouncycastle.crypto.CharToByteConverter;

public class PBKDF2KeyWithParameters extends PBKDF2Key implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public PBKDF2KeyWithParameters(char[] arr_c, CharToByteConverter charToByteConverter0, byte[] arr_b, int v) {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return this.salt;
    }
}

