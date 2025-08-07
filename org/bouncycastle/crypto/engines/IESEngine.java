package org.bouncycastle.crypto.engines;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.EphemeralKeyPair;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.KeyParser;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.generators.EphemeralKeyPairGenerator;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.IESParameters;
import org.bouncycastle.crypto.params.KDFParameters;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Pack;

public class IESEngine {
    private byte[] IV;
    byte[] V;
    BasicAgreement agree;
    BufferedBlockCipher cipher;
    boolean forEncryption;
    DerivationFunction kdf;
    private EphemeralKeyPairGenerator keyPairGenerator;
    private KeyParser keyParser;
    Mac mac;
    byte[] macBuf;
    IESParameters param;
    CipherParameters privParam;
    CipherParameters pubParam;

    public IESEngine(BasicAgreement basicAgreement0, DerivationFunction derivationFunction0, Mac mac0) {
    }

    public IESEngine(BasicAgreement basicAgreement0, DerivationFunction derivationFunction0, Mac mac0, BufferedBlockCipher bufferedBlockCipher0) {
    }

    private byte[] decryptBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private byte[] encryptBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private void extractParams(CipherParameters cipherParameters0) {
    }

    public BufferedBlockCipher getCipher() {
    }

    protected byte[] getLengthTag(byte[] arr_b) {
        byte[] arr_b1 = new byte[8];
        if(arr_b != null) {
            Pack.longToBigEndian(((long)arr_b.length) * 8L, arr_b1, 0);
        }
        return arr_b1;
    }

    public Mac getMac() {
        return this.mac;
    }

    public void init(AsymmetricKeyParameter asymmetricKeyParameter0, CipherParameters cipherParameters0, KeyParser keyParser0) {
    }

    public void init(AsymmetricKeyParameter asymmetricKeyParameter0, CipherParameters cipherParameters0, EphemeralKeyPairGenerator ephemeralKeyPairGenerator0) {
    }

    public void init(boolean z, CipherParameters cipherParameters0, CipherParameters cipherParameters1, CipherParameters cipherParameters2) {
    }

    public byte[] processBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
        byte[] arr_b4;
        if(this.forEncryption) {
            EphemeralKeyPairGenerator ephemeralKeyPairGenerator0 = this.keyPairGenerator;
            if(ephemeralKeyPairGenerator0 != null) {
                EphemeralKeyPair ephemeralKeyPair0 = ephemeralKeyPairGenerator0.generate();
                this.privParam = ephemeralKeyPair0.getKeyPair().getPrivate();
                this.V = ephemeralKeyPair0.getEncodedPublicKey();
            }
        }
        else if(this.keyParser != null) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b, v, v1);
            try {
                this.pubParam = this.keyParser.readKey(byteArrayInputStream0);
            }
            catch(IOException iOException0) {
                throw new InvalidCipherTextException("unable to recover ephemeral public key: " + iOException0.getMessage(), iOException0);
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw new InvalidCipherTextException("unable to recover ephemeral public key: " + illegalArgumentException0.getMessage(), illegalArgumentException0);
            }
            this.V = Arrays.copyOfRange(arr_b, v, v1 - byteArrayInputStream0.available() + v);
        }
        this.agree.init(this.privParam);
        BigInteger bigInteger0 = this.agree.calculateAgreement(this.pubParam);
        byte[] arr_b1 = BigIntegers.asUnsignedByteArray(this.agree.getFieldSize(), bigInteger0);
        byte[] arr_b2 = this.V;
        if(arr_b2.length != 0) {
            byte[] arr_b3 = Arrays.concatenate(arr_b2, arr_b1);
            Arrays.fill(arr_b1, 0);
            arr_b1 = arr_b3;
        }
        try {
            KDFParameters kDFParameters0 = new KDFParameters(arr_b1, this.param.getDerivationV());
            this.kdf.init(kDFParameters0);
            arr_b4 = this.forEncryption ? this.encryptBlock(arr_b, v, v1) : this.decryptBlock(arr_b, v, v1);
        }
        catch(Throwable throwable0) {
            Arrays.fill(arr_b1, 0);
            throw throwable0;
        }
        Arrays.fill(arr_b1, 0);
        return arr_b4;
    }
}

