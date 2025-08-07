package org.bouncycastle.operator.jcajce;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.PSSParameterSpec;
import java.util.Map;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.jcajce.util.AlgorithmParametersUtils;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jcajce.util.MessageDigestUtils;
import org.bouncycastle.operator.OperatorCreationException;

class OperatorHelper {
    static class OpCertificateException extends CertificateException {
        private Throwable cause;

        public OpCertificateException(String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
        }
    }

    private static final Map asymmetricWrapperAlgNames;
    private JcaJceHelper helper;
    private static final Map oids;
    private static final Map symmetricKeyAlgNames;
    private static final Map symmetricWrapperAlgNames;
    private static final Map symmetricWrapperKeySizes;

    static {
    }

    OperatorHelper(JcaJceHelper jcaJceHelper0) {
        this.helper = jcaJceHelper0;
    }

    public X509Certificate convertCertificate(X509CertificateHolder x509CertificateHolder0) throws CertificateException {
    }

    public PublicKey convertPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws OperatorCreationException {
    }

    AlgorithmParameters createAlgorithmParameters(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
    }

    Cipher createAsymmetricWrapper(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Map map0) throws OperatorCreationException {
        String s = null;
        try {
            if(!map0.isEmpty()) {
                s = (String)map0.get(aSN1ObjectIdentifier0);
            }
            if(s == null) {
                s = (String)OperatorHelper.asymmetricWrapperAlgNames.get(aSN1ObjectIdentifier0);
            }
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new OperatorCreationException("cannot create cipher: " + generalSecurityException0.getMessage(), generalSecurityException0);
        }
        if(s == null) {
            return this.helper.createCipher(aSN1ObjectIdentifier0.getId());
        }
        try {
            return this.helper.createCipher(s);
        }
        catch(NoSuchAlgorithmException unused_ex) {
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new OperatorCreationException("cannot create cipher: " + generalSecurityException0.getMessage(), generalSecurityException0);
        }
        if(!s.equals("RSA/ECB/PKCS1Padding")) {
            return this.helper.createCipher(aSN1ObjectIdentifier0.getId());
        }
        try {
            try {
                return this.helper.createCipher("RSA/NONE/PKCS1Padding");
            }
            catch(NoSuchAlgorithmException unused_ex) {
            }
            return this.helper.createCipher(aSN1ObjectIdentifier0.getId());
        }
        catch(GeneralSecurityException generalSecurityException0) {
        }
        throw new OperatorCreationException("cannot create cipher: " + generalSecurityException0.getMessage(), generalSecurityException0);
    }

    MessageDigest createDigest(AlgorithmIdentifier algorithmIdentifier0) throws GeneralSecurityException {
    }

    public Signature createRawSignature(AlgorithmIdentifier algorithmIdentifier0) {
        Signature signature0;
        try {
            String s = OperatorHelper.getSignatureName(algorithmIdentifier0);
            String s1 = "NONE" + s.substring(s.indexOf("WITH"));
            signature0 = this.helper.createSignature(s1);
            if(algorithmIdentifier0.getAlgorithm().equals(PKCSObjectIdentifiers.id_RSASSA_PSS)) {
                AlgorithmParameters algorithmParameters0 = this.helper.createAlgorithmParameters(s1);
                AlgorithmParametersUtils.loadParameters(algorithmParameters0, algorithmIdentifier0.getParameters());
                signature0.setParameter(((PSSParameterSpec)algorithmParameters0.getParameterSpec(PSSParameterSpec.class)));
                return signature0;
            }
        }
        catch(Exception unused_ex) {
            return null;
        }
        return signature0;
    }

    Signature createSignature(AlgorithmIdentifier algorithmIdentifier0) throws GeneralSecurityException {
    }

    Cipher createSymmetricWrapper(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws OperatorCreationException {
    }

    private static String getDigestName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        String s = MessageDigestUtils.getDigestName(aSN1ObjectIdentifier0);
        int v = s.indexOf(45);
        return v <= 0 || (s.startsWith("SHA3")) ? MessageDigestUtils.getDigestName(aSN1ObjectIdentifier0) : s.substring(0, v) + s.substring(v + 1);
    }

    String getKeyAlgorithmName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    int getKeySizeInBits(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private static String getSignatureName(AlgorithmIdentifier algorithmIdentifier0) {
    }

    String getWrappingAlgorithmName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private boolean notDefaultPSSParams(ASN1Sequence aSN1Sequence0) throws GeneralSecurityException {
    }
}

