package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.BigIntegers;

public class SRP6Util {
    private static BigInteger ONE;
    private static BigInteger ZERO;

    static {
    }

    public static BigInteger calculateK(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public static BigInteger calculateKey(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public static BigInteger calculateM1(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
    }

    public static BigInteger calculateM2(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
    }

    public static BigInteger calculateU(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
        return SRP6Util.hashPaddedPair(digest0, bigInteger0, bigInteger1, bigInteger2);
    }

    public static BigInteger calculateX(Digest digest0, BigInteger bigInteger0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public static BigInteger generatePrivateValue(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, SecureRandom secureRandom0) {
        int v = Math.min(0x100, bigInteger0.bitLength() / 2);
        return BigIntegers.createRandomInRange(SRP6Util.ONE.shiftLeft(v - 1), bigInteger0.subtract(SRP6Util.ONE), secureRandom0);
    }

    private static byte[] getPadded(BigInteger bigInteger0, int v) {
    }

    private static BigInteger hashPaddedPair(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    private static BigInteger hashPaddedTriplet(Digest digest0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
    }

    public static BigInteger validatePublicValue(BigInteger bigInteger0, BigInteger bigInteger1) throws CryptoException {
    }
}

