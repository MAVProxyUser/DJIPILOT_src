package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.TBSCertList;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.asn1.x509.V2TBSCertListGenerator;
import org.bouncycastle.operator.ContentSigner;

public class X509v2CRLBuilder {
    private ExtensionsGenerator extGenerator;
    private V2TBSCertListGenerator tbsGen;

    public X509v2CRLBuilder(X500Name x500Name0, Date date0) {
    }

    public X509v2CRLBuilder(X500Name x500Name0, Date date0, Locale locale0) {
    }

    public X509v2CRLBuilder(X500Name x500Name0, Time time0) {
    }

    public X509v2CRLBuilder addCRL(X509CRLHolder x509CRLHolder0) {
        TBSCertList tBSCertList0 = x509CRLHolder0.toASN1Structure().getTBSCertList();
        if(tBSCertList0 != null) {
            Enumeration enumeration0 = tBSCertList0.getRevokedCertificateEnumeration();
            while(enumeration0.hasMoreElements()) {
                this.tbsGen.addCRLEntry(ASN1Sequence.getInstance(((ASN1Encodable)enumeration0.nextElement()).toASN1Primitive()));
            }
        }
        return this;
    }

    public X509v2CRLBuilder addCRLEntry(BigInteger bigInteger0, Date date0, int v) {
        this.tbsGen.addCRLEntry(new ASN1Integer(bigInteger0), new Time(date0), v);
        return this;
    }

    public X509v2CRLBuilder addCRLEntry(BigInteger bigInteger0, Date date0, int v, Date date1) {
    }

    public X509v2CRLBuilder addCRLEntry(BigInteger bigInteger0, Date date0, Extensions extensions0) {
        this.tbsGen.addCRLEntry(new ASN1Integer(bigInteger0), new Time(date0), extensions0);
        return this;
    }

    public X509v2CRLBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws CertIOException {
    }

    public X509v2CRLBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) throws CertIOException {
        this.extGenerator.addExtension(aSN1ObjectIdentifier0, z, arr_b);
        return this;
    }

    public X509v2CRLBuilder addExtension(Extension extension0) throws CertIOException {
    }

    public X509CRLHolder build(ContentSigner contentSigner0) {
    }

    public X509v2CRLBuilder setNextUpdate(Date date0) {
        return this.setNextUpdate(new Time(date0));
    }

    public X509v2CRLBuilder setNextUpdate(Date date0, Locale locale0) {
    }

    public X509v2CRLBuilder setNextUpdate(Time time0) {
    }
}

