package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.util.Vector;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.NaccacheSternKeyParameters;

public class NaccacheSternEngine implements AsymmetricBlockCipher {
    private static BigInteger ONE;
    private static BigInteger ZERO;
    private boolean debug;
    private boolean forEncryption;
    private NaccacheSternKeyParameters key;
    private Vector[] lookup;

    static {
    }

    public byte[] addCryptedBlocks(byte[] arr_b, byte[] arr_b1) throws InvalidCipherTextException {
    }

    private static BigInteger chineseRemainder(Vector vector0, Vector vector1) {
    }

    public byte[] encrypt(BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    public byte[] processData(byte[] arr_b) throws InvalidCipherTextException {
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }
}

