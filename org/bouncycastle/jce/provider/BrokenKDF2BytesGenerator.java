package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.KDFParameters;

public class BrokenKDF2BytesGenerator implements DerivationFunction {
    private Digest digest;
    private byte[] iv;
    private byte[] shared;

    public BrokenKDF2BytesGenerator(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
    }

    public Digest getDigest() {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
        if((derivationParameters0 instanceof KDFParameters)) {
            this.shared = ((KDFParameters)derivationParameters0).getSharedSecret();
            this.iv = ((KDFParameters)derivationParameters0).getIV();
            return;
        }
        throw new IllegalArgumentException("KDF parameters required for generator");
    }
}

