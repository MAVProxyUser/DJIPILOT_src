package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class Holder extends ASN1Object {
    public static final int V1_CERTIFICATE_HOLDER;
    public static final int V2_CERTIFICATE_HOLDER;
    IssuerSerial baseCertificateID;
    GeneralNames entityName;
    ObjectDigestInfo objectDigestInfo;
    private int version;

    private Holder(ASN1Sequence aSN1Sequence0) {
    }

    private Holder(ASN1TaggedObject aSN1TaggedObject0) {
        this.version = 1;
        switch(aSN1TaggedObject0.getTagNo()) {
            case 0: {
                this.baseCertificateID = IssuerSerial.getInstance(aSN1TaggedObject0, true);
                this.version = 0;
                return;
            }
            case 1: {
                this.entityName = GeneralNames.getInstance(aSN1TaggedObject0, true);
                this.version = 0;
                return;
            }
            default: {
                throw new IllegalArgumentException("unknown tag in Holder");
            }
        }
    }

    public Holder(GeneralNames generalNames0) {
    }

    public Holder(GeneralNames generalNames0, int v) {
    }

    public Holder(IssuerSerial issuerSerial0) {
        this(issuerSerial0, 1);
    }

    public Holder(IssuerSerial issuerSerial0, int v) {
    }

    public Holder(ObjectDigestInfo objectDigestInfo0) {
    }

    public IssuerSerial getBaseCertificateID() {
    }

    public GeneralNames getEntityName() {
        return this.entityName;
    }

    public static Holder getInstance(Object object0) {
        if((object0 instanceof Holder)) {
            return (Holder)object0;
        }
        if((object0 instanceof ASN1TaggedObject)) {
            return new Holder(ASN1TaggedObject.getInstance(object0));
        }
        return object0 == null ? null : new Holder(ASN1Sequence.getInstance(object0));
    }

    public ObjectDigestInfo getObjectDigestInfo() {
    }

    public int getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

