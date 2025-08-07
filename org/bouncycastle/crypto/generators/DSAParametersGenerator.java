package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.DSAParameterGenerationParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.util.BigIntegers;

public class DSAParametersGenerator {
    private int L;
    private int N;
    private static final BigInteger ONE;
    private static final BigInteger TWO;
    private static final BigInteger ZERO;
    private int certainty;
    private Digest digest;
    private int iterations;
    private SecureRandom random;
    private int usageIndex;
    private boolean use186_3;

    static {
    }

    public DSAParametersGenerator() {
        this(DigestFactory.createSHA1());
    }

    public DSAParametersGenerator(Digest digest0) {
        this.digest = digest0;
    }

    private static BigInteger calculateGenerator_FIPS186_2(BigInteger bigInteger0, BigInteger bigInteger1, SecureRandom secureRandom0) {
        BigInteger bigInteger4;
        BigInteger bigInteger2 = bigInteger0.subtract(DSAParametersGenerator.ONE).divide(bigInteger1);
        BigInteger bigInteger3 = bigInteger0.subtract(DSAParametersGenerator.TWO);
        do {
            bigInteger4 = BigIntegers.createRandomInRange(DSAParametersGenerator.TWO, bigInteger3, secureRandom0).modPow(bigInteger2, bigInteger0);
        }
        while(bigInteger4.bitLength() <= 1);
        return bigInteger4;
    }

    private static BigInteger calculateGenerator_FIPS186_3_Unverifiable(BigInteger bigInteger0, BigInteger bigInteger1, SecureRandom secureRandom0) {
        return DSAParametersGenerator.calculateGenerator_FIPS186_2(bigInteger0, bigInteger1, secureRandom0);
    }

    private static BigInteger calculateGenerator_FIPS186_3_Verifiable(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b, int v) {
    }

    public DSAParameters generateParameters() {
    }

    private DSAParameters generateParameters_FIPS186_2() {
    }

    private DSAParameters generateParameters_FIPS186_3() {
    }

    private static int getDefaultN(int v) {
    }

    private static int getMinimumIterations(int v) {
    }

    private static void hash(Digest digest0, byte[] arr_b, byte[] arr_b1, int v) {
    }

    private static void inc(byte[] arr_b) {
    }

    public void init(int v, int v1, SecureRandom secureRandom0) {
        this.L = v;
        this.N = DSAParametersGenerator.getDefaultN(v);
        this.certainty = v1;
        this.iterations = Math.max(DSAParametersGenerator.getMinimumIterations(this.L), (v1 + 1) / 2);
        this.random = secureRandom0;
        this.use186_3 = false;
        this.usageIndex = -1;
    }

    public void init(DSAParameterGenerationParameters dSAParameterGenerationParameters0) {
        int v = dSAParameterGenerationParameters0.getL();
        int v1 = dSAParameterGenerationParameters0.getN();
        if(v >= 0x400 && v <= 0xC00 && v % 0x400 == 0) {
            if(v == 0x400 && v1 != 0xA0) {
                throw new IllegalArgumentException("N must be 160 for L = 1024");
            }
            if(v == 0x800) {
                switch(v1) {
                    case 0xE0: 
                    case 0x100: {
                        goto label_8;
                    }
                }
                throw new IllegalArgumentException("N must be 224 or 256 for L = 2048");
            }
        label_8:
            if(v == 0xC00 && v1 != 0x100) {
                throw new IllegalArgumentException("N must be 256 for L = 3072");
            }
            if(this.digest.getDigestSize() * 8 >= v1) {
                this.L = v;
                this.N = v1;
                this.certainty = dSAParameterGenerationParameters0.getCertainty();
                this.iterations = Math.max(DSAParametersGenerator.getMinimumIterations(v), (this.certainty + 1) / 2);
                this.random = dSAParameterGenerationParameters0.getRandom();
                this.use186_3 = true;
                this.usageIndex = dSAParameterGenerationParameters0.getUsageIndex();
                return;
            }
            throw new IllegalStateException("Digest output size too small for value of N");
        }
        throw new IllegalArgumentException("L values must be between 1024 and 3072 and a multiple of 1024");
    }

    private boolean isProbablePrime(BigInteger bigInteger0) {
    }
}

