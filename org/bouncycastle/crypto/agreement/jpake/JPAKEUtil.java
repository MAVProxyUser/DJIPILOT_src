package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;

public class JPAKEUtil {
    static final BigInteger ONE;
    static final BigInteger ZERO;

    static {
    }

    public static BigInteger calculateA(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
    }

    public static BigInteger calculateGA(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
    }

    public static BigInteger calculateGx(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    private static BigInteger calculateHashForZeroKnowledgeProof(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, String s, Digest digest0) {
        digest0.reset();
        JPAKEUtil.updateDigestIncludingSize(digest0, bigInteger0);
        JPAKEUtil.updateDigestIncludingSize(digest0, bigInteger1);
        JPAKEUtil.updateDigestIncludingSize(digest0, bigInteger2);
        JPAKEUtil.updateDigestIncludingSize(digest0, s);
        byte[] arr_b = new byte[digest0.getDigestSize()];
        digest0.doFinal(arr_b, 0);
        return new BigInteger(arr_b);
    }

    public static BigInteger calculateKeyingMaterial(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
    }

    private static byte[] calculateMacKey(BigInteger bigInteger0, Digest digest0) {
    }

    public static BigInteger calculateMacTag(String s, String s1, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, Digest digest0) {
    }

    public static BigInteger calculateS(char[] arr_c) {
    }

    public static BigInteger calculateX2s(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    public static BigInteger[] calculateZeroKnowledgeProof(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, String s, Digest digest0, SecureRandom secureRandom0) {
    }

    public static BigInteger generateX1(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    public static BigInteger generateX2(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    private static byte[] intToByteArray(int v) {
    }

    private static void updateDigest(Digest digest0, String s) {
    }

    private static void updateDigest(Digest digest0, BigInteger bigInteger0) {
        byte[] arr_b = BigIntegers.asUnsignedByteArray(bigInteger0);
        digest0.update(arr_b, 0, arr_b.length);
        Arrays.fill(arr_b, 0);
    }

    private static void updateDigestIncludingSize(Digest digest0, String s) {
    }

    private static void updateDigestIncludingSize(Digest digest0, BigInteger bigInteger0) {
    }

    private static void updateMac(Mac mac0, String s) {
    }

    private static void updateMac(Mac mac0, BigInteger bigInteger0) {
    }

    public static void validateGa(BigInteger bigInteger0) throws CryptoException {
    }

    public static void validateGx4(BigInteger bigInteger0) throws CryptoException {
        if(!bigInteger0.equals(JPAKEUtil.ONE)) {
            return;
        }
        throw new CryptoException("g^x validation failed.  g^x should not be 1.");
    }

    public static void validateMacTag(String s, String s1, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, Digest digest0, BigInteger bigInteger5) throws CryptoException {
        if(JPAKEUtil.calculateMacTag(s1, s, bigInteger2, bigInteger3, bigInteger0, bigInteger1, bigInteger4, digest0).equals(bigInteger5)) {
            return;
        }
        throw new CryptoException("Partner MacTag validation failed. Therefore, the password, MAC, or digest algorithm of each participant does not match.");
    }

    public static void validateNotNull(Object object0, String s) {
        if(object0 != null) {
            return;
        }
        throw new NullPointerException(s + " must not be null");
    }

    public static void validateParticipantIdsDiffer(String s, String s1) throws CryptoException {
    }

    public static void validateParticipantIdsEqual(String s, String s1) throws CryptoException {
    }

    public static void validateZeroKnowledgeProof(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger[] arr_bigInteger, String s, Digest digest0) throws CryptoException {
    }
}

