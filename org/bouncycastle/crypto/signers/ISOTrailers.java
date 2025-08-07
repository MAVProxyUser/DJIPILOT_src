package org.bouncycastle.crypto.signers;

import java.util.Map;
import org.bouncycastle.crypto.Digest;

public class ISOTrailers {
    public static final int TRAILER_IMPLICIT;
    public static final int TRAILER_RIPEMD128;
    public static final int TRAILER_RIPEMD160;
    public static final int TRAILER_SHA1;
    public static final int TRAILER_SHA224;
    public static final int TRAILER_SHA256;
    public static final int TRAILER_SHA384;
    public static final int TRAILER_SHA512;
    public static final int TRAILER_SHA512_224;
    public static final int TRAILER_SHA512_256;
    public static final int TRAILER_WHIRLPOOL;
    private static final Map trailerMap;

    static {
    }

    public static Integer getTrailer(Digest digest0) {
    }

    public static boolean noTrailerAvailable(Digest digest0) {
        String s = digest0.getAlgorithmName();
        return ISOTrailers.trailerMap.containsKey(s) ^ 1;
    }
}

