package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.util.Arrays;

public class TweakableBlockCipherParameters implements CipherParameters {
    private final KeyParameter key;
    private final byte[] tweak;

    public TweakableBlockCipherParameters(KeyParameter keyParameter0, byte[] arr_b) {
        this.key = keyParameter0;
        this.tweak = Arrays.clone(arr_b);
    }

    public KeyParameter getKey() {
    }

    public byte[] getTweak() {
    }
}

