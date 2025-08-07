package org.bouncycastle.jce;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.Hashtable;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.CertificationRequest;
import org.bouncycastle.asn1.pkcs.CertificationRequestInfo;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509Name;
import org.bouncycastle.util.Strings;

public class PKCS10CertificationRequest extends CertificationRequest {
    private static Hashtable algorithms;
    private static Hashtable keyAlgorithms;
    private static Set noParams;
    private static Hashtable oids;
    private static Hashtable params;

    static {
    }

    public PKCS10CertificationRequest(String s, X500Principal x500Principal0, PublicKey publicKey0, ASN1Set aSN1Set0, PrivateKey privateKey0) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
    }

    public PKCS10CertificationRequest(String s, X500Principal x500Principal0, PublicKey publicKey0, ASN1Set aSN1Set0, PrivateKey privateKey0, String s1) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
    }

    public PKCS10CertificationRequest(String s, X509Name x509Name0, PublicKey publicKey0, ASN1Set aSN1Set0, PrivateKey privateKey0) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
    }

    public PKCS10CertificationRequest(String s, X509Name x509Name0, PublicKey publicKey0, ASN1Set aSN1Set0, PrivateKey privateKey0, String s1) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        String s2 = Strings.toUpperCase(s);
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)PKCS10CertificationRequest.algorithms.get(s2);
        if(aSN1ObjectIdentifier0 == null) {
            try {
                aSN1ObjectIdentifier0 = new ASN1ObjectIdentifier(s2);
            }
            catch(Exception unused_ex) {
                throw new IllegalArgumentException("Unknown signature type requested");
            }
        }
        if(x509Name0 != null) {
            if(publicKey0 != null) {
                if(PKCS10CertificationRequest.noParams.contains(aSN1ObjectIdentifier0)) {
                    this.sigAlgId = new AlgorithmIdentifier(aSN1ObjectIdentifier0);
                }
                else if(PKCS10CertificationRequest.params.containsKey(s2)) {
                    this.sigAlgId = new AlgorithmIdentifier(aSN1ObjectIdentifier0, ((ASN1Encodable)PKCS10CertificationRequest.params.get(s2)));
                }
                else {
                    this.sigAlgId = new AlgorithmIdentifier(aSN1ObjectIdentifier0, DERNull.INSTANCE);
                }
                try {
                    this.reqInfo = new CertificationRequestInfo(x509Name0, SubjectPublicKeyInfo.getInstance(((ASN1Sequence)ASN1Primitive.fromByteArray(publicKey0.getEncoded()))), aSN1Set0);
                }
                catch(IOException unused_ex) {
                    throw new IllegalArgumentException("can\'t encode public key");
                }
                Signature signature0 = s1 == null ? Signature.getInstance(s) : Signature.getInstance(s, s1);
                signature0.initSign(privateKey0);
                try {
                    signature0.update(this.reqInfo.getEncoded("DER"));
                }
                catch(Exception exception0) {
                    throw new IllegalArgumentException("exception encoding TBS cert request - " + exception0);
                }
                this.sigBits = new DERBitString(signature0.sign());
                return;
            }
            throw new IllegalArgumentException("public key must not be null");
        }
        throw new IllegalArgumentException("subject must not be null");
    }

    public PKCS10CertificationRequest(ASN1Sequence aSN1Sequence0) {
    }

    public PKCS10CertificationRequest(byte[] arr_b) {
    }

    private static X509Name convertName(X500Principal x500Principal0) {
    }

    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmIdentifier0, int v) {
    }

    private static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public byte[] getEncoded() {
        try {
            return this.getEncoded("DER");
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0.toString());
        }
    }

    public PublicKey getPublicKey() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        return this.getPublicKey("BC");
    }

    public PublicKey getPublicKey(String s) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
    }

    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier0) {
    }

    private void setSignatureParameters(Signature signature0, ASN1Encodable aSN1Encodable0) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if(aSN1Encodable0 != null && !DERNull.INSTANCE.equals(aSN1Encodable0)) {
            AlgorithmParameters algorithmParameters0 = AlgorithmParameters.getInstance(signature0.getAlgorithm(), signature0.getProvider());
            try {
                algorithmParameters0.init(aSN1Encodable0.toASN1Primitive().getEncoded("DER"));
            }
            catch(IOException iOException0) {
                throw new SignatureException("IOException decoding parameters: " + iOException0.getMessage());
            }
            if(signature0.getAlgorithm().endsWith("MGF1")) {
                try {
                    signature0.setParameter(algorithmParameters0.getParameterSpec(PSSParameterSpec.class));
                    return;
                }
                catch(GeneralSecurityException generalSecurityException0) {
                    throw new SignatureException("Exception extracting parameters: " + generalSecurityException0.getMessage());
                }
            }
        }
    }

    private static ASN1Sequence toDERSequence(byte[] arr_b) {
    }

    public boolean verify() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
    }

    public boolean verify(String s) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
    }

    public boolean verify(PublicKey publicKey0, String s) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
    }
}

