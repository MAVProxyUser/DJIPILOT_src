package org.bouncycastle.jcajce.provider.asymmetric.ec;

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
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.KeyEncoder;
import org.bouncycastle.crypto.engines.IESEngine;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.spec.IESParameterSpec;

public class IESCipher extends CipherSpi {
    public static class ECIES extends IESCipher {
    }

    public static class ECIESwithAESCBC extends ECIESwithCipher {
    }

    public static class ECIESwithCipher extends IESCipher {
        public ECIESwithCipher(BlockCipher blockCipher0, int v) {
        }
    }

    public static class ECIESwithDESedeCBC extends ECIESwithCipher {
    }

    private ByteArrayOutputStream buffer;
    private boolean dhaesMode;
    private IESEngine engine;
    private AlgorithmParameters engineParam;
    private IESParameterSpec engineSpec;
    private final JcaJceHelper helper;
    private int ivLength;
    private AsymmetricKeyParameter key;
    private AsymmetricKeyParameter otherKeyParameter;
    private SecureRandom random;
    private int state;

    public IESCipher(IESEngine iESEngine0) {
    }

    public IESCipher(IESEngine iESEngine0, int v) {
    }

    @Override  // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {

        class org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher.1 implements KeyEncoder {
            final boolean val$usePointCompression;

            org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher.1(IESCipher iESCipher0, boolean z) {
            }

            @Override  // org.bouncycastle.crypto.KeyEncoder
            public byte[] getEncoded(AsymmetricKeyParameter asymmetricKeyParameter0) {
            }
        }

    }

    @Override  // javax.crypto.CipherSpi
    public int engineGetBlockSize() {
    }

    @Override  // javax.crypto.CipherSpi
    public byte[] engineGetIV() {
    }

    @Override  // javax.crypto.CipherSpi
    public int engineGetKeySize(Key key0) {
    }

    @Override  // javax.crypto.CipherSpi
    public int engineGetOutputSize(int v) {
        if(this.key != null) {
            int v1 = this.engine.getMac().getMacSize();
            int v2 = this.otherKeyParameter == null ? (((ECKeyParameters)this.key).getParameters().getCurve().getFieldSize() + 7) * 2 / 8 : 0;
            if(this.engine.getCipher() != null) {
                switch(this.state) {
                    case 1: 
                    case 3: {
                        goto label_6;
                    }
                    case 2: 
                    case 4: {
                        goto label_8;
                    }
                }
                throw new IllegalStateException("cipher not initialised");
            label_6:
                BufferedBlockCipher bufferedBlockCipher0 = this.engine.getCipher();
                goto label_11;
            label_8:
                bufferedBlockCipher0 = this.engine.getCipher();
                v = v - v1 - v2;
            label_11:
                v = bufferedBlockCipher0.getOutputSize(v);
            }
            switch(this.state) {
                case 1: 
                case 3: {
                    return this.buffer.size() + v1 + 1 + v2 + v;
                }
                case 2: 
                case 4: {
                    break;
                }
                default: {
                    throw new IllegalStateException("cipher not initialised");
                }
            }
            return this.buffer.size() - v1 - v2 + v;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override  // javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
    }

    @Override  // javax.crypto.CipherSpi
    public void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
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
    }

    @Override  // javax.crypto.CipherSpi
    public int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
        this.buffer.write(arr_b, v, v1);
        return 0;
    }

    @Override  // javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] arr_b, int v, int v1) {
    }
}

