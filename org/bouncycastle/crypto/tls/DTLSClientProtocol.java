package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.util.Arrays;

public class DTLSClientProtocol extends DTLSProtocol {
    public static class ClientHandshakeState {
        boolean allowCertificateStatus;
        TlsAuthentication authentication;
        CertificateRequest certificateRequest;
        CertificateStatus certificateStatus;
        TlsClient client;
        TlsClientContextImpl clientContext;
        TlsCredentials clientCredentials;
        Hashtable clientExtensions;
        boolean expectSessionTicket;
        TlsKeyExchange keyExchange;
        int[] offeredCipherSuites;
        short[] offeredCompressionMethods;
        boolean resumedSession;
        boolean secure_renegotiation;
        byte[] selectedSessionID;
        Hashtable serverExtensions;
        SessionParameters sessionParameters;
        Builder sessionParametersBuilder;
        TlsSession tlsSession;

    }

    public DTLSClientProtocol(SecureRandom secureRandom0) {
    }

    protected void abortClientHandshake(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, DTLSRecordLayer dTLSRecordLayer0, short v) {
    }

    protected DTLSTransport clientHandshake(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, DTLSRecordLayer dTLSRecordLayer0) throws IOException {
        Message dTLSReliableHandshake$Message2;
        Certificate certificate0;
        Message dTLSReliableHandshake$Message0;
        SecurityParameters securityParameters0 = dTLSClientProtocol$ClientHandshakeState0.clientContext.getSecurityParameters();
        DTLSReliableHandshake dTLSReliableHandshake0 = new DTLSReliableHandshake(dTLSClientProtocol$ClientHandshakeState0.clientContext, dTLSRecordLayer0);
        byte[] arr_b = this.generateClientHello(dTLSClientProtocol$ClientHandshakeState0, dTLSClientProtocol$ClientHandshakeState0.client);
        dTLSRecordLayer0.setWriteVersion(ProtocolVersion.DTLSv10);
        dTLSReliableHandshake0.sendMessage(1, arr_b);
        while(true) {
        label_5:
            dTLSReliableHandshake$Message0 = dTLSReliableHandshake0.receiveMessage();
            if(dTLSReliableHandshake$Message0.getType() != 3) {
                break;
            }
            if(dTLSRecordLayer0.getReadVersion().isEqualOrEarlierVersionOf(dTLSClientProtocol$ClientHandshakeState0.clientContext.getClientVersion())) {
                dTLSRecordLayer0.setReadVersion(null);
                dTLSReliableHandshake0.resetHandshakeMessagesDigest();
                dTLSReliableHandshake0.sendMessage(1, DTLSClientProtocol.patchClientHelloWithCookie(arr_b, this.processHelloVerifyRequest(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message0.getBody())));
                goto label_5;
            }
            throw new TlsFatalAlert(0x2F);
        }
        if(dTLSReliableHandshake$Message0.getType() == 2) {
            ProtocolVersion protocolVersion0 = dTLSRecordLayer0.getReadVersion();
            this.reportServerVersion(dTLSClientProtocol$ClientHandshakeState0, protocolVersion0);
            dTLSRecordLayer0.setWriteVersion(protocolVersion0);
            this.processServerHello(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message0.getBody());
            dTLSReliableHandshake0.notifyHelloComplete();
            DTLSClientProtocol.applyMaxFragmentLengthExtension(dTLSRecordLayer0, securityParameters0.maxFragmentLength);
            if(dTLSClientProtocol$ClientHandshakeState0.resumedSession) {
                securityParameters0.masterSecret = Arrays.clone(dTLSClientProtocol$ClientHandshakeState0.sessionParameters.getMasterSecret());
                dTLSRecordLayer0.initPendingEpoch(dTLSClientProtocol$ClientHandshakeState0.client.getCipher());
                byte[] arr_b1 = TlsUtils.calculateVerifyData(dTLSClientProtocol$ClientHandshakeState0.clientContext, "server finished", TlsProtocol.getCurrentPRFHash(dTLSClientProtocol$ClientHandshakeState0.clientContext, dTLSReliableHandshake0.getHandshakeHash(), null));
                this.processFinished(dTLSReliableHandshake0.receiveMessageBody(20), arr_b1);
                dTLSReliableHandshake0.sendMessage(20, TlsUtils.calculateVerifyData(dTLSClientProtocol$ClientHandshakeState0.clientContext, "client finished", TlsProtocol.getCurrentPRFHash(dTLSClientProtocol$ClientHandshakeState0.clientContext, dTLSReliableHandshake0.getHandshakeHash(), null)));
                dTLSReliableHandshake0.finish();
                dTLSClientProtocol$ClientHandshakeState0.clientContext.setResumableSession(dTLSClientProtocol$ClientHandshakeState0.tlsSession);
                dTLSClientProtocol$ClientHandshakeState0.client.notifyHandshakeComplete();
                return new DTLSTransport(dTLSRecordLayer0);
            }
            this.invalidateSession(dTLSClientProtocol$ClientHandshakeState0);
            if(dTLSClientProtocol$ClientHandshakeState0.selectedSessionID.length > 0) {
                dTLSClientProtocol$ClientHandshakeState0.tlsSession = new TlsSessionImpl(dTLSClientProtocol$ClientHandshakeState0.selectedSessionID, null);
            }
            Message dTLSReliableHandshake$Message1 = dTLSReliableHandshake0.receiveMessage();
            if(dTLSReliableHandshake$Message1.getType() == 23) {
                this.processServerSupplementalData(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message1.getBody());
                dTLSReliableHandshake$Message1 = dTLSReliableHandshake0.receiveMessage();
            }
            else {
                dTLSClientProtocol$ClientHandshakeState0.client.processServerSupplementalData(null);
            }
            dTLSClientProtocol$ClientHandshakeState0.keyExchange = dTLSClientProtocol$ClientHandshakeState0.client.getKeyExchange();
            dTLSClientProtocol$ClientHandshakeState0.keyExchange.init(dTLSClientProtocol$ClientHandshakeState0.clientContext);
            if(dTLSReliableHandshake$Message1.getType() == 11) {
                certificate0 = this.processServerCertificate(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message1.getBody());
                dTLSReliableHandshake$Message2 = dTLSReliableHandshake0.receiveMessage();
            }
            else {
                dTLSClientProtocol$ClientHandshakeState0.keyExchange.skipServerCredentials();
                dTLSReliableHandshake$Message2 = dTLSReliableHandshake$Message1;
                certificate0 = null;
            }
            if(certificate0 == null || (certificate0.isEmpty())) {
                dTLSClientProtocol$ClientHandshakeState0.allowCertificateStatus = false;
            }
            if(dTLSReliableHandshake$Message2.getType() == 22) {
                this.processCertificateStatus(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message2.getBody());
                dTLSReliableHandshake$Message2 = dTLSReliableHandshake0.receiveMessage();
            }
            if(dTLSReliableHandshake$Message2.getType() == 12) {
                this.processServerKeyExchange(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message2.getBody());
                dTLSReliableHandshake$Message2 = dTLSReliableHandshake0.receiveMessage();
            }
            else {
                dTLSClientProtocol$ClientHandshakeState0.keyExchange.skipServerKeyExchange();
            }
            if(dTLSReliableHandshake$Message2.getType() == 13) {
                this.processCertificateRequest(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message2.getBody());
                TlsUtils.trackHashAlgorithms(dTLSReliableHandshake0.getHandshakeHash(), dTLSClientProtocol$ClientHandshakeState0.certificateRequest.getSupportedSignatureAlgorithms());
                dTLSReliableHandshake$Message2 = dTLSReliableHandshake0.receiveMessage();
            }
            if(dTLSReliableHandshake$Message2.getType() == 14) {
                if(dTLSReliableHandshake$Message2.getBody().length == 0) {
                    dTLSReliableHandshake0.getHandshakeHash().sealHashAlgorithms();
                    Vector vector0 = dTLSClientProtocol$ClientHandshakeState0.client.getClientSupplementalData();
                    if(vector0 != null) {
                        dTLSReliableHandshake0.sendMessage(23, DTLSClientProtocol.generateSupplementalData(vector0));
                    }
                    if(dTLSClientProtocol$ClientHandshakeState0.certificateRequest != null) {
                        dTLSClientProtocol$ClientHandshakeState0.clientCredentials = dTLSClientProtocol$ClientHandshakeState0.authentication.getClientCredentials(dTLSClientProtocol$ClientHandshakeState0.certificateRequest);
                        Certificate certificate1 = dTLSClientProtocol$ClientHandshakeState0.clientCredentials == null ? null : dTLSClientProtocol$ClientHandshakeState0.clientCredentials.getCertificate();
                        if(certificate1 == null) {
                            certificate1 = Certificate.EMPTY_CHAIN;
                        }
                        dTLSReliableHandshake0.sendMessage(11, DTLSClientProtocol.generateCertificate(certificate1));
                    }
                    if(dTLSClientProtocol$ClientHandshakeState0.clientCredentials == null) {
                        dTLSClientProtocol$ClientHandshakeState0.keyExchange.skipClientCredentials();
                    }
                    else {
                        dTLSClientProtocol$ClientHandshakeState0.keyExchange.processClientCredentials(dTLSClientProtocol$ClientHandshakeState0.clientCredentials);
                    }
                    dTLSReliableHandshake0.sendMessage(16, this.generateClientKeyExchange(dTLSClientProtocol$ClientHandshakeState0));
                    TlsHandshakeHash tlsHandshakeHash0 = dTLSReliableHandshake0.prepareToFinish();
                    securityParameters0.sessionHash = TlsProtocol.getCurrentPRFHash(dTLSClientProtocol$ClientHandshakeState0.clientContext, tlsHandshakeHash0, null);
                    TlsProtocol.establishMasterSecret(dTLSClientProtocol$ClientHandshakeState0.clientContext, dTLSClientProtocol$ClientHandshakeState0.keyExchange);
                    dTLSRecordLayer0.initPendingEpoch(dTLSClientProtocol$ClientHandshakeState0.client.getCipher());
                    if(dTLSClientProtocol$ClientHandshakeState0.clientCredentials != null && ((dTLSClientProtocol$ClientHandshakeState0.clientCredentials instanceof TlsSignerCredentials))) {
                        TlsSignerCredentials tlsSignerCredentials0 = (TlsSignerCredentials)dTLSClientProtocol$ClientHandshakeState0.clientCredentials;
                        SignatureAndHashAlgorithm signatureAndHashAlgorithm0 = TlsUtils.getSignatureAndHashAlgorithm(dTLSClientProtocol$ClientHandshakeState0.clientContext, tlsSignerCredentials0);
                        dTLSReliableHandshake0.sendMessage(15, this.generateCertificateVerify(dTLSClientProtocol$ClientHandshakeState0, new DigitallySigned(signatureAndHashAlgorithm0, tlsSignerCredentials0.generateCertificateSignature((signatureAndHashAlgorithm0 == null ? securityParameters0.getSessionHash() : tlsHandshakeHash0.getFinalHash(signatureAndHashAlgorithm0.getHash()))))));
                    }
                    dTLSReliableHandshake0.sendMessage(20, TlsUtils.calculateVerifyData(dTLSClientProtocol$ClientHandshakeState0.clientContext, "client finished", TlsProtocol.getCurrentPRFHash(dTLSClientProtocol$ClientHandshakeState0.clientContext, dTLSReliableHandshake0.getHandshakeHash(), null)));
                    if(dTLSClientProtocol$ClientHandshakeState0.expectSessionTicket) {
                        Message dTLSReliableHandshake$Message3 = dTLSReliableHandshake0.receiveMessage();
                        if(dTLSReliableHandshake$Message3.getType() == 4) {
                            this.processNewSessionTicket(dTLSClientProtocol$ClientHandshakeState0, dTLSReliableHandshake$Message3.getBody());
                            goto label_94;
                        }
                        throw new TlsFatalAlert(10);
                    }
                label_94:
                    byte[] arr_b2 = TlsUtils.calculateVerifyData(dTLSClientProtocol$ClientHandshakeState0.clientContext, "server finished", TlsProtocol.getCurrentPRFHash(dTLSClientProtocol$ClientHandshakeState0.clientContext, dTLSReliableHandshake0.getHandshakeHash(), null));
                    this.processFinished(dTLSReliableHandshake0.receiveMessageBody(20), arr_b2);
                    dTLSReliableHandshake0.finish();
                    if(dTLSClientProtocol$ClientHandshakeState0.tlsSession != null) {
                        dTLSClientProtocol$ClientHandshakeState0.sessionParameters = new Builder().setCipherSuite(securityParameters0.getCipherSuite()).setCompressionAlgorithm(securityParameters0.getCompressionAlgorithm()).setMasterSecret(securityParameters0.getMasterSecret()).setPeerCertificate(certificate0).setPSKIdentity(securityParameters0.getPSKIdentity()).setSRPIdentity(securityParameters0.getSRPIdentity()).setServerExtensions(dTLSClientProtocol$ClientHandshakeState0.serverExtensions).build();
                        dTLSClientProtocol$ClientHandshakeState0.tlsSession = TlsUtils.importSession(dTLSClientProtocol$ClientHandshakeState0.tlsSession.getSessionID(), dTLSClientProtocol$ClientHandshakeState0.sessionParameters);
                        dTLSClientProtocol$ClientHandshakeState0.clientContext.setResumableSession(dTLSClientProtocol$ClientHandshakeState0.tlsSession);
                    }
                    dTLSClientProtocol$ClientHandshakeState0.client.notifyHandshakeComplete();
                    return new DTLSTransport(dTLSRecordLayer0);
                }
                throw new TlsFatalAlert(50);
            }
            throw new TlsFatalAlert(10);
        }
        throw new TlsFatalAlert(10);
    }

    public DTLSTransport connect(TlsClient tlsClient0, DatagramTransport datagramTransport0) throws IOException {
    }

    protected byte[] generateCertificateVerify(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, DigitallySigned digitallySigned0) throws IOException {
    }

    protected byte[] generateClientHello(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, TlsClient tlsClient0) throws IOException {
    }

    protected byte[] generateClientKeyExchange(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0) throws IOException {
    }

    protected void invalidateSession(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0) {
    }

    protected static byte[] patchClientHelloWithCookie(byte[] arr_b, byte[] arr_b1) throws IOException {
    }

    protected void processCertificateRequest(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processCertificateStatus(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected byte[] processHelloVerifyRequest(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processNewSessionTicket(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected Certificate processServerCertificate(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
        Certificate certificate0 = Certificate.parse(byteArrayInputStream0);
        TlsProtocol.assertEmpty(byteArrayInputStream0);
        dTLSClientProtocol$ClientHandshakeState0.keyExchange.processServerCertificate(certificate0);
        dTLSClientProtocol$ClientHandshakeState0.authentication = dTLSClientProtocol$ClientHandshakeState0.client.getAuthentication();
        dTLSClientProtocol$ClientHandshakeState0.authentication.notifyServerCertificate(certificate0);
        return certificate0;
    }

    protected void processServerHello(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processServerKeyExchange(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void processServerSupplementalData(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, byte[] arr_b) throws IOException {
    }

    protected void reportServerVersion(ClientHandshakeState dTLSClientProtocol$ClientHandshakeState0, ProtocolVersion protocolVersion0) throws IOException {
        TlsClientContextImpl tlsClientContextImpl0 = dTLSClientProtocol$ClientHandshakeState0.clientContext;
        ProtocolVersion protocolVersion1 = tlsClientContextImpl0.getServerVersion();
        if(protocolVersion1 == null) {
            tlsClientContextImpl0.setServerVersion(protocolVersion0);
            dTLSClientProtocol$ClientHandshakeState0.client.notifyServerVersion(protocolVersion0);
            return;
        }
        if(protocolVersion1.equals(protocolVersion0)) {
            return;
        }
        throw new TlsFatalAlert(0x2F);
    }
}

