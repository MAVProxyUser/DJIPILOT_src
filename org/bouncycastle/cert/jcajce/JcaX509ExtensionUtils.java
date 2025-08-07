package org.bouncycastle.cert.jcajce;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509ExtensionUtils;
import org.bouncycastle.operator.DigestCalculator;

public class JcaX509ExtensionUtils extends X509ExtensionUtils {
    static class SHA1DigestCalculator implements DigestCalculator {
        private ByteArrayOutputStream bOut;
        private MessageDigest digest;

        public SHA1DigestCalculator(MessageDigest messageDigest0) {
        }

        @Override  // org.bouncycastle.operator.DigestCalculator
        public AlgorithmIdentifier getAlgorithmIdentifier() {
        }

        @Override  // org.bouncycastle.operator.DigestCalculator
        public byte[] getDigest() {
        }

        @Override  // org.bouncycastle.operator.DigestCalculator
        public OutputStream getOutputStream() {
        }
    }

    public JcaX509ExtensionUtils() throws NoSuchAlgorithmException {
    }

    public JcaX509ExtensionUtils(DigestCalculator digestCalculator0) {
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(PublicKey publicKey0) {
        return super.createAuthorityKeyIdentifier(SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded()));
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(PublicKey publicKey0, X500Principal x500Principal0, BigInteger bigInteger0) {
        return super.createAuthorityKeyIdentifier(SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded()), new GeneralNames(new GeneralName(X500Name.getInstance(x500Principal0.getEncoded()))), bigInteger0);
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(PublicKey publicKey0, GeneralNames generalNames0, BigInteger bigInteger0) {
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(X509Certificate x509Certificate0) throws CertificateEncodingException {
    }

    public SubjectKeyIdentifier createSubjectKeyIdentifier(PublicKey publicKey0) {
    }

    public SubjectKeyIdentifier createTruncatedSubjectKeyIdentifier(PublicKey publicKey0) {
    }

    public static ASN1Primitive parseExtensionValue(byte[] arr_b) throws IOException {
    }
}

