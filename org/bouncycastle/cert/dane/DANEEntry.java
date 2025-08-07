package org.bouncycastle.cert.dane;

import java.io.IOException;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.Arrays;

public class DANEEntry {
    static final int CERT_USAGE;
    public static final int CERT_USAGE_ACCEPT;
    public static final int CERT_USAGE_CA;
    public static final int CERT_USAGE_PKIX_VALIDATE;
    public static final int CERT_USAGE_TRUST_ANCHOR;
    static final int MATCHING_TYPE;
    static final int SELECTOR;
    private final X509CertificateHolder certHolder;
    private final String domainName;
    private final byte[] flags;

    public DANEEntry(String s, byte[] arr_b) throws IOException {
    }

    DANEEntry(String s, byte[] arr_b, X509CertificateHolder x509CertificateHolder0) {
    }

    public X509CertificateHolder getCertificate() {
    }

    public String getDomainName() {
    }

    public byte[] getFlags() {
        return Arrays.clone(this.flags);
    }

    public byte[] getRDATA() throws IOException {
    }

    public static boolean isValidCertificate(byte[] arr_b) {
    }
}

