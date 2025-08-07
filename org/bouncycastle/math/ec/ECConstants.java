package org.bouncycastle.math.ec;

import java.math.BigInteger;

public interface ECConstants {
    public static final BigInteger EIGHT;
    public static final BigInteger FOUR;
    public static final BigInteger ONE;
    public static final BigInteger THREE;
    public static final BigInteger TWO;
    public static final BigInteger ZERO;

    static {
        ECConstants.ZERO = BigInteger.valueOf(0L);
        ECConstants.ONE = BigInteger.valueOf(1L);
        ECConstants.TWO = BigInteger.valueOf(2L);
        ECConstants.THREE = BigInteger.valueOf(3L);
        ECConstants.FOUR = BigInteger.valueOf(4L);
        ECConstants.EIGHT = BigInteger.valueOf(8L);
    }
}

