package org.bouncycastle.jce.provider;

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
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Strings;

public class BrokenJCEBlockCipher implements BrokenPBE {
    public static class BrokePBEWithMD5AndDES extends BrokenJCEBlockCipher {
    }

    public static class BrokePBEWithSHA1AndDES extends BrokenJCEBlockCipher {
    }

    public static class BrokePBEWithSHAAndDES2Key extends BrokenJCEBlockCipher {
    }

    public static class BrokePBEWithSHAAndDES3Key extends BrokenJCEBlockCipher {
    }

    public static class OldPBEWithSHAAndDES3Key extends BrokenJCEBlockCipher {
    }

    public static class OldPBEWithSHAAndTwofish extends BrokenJCEBlockCipher {
    }

    private Class[] availableSpecs;
    private BufferedBlockCipher cipher;
    private AlgorithmParameters engineParams;
    private int ivLength;
    private ParametersWithIV ivParam;
    private int pbeHash;
    private int pbeIvSize;
    private int pbeKeySize;
    private int pbeType;

    protected BrokenJCEBlockCipher(BlockCipher blockCipher0) {
    }

    protected BrokenJCEBlockCipher(BlockCipher blockCipher0, int v, int v1, int v2, int v3) {
    }

    protected int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws IllegalBlockSizeException, BadPaddingException {
    }

    protected byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    protected int engineGetBlockSize() {
    }

    protected byte[] engineGetIV() {
    }

    protected int engineGetKeySize(Key key0) {
    }

    protected int engineGetOutputSize(int v) {
    }

    protected AlgorithmParameters engineGetParameters() {
    }

    protected void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    protected void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
        try {
            this.engineInit(v, key0, ((AlgorithmParameterSpec)0), secureRandom0);
            return;
        }
        catch(InvalidAlgorithmParameterException invalidAlgorithmParameterException0) {
            throw new IllegalArgumentException(invalidAlgorithmParameterException0.getMessage());
        }
    }

    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    protected void engineSetMode(String s) {
        PaddedBufferedBlockCipher paddedBufferedBlockCipher1;
        PaddedBufferedBlockCipher paddedBufferedBlockCipher0;
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("ECB")) {
            this.ivLength = 0;
            paddedBufferedBlockCipher0 = new PaddedBufferedBlockCipher(this.cipher.getUnderlyingCipher());
            this.cipher = paddedBufferedBlockCipher0;
            return;
        }
        if(s1.equals("CBC")) {
            this.ivLength = this.cipher.getUnderlyingCipher().getBlockSize();
            paddedBufferedBlockCipher0 = new PaddedBufferedBlockCipher(new CBCBlockCipher(this.cipher.getUnderlyingCipher()));
            this.cipher = paddedBufferedBlockCipher0;
            return;
        }
        if(s1.startsWith("OFB")) {
            this.ivLength = this.cipher.getUnderlyingCipher().getBlockSize();
            if(s1.length() != 3) {
                paddedBufferedBlockCipher1 = new PaddedBufferedBlockCipher(new OFBBlockCipher(this.cipher.getUnderlyingCipher(), Integer.parseInt(s1.substring(3))));
                this.cipher = paddedBufferedBlockCipher1;
                return;
            }
            paddedBufferedBlockCipher0 = new PaddedBufferedBlockCipher(new OFBBlockCipher(this.cipher.getUnderlyingCipher(), this.cipher.getBlockSize() * 8));
            this.cipher = paddedBufferedBlockCipher0;
            return;
        }
        if(s1.startsWith("CFB")) {
            this.ivLength = this.cipher.getUnderlyingCipher().getBlockSize();
            if(s1.length() != 3) {
                paddedBufferedBlockCipher1 = new PaddedBufferedBlockCipher(new CFBBlockCipher(this.cipher.getUnderlyingCipher(), Integer.parseInt(s1.substring(3))));
                this.cipher = paddedBufferedBlockCipher1;
                return;
            }
            paddedBufferedBlockCipher0 = new PaddedBufferedBlockCipher(new CFBBlockCipher(this.cipher.getUnderlyingCipher(), this.cipher.getBlockSize() * 8));
            this.cipher = paddedBufferedBlockCipher0;
            return;
        }
        throw new IllegalArgumentException("can\'t support mode " + s);
    }

    protected void engineSetPadding(String s) throws NoSuchPaddingException {
    }

    protected Key engineUnwrap(byte[] arr_b, String s, int v) throws InvalidKeyException {
        byte[] arr_b1;
        try {
            arr_b1 = this.engineDoFinal(arr_b, 0, arr_b.length);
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
        try {
            KeyFactory keyFactory0 = KeyFactory.getInstance(s, "BC");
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
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            throw new InvalidKeyException("Unknown key type " + noSuchAlgorithmException0.getMessage());
        }
        catch(InvalidKeySpecException invalidKeySpecException0) {
            throw new InvalidKeyException("Unknown key type " + invalidKeySpecException0.getMessage());
        }
        throw new InvalidKeyException("Unknown key type " + v);
    }

    protected int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    protected byte[] engineUpdate(byte[] arr_b, int v, int v1) {
        int v2 = this.cipher.getUpdateOutputSize(v1);
        if(v2 > 0) {
            byte[] arr_b1 = new byte[v2];
            this.cipher.processBytes(arr_b, v, v1, arr_b1, 0);
            return arr_b1;
        }
        this.cipher.processBytes(arr_b, v, v1, null, 0);
        return null;
    }

    protected byte[] engineWrap(Key key0) throws IllegalBlockSizeException, InvalidKeyException {
    }
}

