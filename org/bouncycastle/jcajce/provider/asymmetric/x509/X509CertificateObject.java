package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.RFC4519Style;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.util.Integers;

class X509CertificateObject extends X509Certificate implements PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrier attrCarrier;
    private BasicConstraints basicConstraints;
    private JcaJceHelper bcHelper;
    private Certificate c;
    private int hashValue;
    private boolean hashValueSet;
    private boolean[] keyUsage;

    public X509CertificateObject(JcaJceHelper jcaJceHelper0, Certificate certificate0) throws CertificateParsingException {
    }

    private void checkSignature(PublicKey publicKey0, Signature signature0) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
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
    }

    private static Collection getAlternativeNames(byte[] arr_b) throws CertificateParsingException {
        String s;
        if(arr_b == null) {
            return null;
        }
        try {
            ArrayList arrayList0 = new ArrayList();
            Enumeration enumeration0 = ASN1Sequence.getInstance(arr_b).getObjects();
            while(enumeration0.hasMoreElements()) {
                GeneralName generalName0 = GeneralName.getInstance(enumeration0.nextElement());
                ArrayList arrayList1 = new ArrayList();
                arrayList1.add(Integers.valueOf(generalName0.getTagNo()));
                switch(generalName0.getTagNo()) {
                    case 4: {
                        s = X500Name.getInstance(RFC4519Style.INSTANCE, generalName0.getName()).toString();
                        goto label_20;
                    }
                    case 0: 
                    case 3: 
                    case 5: {
                        arrayList1.add(generalName0.getEncoded());
                        goto label_22;
                    }
                    case 1: 
                    case 2: 
                    case 6: {
                        s = ((ASN1String)generalName0.getName()).getString();
                        goto label_20;
                    }
                    case 7: {
                        goto label_16;
                    }
                    case 8: {
                        goto label_19;
                    }
                }
                throw new IOException("Bad tag number: " + generalName0.getTagNo());
            label_16:
                byte[] arr_b1 = DEROctetString.getInstance(generalName0.getName()).getOctets();
                try {
                    s = InetAddress.getByAddress(arr_b1).getHostAddress();
                }
                catch(UnknownHostException unused_ex) {
                    continue;
                }
                goto label_20;
            label_19:
                s = ASN1ObjectIdentifier.getInstance(generalName0.getName()).getId();
            label_20:
                arrayList1.add(s);
            label_22:
                arrayList0.add(Collections.unmodifiableList(arrayList1));
            }
            return arrayList0.size() == 0 ? null : Collections.unmodifiableCollection(arrayList0);
        }
        catch(Exception exception0) {
            throw new CertificateParsingException(exception0.getMessage());
        }
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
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
    }

    @Override
    public Principal getIssuerDN() {
    }

    @Override
    public boolean[] getIssuerUniqueID() {
    }

    @Override
    public X500Principal getIssuerX500Principal() {
    }

    @Override
    public boolean[] getKeyUsage() {
    }

    @Override
    public Set getNonCriticalExtensionOIDs() {
    }

    @Override
    public Date getNotAfter() {
        return this.c.getEndDate().getDate();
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
        return X509SignatureUtil.getSignatureName(this.c.getSignatureAlgorithm());
    }

    @Override
    public String getSigAlgOID() {
    }

    @Override
    public byte[] getSigAlgParams() {
        if(this.c.getSignatureAlgorithm().getParameters() != null) {
            try {
                return this.c.getSignatureAlgorithm().getParameters().toASN1Primitive().getEncoded("DER");
            }
            catch(IOException unused_ex) {
                return null;
            }
        }
        return null;
    }

    @Override
    public byte[] getSignature() {
    }

    @Override
    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return X509CertificateObject.getAlternativeNames(this.getExtensionBytes("2.5.29.17"));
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
                    if((aSN1ObjectIdentifier0.equals(Extension.keyUsage)) || (aSN1ObjectIdentifier0.equals(Extension.certificatePolicies)) || (aSN1ObjectIdentifier0.equals(Extension.policyMappings)) || (aSN1ObjectIdentifier0.equals(Extension.inhibitAnyPolicy)) || (aSN1ObjectIdentifier0.equals(Extension.cRLDistributionPoints)) || (aSN1ObjectIdentifier0.equals(Extension.issuingDistributionPoint)) || (aSN1ObjectIdentifier0.equals(Extension.deltaCRLIndicator)) || (aSN1ObjectIdentifier0.equals(Extension.policyConstraints)) || (aSN1ObjectIdentifier0.equals(Extension.basicConstraints)) || (aSN1ObjectIdentifier0.equals(Extension.subjectAlternativeName)) || (aSN1ObjectIdentifier0.equals(Extension.nameConstraints)) || !extensions0.getExtension(aSN1ObjectIdentifier0).isCritical()) {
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
        if(!algorithmIdentifier0.getAlgorithm().equals(algorithmIdentifier1.getAlgorithm())) {
            return false;
        }
        if(algorithmIdentifier0.getParameters() == null) {
            return algorithmIdentifier1.getParameters() == null || (algorithmIdentifier1.getParameters().equals(DERNull.INSTANCE));
        }
        return algorithmIdentifier1.getParameters() == null ? algorithmIdentifier0.getParameters() == null || (algorithmIdentifier0.getParameters().equals(DERNull.INSTANCE)) : algorithmIdentifier0.getParameters().equals(algorithmIdentifier1.getParameters());
    }

    public int originalHashCode() {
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
    }
}

