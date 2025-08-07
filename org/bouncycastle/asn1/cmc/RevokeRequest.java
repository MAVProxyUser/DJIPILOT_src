package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.CRLReason;

public class RevokeRequest extends ASN1Object {
    private DERUTF8String comment;
    private ASN1GeneralizedTime invalidityDate;
    private final X500Name name;
    private ASN1OctetString passphrase;
    private final CRLReason reason;
    private final ASN1Integer serialNumber;

    private RevokeRequest(ASN1Sequence aSN1Sequence0) {
        int v;
        if(aSN1Sequence0.size() >= 3 && aSN1Sequence0.size() <= 6) {
            this.name = X500Name.getInstance(aSN1Sequence0.getObjectAt(0));
            this.serialNumber = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(1));
            this.reason = CRLReason.getInstance(aSN1Sequence0.getObjectAt(2));
            if(aSN1Sequence0.size() > 3 && ((aSN1Sequence0.getObjectAt(3).toASN1Primitive() instanceof ASN1GeneralizedTime))) {
                v = 4;
                this.invalidityDate = ASN1GeneralizedTime.getInstance(aSN1Sequence0.getObjectAt(3));
            }
            else {
                v = 3;
            }
            if(aSN1Sequence0.size() > v && ((aSN1Sequence0.getObjectAt(v).toASN1Primitive() instanceof ASN1OctetString))) {
                this.passphrase = ASN1OctetString.getInstance(aSN1Sequence0.getObjectAt(v));
                ++v;
            }
            if(aSN1Sequence0.size() > v && ((aSN1Sequence0.getObjectAt(v).toASN1Primitive() instanceof DERUTF8String))) {
                this.comment = DERUTF8String.getInstance(aSN1Sequence0.getObjectAt(v));
            }
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public RevokeRequest(X500Name x500Name0, ASN1Integer aSN1Integer0, CRLReason cRLReason0, ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1OctetString aSN1OctetString0, DERUTF8String dERUTF8String0) {
    }

    public DERUTF8String getComment() {
    }

    public static RevokeRequest getInstance(Object object0) {
    }

    public ASN1GeneralizedTime getInvalidityDate() {
        return this.invalidityDate;
    }

    public X500Name getName() {
    }

    public byte[] getPassPhrase() {
    }

    public ASN1OctetString getPassphrase() {
        return this.passphrase;
    }

    public CRLReason getReason() {
    }

    public BigInteger getSerialNumber() {
    }

    public void setComment(DERUTF8String dERUTF8String0) {
    }

    public void setInvalidityDate(ASN1GeneralizedTime aSN1GeneralizedTime0) {
        this.invalidityDate = aSN1GeneralizedTime0;
    }

    public void setPassphrase(ASN1OctetString aSN1OctetString0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

