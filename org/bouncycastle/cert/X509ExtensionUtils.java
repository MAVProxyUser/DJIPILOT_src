package org.bouncycastle.cert;

import java.math.BigInteger;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.DigestCalculator;

public class X509ExtensionUtils {
    private DigestCalculator calculator;

    public X509ExtensionUtils(DigestCalculator digestCalculator0) {
        this.calculator = digestCalculator0;
    }

    private byte[] calculateIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0, GeneralNames generalNames0, BigInteger bigInteger0) {
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(X509CertificateHolder x509CertificateHolder0) {
    }

    public SubjectKeyIdentifier createSubjectKeyIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public SubjectKeyIdentifier createTruncatedSubjectKeyIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        byte[] arr_b = this.calculateIdentifier(subjectPublicKeyInfo0);
        byte[] arr_b1 = new byte[8];
        System.arraycopy(arr_b, arr_b.length - 8, arr_b1, 0, 8);
        arr_b1[0] = (byte)(arr_b1[0] & 15);
        arr_b1[0] = (byte)(arr_b1[0] | 0x40);
        return new SubjectKeyIdentifier(arr_b1);
    }

    private byte[] getSubjectKeyIdentifier(X509CertificateHolder x509CertificateHolder0) {
    }
}

