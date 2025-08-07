package org.bouncycastle.asn1;

class BERFactory {
    static final BERSequence EMPTY_SEQUENCE;
    static final BERSet EMPTY_SET;

    static {
        BERFactory.EMPTY_SEQUENCE = new BERSequence();
        BERFactory.EMPTY_SET = new BERSet();
    }

    static BERSequence createSequence(ASN1EncodableVector aSN1EncodableVector0) {
        return aSN1EncodableVector0.size() >= 1 ? new BERSequence(aSN1EncodableVector0) : BERFactory.EMPTY_SEQUENCE;
    }

    static BERSet createSet(ASN1EncodableVector aSN1EncodableVector0) {
        return aSN1EncodableVector0.size() >= 1 ? new BERSet(aSN1EncodableVector0) : BERFactory.EMPTY_SET;
    }
}

