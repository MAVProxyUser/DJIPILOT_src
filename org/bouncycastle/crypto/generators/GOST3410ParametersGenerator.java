package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.GOST3410Parameters;
import org.bouncycastle.crypto.params.GOST3410ValidationParameters;

public class GOST3410ParametersGenerator {
    private static final BigInteger ONE;
    private static final BigInteger TWO;
    private SecureRandom init_random;
    private int size;
    private int typeproc;

    static {
    }

    public GOST3410Parameters generateParameters() {
        BigInteger[] arr_bigInteger = new BigInteger[2];
        if(this.typeproc == 1) {
            int v = this.init_random.nextInt();
            int v1 = this.init_random.nextInt();
            switch(this.size) {
                case 0x200: {
                    this.procedure_A(v, v1, arr_bigInteger, 0x200);
                    goto label_10;
                }
                case 0x400: {
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Ooops! key size 512 or 1024 bit.");
                }
            }
            this.procedure_B(v, v1, arr_bigInteger);
        label_10:
            BigInteger bigInteger0 = arr_bigInteger[0];
            BigInteger bigInteger1 = arr_bigInteger[1];
            return new GOST3410Parameters(bigInteger0, bigInteger1, this.procedure_C(bigInteger0, bigInteger1), new GOST3410ValidationParameters(v, v1));
        }
        long v2 = this.init_random.nextLong();
        long v3 = this.init_random.nextLong();
        switch(this.size) {
            case 0x200: {
                this.procedure_Aa(v2, v3, arr_bigInteger, 0x200);
                goto label_21;
            }
            case 0x400: {
                this.procedure_Bb(v2, v3, arr_bigInteger);
            label_21:
                BigInteger bigInteger2 = arr_bigInteger[0];
                BigInteger bigInteger3 = arr_bigInteger[1];
                return new GOST3410Parameters(bigInteger2, bigInteger3, this.procedure_C(bigInteger2, bigInteger3), new GOST3410ValidationParameters(v2, v3));
            }
            default: {
                throw new IllegalStateException("Ooops! key size 512 or 1024 bit.");
            }
        }
    }

    public void init(int v, int v1, SecureRandom secureRandom0) {
        this.size = v;
        this.typeproc = v1;
        this.init_random = secureRandom0;
    }

    private int procedure_A(int v, int v1, BigInteger[] arr_bigInteger, int v2) {
    }

    private long procedure_Aa(long v, long v1, BigInteger[] arr_bigInteger, int v2) {
    }

    private void procedure_B(int v, int v1, BigInteger[] arr_bigInteger) {
        BigInteger bigInteger6;
        int v2;
        for(v2 = v; v2 < 0 || v2 > 0x10000; v2 = this.init_random.nextInt() / 0x8000) {
        }
        int v3;
        for(v3 = v1; v3 < 0 || v3 > 0x10000 || v3 / 2 == 0; v3 = this.init_random.nextInt() / 0x8000 + 1) {
        }
        BigInteger[] arr_bigInteger1 = new BigInteger[2];
        BigInteger bigInteger0 = new BigInteger(Integer.toString(v3));
        BigInteger bigInteger1 = new BigInteger("19381");
        int v4 = this.procedure_A(v2, v3, arr_bigInteger1, 0x100);
        BigInteger bigInteger2 = arr_bigInteger1[0];
        int v5 = this.procedure_A(v4, v3, arr_bigInteger1, 0x200);
        BigInteger bigInteger3 = arr_bigInteger1[0];
        BigInteger[] arr_bigInteger2 = new BigInteger[65];
        arr_bigInteger2[0] = new BigInteger(Integer.toString(v5));
    label_19:
        for(int v6 = 0; v6 < 0x40; ++v6) {
            arr_bigInteger2[v6 + 1] = arr_bigInteger2[v6].multiply(bigInteger1).add(bigInteger0).mod(GOST3410ParametersGenerator.TWO.pow(16));
        }
        BigInteger bigInteger4 = new BigInteger("0");
        for(int v7 = 0; v7 < 0x40; ++v7) {
            bigInteger4 = bigInteger4.add(arr_bigInteger2[v7].multiply(GOST3410ParametersGenerator.TWO.pow(v7 * 16)));
        }
        arr_bigInteger2[0] = arr_bigInteger2[0x40];
        BigInteger bigInteger5 = GOST3410ParametersGenerator.TWO.pow(0x3FF).divide(bigInteger2.multiply(bigInteger3)).add(GOST3410ParametersGenerator.TWO.pow(0x3FF).multiply(bigInteger4).divide(bigInteger2.multiply(bigInteger3).multiply(GOST3410ParametersGenerator.TWO.pow(0x400))));
        if(bigInteger5.mod(GOST3410ParametersGenerator.TWO).compareTo(GOST3410ParametersGenerator.ONE) == 0) {
            bigInteger5 = bigInteger5.add(GOST3410ParametersGenerator.ONE);
        }
        int v8 = 0;
        while(true) {
            bigInteger6 = bigInteger2.multiply(bigInteger3).multiply(bigInteger5.add(BigInteger.valueOf(v8))).add(GOST3410ParametersGenerator.ONE);
            if(bigInteger6.compareTo(GOST3410ParametersGenerator.TWO.pow(0x400)) == 1) {
                goto label_19;
            }
            BigInteger bigInteger7 = bigInteger2.multiply(bigInteger3).multiply(bigInteger5.add(BigInteger.valueOf(v8)));
            if(GOST3410ParametersGenerator.TWO.modPow(bigInteger7, bigInteger6).compareTo(GOST3410ParametersGenerator.ONE) == 0) {
                BigInteger bigInteger8 = bigInteger2.multiply(bigInteger5.add(BigInteger.valueOf(v8)));
                if(GOST3410ParametersGenerator.TWO.modPow(bigInteger8, bigInteger6).compareTo(GOST3410ParametersGenerator.ONE) != 0) {
                    break;
                }
            }
            v8 += 2;
        }
        arr_bigInteger[0] = bigInteger6;
        arr_bigInteger[1] = bigInteger2;
    }

    private void procedure_Bb(long v, long v1, BigInteger[] arr_bigInteger) {
    }

    private BigInteger procedure_C(BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

