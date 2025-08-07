package org.bouncycastle.asn1.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PrivateKeyInfo extends ASN1Object {
    private AlgorithmIdentifier algId;
    private ASN1Set attributes;
    private ASN1OctetString privKey;

    public PrivateKeyInfo(ASN1Sequence aSN1Sequence0) {
    }

    public PrivateKeyInfo(AlgorithmIdentifier algorithmIdentifier0, ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public PrivateKeyInfo(AlgorithmIdentifier algorithmIdentifier0, ASN1Encodable aSN1Encodable0, ASN1Set aSN1Set0) throws IOException {
        this.privKey = new DEROctetString(aSN1Encodable0.toASN1Primitive().getEncoded("DER"));
        this.algId = algorithmIdentifier0;
        this.attributes = aSN1Set0;
    }

    public AlgorithmIdentifier getAlgorithmId() {
    }

    public ASN1Set getAttributes() {
    }

    public static PrivateKeyInfo getInstance(Object object0) {
        if((object0 instanceof PrivateKeyInfo)) {
            return (PrivateKeyInfo)object0;
        }
        return object0 == null ? null : new PrivateKeyInfo(ASN1Sequence.getInstance(object0));
    }

    public static PrivateKeyInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Primitive getPrivateKey() {
    }

    public AlgorithmIdentifier getPrivateKeyAlgorithm() {
    }

    public ASN1Encodable parsePrivateKey() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

