package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.Extensions;

public class TimeStampReq extends ASN1Object {
    ASN1Boolean certReq;
    Extensions extensions;
    MessageImprint messageImprint;
    ASN1Integer nonce;
    ASN1ObjectIdentifier tsaPolicy;
    ASN1Integer version;

    private TimeStampReq(ASN1Sequence aSN1Sequence0) {
    }

    public TimeStampReq(MessageImprint messageImprint0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Integer aSN1Integer0, ASN1Boolean aSN1Boolean0, Extensions extensions0) {
    }

    public ASN1Boolean getCertReq() {
    }

    public Extensions getExtensions() {
        return this.extensions;
    }

    public static TimeStampReq getInstance(Object object0) {
    }

    public MessageImprint getMessageImprint() {
    }

    public ASN1Integer getNonce() {
    }

    public ASN1ObjectIdentifier getReqPolicy() {
    }

    public ASN1Integer getVersion() {
        return this.version;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

