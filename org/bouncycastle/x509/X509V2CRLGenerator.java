package org.bouncycastle.x509;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.TBSCertList;
import org.bouncycastle.asn1.x509.V2TBSCertListGenerator;
import org.bouncycastle.asn1.x509.X509Extensions;
import org.bouncycastle.asn1.x509.X509ExtensionsGenerator;
import org.bouncycastle.asn1.x509.X509Name;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.provider.X509CRLObject;

public class X509V2CRLGenerator {
    static class ExtCRLException extends CRLException {
        Throwable cause;

        ExtCRLException(String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
        }
    }

    private final JcaJceHelper bcHelper;
    private X509ExtensionsGenerator extGenerator;
    private AlgorithmIdentifier sigAlgId;
    private ASN1ObjectIdentifier sigOID;
    private String signatureAlgorithm;
    private V2TBSCertListGenerator tbsGen;

    public void addCRL(X509CRL x509CRL0) throws CRLException {
    }

    public void addCRLEntry(BigInteger bigInteger0, Date date0, int v) {
    }

    public void addCRLEntry(BigInteger bigInteger0, Date date0, int v, Date date1) {
    }

    public void addCRLEntry(BigInteger bigInteger0, Date date0, X509Extensions x509Extensions0) {
    }

    public void addExtension(String s, boolean z, ASN1Encodable aSN1Encodable0) {
    }

    public void addExtension(String s, boolean z, byte[] arr_b) {
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) {
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    public X509CRL generate(PrivateKey privateKey0) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509CRL generate(PrivateKey privateKey0, String s) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509CRL generate(PrivateKey privateKey0, String s, SecureRandom secureRandom0) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509CRL generate(PrivateKey privateKey0, SecureRandom secureRandom0) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    private TBSCertList generateCertList() {
    }

    private X509CRL generateJcaObject(TBSCertList tBSCertList0, byte[] arr_b) throws CRLException {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(tBSCertList0);
        aSN1EncodableVector0.add(this.sigAlgId);
        aSN1EncodableVector0.add(new DERBitString(arr_b));
        return new X509CRLObject(new CertificateList(new DERSequence(aSN1EncodableVector0)));
    }

    public X509CRL generateX509CRL(PrivateKey privateKey0) throws SecurityException, SignatureException, InvalidKeyException {
    }

    public X509CRL generateX509CRL(PrivateKey privateKey0, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        return this.generateX509CRL(privateKey0, s, null);
    }

    public X509CRL generateX509CRL(PrivateKey privateKey0, String s, SecureRandom secureRandom0) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
    }

    public X509CRL generateX509CRL(PrivateKey privateKey0, SecureRandom secureRandom0) throws SecurityException, SignatureException, InvalidKeyException {
    }

    public Iterator getSignatureAlgNames() {
    }

    public void reset() {
    }

    public void setIssuerDN(X500Principal x500Principal0) {
    }

    public void setIssuerDN(X509Name x509Name0) {
    }

    public void setNextUpdate(Date date0) {
    }

    public void setSignatureAlgorithm(String s) {
    }

    public void setThisUpdate(Date date0) {
    }
}

