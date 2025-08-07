package org.bouncycastle.crypto.util;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;

public final class DigestFactory {
    public static Digest createMD5() {
    }

    public static Digest createSHA1() {
    }

    public static Digest createSHA224() {
    }

    public static Digest createSHA256() {
        return new SHA256Digest();
    }

    public static Digest createSHA384() {
    }

    public static Digest createSHA3_224() {
    }

    public static Digest createSHA3_256() {
    }

    public static Digest createSHA3_384() {
    }

    public static Digest createSHA3_512() {
    }

    public static Digest createSHA512() {
    }

    public static Digest createSHA512_224() {
    }

    public static Digest createSHA512_256() {
    }
}

