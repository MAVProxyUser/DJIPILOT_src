package org.bouncycastle.jcajce;

import javax.crypto.interfaces.PBEKey;
import org.bouncycastle.util.Arrays;

public class PKCS12KeyWithParameters extends PKCS12Key implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public PKCS12KeyWithParameters(char[] arr_c, boolean z, byte[] arr_b, int v) {
        super(arr_c, z);
        this.salt = Arrays.clone(arr_b);
        this.iterationCount = v;
    }

    public PKCS12KeyWithParameters(char[] arr_c, byte[] arr_b, int v) {
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return this.iterationCount;
    }

    @Override  // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
    }
}

