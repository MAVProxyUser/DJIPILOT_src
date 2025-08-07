package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Hashtable;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.util.PublicKeyFactory;

public class DTLSServerProtocol extends DTLSProtocol {
    public static class ServerHandshakeState {
        boolean allowCertificateStatus;
        CertificateRequest certificateRequest;
        Certificate clientCertificate;
        short clientCertificateType;
        Hashtable clientExtensions;
        boolean expectSessionTicket;
        TlsKeyExchange keyExchange;
        int[] offeredCipherSuites;
        short[] offeredCompressionMethods;
        boolean resumedSession;
        boolean secure_renegotiation;
        TlsServer server;
        TlsServerContextImpl serverContext;
        TlsCredentials serverCredentials;
        Hashtable serverExtensions;
        SessionParameters sessionParameters;
        Builder sessionParametersBuilder;
        TlsSession tlsSession;

    }

    protected boolean verifyRequests;

    public DTLSServerProtocol(SecureRandom secureRandom0) {
    }

    protected void abortServerHandshake(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, DTLSRecordLayer dTLSRecordLayer0, short v) {
    }

    public DTLSTransport accept(TlsServer tlsServer0, DatagramTransport datagramTransport0) throws IOException {
    }

    protected boolean expectCertificateVerifyMessage(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0) {
    }

    protected byte[] generateCertificateRequest(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, CertificateRequest certificateRequest0) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        certificateRequest0.encode(byteArrayOutputStream0);
        return byteArrayOutputStream0.toByteArray();
    }

    protected byte[] generateCertificateStatus(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, CertificateStatus certificateStatus0) throws IOException {
    }

    protected byte[] generateNewSessionTicket(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, NewSessionTicket newSessionTicket0) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        newSessionTicket0.encode(byteArrayOutputStream0);
        return byteArrayOutputStream0.toByteArray();
    }

    protected byte[] generateServerHello(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0) throws IOException {
    }

    public boolean getVerifyRequests() {
    }

    protected void invalidateSession(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0) {
    }

    protected void notifyClientCertificate(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, Certificate certificate0) throws IOException {
    }

    protected void processCertificateVerify(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, byte[] arr_b, TlsHandshakeHash tlsHandshakeHash0) throws IOException {
        byte[] arr_b1;
        if(dTLSServerProtocol$ServerHandshakeState0.certificateRequest != null) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            TlsServerContextImpl tlsServerContextImpl0 = dTLSServerProtocol$ServerHandshakeState0.serverContext;
            DigitallySigned digitallySigned0 = DigitallySigned.parse(tlsServerContextImpl0, byteArrayInputStream0);
            TlsProtocol.assertEmpty(byteArrayInputStream0);
            try {
                SignatureAndHashAlgorithm signatureAndHashAlgorithm0 = digitallySigned0.getAlgorithm();
                if(TlsUtils.isTLSv12(tlsServerContextImpl0)) {
                    TlsUtils.verifySupportedSignatureAlgorithm(dTLSServerProtocol$ServerHandshakeState0.certificateRequest.getSupportedSignatureAlgorithms(), signatureAndHashAlgorithm0);
                    arr_b1 = tlsHandshakeHash0.getFinalHash(signatureAndHashAlgorithm0.getHash());
                }
                else {
                    arr_b1 = tlsServerContextImpl0.getSecurityParameters().getSessionHash();
                }
                AsymmetricKeyParameter asymmetricKeyParameter0 = PublicKeyFactory.createKey(dTLSServerProtocol$ServerHandshakeState0.clientCertificate.getCertificateAt(0).getSubjectPublicKeyInfo());
                TlsSigner tlsSigner0 = TlsUtils.createTlsSigner(dTLSServerProtocol$ServerHandshakeState0.clientCertificateType);
                tlsSigner0.init(tlsServerContextImpl0);
                if(tlsSigner0.verifyRawSignature(signatureAndHashAlgorithm0, digitallySigned0.getSignature(), asymmetricKeyParameter0, arr_b1)) {
                    return;
                }
                throw new TlsFatalAlert(51);
            }
            catch(TlsFatalAlert tlsFatalAlert0) {
                throw tlsFatalAlert0;
            }
            catch(Exception exception0) {
                throw new TlsFatalAlert(51, exception0);
            }
        }
        throw new IllegalStateException();
    }

    protected void processClientCertificate(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processClientHello(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processClientKeyExchange(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processClientSupplementalData(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected DTLSTransport serverHandshake(ServerHandshakeState dTLSServerProtocol$ServerHandshakeState0, DTLSRecordLayer dTLSRecordLayer0) throws IOException {
    }

    public void setVerifyRequests(boolean z) {
        this.verifyRequests = z;
    }
}

