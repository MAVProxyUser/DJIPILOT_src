package org.bouncycastle.asn1.x509.qualified;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;

public class TypeOfBiometricData extends ASN1Object implements ASN1Choice {
    public static final int HANDWRITTEN_SIGNATURE;
    public static final int PICTURE;
    ASN1Encodable obj;

    public TypeOfBiometricData(int v) {
        switch(v) {
            case 0: 
            case 1: {
                this.obj = new ASN1Integer(((long)v));
                return;
            }
            default: {
                throw new IllegalArgumentException("unknow PredefinedBiometricType : " + v);
            }
        }
    }

    public TypeOfBiometricData(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public ASN1ObjectIdentifier getBiometricDataOid() {
    }

    public static TypeOfBiometricData getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof TypeOfBiometricData)) {
            if((object0 instanceof ASN1Integer)) {
                return new TypeOfBiometricData(ASN1Integer.getInstance(object0).getValue().intValue());
            }
            if((object0 instanceof ASN1ObjectIdentifier)) {
                return new TypeOfBiometricData(ASN1ObjectIdentifier.getInstance(object0));
            }
            throw new IllegalArgumentException("unknown object in getInstance");
        }
        return (TypeOfBiometricData)object0;
    }

    public int getPredefinedBiometricType() {
    }

    public boolean isPredefined() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.obj.toASN1Primitive();
    }
}

