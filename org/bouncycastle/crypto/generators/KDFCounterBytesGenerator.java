package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.MacDerivationFunction;
import org.bouncycastle.crypto.params.KDFCounterParameters;
import org.bouncycastle.crypto.params.KeyParameter;

public class KDFCounterBytesGenerator implements MacDerivationFunction {
    private static final BigInteger INTEGER_MAX;
    private static final BigInteger TWO;
    private byte[] fixedInputDataCtrPrefix;
    private byte[] fixedInputData_afterCtr;
    private int generatedBytes;
    private final int h;
    private byte[] ios;
    private byte[] k;
    private int maxSizeExcl;
    private final Mac prf;

    static {
    }

    public KDFCounterBytesGenerator(Mac mac0) {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
        int v2 = this.generatedBytes;
        int v3 = v2 + v1;
        if(v3 >= 0 && v3 < this.maxSizeExcl) {
            if(v2 % this.h == 0) {
                this.generateNext();
            }
            int v4 = this.generatedBytes;
            int v5 = Math.min(this.h - v4 % this.h, v1);
            System.arraycopy(this.k, v4 % this.h, arr_b, v, v5);
            this.generatedBytes += v5;
            for(int v6 = v1 - v5; true; v6 -= v5) {
                v += v5;
                if(v6 <= 0) {
                    return v1;
                }
                this.generateNext();
                v5 = Math.min(this.h, v6);
                System.arraycopy(this.k, 0, arr_b, v, v5);
                this.generatedBytes += v5;
            }
            return v1;
        }
        throw new DataLengthException("Current KDFCTR may only be used for " + this.maxSizeExcl + " bytes");
    }

    private void generateNext() {
        int v = this.generatedBytes / this.h + 1;
        byte[] arr_b = this.ios;
        switch(arr_b.length) {
            case 1: {
            label_7:
                this.ios[this.ios.length - 1] = (byte)v;
                this.prf.update(this.fixedInputDataCtrPrefix, 0, this.fixedInputDataCtrPrefix.length);
                this.prf.update(this.ios, 0, this.ios.length);
                this.prf.update(this.fixedInputData_afterCtr, 0, this.fixedInputData_afterCtr.length);
                this.prf.doFinal(this.k, 0);
                return;
            }
            case 2: {
                this.ios[this.ios.length - 2] = (byte)(v >>> 8);
                goto label_7;
            }
            case 3: {
                this.ios[this.ios.length - 3] = (byte)(v >>> 16);
                this.ios[this.ios.length - 2] = (byte)(v >>> 8);
                goto label_7;
            }
            case 4: {
                arr_b[0] = (byte)(v >>> 24);
                this.ios[this.ios.length - 3] = (byte)(v >>> 16);
                this.ios[this.ios.length - 2] = (byte)(v >>> 8);
                goto label_7;
            }
            default: {
                throw new IllegalStateException("Unsupported size of counter i");
            }
        }
    }

    @Override  // org.bouncycastle.crypto.MacDerivationFunction
    public Mac getMac() {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
        if((derivationParameters0 instanceof KDFCounterParameters)) {
            KeyParameter keyParameter0 = new KeyParameter(((KDFCounterParameters)derivationParameters0).getKI());
            this.prf.init(keyParameter0);
            this.fixedInputDataCtrPrefix = ((KDFCounterParameters)derivationParameters0).getFixedInputDataCounterPrefix();
            this.fixedInputData_afterCtr = ((KDFCounterParameters)derivationParameters0).getFixedInputDataCounterSuffix();
            int v = ((KDFCounterParameters)derivationParameters0).getR();
            this.ios = new byte[v / 8];
            BigInteger bigInteger0 = KDFCounterBytesGenerator.TWO.pow(v).multiply(BigInteger.valueOf(this.h));
            this.maxSizeExcl = bigInteger0.compareTo(KDFCounterBytesGenerator.INTEGER_MAX) == 1 ? 0x7FFFFFFF : bigInteger0.intValue();
            this.generatedBytes = 0;
            return;
        }
        throw new IllegalArgumentException("Wrong type of arguments given");
    }
}

