package org.bouncycastle.jcajce.provider.util;

import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.Digest;

public class DigestFactory {
    private static Set md5;
    private static Map oids;
    private static Set sha1;
    private static Set sha224;
    private static Set sha256;
    private static Set sha384;
    private static Set sha3_224;
    private static Set sha3_256;
    private static Set sha3_384;
    private static Set sha3_512;
    private static Set sha512;
    private static Set sha512_224;
    private static Set sha512_256;

    static {
    }

    public static Digest getDigest(String s) {
    }

    public static ASN1ObjectIdentifier getOID(String s) {
    }

    public static boolean isSameDigest(String s, String s1) {
        return (DigestFactory.sha1.contains(s)) && (DigestFactory.sha1.contains(s1)) || (DigestFactory.sha224.contains(s)) && (DigestFactory.sha224.contains(s1)) || (DigestFactory.sha256.contains(s)) && (DigestFactory.sha256.contains(s1)) || (DigestFactory.sha384.contains(s)) && (DigestFactory.sha384.contains(s1)) || (DigestFactory.sha512.contains(s)) && (DigestFactory.sha512.contains(s1)) || (DigestFactory.sha512_224.contains(s)) && (DigestFactory.sha512_224.contains(s1)) || (DigestFactory.sha512_256.contains(s)) && (DigestFactory.sha512_256.contains(s1)) || (DigestFactory.sha3_224.contains(s)) && (DigestFactory.sha3_224.contains(s1)) || (DigestFactory.sha3_256.contains(s)) && (DigestFactory.sha3_256.contains(s1)) || (DigestFactory.sha3_384.contains(s)) && (DigestFactory.sha3_384.contains(s1)) || (DigestFactory.sha3_512.contains(s)) && (DigestFactory.sha3_512.contains(s1)) || (DigestFactory.md5.contains(s)) && (DigestFactory.md5.contains(s1));
    }
}

