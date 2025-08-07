package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x500.X500Name;

public class TBSCertList extends ASN1Object {
    public static class CRLEntry extends ASN1Object {
        Extensions crlEntryExtensions;
        ASN1Sequence seq;

        private CRLEntry(ASN1Sequence aSN1Sequence0) {
        }

        public Extensions getExtensions() {
        }

        public static CRLEntry getInstance(Object object0) {
        }

        public Time getRevocationDate() {
            return Time.getInstance(this.seq.getObjectAt(1));
        }

        public ASN1Integer getUserCertificate() {
        }

        public boolean hasExtensions() {
        }

        @Override  // org.bouncycastle.asn1.ASN1Object
        public ASN1Primitive toASN1Primitive() {
            return this.seq;
        }
    }

    class EmptyEnumeration implements Enumeration {
        private EmptyEnumeration(TBSCertList tBSCertList0) {
        }

        EmptyEnumeration(TBSCertList tBSCertList0, org.bouncycastle.asn1.x509.TBSCertList.1 tBSCertList$10) {
        }

        @Override
        public boolean hasMoreElements() {
        }

        @Override
        public Object nextElement() {
        }
    }

    class RevokedCertificatesEnumeration implements Enumeration {
        private final Enumeration en;

        RevokedCertificatesEnumeration(TBSCertList tBSCertList0, Enumeration enumeration0) {
        }

        @Override
        public boolean hasMoreElements() {
        }

        @Override
        public Object nextElement() {
        }
    }

    Extensions crlExtensions;
    X500Name issuer;
    Time nextUpdate;
    ASN1Sequence revokedCertificates;
    AlgorithmIdentifier signature;
    Time thisUpdate;
    ASN1Integer version;

    public TBSCertList(ASN1Sequence aSN1Sequence0) {
    }

    public Extensions getExtensions() {
    }

    public static TBSCertList getInstance(Object object0) {
    }

    public static TBSCertList getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return TBSCertList.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public X500Name getIssuer() {
    }

    public Time getNextUpdate() {
        return this.nextUpdate;
    }

    public Enumeration getRevokedCertificateEnumeration() {
    }

    public CRLEntry[] getRevokedCertificates() {
        ASN1Sequence aSN1Sequence0 = this.revokedCertificates;
        if(aSN1Sequence0 == null) {
            return new CRLEntry[0];
        }
        CRLEntry[] arr_tBSCertList$CRLEntry = new CRLEntry[aSN1Sequence0.size()];
        for(int v = 0; v < arr_tBSCertList$CRLEntry.length; ++v) {
            arr_tBSCertList$CRLEntry[v] = CRLEntry.getInstance(this.revokedCertificates.getObjectAt(v));
        }
        return arr_tBSCertList$CRLEntry;
    }

    public AlgorithmIdentifier getSignature() {
    }

    public Time getThisUpdate() {
    }

    public ASN1Integer getVersion() {
    }

    public int getVersionNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    class org.bouncycastle.asn1.x509.TBSCertList.1 {
    }

}

