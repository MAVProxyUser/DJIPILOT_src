package com.amazonaws.services.s3.internal.crypto;

import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class EncryptionInstruction {
    private final byte[] encryptedSymmetricKey;
    private final Map materialsDescription;
    private final Cipher symmetricCipher;
    private final CipherFactory symmetricCipherFactory;

    public EncryptionInstruction(Map map0, byte[] arr_b, SecretKey secretKey0, CipherFactory cipherFactory0) {
    }

    public EncryptionInstruction(Map map0, byte[] arr_b, SecretKey secretKey0, Cipher cipher0) {
    }

    public CipherFactory getCipherFactory() {
    }

    public byte[] getEncryptedSymmetricKey() {
    }

    public Map getMaterialsDescription() {
    }

    public Cipher getSymmetricCipher() {
    }
}

