package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public abstract class BaseWrapCipher extends CipherSpi implements PBE {
    private Class[] availableSpecs;
    protected AlgorithmParameters engineParams;
    private final JcaJceHelper helper;
    private byte[] iv;
    private int ivSize;
    protected int pbeHash;
    protected int pbeIvSize;
    protected int pbeKeySize;
    protected int pbeType;
    protected Wrapper wrapEngine;

    protected BaseWrapCipher() {
    }

    protected BaseWrapCipher(Wrapper wrapper0) {
    }

    protected BaseWrapCipher(Wrapper wrapper0, int v) {
    }

    protected final AlgorithmParameters createParametersInstance(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineGetBlockSize() {
        return 0;
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineGetIV() {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineGetKeySize(Key key0) {
        return key0.getEncoded().length * 8;
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineGetOutputSize(int v) {
    }

    @Override  // javax.crypto.CipherSpi
    protected AlgorithmParameters engineGetParameters() {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
        try {
            this.engineInit(v, key0, ((AlgorithmParameterSpec)0), secureRandom0);
            return;
        }
        catch(InvalidAlgorithmParameterException invalidAlgorithmParameterException0) {
            throw new IllegalArgumentException(invalidAlgorithmParameterException0.getMessage());
        }
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineSetMode(String s) throws NoSuchAlgorithmException {
        throw new NoSuchAlgorithmException("can\'t support mode " + s);
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineSetPadding(String s) throws NoSuchPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected Key engineUnwrap(byte[] arr_b, String s, int v) throws InvalidKeyException, NoSuchAlgorithmException {
        byte[] arr_b1;
        try {
            arr_b1 = this.wrapEngine == null ? this.engineDoFinal(arr_b, 0, arr_b.length) : this.wrapEngine.unwrap(arr_b, 0, arr_b.length);
        }
        catch(InvalidCipherTextException invalidCipherTextException0) {
            throw new InvalidKeyException(invalidCipherTextException0.getMessage());
        }
        catch(BadPaddingException badPaddingException0) {
            throw new InvalidKeyException(badPaddingException0.getMessage());
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            throw new InvalidKeyException(illegalBlockSizeException0.getMessage());
        }
        if(v == 3) {
            return new SecretKeySpec(arr_b1, s);
        }
        if((s.equals("")) && v == 2) {
            try {
                PrivateKeyInfo privateKeyInfo0 = PrivateKeyInfo.getInstance(arr_b1);
                Key key0 = BouncyCastleProvider.getPrivateKey(privateKeyInfo0);
                if(key0 != null) {
                    return key0;
                }
                throw new InvalidKeyException("algorithm " + privateKeyInfo0.getPrivateKeyAlgorithm().getAlgorithm() + " not supported");
            }
            catch(Exception unused_ex) {
                throw new InvalidKeyException("Invalid key encoding.");
            }
        }
        try {
            KeyFactory keyFactory0 = this.helper.createKeyFactory(s);
            if(v == 1) {
                return keyFactory0.generatePublic(new X509EncodedKeySpec(arr_b1));
            }
            if(v == 2) {
                return keyFactory0.generatePrivate(new PKCS8EncodedKeySpec(arr_b1));
            }
        }
        catch(NoSuchProviderException noSuchProviderException0) {
            throw new InvalidKeyException("Unknown key type " + noSuchProviderException0.getMessage());
        }
        catch(InvalidKeySpecException invalidKeySpecException0) {
            throw new InvalidKeyException("Unknown key type " + invalidKeySpecException0.getMessage());
        }
        throw new InvalidKeyException("Unknown key type " + v);
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException {
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineUpdate(byte[] arr_b, int v, int v1) {
        throw new RuntimeException("not supported for wrapping");
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineWrap(Key key0) throws IllegalBlockSizeException, InvalidKeyException {
    }
}

