package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.operator.InputDecryptorProvider;

public class PKCS8EncryptedPrivateKeyInfo {
    private EncryptedPrivateKeyInfo encryptedPrivateKeyInfo;

    public PKCS8EncryptedPrivateKeyInfo(EncryptedPrivateKeyInfo encryptedPrivateKeyInfo0) {
    }

    public PKCS8EncryptedPrivateKeyInfo(byte[] arr_b) throws IOException {
    }

    public PrivateKeyInfo decryptPrivateKeyInfo(InputDecryptorProvider inputDecryptorProvider0) throws PKCSException {
    }

    public byte[] getEncoded() throws IOException {
    }

    private static EncryptedPrivateKeyInfo parseBytes(byte[] arr_b) throws IOException {
    }

    public EncryptedPrivateKeyInfo toASN1Structure() {
    }
}

