package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class AuthenticatedData extends ASN1Object {
    private ASN1Set authAttrs;
    private AlgorithmIdentifier digestAlgorithm;
    private ContentInfo encapsulatedContentInfo;
    private ASN1OctetString mac;
    private AlgorithmIdentifier macAlgorithm;
    private OriginatorInfo originatorInfo;
    private ASN1Set recipientInfos;
    private ASN1Set unauthAttrs;
    private ASN1Integer version;

    private AuthenticatedData(ASN1Sequence aSN1Sequence0) {
        ASN1Encodable aSN1Encodable4;
        int v2;
        this.version = (ASN1Integer)aSN1Sequence0.getObjectAt(0);
        ASN1Encodable aSN1Encodable0 = aSN1Sequence0.getObjectAt(1);
        int v = 2;
        if((aSN1Encodable0 instanceof ASN1TaggedObject)) {
            this.originatorInfo = OriginatorInfo.getInstance(((ASN1TaggedObject)aSN1Encodable0), false);
            aSN1Encodable0 = aSN1Sequence0.getObjectAt(2);
            v = 3;
        }
        this.recipientInfos = ASN1Set.getInstance(aSN1Encodable0);
        this.macAlgorithm = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(v));
        int v1 = v + 2;
        ASN1Encodable aSN1Encodable1 = aSN1Sequence0.getObjectAt(v + 1);
        if((aSN1Encodable1 instanceof ASN1TaggedObject)) {
            this.digestAlgorithm = AlgorithmIdentifier.getInstance(((ASN1TaggedObject)aSN1Encodable1), false);
            ASN1Encodable aSN1Encodable2 = aSN1Sequence0.getObjectAt(v1);
            ++v1;
            aSN1Encodable1 = aSN1Encodable2;
        }
        this.encapsulatedContentInfo = ContentInfo.getInstance(aSN1Encodable1);
        ASN1Encodable aSN1Encodable3 = aSN1Sequence0.getObjectAt(v1);
        if((aSN1Encodable3 instanceof ASN1TaggedObject)) {
            this.authAttrs = ASN1Set.getInstance(((ASN1TaggedObject)aSN1Encodable3), false);
            v2 = v1 + 2;
            aSN1Encodable4 = aSN1Sequence0.getObjectAt(v1 + 1);
        }
        else {
            v2 = v1 + 1;
            aSN1Encodable4 = aSN1Encodable3;
        }
        this.mac = ASN1OctetString.getInstance(aSN1Encodable4);
        if(aSN1Sequence0.size() > v2) {
            this.unauthAttrs = ASN1Set.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(v2)), false);
        }
    }

    public AuthenticatedData(OriginatorInfo originatorInfo0, ASN1Set aSN1Set0, AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, ContentInfo contentInfo0, ASN1Set aSN1Set1, ASN1OctetString aSN1OctetString0, ASN1Set aSN1Set2) {
        if(algorithmIdentifier1 == null && aSN1Set1 == null || algorithmIdentifier1 != null && aSN1Set1 != null) {
            this.version = new ASN1Integer(((long)AuthenticatedData.calculateVersion(originatorInfo0)));
            this.originatorInfo = originatorInfo0;
            this.macAlgorithm = algorithmIdentifier0;
            this.digestAlgorithm = algorithmIdentifier1;
            this.recipientInfos = aSN1Set0;
            this.encapsulatedContentInfo = contentInfo0;
            this.authAttrs = aSN1Set1;
            this.mac = aSN1OctetString0;
            this.unauthAttrs = aSN1Set2;
            return;
        }
        throw new IllegalArgumentException("digestAlgorithm and authAttrs must be set together");
    }

    public static int calculateVersion(OriginatorInfo originatorInfo0) {
    }

    public ASN1Set getAuthAttrs() {
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
    }

    public ContentInfo getEncapsulatedContentInfo() {
    }

    public static AuthenticatedData getInstance(Object object0) {
    }

    public static AuthenticatedData getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1OctetString getMac() {
    }

    public AlgorithmIdentifier getMacAlgorithm() {
    }

    public OriginatorInfo getOriginatorInfo() {
    }

    public ASN1Set getRecipientInfos() {
    }

    public ASN1Set getUnauthAttrs() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.version);
        OriginatorInfo originatorInfo0 = this.originatorInfo;
        if(originatorInfo0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 0, originatorInfo0));
        }
        aSN1EncodableVector0.add(this.recipientInfos);
        aSN1EncodableVector0.add(this.macAlgorithm);
        AlgorithmIdentifier algorithmIdentifier0 = this.digestAlgorithm;
        if(algorithmIdentifier0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 1, algorithmIdentifier0));
        }
        aSN1EncodableVector0.add(this.encapsulatedContentInfo);
        ASN1Set aSN1Set0 = this.authAttrs;
        if(aSN1Set0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 2, aSN1Set0));
        }
        aSN1EncodableVector0.add(this.mac);
        ASN1Set aSN1Set1 = this.unauthAttrs;
        if(aSN1Set1 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 3, aSN1Set1));
        }
        return new BERSequence(aSN1EncodableVector0);
    }
}

