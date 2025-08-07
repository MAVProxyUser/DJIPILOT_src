package org.bouncycastle.cert.bc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.cert.X509ExtensionUtils;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.operator.DigestCalculator;

public class BcX509ExtensionUtils extends X509ExtensionUtils {
    static class SHA1DigestCalculator implements DigestCalculator {
        private ByteArrayOutputStream bOut;

        private SHA1DigestCalculator() {
            this.bOut = new ByteArrayOutputStream();
        }

        SHA1DigestCalculator(org.bouncycastle.cert.bc.BcX509ExtensionUtils.1 bcX509ExtensionUtils$10) {
        }

        @Override  // org.bouncycastle.operator.DigestCalculator
        public AlgorithmIdentifier getAlgorithmIdentifier() {
            return new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1);
        }

        @Override  // org.bouncycastle.operator.DigestCalculator
        public byte[] getDigest() {
            byte[] arr_b = this.bOut.toByteArray();
            this.bOut.reset();
            SHA1Digest sHA1Digest0 = new SHA1Digest();
            sHA1Digest0.update(arr_b, 0, arr_b.length);
            byte[] arr_b1 = new byte[sHA1Digest0.getDigestSize()];
            sHA1Digest0.doFinal(arr_b1, 0);
            return arr_b1;
        }

        @Override  // org.bouncycastle.operator.DigestCalculator
        public OutputStream getOutputStream() {
        }
    }

    public BcX509ExtensionUtils() {
        super(new SHA1DigestCalculator(null));
    }

    public BcX509ExtensionUtils(DigestCalculator digestCalculator0) {
    }

    public AuthorityKeyIdentifier createAuthorityKeyIdentifier(AsymmetricKeyParameter asymmetricKeyParameter0) throws IOException {
    }

    public SubjectKeyIdentifier createSubjectKeyIdentifier(AsymmetricKeyParameter asymmetricKeyParameter0) throws IOException {
    }

    class org.bouncycastle.cert.bc.BcX509ExtensionUtils.1 {
    }

}

