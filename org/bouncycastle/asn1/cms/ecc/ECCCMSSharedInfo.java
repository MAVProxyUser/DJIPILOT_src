package org.bouncycastle.asn1.cms.ecc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Arrays;

public class ECCCMSSharedInfo extends ASN1Object {
    private final byte[] entityUInfo;
    private final AlgorithmIdentifier keyInfo;
    private final byte[] suppPubInfo;

    private ECCCMSSharedInfo(ASN1Sequence aSN1Sequence0) {
    }

    public ECCCMSSharedInfo(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        this.keyInfo = algorithmIdentifier0;
        this.entityUInfo = null;
        this.suppPubInfo = Arrays.clone(arr_b);
    }

    public ECCCMSSharedInfo(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, byte[] arr_b1) {
    }

    public static ECCCMSSharedInfo getInstance(Object object0) {
    }

    public static ECCCMSSharedInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

