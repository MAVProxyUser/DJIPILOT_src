package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.crmf.CertTemplate;

public class ModCertTemplate extends ASN1Object {
    private final BodyPartList certReferences;
    private final CertTemplate certTemplate;
    private final BodyPartPath pkiDataReference;
    private final boolean replace;

    private ModCertTemplate(ASN1Sequence aSN1Sequence0) {
    }

    public ModCertTemplate(BodyPartPath bodyPartPath0, BodyPartList bodyPartList0, boolean z, CertTemplate certTemplate0) {
    }

    public BodyPartList getCertReferences() {
        return this.certReferences;
    }

    public CertTemplate getCertTemplate() {
    }

    public static ModCertTemplate getInstance(Object object0) {
    }

    public BodyPartPath getPkiDataReference() {
    }

    public boolean isReplacingFields() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.pkiDataReference);
        aSN1EncodableVector0.add(this.certReferences);
        boolean z = this.replace;
        if(!z) {
            aSN1EncodableVector0.add(ASN1Boolean.getInstance(z));
        }
        aSN1EncodableVector0.add(this.certTemplate);
        return new DERSequence(aSN1EncodableVector0);
    }
}

