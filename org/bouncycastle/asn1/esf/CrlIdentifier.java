package org.bouncycastle.asn1.esf;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.x500.X500Name;

public class CrlIdentifier extends ASN1Object {
    private ASN1UTCTime crlIssuedTime;
    private X500Name crlIssuer;
    private ASN1Integer crlNumber;

    private CrlIdentifier(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() >= 2 && aSN1Sequence0.size() <= 3) {
            this.crlIssuer = X500Name.getInstance(aSN1Sequence0.getObjectAt(0));
            this.crlIssuedTime = ASN1UTCTime.getInstance(aSN1Sequence0.getObjectAt(1));
            if(aSN1Sequence0.size() > 2) {
                this.crlNumber = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(2));
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public CrlIdentifier(X500Name x500Name0, ASN1UTCTime aSN1UTCTime0) {
    }

    public CrlIdentifier(X500Name x500Name0, ASN1UTCTime aSN1UTCTime0, BigInteger bigInteger0) {
    }

    public ASN1UTCTime getCrlIssuedTime() {
        return this.crlIssuedTime;
    }

    public X500Name getCrlIssuer() {
    }

    public BigInteger getCrlNumber() {
    }

    public static CrlIdentifier getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

