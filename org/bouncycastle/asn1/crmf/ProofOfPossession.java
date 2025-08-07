package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERNull;

public class ProofOfPossession extends ASN1Object implements ASN1Choice {
    public static final int TYPE_KEY_AGREEMENT;
    public static final int TYPE_KEY_ENCIPHERMENT;
    public static final int TYPE_RA_VERIFIED;
    public static final int TYPE_SIGNING_KEY;
    private ASN1Encodable obj;
    private int tagNo;

    public ProofOfPossession() {
        this.tagNo = 0;
        this.obj = DERNull.INSTANCE;
    }

    public ProofOfPossession(int v, POPOPrivKey pOPOPrivKey0) {
        this.tagNo = v;
        this.obj = pOPOPrivKey0;
    }

    private ProofOfPossession(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public ProofOfPossession(POPOSigningKey pOPOSigningKey0) {
    }

    public static ProofOfPossession getInstance(Object object0) {
    }

    public ASN1Encodable getObject() {
        return this.obj;
    }

    public int getType() {
        return this.tagNo;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

