package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;

public class V2TBSCertListGenerator {
    private ASN1EncodableVector crlentries;
    private Extensions extensions;
    private X500Name issuer;
    private Time nextUpdate;
    private static final ASN1Sequence[] reasons;
    private AlgorithmIdentifier signature;
    private Time thisUpdate;
    private ASN1Integer version;

    static {
    }

    public void addCRLEntry(ASN1Integer aSN1Integer0, ASN1UTCTime aSN1UTCTime0, int v) {
    }

    public void addCRLEntry(ASN1Integer aSN1Integer0, Time time0, int v) {
    }

    public void addCRLEntry(ASN1Integer aSN1Integer0, Time time0, int v, ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    public void addCRLEntry(ASN1Integer aSN1Integer0, Time time0, Extensions extensions0) {
    }

    public void addCRLEntry(ASN1Sequence aSN1Sequence0) {
    }

    private static ASN1Sequence createInvalidityDateExtension(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    private static ASN1Sequence createReasonExtension(int v) {
    }

    public TBSCertList generateTBSCertList() {
        if(this.signature != null && this.issuer != null && this.thisUpdate != null) {
            ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
            aSN1EncodableVector0.add(this.version);
            aSN1EncodableVector0.add(this.signature);
            aSN1EncodableVector0.add(this.issuer);
            aSN1EncodableVector0.add(this.thisUpdate);
            Time time0 = this.nextUpdate;
            if(time0 != null) {
                aSN1EncodableVector0.add(time0);
            }
            if(this.crlentries.size() != 0) {
                aSN1EncodableVector0.add(new DERSequence(this.crlentries));
            }
            Extensions extensions0 = this.extensions;
            if(extensions0 != null) {
                aSN1EncodableVector0.add(new DERTaggedObject(0, extensions0));
            }
            return new TBSCertList(new DERSequence(aSN1EncodableVector0));
        }
        throw new IllegalStateException("Not all mandatory fields set in V2 TBSCertList generator.");
    }

    private void internalAddCRLEntry(ASN1Integer aSN1Integer0, Time time0, ASN1Sequence aSN1Sequence0) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(aSN1Integer0);
        aSN1EncodableVector0.add(time0);
        if(aSN1Sequence0 != null) {
            aSN1EncodableVector0.add(aSN1Sequence0);
        }
        this.addCRLEntry(new DERSequence(aSN1EncodableVector0));
    }

    public void setExtensions(Extensions extensions0) {
    }

    public void setExtensions(X509Extensions x509Extensions0) {
    }

    public void setIssuer(X500Name x500Name0) {
        this.issuer = x500Name0;
    }

    public void setIssuer(X509Name x509Name0) {
        this.issuer = X500Name.getInstance(x509Name0.toASN1Primitive());
    }

    public void setNextUpdate(ASN1UTCTime aSN1UTCTime0) {
        this.nextUpdate = new Time(aSN1UTCTime0);
    }

    public void setNextUpdate(Time time0) {
        this.nextUpdate = time0;
    }

    public void setSignature(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public void setThisUpdate(ASN1UTCTime aSN1UTCTime0) {
    }

    public void setThisUpdate(Time time0) {
    }
}

