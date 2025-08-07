package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import org.bouncycastle.crypto.params.SRP6GroupParameters;
import org.bouncycastle.util.encoders.Hex;

public class SRP6StandardGroups {
    public static final SRP6GroupParameters rfc5054_1024;
    private static final String rfc5054_1024_N;
    private static final String rfc5054_1024_g;
    public static final SRP6GroupParameters rfc5054_1536;
    private static final String rfc5054_1536_N;
    private static final String rfc5054_1536_g;
    public static final SRP6GroupParameters rfc5054_2048;
    private static final String rfc5054_2048_N;
    private static final String rfc5054_2048_g;
    public static final SRP6GroupParameters rfc5054_3072;
    private static final String rfc5054_3072_N;
    private static final String rfc5054_3072_g;
    public static final SRP6GroupParameters rfc5054_4096;
    private static final String rfc5054_4096_N;
    private static final String rfc5054_4096_g;
    public static final SRP6GroupParameters rfc5054_6144;
    private static final String rfc5054_6144_N;
    private static final String rfc5054_6144_g;
    public static final SRP6GroupParameters rfc5054_8192;
    private static final String rfc5054_8192_N;
    private static final String rfc5054_8192_g;

    static {
    }

    private static BigInteger fromHex(String s) {
        return new BigInteger(1, Hex.decode(s));
    }

    private static SRP6GroupParameters fromNG(String s, String s1) {
    }
}

