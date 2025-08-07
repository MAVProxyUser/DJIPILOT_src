package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.CRLNumber;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.util.encoders.Hex;

class X509CRLObject extends X509CRL {
    private JcaJceHelper bcHelper;
    private CertificateList c;
    private int hashCodeValue;
    private boolean isHashCodeSet;
    private boolean isIndirect;
    private String sigAlgName;
    private byte[] sigAlgParams;

    protected X509CRLObject(JcaJceHelper jcaJceHelper0, CertificateList certificateList0) throws CRLException {
    }

    private void doVerify(PublicKey publicKey0, Signature signature0) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Set getCriticalExtensionOIDs() {
    }

    @Override
    public byte[] getEncoded() throws CRLException {
    }

    private Set getExtensionOIDs(boolean z) {
    }

    @Override
    public byte[] getExtensionValue(String s) {
    }

    @Override
    public Principal getIssuerDN() {
    }

    @Override
    public X500Principal getIssuerX500Principal() {
    }

    @Override
    public Date getNextUpdate() {
    }

    @Override
    public Set getNonCriticalExtensionOIDs() {
    }

    @Override
    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger0) {
    }

    @Override
    public Set getRevokedCertificates() {
    }

    @Override
    public String getSigAlgName() {
    }

    @Override
    public String getSigAlgOID() {
        return this.c.getSignatureAlgorithm().getAlgorithm().getId();
    }

    @Override
    public byte[] getSigAlgParams() {
        byte[] arr_b = this.sigAlgParams;
        if(arr_b != null) {
            byte[] arr_b1 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b1.length);
            return arr_b1;
        }
        return null;
    }

    @Override
    public byte[] getSignature() {
    }

    @Override
    public byte[] getTBSCertList() throws CRLException {
    }

    @Override
    public Date getThisUpdate() {
    }

    @Override
    public int getVersion() {
    }

    @Override
    public boolean hasUnsupportedCriticalExtension() {
    }

    @Override
    public int hashCode() {
    }

    static boolean isIndirectCRL(X509CRL x509CRL0) throws CRLException {
        try {
            byte[] arr_b = x509CRL0.getExtensionValue(Extension.issuingDistributionPoint.getId());
            if(arr_b != null) {
                return IssuingDistributionPoint.getInstance(ASN1OctetString.getInstance(arr_b).getOctets()).isIndirectCRL();
            }
        }
        catch(Exception exception0) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", exception0);
        }
        return false;
    }

    @Override
    public boolean isRevoked(Certificate certificate0) {
    }

    private Set loadCRLEntries() {
    }

    @Override
    public String toString() {
        String s1;
        CRLNumber cRLNumber0;
        String s;
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("              Version: ");
        stringBuffer0.append(this.getVersion());
        stringBuffer0.append("\n");
        stringBuffer0.append("             IssuerDN: ");
        stringBuffer0.append(this.getIssuerDN());
        stringBuffer0.append("\n");
        stringBuffer0.append("          This update: ");
        stringBuffer0.append(this.getThisUpdate());
        stringBuffer0.append("\n");
        stringBuffer0.append("          Next update: ");
        stringBuffer0.append(this.getNextUpdate());
        stringBuffer0.append("\n");
        stringBuffer0.append("  Signature Algorithm: ");
        stringBuffer0.append(this.getSigAlgName());
        stringBuffer0.append("\n");
        byte[] arr_b = this.getSignature();
        stringBuffer0.append("            Signature: ");
        stringBuffer0.append(new String(Hex.encode(arr_b, 0, 20)));
        stringBuffer0.append("\n");
        for(int v = 20; v < arr_b.length; v += 20) {
            stringBuffer0.append("                       ");
            stringBuffer0.append((v >= arr_b.length - 20 ? new String(Hex.encode(arr_b, v, arr_b.length - v)) : new String(Hex.encode(arr_b, v, 20))));
            stringBuffer0.append("\n");
        }
        Extensions extensions0 = this.c.getTBSCertList().getExtensions();
        if(extensions0 != null) {
            Enumeration enumeration0 = extensions0.oids();
            if(enumeration0.hasMoreElements()) {
                s = "           Extensions: ";
                stringBuffer0.append(s);
                stringBuffer0.append("\n");
            }
            while(enumeration0.hasMoreElements()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)enumeration0.nextElement();
                Extension extension0 = extensions0.getExtension(aSN1ObjectIdentifier0);
                if(extension0.getExtnValue() != null) {
                    ASN1InputStream aSN1InputStream0 = new ASN1InputStream(extension0.getExtnValue().getOctets());
                    stringBuffer0.append("                       critical(");
                    stringBuffer0.append(extension0.isCritical());
                    stringBuffer0.append(") ");
                    try {
                        if(aSN1ObjectIdentifier0.equals(Extension.cRLNumber)) {
                            cRLNumber0 = new CRLNumber(ASN1Integer.getInstance(aSN1InputStream0.readObject()).getPositiveValue());
                            stringBuffer0.append(cRLNumber0);
                            stringBuffer0.append("\n");
                            continue;
                        }
                        else {
                            if(aSN1ObjectIdentifier0.equals(Extension.deltaCRLIndicator)) {
                                s1 = "Base CRL: " + new CRLNumber(ASN1Integer.getInstance(aSN1InputStream0.readObject()).getPositiveValue());
                            }
                            else {
                                if(aSN1ObjectIdentifier0.equals(Extension.issuingDistributionPoint)) {
                                    cRLNumber0 = IssuingDistributionPoint.getInstance(aSN1InputStream0.readObject());
                                    stringBuffer0.append(cRLNumber0);
                                    stringBuffer0.append("\n");
                                    continue;
                                }
                                if(aSN1ObjectIdentifier0.equals(Extension.cRLDistributionPoints)) {
                                    cRLNumber0 = CRLDistPoint.getInstance(aSN1InputStream0.readObject());
                                    stringBuffer0.append(cRLNumber0);
                                    stringBuffer0.append("\n");
                                    continue;
                                }
                                if(aSN1ObjectIdentifier0.equals(Extension.freshestCRL)) {
                                    cRLNumber0 = CRLDistPoint.getInstance(aSN1InputStream0.readObject());
                                    stringBuffer0.append(cRLNumber0);
                                    stringBuffer0.append("\n");
                                    continue;
                                }
                                stringBuffer0.append(aSN1ObjectIdentifier0.getId());
                                stringBuffer0.append(" value = ");
                                s1 = ASN1Dump.dumpAsString(aSN1InputStream0.readObject());
                            }
                            stringBuffer0.append(s1);
                        }
                        stringBuffer0.append("\n");
                        continue;
                    }
                    catch(Exception unused_ex) {
                        stringBuffer0.append(aSN1ObjectIdentifier0.getId());
                        stringBuffer0.append(" value = ");
                        s = "*****";
                    }
                    stringBuffer0.append(s);
                }
                stringBuffer0.append("\n");
            }
        }
        Set set0 = this.getRevokedCertificates();
        if(set0 != null) {
            for(Object object0: set0) {
                stringBuffer0.append(object0);
                stringBuffer0.append("\n");
            }
        }
        return stringBuffer0.toString();
    }

    @Override
    public void verify(PublicKey publicKey0) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
    }

    @Override
    public void verify(PublicKey publicKey0, String s) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
    }

    @Override
    public void verify(PublicKey publicKey0, Provider provider0) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
    }
}

