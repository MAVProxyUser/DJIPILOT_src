package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.TBSCertificate;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.asn1.x509.V3TBSCertificateGenerator;
import org.bouncycastle.asn1.x509.X509ExtensionsGenerator;
import org.bouncycastle.asn1.x509.X509Name;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.X509Principal;

public class X509V3CertificateGenerator {
    private final JcaJceHelper bcHelper;
    private final CertificateFactory certificateFactory;
    private X509ExtensionsGenerator extGenerator;
    private AlgorithmIdentifier sigAlgId;
    private ASN1ObjectIdentifier sigOID;
    private String signatureAlgorithm;
    private V3TBSCertificateGenerator tbsGen;

    public void addExtension(String s, boolean z, ASN1Encodable aSN1Encodable0) {
    }

    public void addExtension(String s, boolean z, byte[] arr_b) {
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) {
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    private DERBitString booleanToBitString(boolean[] arr_z) {
        byte[] arr_b = new byte[(arr_z.length + 7) / 8];
        for(int v = 0; v != arr_z.length; ++v) {
            arr_b[v / 8] = (byte)(arr_b[v / 8] | (arr_z[v] ? 1 << 7 - v % 8 : 0));
        }
        int v1 = arr_z.length % 8;
        return v1 == 0 ? new DERBitString(arr_b) : new DERBitString(arr_b, 8 - v1);
    }

    public void copyAndAddExtension(String s, boolean z, X509Certificate x509Certificate0) throws CertificateParsingException {
    }

    public void copyAndAddExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, X509Certificate x509Certificate0) throws CertificateParsingException {
        this.copyAndAddExtension(aSN1ObjectIdentifier0.getId(), z, x509Certificate0);
    }

    public X509Certificate generate(PrivateKey privateKey0) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return this.generate(privateKey0, ((SecureRandom)0));
    }

    public X509Certificate generate(PrivateKey privateKey0, String s) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generate(PrivateKey privateKey0, String s, SecureRandom secureRandom0) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generate(PrivateKey privateKey0, SecureRandom secureRandom0) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    private X509Certificate generateJcaObject(TBSCertificate tBSCertificate0, byte[] arr_b) throws Exception {
    }

    private TBSCertificate generateTbsCert() {
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return this.generateX509Certificate(privateKey0, "BC", null);
        }
        catch(NoSuchProviderException unused_ex) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0, String s, SecureRandom secureRandom0) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0, SecureRandom secureRandom0) throws SecurityException, SignatureException, InvalidKeyException {
    }

    public Iterator getSignatureAlgNames() {
    }

    public void reset() {
    }

    public void setIssuerDN(X500Principal x500Principal0) {
        try {
            this.tbsGen.setIssuer(new X509Principal(x500Principal0.getEncoded()));
            return;
        }
        catch(IOException iOException0) {
            throw new IllegalArgumentException("can\'t process principal: " + iOException0);
        }
    }

    public void setIssuerDN(X509Name x509Name0) {
        this.tbsGen.setIssuer(x509Name0);
    }

    public void setIssuerUniqueID(boolean[] arr_z) {
    }

    public void setNotAfter(Date date0) {
        this.tbsGen.setEndDate(new Time(date0));
    }

    public void setNotBefore(Date date0) {
    }

    public void setPublicKey(PublicKey publicKey0) throws IllegalArgumentException {
    }

    public void setSerialNumber(BigInteger bigInteger0) {
    }

    public void setSignatureAlgorithm(String s) {
    }

    public void setSubjectDN(X500Principal x500Principal0) {
        try {
            this.tbsGen.setSubject(new X509Principal(x500Principal0.getEncoded()));
            return;
        }
        catch(IOException iOException0) {
            throw new IllegalArgumentException("can\'t process principal: " + iOException0);
        }
    }

    public void setSubjectDN(X509Name x509Name0) {
    }

    public void setSubjectUniqueID(boolean[] arr_z) {
        this.tbsGen.setSubjectUniqueID(this.booleanToBitString(arr_z));
    }
}

