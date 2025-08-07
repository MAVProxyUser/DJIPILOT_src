package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;

public class X931SecureRandomBuilder {
    private byte[] dateTimeVector;
    private EntropySourceProvider entropySourceProvider;
    private SecureRandom random;

    public X931SecureRandomBuilder() {
    }

    public X931SecureRandomBuilder(SecureRandom secureRandom0, boolean z) {
    }

    public X931SecureRandomBuilder(EntropySourceProvider entropySourceProvider0) {
    }

    public X931SecureRandom build(BlockCipher blockCipher0, KeyParameter keyParameter0, boolean z) {
    }

    public X931SecureRandomBuilder setDateTimeVector(byte[] arr_b) {
    }
}

