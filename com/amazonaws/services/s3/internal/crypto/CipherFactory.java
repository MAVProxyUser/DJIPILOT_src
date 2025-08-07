package com.amazonaws.services.s3.internal.crypto;

import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class CipherFactory {
    private final int cipherMode;
    private final Provider cryptoProvider;
    private byte[] initVectorBytes;
    private final SecretKey symmetricKey;

    public CipherFactory(SecretKey secretKey0, int v, byte[] arr_b, Provider provider0) {
        this.symmetricKey = secretKey0;
        this.cipherMode = v;
        this.initVectorBytes = arr_b;
        this.cryptoProvider = provider0;
    }

    public Cipher createCipher() {
    }

    public int getCipherMode() {
    }

    public Provider getCryptoProvider() {
    }

    public byte[] getIV() {
    }
}

