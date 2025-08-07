package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedValue extends ASN1Object {
    private DERBitString encSymmKey;
    private DERBitString encValue;
    private AlgorithmIdentifier intendedAlg;
    private AlgorithmIdentifier keyAlg;
    private AlgorithmIdentifier symmAlg;
    private ASN1OctetString valueHint;

    private EncryptedValue(ASN1Sequence aSN1Sequence0) {
        int v;
        for(v = 0; (aSN1Sequence0.getObjectAt(v) instanceof ASN1TaggedObject); ++v) {
            ASN1TaggedObject aSN1TaggedObject0 = (ASN1TaggedObject)aSN1Sequence0.getObjectAt(v);
            switch(aSN1TaggedObject0.getTagNo()) {
                case 0: {
                    this.intendedAlg = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, false);
                    break;
                }
                case 1: {
                    this.symmAlg = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, false);
                    break;
                }
                case 2: {
                    this.encSymmKey = DERBitString.getInstance(aSN1TaggedObject0, false);
                    break;
                }
                case 3: {
                    this.keyAlg = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, false);
                    break;
                }
                case 4: {
                    this.valueHint = ASN1OctetString.getInstance(aSN1TaggedObject0, false);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown tag encountered: " + aSN1TaggedObject0.getTagNo());
                }
            }
        }
        this.encValue = DERBitString.getInstance(aSN1Sequence0.getObjectAt(v));
    }

    public EncryptedValue(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, DERBitString dERBitString0, AlgorithmIdentifier algorithmIdentifier2, ASN1OctetString aSN1OctetString0, DERBitString dERBitString1) {
        if(dERBitString1 != null) {
            this.intendedAlg = algorithmIdentifier0;
            this.symmAlg = algorithmIdentifier1;
            this.encSymmKey = dERBitString0;
            this.keyAlg = algorithmIdentifier2;
            this.valueHint = aSN1OctetString0;
            this.encValue = dERBitString1;
            return;
        }
        throw new IllegalArgumentException("\'encValue\' cannot be null");
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
    }

    public DERBitString getEncSymmKey() {
    }

    public DERBitString getEncValue() {
    }

    public static EncryptedValue getInstance(Object object0) {
    }

    public AlgorithmIdentifier getIntendedAlg() {
    }

    public AlgorithmIdentifier getKeyAlg() {
    }

    public AlgorithmIdentifier getSymmAlg() {
    }

    public ASN1OctetString getValueHint() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

