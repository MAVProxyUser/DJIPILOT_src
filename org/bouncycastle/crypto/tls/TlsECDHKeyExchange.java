package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;

public class TlsECDHKeyExchange extends AbstractTlsKeyExchange {
    protected TlsAgreementCredentials agreementCredentials;
    protected short[] clientECPointFormats;
    protected ECPrivateKeyParameters ecAgreePrivateKey;
    protected ECPublicKeyParameters ecAgreePublicKey;
    protected int[] namedCurves;
    protected short[] serverECPointFormats;
    protected AsymmetricKeyParameter serverPublicKey;
    protected TlsSigner tlsSigner;

    public TlsECDHKeyExchange(int v, Vector vector0, int[] arr_v, short[] arr_v1, short[] arr_v2) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void generateClientKeyExchange(OutputStream outputStream0) throws IOException {
        if(this.agreementCredentials == null) {
            this.ecAgreePrivateKey = TlsECCUtils.generateEphemeralClientKeyExchange(this.context.getSecureRandom(), this.serverECPointFormats, this.ecAgreePublicKey.getParameters(), outputStream0);
        }
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public byte[] generatePremasterSecret() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public byte[] generateServerKeyExchange() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void init(TlsContext tlsContext0) {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processClientCertificate(Certificate certificate0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processClientCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processClientKeyExchange(InputStream inputStream0) throws IOException {
        if(this.ecAgreePublicKey != null) {
            return;
        }
        byte[] arr_b = TlsUtils.readOpaque8(inputStream0);
        ECDomainParameters eCDomainParameters0 = this.ecAgreePrivateKey.getParameters();
        this.ecAgreePublicKey = TlsECCUtils.validateECPublicKey(TlsECCUtils.deserializeECPublicKey(this.serverECPointFormats, eCDomainParameters0, arr_b));
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCertificate(Certificate certificate0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public boolean requiresServerKeyExchange() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void skipServerCredentials() throws IOException {
        if(this.keyExchange == 20) {
            return;
        }
        throw new TlsFatalAlert(10);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void validateCertificateRequest(CertificateRequest certificateRequest0) throws IOException {
    }
}

