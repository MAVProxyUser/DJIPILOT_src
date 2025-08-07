package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.util.Arrays;

public class TlsServerProtocol extends TlsProtocol {
    protected CertificateRequest certificateRequest;
    protected short clientCertificateType;
    protected TlsKeyExchange keyExchange;
    protected TlsHandshakeHash prepareFinishHash;
    protected TlsCredentials serverCredentials;
    protected TlsServer tlsServer;
    TlsServerContextImpl tlsServerContext;

    public TlsServerProtocol(InputStream inputStream0, OutputStream outputStream0, SecureRandom secureRandom0) {
    }

    public TlsServerProtocol(SecureRandom secureRandom0) {
        super(secureRandom0);
        this.tlsServer = null;
        this.tlsServerContext = null;
        this.keyExchange = null;
        this.serverCredentials = null;
        this.certificateRequest = null;
        this.clientCertificateType = -1;
        this.prepareFinishHash = null;
    }

    public void accept(TlsServer tlsServer0) throws IOException {
        if(tlsServer0 != null) {
            if(this.tlsServer == null) {
                this.tlsServer = tlsServer0;
                this.securityParameters = new SecurityParameters();
                this.securityParameters.entity = 0;
                this.tlsServerContext = new TlsServerContextImpl(this.secureRandom, this.securityParameters);
                SecurityParameters securityParameters0 = this.securityParameters;
                securityParameters0.serverRandom = TlsServerProtocol.createRandomBlock(tlsServer0.shouldUseGMTUnixTime(), this.tlsServerContext.getNonceRandomGenerator());
                this.tlsServer.init(this.tlsServerContext);
                this.recordStream.init(this.tlsServerContext);
                this.recordStream.setRestrictReadVersion(false);
                this.blockForHandshake();
                return;
            }
            throw new IllegalStateException("\'accept\' can only be called once");
        }
        throw new IllegalArgumentException("\'tlsServer\' cannot be null");
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected void cleanupHandshake() {
    }

    protected boolean expectCertificateVerifyMessage() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected TlsContext getContext() {
        return this.tlsServerContext;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    AbstractTlsContext getContextAdmin() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected TlsPeer getPeer() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected void handleHandshakeMessage(short v, ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected void handleWarningMessage(short v) throws IOException {
    }

    protected void notifyClientCertificate(Certificate certificate0) throws IOException {
    }

    protected void receiveCertificateMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
        Certificate certificate0 = Certificate.parse(byteArrayInputStream0);
        TlsServerProtocol.assertEmpty(byteArrayInputStream0);
        this.notifyClientCertificate(certificate0);
    }

    protected void receiveCertificateVerifyMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    protected void receiveClientHelloMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
        ProtocolVersion protocolVersion0 = TlsUtils.readVersion(byteArrayInputStream0);
        this.recordStream.setWriteVersion(protocolVersion0);
        if(!protocolVersion0.isDTLS()) {
            byte[] arr_b = TlsUtils.readFully(0x20, byteArrayInputStream0);
            if(TlsUtils.readOpaque8(byteArrayInputStream0).length <= 0x20) {
                int v = TlsUtils.readUint16(byteArrayInputStream0);
                if(v >= 2 && (v & 1) == 0) {
                    this.offeredCipherSuites = TlsUtils.readUint16Array(v / 2, byteArrayInputStream0);
                    int v1 = TlsUtils.readUint8(byteArrayInputStream0);
                    if(v1 >= 1) {
                        this.offeredCompressionMethods = TlsUtils.readUint8Array(v1, byteArrayInputStream0);
                        this.clientExtensions = TlsServerProtocol.readExtensions(byteArrayInputStream0);
                        SecurityParameters securityParameters0 = this.securityParameters;
                        securityParameters0.extendedMasterSecret = TlsExtensionsUtils.hasExtendedMasterSecretExtension(this.clientExtensions);
                        this.getContextAdmin().setClientVersion(protocolVersion0);
                        this.tlsServer.notifyClientVersion(protocolVersion0);
                        boolean z = Arrays.contains(this.offeredCipherSuites, 0x5600);
                        this.tlsServer.notifyFallback(z);
                        this.securityParameters.clientRandom = arr_b;
                        this.tlsServer.notifyOfferedCipherSuites(this.offeredCipherSuites);
                        this.tlsServer.notifyOfferedCompressionMethods(this.offeredCompressionMethods);
                        if(Arrays.contains(this.offeredCipherSuites, 0xFF)) {
                            this.secure_renegotiation = true;
                        }
                        byte[] arr_b1 = TlsUtils.getExtensionData(this.clientExtensions, TlsServerProtocol.EXT_RenegotiationInfo);
                        if(arr_b1 != null) {
                            this.secure_renegotiation = true;
                            if(Arrays.constantTimeAreEqual(arr_b1, TlsServerProtocol.createRenegotiationInfo(TlsUtils.EMPTY_BYTES))) {
                                goto label_28;
                            }
                            throw new TlsFatalAlert(40);
                        }
                    label_28:
                        this.tlsServer.notifySecureRenegotiation(this.secure_renegotiation);
                        if(this.clientExtensions != null) {
                            TlsExtensionsUtils.getPaddingExtension(this.clientExtensions);
                            this.tlsServer.processClientExtensions(this.clientExtensions);
                        }
                        return;
                    }
                    throw new TlsFatalAlert(0x2F);
                }
                throw new TlsFatalAlert(50);
            }
            throw new TlsFatalAlert(0x2F);
        }
        throw new TlsFatalAlert(0x2F);
    }

    protected void receiveClientKeyExchangeMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    protected void sendCertificateRequestMessage(CertificateRequest certificateRequest0) throws IOException {
    }

    protected void sendCertificateStatusMessage(CertificateStatus certificateStatus0) throws IOException {
    }

    protected void sendNewSessionTicketMessage(NewSessionTicket newSessionTicket0) throws IOException {
    }

    protected void sendServerHelloDoneMessage() throws IOException {
    }

    protected void sendServerHelloMessage() throws IOException {
    }

    protected void sendServerKeyExchangeMessage(byte[] arr_b) throws IOException {
        HandshakeMessage tlsProtocol$HandshakeMessage0 = new HandshakeMessage(this, 12, arr_b.length);
        tlsProtocol$HandshakeMessage0.write(arr_b);
        tlsProtocol$HandshakeMessage0.writeToRecordStream();
    }
}

