package org.bouncycastle.cert.crmf;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.crmf.AttributeTypeAndValue;
import org.bouncycastle.asn1.crmf.CertReqMsg;
import org.bouncycastle.asn1.crmf.CertTemplate;
import org.bouncycastle.asn1.crmf.Controls;
import org.bouncycastle.asn1.crmf.POPOSigningKey;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.util.Encodable;

public class CertificateRequestMessage implements Encodable {
    private final CertReqMsg certReqMsg;
    private final Controls controls;
    public static final int popKeyAgreement;
    public static final int popKeyEncipherment;
    public static final int popRaVerified;
    public static final int popSigningKey;

    public CertificateRequestMessage(CertReqMsg certReqMsg0) {
        this.certReqMsg = certReqMsg0;
        this.controls = certReqMsg0.getCertReq().getControls();
    }

    public CertificateRequestMessage(byte[] arr_b) throws IOException {
    }

    private AttributeTypeAndValue findControl(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public CertTemplate getCertTemplate() {
        return this.certReqMsg.getCertReq().getCertTemplate();
    }

    public Control getControl(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public int getProofOfPossessionType() {
        return this.certReqMsg.getPopo().getType();
    }

    public boolean hasControl(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public boolean hasControls() {
    }

    public boolean hasProofOfPossession() {
    }

    public boolean hasSigningKeyProofOfPossessionWithPKMAC() {
    }

    public boolean isValidSigningKeyPOP(ContentVerifierProvider contentVerifierProvider0) throws CRMFException, IllegalStateException {
    }

    public boolean isValidSigningKeyPOP(ContentVerifierProvider contentVerifierProvider0, PKMACBuilder pKMACBuilder0, char[] arr_c) throws CRMFException, IllegalStateException {
    }

    private static CertReqMsg parseBytes(byte[] arr_b) throws IOException {
    }

    public CertReqMsg toASN1Structure() {
        return this.certReqMsg;
    }

    private boolean verifySignature(ContentVerifierProvider contentVerifierProvider0, POPOSigningKey pOPOSigningKey0) throws CRMFException {
    }
}

