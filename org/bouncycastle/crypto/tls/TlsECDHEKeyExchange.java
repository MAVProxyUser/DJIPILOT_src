package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;

public class TlsECDHEKeyExchange extends TlsECDHKeyExchange {
    protected TlsSignerCredentials serverCredentials;

    public TlsECDHEKeyExchange(int v, Vector vector0, int[] arr_v, short[] arr_v1, short[] arr_v2) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsECDHKeyExchange
    public byte[] generateServerKeyExchange() throws IOException {
        DigestInputBuffer digestInputBuffer0 = new DigestInputBuffer();
        this.ecAgreePrivateKey = TlsECCUtils.generateEphemeralServerKeyExchange(this.context.getSecureRandom(), this.namedCurves, this.clientECPointFormats, digestInputBuffer0);
        SignatureAndHashAlgorithm signatureAndHashAlgorithm0 = TlsUtils.getSignatureAndHashAlgorithm(this.context, this.serverCredentials);
        Digest digest0 = TlsUtils.createHash(signatureAndHashAlgorithm0);
        SecurityParameters securityParameters0 = this.context.getSecurityParameters();
        digest0.update(securityParameters0.clientRandom, 0, securityParameters0.clientRandom.length);
        digest0.update(securityParameters0.serverRandom, 0, securityParameters0.serverRandom.length);
        digestInputBuffer0.updateDigest(digest0);
        byte[] arr_b = new byte[digest0.getDigestSize()];
        digest0.doFinal(arr_b, 0);
        new DigitallySigned(signatureAndHashAlgorithm0, this.serverCredentials.generateCertificateSignature(arr_b)).encode(digestInputBuffer0);
        return digestInputBuffer0.toByteArray();
    }

    protected Signer initVerifyer(TlsSigner tlsSigner0, SignatureAndHashAlgorithm signatureAndHashAlgorithm0, SecurityParameters securityParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsECDHKeyExchange
    public void processClientCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsECDHKeyExchange
    public void processServerKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsECDHKeyExchange
    public void validateCertificateRequest(CertificateRequest certificateRequest0) throws IOException {
    }
}

