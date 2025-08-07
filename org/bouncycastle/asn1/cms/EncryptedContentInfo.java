package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedContentInfo extends ASN1Object {
    private AlgorithmIdentifier contentEncryptionAlgorithm;
    private ASN1ObjectIdentifier contentType;
    private ASN1OctetString encryptedContent;

    public EncryptedContentInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0) {
    }

    private EncryptedContentInfo(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() >= 2) {
            this.contentType = (ASN1ObjectIdentifier)aSN1Sequence0.getObjectAt(0);
            this.contentEncryptionAlgorithm = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(1));
            if(aSN1Sequence0.size() > 2) {
                this.encryptedContent = ASN1OctetString.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(2)), false);
            }
            return;
        }
        throw new IllegalArgumentException("Truncated Sequence Found");
    }

    public AlgorithmIdentifier getContentEncryptionAlgorithm() {
    }

    public ASN1ObjectIdentifier getContentType() {
    }

    public ASN1OctetString getEncryptedContent() {
    }

    public static EncryptedContentInfo getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

