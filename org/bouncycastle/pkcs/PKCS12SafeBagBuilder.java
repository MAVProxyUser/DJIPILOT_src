package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OutputEncryptor;

public class PKCS12SafeBagBuilder {
    private ASN1EncodableVector bagAttrs;
    private ASN1ObjectIdentifier bagType;
    private ASN1Encodable bagValue;

    public PKCS12SafeBagBuilder(PrivateKeyInfo privateKeyInfo0) {
    }

    public PKCS12SafeBagBuilder(PrivateKeyInfo privateKeyInfo0, OutputEncryptor outputEncryptor0) {
    }

    public PKCS12SafeBagBuilder(Certificate certificate0) throws IOException {
    }

    public PKCS12SafeBagBuilder(CertificateList certificateList0) throws IOException {
    }

    public PKCS12SafeBagBuilder(X509CRLHolder x509CRLHolder0) throws IOException {
    }

    public PKCS12SafeBagBuilder(X509CertificateHolder x509CertificateHolder0) throws IOException {
        this(x509CertificateHolder0.toASN1Structure());
    }

    public PKCS12SafeBagBuilder addBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    public PKCS12SafeBag build() {
    }
}

