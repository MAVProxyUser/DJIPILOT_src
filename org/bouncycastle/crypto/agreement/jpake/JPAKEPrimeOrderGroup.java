package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;

public class JPAKEPrimeOrderGroup {
    private final BigInteger g;
    private final BigInteger p;
    private final BigInteger q;

    public JPAKEPrimeOrderGroup(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    JPAKEPrimeOrderGroup(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, boolean z) {
        JPAKEUtil.validateNotNull(bigInteger0, "p");
        JPAKEUtil.validateNotNull(bigInteger1, "q");
        JPAKEUtil.validateNotNull(bigInteger2, "g");
        if(!z) {
            if(!bigInteger0.subtract(JPAKEUtil.ONE).mod(bigInteger1).equals(JPAKEUtil.ZERO)) {
                throw new IllegalArgumentException("p-1 must be evenly divisible by q");
            }
            if(bigInteger2.compareTo(BigInteger.valueOf(2L)) == -1 || bigInteger2.compareTo(bigInteger0.subtract(JPAKEUtil.ONE)) == 1) {
                throw new IllegalArgumentException("g must be in [2, p-1]");
            }
            if(!bigInteger2.modPow(bigInteger1, bigInteger0).equals(JPAKEUtil.ONE)) {
                throw new IllegalArgumentException("g^q mod p must equal 1");
            }
            if(!bigInteger0.isProbablePrime(20)) {
                throw new IllegalArgumentException("p must be prime");
            }
            if(!bigInteger1.isProbablePrime(20)) {
                throw new IllegalArgumentException("q must be prime");
            }
        }
        this.p = bigInteger0;
        this.q = bigInteger1;
        this.g = bigInteger2;
    }

    public BigInteger getG() {
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
    }
}

