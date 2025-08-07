package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.pqc.crypto.mceliece.McElieceKobaraImaiCipher;
import org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher;

public class McElieceKobaraImaiCipherSpi extends AsymmetricHybridCipher implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    public static class McElieceKobaraImai224 extends McElieceKobaraImaiCipherSpi {
    }

    public static class McElieceKobaraImai256 extends McElieceKobaraImaiCipherSpi {
    }

    public static class McElieceKobaraImai384 extends McElieceKobaraImaiCipherSpi {
    }

    public static class McElieceKobaraImai512 extends McElieceKobaraImaiCipherSpi {
    }

    public static class McElieceKobaraImai extends McElieceKobaraImaiCipherSpi {
        public McElieceKobaraImai() {
            super(DigestFactory.createSHA1(), new McElieceKobaraImaiCipher());
        }
    }

    private ByteArrayOutputStream buf;
    private McElieceKobaraImaiCipher cipher;
    private Digest digest;

    public McElieceKobaraImaiCipherSpi() {
    }

    protected McElieceKobaraImaiCipherSpi(Digest digest0, McElieceKobaraImaiCipher mcElieceKobaraImaiCipher0) {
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
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public String getName() {
        return "McElieceKobaraImaiCipher";
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public void initCipherDecrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public void initCipherEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    public byte[] messageDecrypt() throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
    }

    public byte[] messageEncrypt() throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
    }

    private byte[] pad() {
    }

    private byte[] unpad(byte[] arr_b) throws BadPaddingException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public byte[] update(byte[] arr_b, int v, int v1) {
    }
}

