package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.DigestDerivationFunction;
import org.bouncycastle.crypto.params.ISO18033KDFParameters;
import org.bouncycastle.crypto.params.KDFParameters;

public class BaseKDFBytesGenerator implements DigestDerivationFunction {
    private int counterStart;
    private Digest digest;
    private byte[] iv;
    private byte[] shared;

    protected BaseKDFBytesGenerator(int v, Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.DigestDerivationFunction
    public Digest getDigest() {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
        if((derivationParameters0 instanceof KDFParameters)) {
            this.shared = ((KDFParameters)derivationParameters0).getSharedSecret();
            this.iv = ((KDFParameters)derivationParameters0).getIV();
            return;
        }
        if((derivationParameters0 instanceof ISO18033KDFParameters)) {
            this.shared = ((ISO18033KDFParameters)derivationParameters0).getSeed();
            this.iv = null;
            return;
        }
        throw new IllegalArgumentException("KDF parameters required for generator");
    }
}

