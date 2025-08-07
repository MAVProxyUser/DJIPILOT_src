package org.bouncycastle.cert.cmp;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.cmp.PKIBody;
import org.bouncycastle.asn1.cmp.PKIHeader;
import org.bouncycastle.asn1.cmp.PKIMessage;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.crmf.PKMACBuilder;
import org.bouncycastle.operator.ContentVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;

public class ProtectedPKIMessage {
    private PKIMessage pkiMessage;

    ProtectedPKIMessage(PKIMessage pKIMessage0) {
    }

    public ProtectedPKIMessage(GeneralPKIMessage generalPKIMessage0) {
    }

    public PKIBody getBody() {
    }

    public X509CertificateHolder[] getCertificates() {
    }

    public PKIHeader getHeader() {
    }

    public boolean hasPasswordBasedMacProtection() {
    }

    public PKIMessage toASN1Structure() {
    }

    public boolean verify(PKMACBuilder pKMACBuilder0, char[] arr_c) throws CMPException {
    }

    public boolean verify(ContentVerifierProvider contentVerifierProvider0) throws CMPException {
    }

    private boolean verifySignature(byte[] arr_b, ContentVerifier contentVerifier0) throws IOException {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.pkiMessage.getHeader());
        aSN1EncodableVector0.add(this.pkiMessage.getBody());
        OutputStream outputStream0 = contentVerifier0.getOutputStream();
        outputStream0.write(new DERSequence(aSN1EncodableVector0).getEncoded("DER"));
        outputStream0.close();
        return contentVerifier0.verify(arr_b);
    }
}

