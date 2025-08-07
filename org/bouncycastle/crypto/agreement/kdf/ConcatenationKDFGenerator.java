package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;

public class ConcatenationKDFGenerator implements DerivationFunction {
    private Digest digest;
    private int hLen;
    private byte[] otherInfo;
    private byte[] shared;

    public ConcatenationKDFGenerator(Digest digest0) {
    }

    private void ItoOSP(int v, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
    }

    public Digest getDigest() {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
    }
}

