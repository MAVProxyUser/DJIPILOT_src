package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.util.Arrays;

public class X509CertificateObject extends X509Certificate implements PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrier attrCarrier;
    private BasicConstraints basicConstraints;
    private Certificate c;
    private int hashValue;
    private boolean hashValueSet;
    private boolean[] keyUsage;

    public X509CertificateObject(Certificate certificate0) throws CertificateParsingException {
    }

    private int calculateHashCode() {
    }

    private void checkSignature(PublicKey publicKey0, Signature signature0) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if(this.isAlgIdEqual(this.c.getSignatureAlgorithm(), this.c.getTBSCertificate().getSignature())) {
            X509SignatureUtil.setSignatureParameters(signature0, this.c.getSignatureAlgorithm().getParameters());
            signature0.initVerify(publicKey0);
            signature0.update(this.getTBSCertificate());
            if(signature0.verify(this.getSignature())) {
                return;
            }
            throw new SignatureException("certificate does not verify with supplied key");
        }
        throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
    }

    @Override
    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        this.checkValidity(new Date());
    }

    @Override
    public void checkValidity(Date date0) throws CertificateExpiredException, CertificateNotYetValidException {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof java.security.cert.Certificate)) {
            return false;
        }
        java.security.cert.Certificate certificate0 = (java.security.cert.Certificate)object0;
        try {
            return Arrays.areEqual(this.getEncoded(), certificate0.getEncoded());
        }
        catch(CertificateEncodingException unused_ex) {
            return false;
        }
    }

    private static Collection getAlternativeNames(byte[] arr_b) throws CertificateParsingException {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
    }

    @Override
    public int getBasicConstraints() {
    }

    @Override
    public Set getCriticalExtensionOIDs() {
    }

    @Override
    public byte[] getEncoded() throws CertificateEncodingException {
    }

    @Override
    public List getExtendedKeyUsage() throws CertificateParsingException {
    }

    private byte[] getExtensionBytes(String s) {
    }

    @Override
    public byte[] getExtensionValue(String s) {
    }

    @Override
    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return X509CertificateObject.getAlternativeNames(this.getExtensionBytes(Extension.issuerAlternativeName.getId()));
    }

    @Override
    public Principal getIssuerDN() {
        try {
            return new X509Principal(X500Name.getInstance(this.c.getIssuer().getEncoded()));
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    @Override
    public boolean[] getIssuerUniqueID() {
    }

    @Override
    public X500Principal getIssuerX500Principal() {
        try {
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            new ASN1OutputStream(byteArrayOutputStream0).writeObject(this.c.getIssuer());
            return new X500Principal(byteArrayOutputStream0.toByteArray());
        }
        catch(IOException unused_ex) {
            throw new IllegalStateException("can\'t encode issuer DN");
        }
    }

    @Override
    public boolean[] getKeyUsage() {
    }

    @Override
    public Set getNonCriticalExtensionOIDs() {
    }

    @Override
    public Date getNotAfter() {
    }

    @Override
    public Date getNotBefore() {
    }

    @Override
    public PublicKey getPublicKey() {
    }

    @Override
    public BigInteger getSerialNumber() {
        return this.c.getSerialNumber().getValue();
    }

    @Override
    public String getSigAlgName() {
    }

    @Override
    public String getSigAlgOID() {
    }

    @Override
    public byte[] getSigAlgParams() {
    }

    @Override
    public byte[] getSignature() {
    }

    @Override
    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
    }

    @Override
    public Principal getSubjectDN() {
    }

    @Override
    public boolean[] getSubjectUniqueID() {
    }

    @Override
    public X500Principal getSubjectX500Principal() {
    }

    @Override
    public byte[] getTBSCertificate() throws CertificateEncodingException {
    }

    @Override
    public int getVersion() {
    }

    @Override
    public boolean hasUnsupportedCriticalExtension() {
        if(this.getVersion() == 3) {
            Extensions extensions0 = this.c.getTBSCertificate().getExtensions();
            if(extensions0 != null) {
                Enumeration enumeration0 = extensions0.oids();
                while(enumeration0.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)enumeration0.nextElement();
                    String s = aSN1ObjectIdentifier0.getId();
                    if((s.equals("2.5.29.15")) || (s.equals("2.5.29.32")) || (s.equals("2.5.29.33")) || (s.equals("2.5.29.54")) || (s.equals("2.5.29.31")) || (s.equals("2.5.29.28")) || (s.equals("2.5.29.27")) || (s.equals("2.5.29.36")) || (s.equals("2.5.29.19")) || (s.equals("2.5.29.17")) || (s.equals("2.5.29.30")) || !extensions0.getExtension(aSN1ObjectIdentifier0).isCritical()) {
                        continue;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
    }

    private boolean isAlgIdEqual(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    @Override
    public String toString() {
    }

    @Override
    public final void verify(PublicKey publicKey0) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
    }

    @Override
    public final void verify(PublicKey publicKey0, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
    }

    @Override
    public final void verify(PublicKey publicKey0, Provider provider0) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        String s = X509SignatureUtil.getSignatureName(this.c.getSignatureAlgorithm());
        this.checkSignature(publicKey0, (provider0 == null ? Signature.getInstance(s) : Signature.getInstance(s, provider0)));
    }
}

