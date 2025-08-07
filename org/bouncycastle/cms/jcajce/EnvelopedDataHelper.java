package org.bouncycastle.cms.jcajce;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.pkcs.RC2CBCParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.SecretKeySizeProvider;
import org.bouncycastle.operator.SymmetricKeyUnwrapper;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper;
import org.bouncycastle.operator.jcajce.JceKTSKeyUnwrapper;

public class EnvelopedDataHelper {
    interface JCECallback {
        Object doInJCE() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;
    }

    protected static final Map BASE_CIPHER_NAMES;
    protected static final Map CIPHER_ALG_NAMES;
    protected static final SecretKeySizeProvider KEY_SIZE_PROVIDER;
    protected static final Map MAC_ALG_NAMES;
    private static final Map PBKDF2_ALG_NAMES;
    private JcaJceExtHelper helper;
    private static final short[] rc2Ekb;
    private static final short[] rc2Table;

    static {
    }

    EnvelopedDataHelper(JcaJceExtHelper jcaJceExtHelper0) {
    }

    byte[] calculateDerivedKey(int v, char[] arr_c, AlgorithmIdentifier algorithmIdentifier0, int v1) throws CMSException {
    }

    AlgorithmParameterGenerator createAlgorithmParameterGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws GeneralSecurityException {
    }

    AlgorithmParameters createAlgorithmParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    public JceAsymmetricKeyUnwrapper createAsymmetricUnwrapper(AlgorithmIdentifier algorithmIdentifier0, PrivateKey privateKey0) {
    }

    public JceKTSKeyUnwrapper createAsymmetricUnwrapper(AlgorithmIdentifier algorithmIdentifier0, PrivateKey privateKey0, byte[] arr_b, byte[] arr_b1) {
    }

    Cipher createCipher(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
        try {
            String s = (String)EnvelopedDataHelper.CIPHER_ALG_NAMES.get(aSN1ObjectIdentifier0);
            if(s == null) {
                return this.helper.createCipher(aSN1ObjectIdentifier0.getId());
            }
            try {
                return this.helper.createCipher(s);
            }
            catch(NoSuchAlgorithmException unused_ex) {
                return this.helper.createCipher(aSN1ObjectIdentifier0.getId());
            }
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new CMSException("cannot create cipher: " + generalSecurityException0.getMessage(), generalSecurityException0);
        }
    }

    public Cipher createContentCipher(Key key0, AlgorithmIdentifier algorithmIdentifier0) throws CMSException {
        return (Cipher)EnvelopedDataHelper.execute(new JCECallback(algorithmIdentifier0, key0) {
            final AlgorithmIdentifier val$encryptionAlgID;
            final Key val$sKey;

            @Override  // org.bouncycastle.cms.jcajce.EnvelopedDataHelper$JCECallback
            public Object doInJCE() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
                Object object0 = EnvelopedDataHelper.this.createCipher(this.val$encryptionAlgID.getAlgorithm());
                ASN1Encodable aSN1Encodable0 = this.val$encryptionAlgID.getParameters();
                String s = this.val$encryptionAlgID.getAlgorithm().getId();
                if(aSN1Encodable0 != null && !(aSN1Encodable0 instanceof ASN1Null)) {
                    try {
                        AlgorithmParameters algorithmParameters0 = EnvelopedDataHelper.this.createAlgorithmParameters(this.val$encryptionAlgID.getAlgorithm());
                        CMSUtils.loadParameters(algorithmParameters0, aSN1Encodable0);
                        ((Cipher)object0).init(2, this.val$sKey, algorithmParameters0);
                    }
                    catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
                        if(!s.equals("1.3.14.3.2.7") && (!s.equals("1.2.840.113549.3.7") && !s.equals("1.3.6.1.4.1.188.7.1.1.2") && !s.equals("2.16.840.1.101.3.4.1.2") && !s.equals("2.16.840.1.101.3.4.1.22") && !s.equals("2.16.840.1.101.3.4.1.42"))) {
                            throw noSuchAlgorithmException0;
                        }
                        IvParameterSpec ivParameterSpec0 = new IvParameterSpec(ASN1OctetString.getInstance(aSN1Encodable0).getOctets());
                        ((Cipher)object0).init(2, this.val$sKey, ivParameterSpec0);
                    }
                    return object0;
                }
                if(!s.equals("1.3.14.3.2.7") && !s.equals("1.2.840.113549.3.7") && !s.equals("1.3.6.1.4.1.188.7.1.1.2") && !s.equals("1.2.840.113533.7.66.10")) {
                    ((Cipher)object0).init(2, this.val$sKey);
                    return object0;
                }
                IvParameterSpec ivParameterSpec1 = new IvParameterSpec(new byte[8]);
                ((Cipher)object0).init(2, this.val$sKey, ivParameterSpec1);
                return object0;
            }
        });
    }

    Mac createContentMac(Key key0, AlgorithmIdentifier algorithmIdentifier0) throws CMSException {
        return (Mac)EnvelopedDataHelper.execute(new JCECallback(algorithmIdentifier0, key0) {
            final AlgorithmIdentifier val$macAlgId;
            final Key val$sKey;

            @Override  // org.bouncycastle.cms.jcajce.EnvelopedDataHelper$JCECallback
            public Object doInJCE() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
            }
        });
    }

    KeyAgreement createKeyAgreement(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    public KeyFactory createKeyFactory(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
        try {
            String s = (String)EnvelopedDataHelper.BASE_CIPHER_NAMES.get(aSN1ObjectIdentifier0);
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
            throw new CMSException("cannot create key factory: " + generalSecurityException0.getMessage(), generalSecurityException0);
        }
    }

    public KeyGenerator createKeyGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    KeyPairGenerator createKeyPairGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    Mac createMac(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    Cipher createRFC3211Wrapper(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    SecretKeyFactory createSecretKeyFactory(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
    }

    public SymmetricKeyUnwrapper createSymmetricUnwrapper(AlgorithmIdentifier algorithmIdentifier0, SecretKey secretKey0) {
    }

    static Object execute(JCECallback envelopedDataHelper$JCECallback0) throws CMSException {
    }

    AlgorithmParameters generateParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SecretKey secretKey0, SecureRandom secureRandom0) throws CMSException {
    }

    AlgorithmIdentifier getAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmParameters algorithmParameters0) throws CMSException {
    }

    public AlgorithmIdentifier getAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmParameterSpec algorithmParameterSpec0) {
        if((algorithmParameterSpec0 instanceof IvParameterSpec)) {
            return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new DEROctetString(((IvParameterSpec)algorithmParameterSpec0).getIV()));
        }
        if((algorithmParameterSpec0 instanceof RC2ParameterSpec)) {
            int v = ((RC2ParameterSpec)algorithmParameterSpec0).getEffectiveKeyBits();
            if(v != -1) {
                if(v < 0x100) {
                    v = EnvelopedDataHelper.rc2Table[v];
                }
                return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new RC2CBCParameter(v, ((RC2ParameterSpec)algorithmParameterSpec0).getIV()));
            }
            return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new RC2CBCParameter(((RC2ParameterSpec)algorithmParameterSpec0).getIV()));
        }
        throw new IllegalStateException("unknown parameter spec: " + algorithmParameterSpec0);
    }

    String getBaseCipherName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public Key getJceKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, GenericKey genericKey0) {
    }

    Key getJceKey(GenericKey genericKey0) {
    }

    public void keySizeCheck(AlgorithmIdentifier algorithmIdentifier0, Key key0) throws CMSException {
    }
}

