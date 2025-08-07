package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;

public final class SessionParameters {
    public static final class Builder {
        private int cipherSuite;
        private short compressionAlgorithm;
        private byte[] encodedServerExtensions;
        private byte[] masterSecret;
        private Certificate peerCertificate;
        private byte[] pskIdentity;
        private byte[] srpIdentity;

        public SessionParameters build() {
        }

        public Builder setCipherSuite(int v) {
        }

        public Builder setCompressionAlgorithm(short v) {
        }

        public Builder setMasterSecret(byte[] arr_b) {
        }

        public Builder setPSKIdentity(byte[] arr_b) {
        }

        public Builder setPeerCertificate(Certificate certificate0) {
        }

        public Builder setPskIdentity(byte[] arr_b) {
        }

        public Builder setSRPIdentity(byte[] arr_b) {
        }

        public Builder setServerExtensions(Hashtable hashtable0) throws IOException {
        }

        private void validate(boolean z, String s) {
        }
    }

    private int cipherSuite;
    private short compressionAlgorithm;
    private byte[] encodedServerExtensions;
    private byte[] masterSecret;
    private Certificate peerCertificate;
    private byte[] pskIdentity;
    private byte[] srpIdentity;

    private SessionParameters(int v, short v1, byte[] arr_b, Certificate certificate0, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
    }

    SessionParameters(int v, short v1, byte[] arr_b, Certificate certificate0, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3, org.bouncycastle.crypto.tls.SessionParameters.1 sessionParameters$10) {
        this(v, v1, arr_b, certificate0, arr_b1, arr_b2, arr_b3);
    }

    public void clear() {
    }

    public SessionParameters copy() {
    }

    public int getCipherSuite() {
    }

    public short getCompressionAlgorithm() {
    }

    public byte[] getMasterSecret() {
    }

    public byte[] getPSKIdentity() {
    }

    public Certificate getPeerCertificate() {
    }

    public byte[] getPskIdentity() {
    }

    public byte[] getSRPIdentity() {
    }

    public Hashtable readServerExtensions() throws IOException {
    }

    class org.bouncycastle.crypto.tls.SessionParameters.1 {
    }

}

