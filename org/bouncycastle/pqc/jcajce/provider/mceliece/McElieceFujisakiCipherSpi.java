package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2KeyParameters;
import org.bouncycastle.pqc.crypto.mceliece.McElieceFujisakiCipher;
import org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher;

public class McElieceFujisakiCipherSpi extends AsymmetricHybridCipher implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    public static class McElieceFujisaki extends McElieceFujisakiCipherSpi {
    }

    private ByteArrayOutputStream buf;
    private McElieceFujisakiCipher cipher;
    private Digest digest;

    protected McElieceFujisakiCipherSpi(Digest digest0, McElieceFujisakiCipher mcElieceFujisakiCipher0) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public int decryptOutputSize(int v) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public byte[] doFinal(byte[] arr_b, int v, int v1) throws BadPaddingException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public int encryptOutputSize(int v) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public int getKeySize(Key key0) throws InvalidKeyException {
        AsymmetricKeyParameter asymmetricKeyParameter0;
        if((key0 instanceof PublicKey)) {
            asymmetricKeyParameter0 = McElieceCCA2KeysToParams.generatePublicKeyParameter(((PublicKey)key0));
            return this.cipher.getKeySize(((McElieceCCA2KeyParameters)asymmetricKeyParameter0));
        }
        asymmetricKeyParameter0 = McElieceCCA2KeysToParams.generatePrivateKeyParameter(((PrivateKey)key0));
        return this.cipher.getKeySize(((McElieceCCA2KeyParameters)asymmetricKeyParameter0));
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public String getName() {
        return "McElieceFujisakiCipher";
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public void initCipherDecrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AsymmetricKeyParameter asymmetricKeyParameter0 = McElieceCCA2KeysToParams.generatePrivateKeyParameter(((PrivateKey)key0));
        this.digest.reset();
        this.cipher.init(false, asymmetricKeyParameter0);
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public void initCipherEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    public byte[] messageDecrypt(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
    }

    public byte[] messageEncrypt(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public byte[] update(byte[] arr_b, int v, int v1) {
    }
}

