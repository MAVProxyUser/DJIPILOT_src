package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Vector;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.agreement.srp.SRP6Client;
import org.bouncycastle.crypto.agreement.srp.SRP6Server;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.SRP6GroupParameters;
import org.bouncycastle.util.BigIntegers;

public class TlsSRPKeyExchange extends AbstractTlsKeyExchange {
    protected TlsSRPGroupVerifier groupVerifier;
    protected byte[] identity;
    protected byte[] password;
    protected TlsSignerCredentials serverCredentials;
    protected AsymmetricKeyParameter serverPublicKey;
    protected SRP6Client srpClient;
    protected SRP6GroupParameters srpGroup;
    protected BigInteger srpPeerCredentials;
    protected byte[] srpSalt;
    protected SRP6Server srpServer;
    protected BigInteger srpVerifier;
    protected TlsSigner tlsSigner;

    public TlsSRPKeyExchange(int v, Vector vector0, TlsSRPGroupVerifier tlsSRPGroupVerifier0, byte[] arr_b, byte[] arr_b1) {
    }

    public TlsSRPKeyExchange(int v, Vector vector0, byte[] arr_b, TlsSRPLoginParameters tlsSRPLoginParameters0) {
    }

    public TlsSRPKeyExchange(int v, Vector vector0, byte[] arr_b, byte[] arr_b1) {
    }

    protected static TlsSigner createSigner(int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void generateClientKeyExchange(OutputStream outputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public byte[] generatePremasterSecret() throws IOException {
        try {
            return BigIntegers.asUnsignedByteArray((this.srpServer == null ? this.srpClient.calculateSecret(this.srpPeerCredentials) : this.srpServer.calculateSecret(this.srpPeerCredentials)));
        }
        catch(CryptoException cryptoException0) {
            throw new TlsFatalAlert(0x2F, cryptoException0);
        }
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public byte[] generateServerKeyExchange() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void init(TlsContext tlsContext0) {
    }

    protected Signer initVerifyer(TlsSigner tlsSigner0, SignatureAndHashAlgorithm signatureAndHashAlgorithm0, SecurityParameters securityParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processClientCredentials(TlsCredentials tlsCredentials0) throws IOException {
        throw new TlsFatalAlert(80);
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processClientKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCertificate(Certificate certificate0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public boolean requiresServerKeyExchange() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void skipServerCredentials() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void validateCertificateRequest(CertificateRequest certificateRequest0) throws IOException {
    }
}

