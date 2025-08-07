package org.bouncycastle.cert.crmf;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.crmf.CertTemplateBuilder;
import org.bouncycastle.asn1.crmf.POPOPrivKey;
import org.bouncycastle.asn1.crmf.SubsequentMessage;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.cert.CertIOException;
import org.bouncycastle.operator.ContentSigner;

public class CertificateRequestMessageBuilder {
    private final BigInteger certReqId;
    private List controls;
    private ExtensionsGenerator extGenerator;
    private char[] password;
    private PKMACBuilder pkmacBuilder;
    private ASN1Null popRaVerified;
    private ContentSigner popSigner;
    private POPOPrivKey popoPrivKey;
    private GeneralName sender;
    private CertTemplateBuilder templateBuilder;

    public CertificateRequestMessageBuilder(BigInteger bigInteger0) {
    }

    public CertificateRequestMessageBuilder addControl(Control control0) {
    }

    public CertificateRequestMessageBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws CertIOException {
    }

    public CertificateRequestMessageBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    public CertificateRequestMessage build() throws CRMFException {
    }

    private Time createTime(Date date0) {
    }

    public CertificateRequestMessageBuilder setAuthInfoPKMAC(PKMACBuilder pKMACBuilder0, char[] arr_c) {
    }

    public CertificateRequestMessageBuilder setAuthInfoSender(X500Name x500Name0) {
    }

    public CertificateRequestMessageBuilder setAuthInfoSender(GeneralName generalName0) {
    }

    public CertificateRequestMessageBuilder setIssuer(X500Name x500Name0) {
        if(x500Name0 != null) {
            this.templateBuilder.setIssuer(x500Name0);
        }
        return this;
    }

    public CertificateRequestMessageBuilder setProofOfPossessionRaVerified() {
    }

    public CertificateRequestMessageBuilder setProofOfPossessionSigningKeySigner(ContentSigner contentSigner0) {
    }

    public CertificateRequestMessageBuilder setProofOfPossessionSubsequentMessage(SubsequentMessage subsequentMessage0) {
        if(this.popSigner == null && this.popRaVerified == null) {
            this.popoPrivKey = new POPOPrivKey(subsequentMessage0);
            return this;
        }
        throw new IllegalStateException("only one proof of possession allowed");
    }

    public CertificateRequestMessageBuilder setPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public CertificateRequestMessageBuilder setSerialNumber(BigInteger bigInteger0) {
    }

    public CertificateRequestMessageBuilder setSubject(X500Name x500Name0) {
    }

    public CertificateRequestMessageBuilder setValidity(Date date0, Date date1) {
    }
}

