package org.bouncycastle.eac;

import java.io.IOException;
import org.bouncycastle.asn1.eac.CVCertificate;
import org.bouncycastle.asn1.eac.PublicKeyDataObject;
import org.bouncycastle.eac.operator.EACSignatureVerifier;

public class EACCertificateHolder {
    private CVCertificate cvCertificate;

    public EACCertificateHolder(CVCertificate cVCertificate0) {
    }

    public EACCertificateHolder(byte[] arr_b) throws IOException {
    }

    public PublicKeyDataObject getPublicKeyDataObject() {
    }

    public boolean isSignatureValid(EACSignatureVerifier eACSignatureVerifier0) throws EACException {
    }

    private static CVCertificate parseBytes(byte[] arr_b) throws IOException {
    }

    public CVCertificate toASN1Structure() {
    }
}

