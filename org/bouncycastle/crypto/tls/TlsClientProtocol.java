package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.util.Arrays;

public class TlsClientProtocol extends TlsProtocol {
    protected TlsAuthentication authentication;
    protected CertificateRequest certificateRequest;
    protected CertificateStatus certificateStatus;
    protected TlsKeyExchange keyExchange;
    protected byte[] selectedSessionID;
    protected TlsClient tlsClient;
    TlsClientContextImpl tlsClientContext;

    public TlsClientProtocol(InputStream inputStream0, OutputStream outputStream0, SecureRandom secureRandom0) {
    }

    public TlsClientProtocol(SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected void cleanupHandshake() {
    }

    public void connect(TlsClient tlsClient0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsProtocol
    protected TlsContext getContext() {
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

    protected void handleSupplementalData(Vector vector0) throws IOException {
    }

    protected void receiveNewSessionTicketMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    protected void receiveServerHelloMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
        ProtocolVersion protocolVersion0 = TlsUtils.readVersion(byteArrayInputStream0);
        if(!protocolVersion0.isDTLS()) {
            if(protocolVersion0.equals(this.recordStream.getReadVersion())) {
                if(protocolVersion0.isEqualOrEarlierVersionOf(this.getContext().getClientVersion())) {
                    this.recordStream.setWriteVersion(protocolVersion0);
                    this.getContextAdmin().setServerVersion(protocolVersion0);
                    this.tlsClient.notifyServerVersion(protocolVersion0);
                    SecurityParameters securityParameters0 = this.securityParameters;
                    securityParameters0.serverRandom = TlsUtils.readFully(0x20, byteArrayInputStream0);
                    this.selectedSessionID = TlsUtils.readOpaque8(byteArrayInputStream0);
                    byte[] arr_b = this.selectedSessionID;
                    if(arr_b.length <= 0x20) {
                        this.tlsClient.notifySessionID(arr_b);
                        boolean z = false;
                        this.resumedSession = this.selectedSessionID.length > 0 && this.tlsSession != null && (Arrays.areEqual(this.selectedSessionID, this.tlsSession.getSessionID()));
                        int v = TlsUtils.readUint16(byteArrayInputStream0);
                        if((Arrays.contains(this.offeredCipherSuites, v)) && v != 0 && !CipherSuite.isSCSV(v) && (TlsUtils.isValidCipherSuiteForVersion(v, this.getContext().getServerVersion()))) {
                            this.tlsClient.notifySelectedCipherSuite(v);
                            short v1 = TlsUtils.readUint8(byteArrayInputStream0);
                            if(Arrays.contains(this.offeredCompressionMethods, v1)) {
                                this.tlsClient.notifySelectedCompressionMethod(v1);
                                this.serverExtensions = TlsClientProtocol.readExtensions(byteArrayInputStream0);
                                if(this.serverExtensions != null) {
                                    Enumeration enumeration0 = this.serverExtensions.keys();
                                    while(enumeration0.hasMoreElements()) {
                                        Integer integer0 = (Integer)enumeration0.nextElement();
                                        if((integer0.equals(TlsClientProtocol.EXT_RenegotiationInfo)) || TlsUtils.getExtensionData(this.clientExtensions, integer0) != null) {
                                            continue;
                                        }
                                        throw new TlsFatalAlert(110);
                                    }
                                }
                                byte[] arr_b1 = TlsUtils.getExtensionData(this.serverExtensions, TlsClientProtocol.EXT_RenegotiationInfo);
                                if(arr_b1 != null) {
                                    this.secure_renegotiation = true;
                                    if(Arrays.constantTimeAreEqual(arr_b1, TlsClientProtocol.createRenegotiationInfo(TlsUtils.EMPTY_BYTES))) {
                                        goto label_33;
                                    }
                                    throw new TlsFatalAlert(40);
                                }
                            label_33:
                                this.tlsClient.notifySecureRenegotiation(this.secure_renegotiation);
                                Hashtable hashtable0 = this.clientExtensions;
                                Hashtable hashtable1 = this.serverExtensions;
                                if(this.resumedSession) {
                                    if(v == this.sessionParameters.getCipherSuite() && v1 == this.sessionParameters.getCompressionAlgorithm()) {
                                        hashtable0 = null;
                                        hashtable1 = this.sessionParameters.readServerExtensions();
                                        goto label_42;
                                    }
                                    throw new TlsFatalAlert(0x2F);
                                }
                            label_42:
                                this.securityParameters.cipherSuite = v;
                                this.securityParameters.compressionAlgorithm = v1;
                                if(hashtable1 != null) {
                                    boolean z1 = TlsExtensionsUtils.hasEncryptThenMACExtension(hashtable1);
                                    if((z1) && !TlsUtils.isBlockCipherSuite(v)) {
                                        throw new TlsFatalAlert(0x2F);
                                    }
                                    this.securityParameters.encryptThenMAC = z1;
                                    SecurityParameters securityParameters1 = this.securityParameters;
                                    securityParameters1.extendedMasterSecret = TlsExtensionsUtils.hasExtendedMasterSecretExtension(hashtable1);
                                    SecurityParameters securityParameters2 = this.securityParameters;
                                    securityParameters2.maxFragmentLength = this.processMaxFragmentLengthExtension(hashtable0, hashtable1, 0x2F);
                                    SecurityParameters securityParameters3 = this.securityParameters;
                                    securityParameters3.truncatedHMac = TlsExtensionsUtils.hasTruncatedHMacExtension(hashtable1);
                                    this.allowCertificateStatus = !this.resumedSession && (TlsUtils.hasExpectedEmptyExtensionData(hashtable1, TlsExtensionsUtils.EXT_status_request, 0x2F));
                                    if(!this.resumedSession && (TlsUtils.hasExpectedEmptyExtensionData(hashtable1, TlsProtocol.EXT_SessionTicket, 0x2F))) {
                                        z = true;
                                    }
                                    this.expectSessionTicket = z;
                                }
                                if(hashtable0 != null) {
                                    this.tlsClient.processServerExtensions(hashtable1);
                                }
                                SecurityParameters securityParameters4 = this.securityParameters;
                                securityParameters4.prfAlgorithm = TlsClientProtocol.getPRFAlgorithm(this.getContext(), this.securityParameters.getCipherSuite());
                                this.securityParameters.verifyDataLength = 12;
                                return;
                            }
                            throw new TlsFatalAlert(0x2F);
                        }
                        throw new TlsFatalAlert(0x2F);
                    }
                    throw new TlsFatalAlert(0x2F);
                }
                throw new TlsFatalAlert(0x2F);
            }
            throw new TlsFatalAlert(0x2F);
        }
        throw new TlsFatalAlert(0x2F);
    }

    protected void sendCertificateVerifyMessage(DigitallySigned digitallySigned0) throws IOException {
    }

    protected void sendClientHelloMessage() throws IOException {
    }

    protected void sendClientKeyExchangeMessage() throws IOException {
    }
}

