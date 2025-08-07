package org.bouncycastle.jcajce.spec;

import java.security.spec.KeySpec;
import org.bouncycastle.util.Arrays;

public class TLSKeyMaterialSpec implements KeySpec {
    public static final String KEY_EXPANSION;
    public static final String MASTER_SECRET;
    private final String label;
    private final int length;
    private final byte[] secret;
    private final byte[] seed;

    public TLSKeyMaterialSpec(byte[] arr_b, String s, int v, byte[][] arr2_b) {
        this.secret = Arrays.clone(arr_b);
        this.label = s;
        this.length = v;
        this.seed = Arrays.concatenate(arr2_b);
    }

    public String getLabel() {
    }

    public int getLength() {
    }

    public byte[] getSecret() {
    }

    public byte[] getSeed() {
    }
}

