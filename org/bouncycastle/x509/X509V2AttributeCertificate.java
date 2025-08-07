package org.bouncycastle.x509;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AttributeCertificate;

public class X509V2AttributeCertificate implements X509AttributeCertificate {
    private AttributeCertificate cert;
    private Date notAfter;
    private Date notBefore;

    public X509V2AttributeCertificate(InputStream inputStream0) throws IOException {
    }

    X509V2AttributeCertificate(AttributeCertificate attributeCertificate0) throws IOException {
        this.cert = attributeCertificate0;
        try {
            this.notAfter = attributeCertificate0.getAcinfo().getAttrCertValidityPeriod().getNotAfterTime().getDate();
            this.notBefore = attributeCertificate0.getAcinfo().getAttrCertValidityPeriod().getNotBeforeTime().getDate();
            return;
        }
        catch(ParseException unused_ex) {
            throw new IOException("invalid data structure in certificate!");
        }
    }

    public X509V2AttributeCertificate(byte[] arr_b) throws IOException {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public void checkValidity(Date date0) throws CertificateExpiredException, CertificateNotYetValidException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public X509Attribute[] getAttributes() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public X509Attribute[] getAttributes(String s) {
        ASN1Sequence aSN1Sequence0 = this.cert.getAcinfo().getAttributes();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v != aSN1Sequence0.size(); ++v) {
            X509Attribute x509Attribute0 = new X509Attribute(aSN1Sequence0.getObjectAt(v));
            if(x509Attribute0.getOID().equals(s)) {
                arrayList0.add(x509Attribute0);
            }
        }
        return arrayList0.size() == 0 ? null : ((X509Attribute[])arrayList0.toArray(new X509Attribute[arrayList0.size()]));
    }

    @Override
    public Set getCriticalExtensionOIDs() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public byte[] getEncoded() throws IOException {
    }

    private Set getExtensionOIDs(boolean z) {
    }

    @Override
    public byte[] getExtensionValue(String s) {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public AttributeCertificateHolder getHolder() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public AttributeCertificateIssuer getIssuer() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public boolean[] getIssuerUniqueID() {
        DERBitString dERBitString0 = this.cert.getAcinfo().getIssuerUniqueID();
        if(dERBitString0 != null) {
            byte[] arr_b = dERBitString0.getBytes();
            int v = dERBitString0.getPadBits();
            boolean[] arr_z = new boolean[arr_b.length * 8 - v];
            for(int v1 = 0; v1 != arr_z.length; ++v1) {
                arr_z[v1] = (arr_b[v1 / 8] & 0x80 >>> v1 % 8) != 0;
            }
            return arr_z;
        }
        return null;
    }

    @Override
    public Set getNonCriticalExtensionOIDs() {
        return this.getExtensionOIDs(false);
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public Date getNotAfter() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public Date getNotBefore() {
    }

    private static AttributeCertificate getObject(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public BigInteger getSerialNumber() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public byte[] getSignature() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public int getVersion() {
    }

    @Override
    public boolean hasUnsupportedCriticalExtension() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.x509.X509AttributeCertificate
    public final void verify(PublicKey publicKey0, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        if(this.cert.getSignatureAlgorithm().equals(this.cert.getAcinfo().getSignature())) {
            Signature signature0 = Signature.getInstance(this.cert.getSignatureAlgorithm().getAlgorithm().getId(), s);
            signature0.initVerify(publicKey0);
            try {
                signature0.update(this.cert.getAcinfo().getEncoded());
            }
            catch(IOException unused_ex) {
                throw new SignatureException("Exception encoding certificate info object");
            }
            if(signature0.verify(this.getSignature())) {
                return;
            }
            throw new InvalidKeyException("Public key presented not for certificate signature");
        }
        throw new CertificateException("Signature algorithm in certificate info not same as outer certificate");
    }
}

