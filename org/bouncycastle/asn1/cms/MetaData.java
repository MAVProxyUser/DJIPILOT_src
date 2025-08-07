package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERUTF8String;

public class MetaData extends ASN1Object {
    private DERUTF8String fileName;
    private ASN1Boolean hashProtected;
    private DERIA5String mediaType;
    private Attributes otherMetaData;

    public MetaData(ASN1Boolean aSN1Boolean0, DERUTF8String dERUTF8String0, DERIA5String dERIA5String0, Attributes attributes0) {
        this.hashProtected = aSN1Boolean0;
        this.fileName = dERUTF8String0;
        this.mediaType = dERIA5String0;
        this.otherMetaData = attributes0;
    }

    private MetaData(ASN1Sequence aSN1Sequence0) {
    }

    public DERUTF8String getFileName() {
    }

    public static MetaData getInstance(Object object0) {
    }

    public DERIA5String getMediaType() {
    }

    public Attributes getOtherMetaData() {
    }

    public boolean isHashProtected() {
        return this.hashProtected.isTrue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

