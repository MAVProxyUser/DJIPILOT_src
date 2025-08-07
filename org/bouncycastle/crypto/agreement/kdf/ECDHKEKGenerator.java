package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.DigestDerivationFunction;

public class ECDHKEKGenerator implements DigestDerivationFunction {
    private ASN1ObjectIdentifier algorithm;
    private DigestDerivationFunction kdf;
    private int keySize;
    private byte[] z;

    public ECDHKEKGenerator(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.DigestDerivationFunction
    public Digest getDigest() {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
        DHKDFParameters dHKDFParameters0 = (DHKDFParameters)derivationParameters0;
        this.algorithm = dHKDFParameters0.getAlgorithm();
        this.keySize = dHKDFParameters0.getKeySize();
        this.z = dHKDFParameters0.getZ();
    }
}

