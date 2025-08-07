package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class Accuracy extends ASN1Object {
    protected static final int MAX_MICROS;
    protected static final int MAX_MILLIS;
    protected static final int MIN_MICROS;
    protected static final int MIN_MILLIS;
    ASN1Integer micros;
    ASN1Integer millis;
    ASN1Integer seconds;

    protected Accuracy() {
    }

    public Accuracy(ASN1Integer aSN1Integer0, ASN1Integer aSN1Integer1, ASN1Integer aSN1Integer2) {
    }

    private Accuracy(ASN1Sequence aSN1Sequence0) {
        this.seconds = null;
        this.millis = null;
        this.micros = null;
        for(int v = 0; v < aSN1Sequence0.size(); ++v) {
            if((aSN1Sequence0.getObjectAt(v) instanceof ASN1Integer)) {
                this.seconds = (ASN1Integer)aSN1Sequence0.getObjectAt(v);
            }
            else if((aSN1Sequence0.getObjectAt(v) instanceof ASN1TaggedObject)) {
                ASN1TaggedObject aSN1TaggedObject0 = (ASN1TaggedObject)aSN1Sequence0.getObjectAt(v);
                switch(aSN1TaggedObject0.getTagNo()) {
                    case 0: {
                        this.millis = ASN1Integer.getInstance(aSN1TaggedObject0, false);
                        if(this.millis.getValue().intValue() < 1 || this.millis.getValue().intValue() > 999) {
                            throw new IllegalArgumentException("Invalid millis field : not in (1..999).");
                        }
                        break;
                    }
                    case 1: {
                        this.micros = ASN1Integer.getInstance(aSN1TaggedObject0, false);
                        if(this.micros.getValue().intValue() < 1 || this.micros.getValue().intValue() > 999) {
                            throw new IllegalArgumentException("Invalid micros field : not in (1..999).");
                        }
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Invalig tag number");
                    }
                }
            }
        }
    }

    public static Accuracy getInstance(Object object0) {
    }

    public ASN1Integer getMicros() {
    }

    public ASN1Integer getMillis() {
    }

    public ASN1Integer getSeconds() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

