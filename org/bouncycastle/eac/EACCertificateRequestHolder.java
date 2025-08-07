package org.bouncycastle.eac;

import java.io.IOException;
import org.bouncycastle.asn1.eac.CVCertificateRequest;
import org.bouncycastle.asn1.eac.PublicKeyDataObject;
import org.bouncycastle.eac.operator.EACSignatureVerifier;

public class EACCertificateRequestHolder {
    private CVCertificateRequest request;

    public EACCertificateRequestHolder(CVCertificateRequest cVCertificateRequest0) {
        this.request = cVCertificateRequest0;
    }

    public EACCertificateRequestHolder(byte[] arr_b) throws IOException {
        this(EACCertificateRequestHolder.parseBytes(arr_b));
    }

    public PublicKeyDataObject getPublicKeyDataObject() {
    }

    public boolean isInnerSignatureValid(EACSignatureVerifier eACSignatureVerifier0) throws EACException {
    }

    private static CVCertificateRequest parseBytes(byte[] arr_b) throws IOException {
    }

    public CVCertificateRequest toASN1Structure() {
    }
}

