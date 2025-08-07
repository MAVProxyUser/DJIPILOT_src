package org.bouncycastle.openssl;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.Arrays;

public class X509TrustedCertificateBlock {
    private final X509CertificateHolder certificateHolder;
    private final CertificateTrustBlock trustBlock;

    public X509TrustedCertificateBlock(X509CertificateHolder x509CertificateHolder0, CertificateTrustBlock certificateTrustBlock0) {
    }

    public X509TrustedCertificateBlock(byte[] arr_b) throws IOException {
        ASN1InputStream aSN1InputStream0 = new ASN1InputStream(arr_b);
        this.certificateHolder = new X509CertificateHolder(aSN1InputStream0.readObject().getEncoded());
        this.trustBlock = new CertificateTrustBlock(aSN1InputStream0.readObject().getEncoded());
    }

    public X509CertificateHolder getCertificateHolder() {
        return this.certificateHolder;
    }

    public byte[] getEncoded() throws IOException {
        return Arrays.concatenate(this.certificateHolder.getEncoded(), this.trustBlock.toASN1Sequence().getEncoded());
    }

    public CertificateTrustBlock getTrustBlock() {
    }
}

