package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public interface TlsSigner {
    Signer createSigner(AsymmetricKeyParameter arg1);

    Signer createSigner(SignatureAndHashAlgorithm arg1, AsymmetricKeyParameter arg2);

    Signer createVerifyer(AsymmetricKeyParameter arg1);

    Signer createVerifyer(SignatureAndHashAlgorithm arg1, AsymmetricKeyParameter arg2);

    byte[] generateRawSignature(AsymmetricKeyParameter arg1, byte[] arg2) throws CryptoException;

    byte[] generateRawSignature(SignatureAndHashAlgorithm arg1, AsymmetricKeyParameter arg2, byte[] arg3) throws CryptoException;

    void init(TlsContext arg1);

    boolean isValidPublicKey(AsymmetricKeyParameter arg1);

    boolean verifyRawSignature(SignatureAndHashAlgorithm arg1, byte[] arg2, AsymmetricKeyParameter arg3, byte[] arg4) throws CryptoException;

    boolean verifyRawSignature(byte[] arg1, AsymmetricKeyParameter arg2, byte[] arg3) throws CryptoException;
}

