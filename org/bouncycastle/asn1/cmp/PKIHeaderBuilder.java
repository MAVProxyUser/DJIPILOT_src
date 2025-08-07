package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;

public class PKIHeaderBuilder {
    private PKIFreeText freeText;
    private ASN1Sequence generalInfo;
    private ASN1GeneralizedTime messageTime;
    private AlgorithmIdentifier protectionAlg;
    private ASN1Integer pvno;
    private ASN1OctetString recipKID;
    private ASN1OctetString recipNonce;
    private GeneralName recipient;
    private GeneralName sender;
    private ASN1OctetString senderKID;
    private ASN1OctetString senderNonce;
    private ASN1OctetString transactionID;

    public PKIHeaderBuilder(int v, GeneralName generalName0, GeneralName generalName1) {
    }

    private PKIHeaderBuilder(ASN1Integer aSN1Integer0, GeneralName generalName0, GeneralName generalName1) {
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
    }

    public PKIHeader build() {
    }

    private static ASN1Sequence makeGeneralInfoSeq(InfoTypeAndValue infoTypeAndValue0) {
    }

    private static ASN1Sequence makeGeneralInfoSeq(InfoTypeAndValue[] arr_infoTypeAndValue) {
    }

    public PKIHeaderBuilder setFreeText(PKIFreeText pKIFreeText0) {
    }

    public PKIHeaderBuilder setGeneralInfo(ASN1Sequence aSN1Sequence0) {
    }

    public PKIHeaderBuilder setGeneralInfo(InfoTypeAndValue infoTypeAndValue0) {
    }

    public PKIHeaderBuilder setGeneralInfo(InfoTypeAndValue[] arr_infoTypeAndValue) {
        return this.setGeneralInfo(PKIHeaderBuilder.makeGeneralInfoSeq(arr_infoTypeAndValue));
    }

    public PKIHeaderBuilder setMessageTime(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    public PKIHeaderBuilder setProtectionAlg(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public PKIHeaderBuilder setRecipKID(DEROctetString dEROctetString0) {
    }

    public PKIHeaderBuilder setRecipKID(byte[] arr_b) {
    }

    public PKIHeaderBuilder setRecipNonce(ASN1OctetString aSN1OctetString0) {
    }

    public PKIHeaderBuilder setRecipNonce(byte[] arr_b) {
    }

    public PKIHeaderBuilder setSenderKID(ASN1OctetString aSN1OctetString0) {
    }

    public PKIHeaderBuilder setSenderKID(byte[] arr_b) {
    }

    public PKIHeaderBuilder setSenderNonce(ASN1OctetString aSN1OctetString0) {
    }

    public PKIHeaderBuilder setSenderNonce(byte[] arr_b) {
    }

    public PKIHeaderBuilder setTransactionID(ASN1OctetString aSN1OctetString0) {
    }

    public PKIHeaderBuilder setTransactionID(byte[] arr_b) {
    }
}

