package org.bouncycastle.cert.crmf.jcajce;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.jcajce.util.JcaJceHelper;

class CRMFHelper {
    interface JCECallback {
        Object doInJCE() throws CRMFException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;
    }

    protected static final Map BASE_CIPHER_NAMES;
    protected static final Map CIPHER_ALG_NAMES;
    protected static final Map DIGEST_ALG_NAMES;
    protected static final Map KEY_ALG_NAMES;
    protected static final Map MAC_ALG_NAMES;
    private JcaJceHelper helper;

    static {
        CRMFHelper.BASE_CIPHER_NAMES = new HashMap();
        CRMFHelper.CIPHER_ALG_NAMES = new HashMap();
        CRMFHelper.DIGEST_ALG_NAMES = new HashMap();
        CRMFHelper.KEY_ALG_NAMES = new HashMap();
        CRMFHelper.MAC_ALG_NAMES = new HashMap();
        CRMFHelper.BASE_CIPHER_NAMES.put(PKCSObjectIdentifiers.des_EDE3_CBC, "DESEDE");
        CRMFHelper.BASE_CIPHER_NAMES.put(NISTObjectIdentifiers.id_aes128_CBC, "AES");
        CRMFHelper.BASE_CIPHER_NAMES.put(NISTObjectIdentifiers.id_aes192_CBC, "AES");
        CRMFHelper.BASE_CIPHER_NAMES.put(NISTObjectIdentifiers.id_aes256_CBC, "AES");
        CRMFHelper.CIPHER_ALG_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDE/CBC/PKCS5Padding");
        CRMFHelper.CIPHER_ALG_NAMES.put(CMSAlgorithm.AES128_CBC, "AES/CBC/PKCS5Padding");
        CRMFHelper.CIPHER_ALG_NAMES.put(CMSAlgorithm.AES192_CBC, "AES/CBC/PKCS5Padding");
        CRMFHelper.CIPHER_ALG_NAMES.put(CMSAlgorithm.AES256_CBC, "AES/CBC/PKCS5Padding");
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = new ASN1ObjectIdentifier("1.2.840.113549.1.1.1");
        CRMFHelper.CIPHER_ALG_NAMES.put(aSN1ObjectIdentifier0, "RSA/ECB/PKCS1Padding");
        CRMFHelper.DIGEST_ALG_NAMES.put(OIWObjectIdentifiers.idSHA1, "SHA1");
        CRMFHelper.DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha224, "SHA224");
        CRMFHelper.DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha256, "SHA256");
        CRMFHelper.DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha384, "SHA384");
        CRMFHelper.DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha512, "SHA512");
        CRMFHelper.MAC_ALG_NAMES.put(IANAObjectIdentifiers.hmacSHA1, "HMACSHA1");
        CRMFHelper.MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA1, "HMACSHA1");
        CRMFHelper.MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA224, "HMACSHA224");
        CRMFHelper.MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA256, "HMACSHA256");
        CRMFHelper.MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA384, "HMACSHA384");
        CRMFHelper.MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA512, "HMACSHA512");
        CRMFHelper.KEY_ALG_NAMES.put(PKCSObjectIdentifiers.rsaEncryption, "RSA");
        CRMFHelper.KEY_ALG_NAMES.put(X9ObjectIdentifiers.id_dsa, "DSA");
    }

    CRMFHelper(JcaJceHelper jcaJceHelper0) {
    }

    AlgorithmParameterGenerator createAlgorithmParameterGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws GeneralSecurityException {
    }

    AlgorithmParameters createAlgorithmParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws NoSuchAlgorithmException, NoSuchProviderException {
        String s = (String)CRMFHelper.BASE_CIPHER_NAMES.get(aSN1ObjectIdentifier0);
        if(s != null) {
            try {
                return this.helper.createAlgorithmParameters(s);
            }
            catch(NoSuchAlgorithmException unused_ex) {
                return this.helper.createAlgorithmParameters(aSN1ObjectIdentifier0.getId());
            }
        }
        return this.helper.createAlgorithmParameters(aSN1ObjectIdentifier0.getId());
    }

    Cipher createCipher(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CRMFException {
    }

    Cipher createContentCipher(Key key0, AlgorithmIdentifier algorithmIdentifier0) throws CRMFException {

        class org.bouncycastle.cert.crmf.jcajce.CRMFHelper.1 implements JCECallback {
            final AlgorithmIdentifier val$encryptionAlgID;
            final Key val$sKey;

            org.bouncycastle.cert.crmf.jcajce.CRMFHelper.1(CRMFHelper cRMFHelper0, AlgorithmIdentifier algorithmIdentifier0, Key key0) {
            }

            @Override  // org.bouncycastle.cert.crmf.jcajce.CRMFHelper$JCECallback
            public Object doInJCE() throws CRMFException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
            }
        }

    }

    MessageDigest createDigest(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CRMFException {
    }

    KeyFactory createKeyFactory(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CRMFException {
        try {
            String s = (String)CRMFHelper.KEY_ALG_NAMES.get(aSN1ObjectIdentifier0);
            if(s == null) {
                return this.helper.createKeyFactory(aSN1ObjectIdentifier0.getId());
            }
            try {
                return this.helper.createKeyFactory(s);
            }
            catch(NoSuchAlgorithmException unused_ex) {
                return this.helper.createKeyFactory(aSN1ObjectIdentifier0.getId());
            }
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new CRMFException("cannot create cipher: " + generalSecurityException0.getMessage(), generalSecurityException0);
        }
    }

    public KeyGenerator createKeyGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CRMFException {
    }

    Mac createMac(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CRMFException {
    }

    static Object execute(JCECallback cRMFHelper$JCECallback0) throws CRMFException {
    }

    AlgorithmParameters generateParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SecretKey secretKey0, SecureRandom secureRandom0) throws CRMFException {
    }

    AlgorithmIdentifier getAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmParameters algorithmParameters0) throws CRMFException {
    }

    PublicKey toPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws CRMFException {
    }
}

