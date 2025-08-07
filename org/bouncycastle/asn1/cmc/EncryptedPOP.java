package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedPOP extends ASN1Object {
    private final ContentInfo cms;
    private final TaggedRequest request;
    private final AlgorithmIdentifier thePOPAlgID;
    private final byte[] witness;
    private final AlgorithmIdentifier witnessAlgID;

    private EncryptedPOP(ASN1Sequence aSN1Sequence0) {
    }

    public EncryptedPOP(TaggedRequest taggedRequest0, ContentInfo contentInfo0, AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) {
    }

    public ContentInfo getCms() {
    }

    public static EncryptedPOP getInstance(Object object0) {
        if((object0 instanceof EncryptedPOP)) {
            return (EncryptedPOP)object0;
        }
        return object0 == null ? null : new EncryptedPOP(ASN1Sequence.getInstance(object0));
    }

    public TaggedRequest getRequest() {
    }

    public AlgorithmIdentifier getThePOPAlgID() {
        return this.thePOPAlgID;
    }

    public byte[] getWitness() {
    }

    public AlgorithmIdentifier getWitnessAlgID() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

