package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CompressedData extends ASN1Object {
    private AlgorithmIdentifier compressionAlgorithm;
    private ContentInfo encapContentInfo;
    private ASN1Integer version;

    private CompressedData(ASN1Sequence aSN1Sequence0) {
    }

    public CompressedData(AlgorithmIdentifier algorithmIdentifier0, ContentInfo contentInfo0) {
    }

    public AlgorithmIdentifier getCompressionAlgorithmIdentifier() {
    }

    public ContentInfo getEncapContentInfo() {
    }

    public static CompressedData getInstance(Object object0) {
    }

    public static CompressedData getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Integer getVersion() {
        return this.version;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

