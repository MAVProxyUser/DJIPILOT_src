package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;

public class TSTInfo extends ASN1Object {
    private Accuracy accuracy;
    private Extensions extensions;
    private ASN1GeneralizedTime genTime;
    private MessageImprint messageImprint;
    private ASN1Integer nonce;
    private ASN1Boolean ordering;
    private ASN1Integer serialNumber;
    private GeneralName tsa;
    private ASN1ObjectIdentifier tsaPolicyId;
    private ASN1Integer version;

    public TSTInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, MessageImprint messageImprint0, ASN1Integer aSN1Integer0, ASN1GeneralizedTime aSN1GeneralizedTime0, Accuracy accuracy0, ASN1Boolean aSN1Boolean0, ASN1Integer aSN1Integer1, GeneralName generalName0, Extensions extensions0) {
    }

    private TSTInfo(ASN1Sequence aSN1Sequence0) {
    }

    public Accuracy getAccuracy() {
    }

    public Extensions getExtensions() {
    }

    public ASN1GeneralizedTime getGenTime() {
    }

    public static TSTInfo getInstance(Object object0) {
    }

    public MessageImprint getMessageImprint() {
    }

    public ASN1Integer getNonce() {
        return this.nonce;
    }

    public ASN1Boolean getOrdering() {
    }

    public ASN1ObjectIdentifier getPolicy() {
    }

    public ASN1Integer getSerialNumber() {
    }

    public GeneralName getTsa() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

