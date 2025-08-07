package org.bouncycastle.cert.cmp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.cmp.InfoTypeAndValue;
import org.bouncycastle.asn1.cmp.PKIBody;
import org.bouncycastle.asn1.cmp.PKIFreeText;
import org.bouncycastle.asn1.cmp.PKIHeader;
import org.bouncycastle.asn1.cmp.PKIHeaderBuilder;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.MacCalculator;

public class ProtectedPKIMessageBuilder {
    private PKIBody body;
    private List extraCerts;
    private List generalInfos;
    private PKIHeaderBuilder hdrBuilder;

    public ProtectedPKIMessageBuilder(int v, GeneralName generalName0, GeneralName generalName1) {
        this.generalInfos = new ArrayList();
        this.extraCerts = new ArrayList();
        this.hdrBuilder = new PKIHeaderBuilder(v, generalName0, generalName1);
    }

    public ProtectedPKIMessageBuilder(GeneralName generalName0, GeneralName generalName1) {
    }

    public ProtectedPKIMessageBuilder addCMPCertificate(X509CertificateHolder x509CertificateHolder0) {
        this.extraCerts.add(x509CertificateHolder0);
        return this;
    }

    public ProtectedPKIMessageBuilder addGeneralInfo(InfoTypeAndValue infoTypeAndValue0) {
    }

    public ProtectedPKIMessage build(ContentSigner contentSigner0) throws CMPException {
    }

    public ProtectedPKIMessage build(MacCalculator macCalculator0) throws CMPException {
    }

    private byte[] calculateMac(MacCalculator macCalculator0, PKIHeader pKIHeader0, PKIBody pKIBody0) throws IOException {
    }

    private byte[] calculateSignature(ContentSigner contentSigner0, PKIHeader pKIHeader0, PKIBody pKIBody0) throws IOException {
    }

    private void finaliseHeader(AlgorithmIdentifier algorithmIdentifier0) {
    }

    private ProtectedPKIMessage finaliseMessage(PKIHeader pKIHeader0, DERBitString dERBitString0) {
    }

    public ProtectedPKIMessageBuilder setBody(PKIBody pKIBody0) {
    }

    public ProtectedPKIMessageBuilder setFreeText(PKIFreeText pKIFreeText0) {
    }

    public ProtectedPKIMessageBuilder setMessageTime(Date date0) {
    }

    public ProtectedPKIMessageBuilder setRecipKID(byte[] arr_b) {
    }

    public ProtectedPKIMessageBuilder setRecipNonce(byte[] arr_b) {
    }

    public ProtectedPKIMessageBuilder setSenderKID(byte[] arr_b) {
    }

    public ProtectedPKIMessageBuilder setSenderNonce(byte[] arr_b) {
        this.hdrBuilder.setSenderNonce(arr_b);
        return this;
    }

    public ProtectedPKIMessageBuilder setTransactionID(byte[] arr_b) {
    }
}

