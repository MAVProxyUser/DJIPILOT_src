package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.MacDerivationFunction;

public class KDFFeedbackBytesGenerator implements MacDerivationFunction {
    private static final BigInteger INTEGER_MAX;
    private static final BigInteger TWO;
    private byte[] fixedInputData;
    private int generatedBytes;
    private final int h;
    private byte[] ios;
    private byte[] iv;
    private byte[] k;
    private int maxSizeExcl;
    private final Mac prf;
    private boolean useCounter;

    static {
    }

    public KDFFeedbackBytesGenerator(Mac mac0) {
        this.prf = mac0;
        this.h = mac0.getMacSize();
        this.k = new byte[this.h];
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
    }

    private void generateNext() {
    }

    @Override  // org.bouncycastle.crypto.MacDerivationFunction
    public Mac getMac() {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
    }
}

