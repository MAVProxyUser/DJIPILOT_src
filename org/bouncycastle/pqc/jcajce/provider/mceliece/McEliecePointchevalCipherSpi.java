package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.pqc.crypto.mceliece.McEliecePointchevalCipher;
import org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher;

public class McEliecePointchevalCipherSpi extends AsymmetricHybridCipher implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    public static class McEliecePointcheval224 extends McEliecePointchevalCipherSpi {
    }

    public static class McEliecePointcheval256 extends McEliecePointchevalCipherSpi {
    }

    public static class McEliecePointcheval384 extends McEliecePointchevalCipherSpi {
        public McEliecePointcheval384() {
            super(DigestFactory.createSHA384(), new McEliecePointchevalCipher());
        }
    }

    public static class McEliecePointcheval512 extends McEliecePointchevalCipherSpi {
    }

    public static class McEliecePointcheval extends McEliecePointchevalCipherSpi {
        public McEliecePointcheval() {
            super(DigestFactory.createSHA1(), new McEliecePointchevalCipher());
        }
    }

    private ByteArrayOutputStream buf;
    private McEliecePointchevalCipher cipher;
    private Digest digest;

    protected McEliecePointchevalCipherSpi(Digest digest0, McEliecePointchevalCipher mcEliecePointchevalCipher0) {
        this.buf = new ByteArrayOutputStream();
        this.digest = digest0;
        this.cipher = mcEliecePointchevalCipher0;
        this.buf = new ByteArrayOutputStream();
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public int decryptOutputSize(int v) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public byte[] doFinal(byte[] arr_b, int v, int v1) throws BadPaddingException {
        this.update(arr_b, v, v1);
        byte[] arr_b1 = this.buf.toByteArray();
        this.buf.reset();
        if(this.opMode == 1) {
            try {
                return this.cipher.messageEncrypt(arr_b1);
            label_5:
                if(this.opMode == 2) {
                    return this.cipher.messageDecrypt(arr_b1);
                }
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
            return null;
        }
        goto label_5;
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public int encryptOutputSize(int v) {
        return 0;
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public int getKeySize(Key key0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public String getName() {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public void initCipherDecrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public void initCipherEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
        ParametersWithRandom parametersWithRandom0 = new ParametersWithRandom(McElieceCCA2KeysToParams.generatePublicKeyParameter(((PublicKey)key0)), secureRandom0);
        this.digest.reset();
        this.cipher.init(true, parametersWithRandom0);
    }

    public byte[] messageDecrypt(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
    }

    public byte[] messageEncrypt(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.AsymmetricHybridCipher
    public byte[] update(byte[] arr_b, int v, int v1) {
        this.buf.write(arr_b, v, v1);
        return new byte[0];
    }
}

