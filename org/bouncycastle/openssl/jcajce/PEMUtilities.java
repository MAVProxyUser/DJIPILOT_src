package org.bouncycastle.openssl.jcajce;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import java.util.Set;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.openssl.PEMException;

class PEMUtilities {
    private static final Map KEYSIZES;
    private static final Set PKCS5_SCHEME_1;
    private static final Set PKCS5_SCHEME_2;

    static {
    }

    static byte[] crypt(boolean z, JcaJceHelper jcaJceHelper0, byte[] arr_b, char[] arr_c, String s, byte[] arr_b1) throws PEMException {
    }

    public static SecretKey generateSecretKeyForPKCS5Scheme2(JcaJceHelper jcaJceHelper0, String s, char[] arr_c, byte[] arr_b, int v) throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeySpecException {
        return new SecretKeySpec(jcaJceHelper0.createSecretKeyFactory("PBKDF2with8BIT").generateSecret(new PBEKeySpec(arr_c, arr_b, v, PEMUtilities.getKeySize(s))).getEncoded(), s);
    }

    private static SecretKey getKey(JcaJceHelper jcaJceHelper0, char[] arr_c, String s, int v, byte[] arr_b) throws PEMException {
    }

    private static SecretKey getKey(JcaJceHelper jcaJceHelper0, char[] arr_c, String s, int v, byte[] arr_b, boolean z) throws PEMException {
    }

    static int getKeySize(String s) {
    }

    public static boolean isPKCS12(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isPKCS5Scheme1(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isPKCS5Scheme2(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }
}

