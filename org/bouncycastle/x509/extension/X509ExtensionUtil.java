package org.bouncycastle.x509.extension;

import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x509.X509Extension;

public class X509ExtensionUtil {
    public static ASN1Primitive fromExtensionValue(byte[] arr_b) throws IOException {
    }

    private static Collection getAlternativeNames(byte[] arr_b) throws CertificateParsingException {
    }

    public static Collection getIssuerAlternativeNames(X509Certificate x509Certificate0) throws CertificateParsingException {
        return X509ExtensionUtil.getAlternativeNames(x509Certificate0.getExtensionValue(X509Extension.issuerAlternativeName.getId()));
    }

    public static Collection getSubjectAlternativeNames(X509Certificate x509Certificate0) throws CertificateParsingException {
    }
}

