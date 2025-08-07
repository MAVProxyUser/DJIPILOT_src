package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.IOException;
import java.math.BigInteger;

public interface DSAEncoder {
    BigInteger[] decode(byte[] arg1) throws IOException;

    byte[] encode(BigInteger arg1, BigInteger arg2) throws IOException;
}

