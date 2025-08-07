package org.bouncycastle.x509.extension;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509Extension;
import org.bouncycastle.jce.PrincipalUtil;

public class AuthorityKeyIdentifierStructure extends AuthorityKeyIdentifier {
    public AuthorityKeyIdentifierStructure(PublicKey publicKey0) throws InvalidKeyException {
    }

    public AuthorityKeyIdentifierStructure(X509Certificate x509Certificate0) throws CertificateParsingException {
        super(AuthorityKeyIdentifierStructure.fromCertificate(x509Certificate0));
    }

    public AuthorityKeyIdentifierStructure(Extension extension0) {
    }

    public AuthorityKeyIdentifierStructure(X509Extension x509Extension0) {
        super(((ASN1Sequence)x509Extension0.getParsedValue()));
    }

    public AuthorityKeyIdentifierStructure(byte[] arr_b) throws IOException {
    }

    private static ASN1Sequence fromCertificate(X509Certificate x509Certificate0) throws CertificateParsingException {
        try {
            if(x509Certificate0.getVersion() != 3) {
                GeneralName generalName0 = new GeneralName(PrincipalUtil.getIssuerX509Principal(x509Certificate0));
                return (ASN1Sequence)new AuthorityKeyIdentifier(SubjectPublicKeyInfo.getInstance(x509Certificate0.getPublicKey().getEncoded()), new GeneralNames(generalName0), x509Certificate0.getSerialNumber()).toASN1Primitive();
            }
            GeneralName generalName1 = new GeneralName(PrincipalUtil.getIssuerX509Principal(x509Certificate0));
            byte[] arr_b = x509Certificate0.getExtensionValue(Extension.subjectKeyIdentifier.getId());
            return arr_b == null ? ((ASN1Sequence)new AuthorityKeyIdentifier(SubjectPublicKeyInfo.getInstance(x509Certificate0.getPublicKey().getEncoded()), new GeneralNames(generalName1), x509Certificate0.getSerialNumber()).toASN1Primitive()) : ((ASN1Sequence)new AuthorityKeyIdentifier(((ASN1OctetString)X509ExtensionUtil.fromExtensionValue(arr_b)).getOctets(), new GeneralNames(generalName1), x509Certificate0.getSerialNumber()).toASN1Primitive());
        }
        catch(Exception exception0) {
            throw new CertificateParsingException("Exception extracting certificate details: " + exception0.toString());
        }
    }

    private static ASN1Sequence fromKey(PublicKey publicKey0) throws InvalidKeyException {
    }
}

