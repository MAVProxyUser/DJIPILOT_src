package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.KeyEncoder;
import org.bouncycastle.crypto.agreement.DHBasicAgreement;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.IESEngine;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.spec.IESParameterSpec;
import org.bouncycastle.util.Strings;

public class IESCipher extends CipherSpi {
    public static class IES extends IESCipher {
    }

    public static class IESwithAESCBC extends IESCipher {
        public IESwithAESCBC() {
            super(new IESEngine(new DHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()), new HMac(DigestFactory.createSHA1()), new PaddedBufferedBlockCipher(new CBCBlockCipher(new AESEngine()))), 16);
        }
    }

    public static class IESwithDESedeCBC extends IESCipher {
        public IESwithDESedeCBC() {
            super(new IESEngine(new DHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()), new HMac(DigestFactory.createSHA1()), new PaddedBufferedBlockCipher(new CBCBlockCipher(new DESedeEngine()))), 8);
        }
    }

    private ByteArrayOutputStream buffer;
    private boolean dhaesMode;
    private IESEngine engine;
    private AlgorithmParameters engineParam;
    private IESParameterSpec engineSpec;
    private final JcaJceHelper helper;
    private final int ivLength;
    private AsymmetricKeyParameter key;
    private AsymmetricKeyParameter otherKeyParameter;
    private SecureRandom random;
    private int state;

    public IESCipher(IESEngine iESEngine0) {
        this.helper = new BCJcaJceHelper();
        this.state = -1;
        this.buffer = new ByteArrayOutputStream();
        this.engineParam = null;
        this.engineSpec = null;
        this.dhaesMode = false;
        this.otherKeyParameter = null;
        this.engine = iESEngine0;
        this.ivLength = 0;
    }

    public IESCipher(IESEngine iESEngine0, int v) {
    }

    @Override  // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        byte[] arr_b2 = this.engineDoFinal(arr_b, v, v1);
        System.arraycopy(arr_b2, 0, arr_b1, v2, arr_b2.length);
        return arr_b2.length;
    }

    @Override  // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {

        class org.bouncycastle.jcajce.provider.asymmetric.dh.IESCipher.1 implements KeyEncoder {
            org.bouncycastle.jcajce.provider.asymmetric.dh.IESCipher.1(IESCipher iESCipher0) {
            }

            @Override  // org.bouncycastle.crypto.KeyEncoder
            public byte[] getEncoded(AsymmetricKeyParameter asymmetricKeyParameter0) {
            }
        }

    }

    @Override  // javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        return this.engine.getCipher() == null ? 0 : this.engine.getCipher().getBlockSize();
    }

    @Override  // javax.crypto.CipherSpi
    public byte[] engineGetIV() {
    }

    @Override  // javax.crypto.CipherSpi
    public int engineGetKeySize(Key key0) {
    }

    @Override  // javax.crypto.CipherSpi
    public int engineGetOutputSize(int v) {
    }

    @Override  // javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
    }

    @Override  // javax.crypto.CipherSpi
    public void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec0;
        if(algorithmParameters0 == null) {
            algorithmParameterSpec0 = null;
        }
        else {
            try {
                algorithmParameterSpec0 = algorithmParameters0.getParameterSpec(IESParameterSpec.class);
            }
            catch(Exception exception0) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + exception0.toString());
            }
        }
        this.engineParam = algorithmParameters0;
        this.engineInit(v, key0, algorithmParameterSpec0, secureRandom0);
    }

    @Override  // javax.crypto.CipherSpi
    public void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // javax.crypto.CipherSpi
    public void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException, InvalidKeyException {
    }

    @Override  // javax.crypto.CipherSpi
    public void engineSetMode(String s) throws NoSuchAlgorithmException {
    }

    @Override  // javax.crypto.CipherSpi
    public void engineSetPadding(String s) throws NoSuchPaddingException {
        String s1 = Strings.toUpperCase(s);
        if(!s1.equals("NOPADDING") && !s1.equals("PKCS5PADDING") && !s1.equals("PKCS7PADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    @Override  // javax.crypto.CipherSpi
    public int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] arr_b, int v, int v1) {
    }
}

