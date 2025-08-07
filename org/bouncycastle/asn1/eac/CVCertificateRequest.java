package org.bouncycastle.asn1.eac;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class CVCertificateRequest extends ASN1Object {
    private static final int bodyValid;
    private CertificateBody certificateBody;
    private byte[] innerSignature;
    private final ASN1ApplicationSpecific original;
    private byte[] outerSignature;
    private static final int signValid;

    private CVCertificateRequest(ASN1ApplicationSpecific aSN1ApplicationSpecific0) throws IOException {
    }

    public CertificateBody getCertificateBody() {
    }

    public byte[] getInnerSignature() {
    }

    public static CVCertificateRequest getInstance(Object object0) {
    }

    public byte[] getOuterSignature() {
    }

    public PublicKeyDataObject getPublicKey() {
    }

    public boolean hasOuterSignature() {
    }

    private void initCertBody(ASN1ApplicationSpecific aSN1ApplicationSpecific0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

