package org.bouncycastle.x509;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.TBSCertificate;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.asn1.x509.V1TBSCertificateGenerator;
import org.bouncycastle.asn1.x509.X509Name;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class X509V1CertificateGenerator {
    private final JcaJceHelper bcHelper;
    private final CertificateFactory certificateFactory;
    private AlgorithmIdentifier sigAlgId;
    private ASN1ObjectIdentifier sigOID;
    private String signatureAlgorithm;
    private V1TBSCertificateGenerator tbsGen;

    public X509V1CertificateGenerator() {
        this.bcHelper = new BCJcaJceHelper();
        this.certificateFactory = new CertificateFactory();
        this.tbsGen = new V1TBSCertificateGenerator();
    }

    public X509Certificate generate(PrivateKey privateKey0) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generate(PrivateKey privateKey0, String s) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generate(PrivateKey privateKey0, String s, SecureRandom secureRandom0) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generate(PrivateKey privateKey0, SecureRandom secureRandom0) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }

    private X509Certificate generateJcaObject(TBSCertificate tBSCertificate0, byte[] arr_b) throws CertificateEncodingException {
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0) throws SecurityException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0, String s, SecureRandom secureRandom0) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        try {
            return this.generate(privateKey0, s, secureRandom0);
        }
        catch(NoSuchProviderException noSuchProviderException0) {
            throw noSuchProviderException0;
        }
        catch(SignatureException signatureException0) {
            throw signatureException0;
        }
        catch(InvalidKeyException invalidKeyException0) {
            throw invalidKeyException0;
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new SecurityException("exception: " + generalSecurityException0);
        }
    }

    public X509Certificate generateX509Certificate(PrivateKey privateKey0, SecureRandom secureRandom0) throws SecurityException, SignatureException, InvalidKeyException {
    }

    public Iterator getSignatureAlgNames() {
        return X509Util.getAlgNames();
    }

    public void reset() {
        this.tbsGen = new V1TBSCertificateGenerator();
    }

    public void setIssuerDN(X500Principal x500Principal0) {
    }

    public void setIssuerDN(X509Name x509Name0) {
    }

    public void setNotAfter(Date date0) {
        this.tbsGen.setEndDate(new Time(date0));
    }

    public void setNotBefore(Date date0) {
        this.tbsGen.setStartDate(new Time(date0));
    }

    public void setPublicKey(PublicKey publicKey0) {
        try {
            this.tbsGen.setSubjectPublicKeyInfo(SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded()));
            return;
        }
        catch(Exception exception0) {
            throw new IllegalArgumentException("unable to process key - " + exception0.toString());
        }
    }

    public void setSerialNumber(BigInteger bigInteger0) {
    }

    public void setSignatureAlgorithm(String s) {
    }

    public void setSubjectDN(X500Principal x500Principal0) {
    }

    public void setSubjectDN(X509Name x509Name0) {
    }
}

