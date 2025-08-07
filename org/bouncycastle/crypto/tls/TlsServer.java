package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public interface TlsServer extends TlsPeer {
    CertificateRequest getCertificateRequest() throws IOException;

    CertificateStatus getCertificateStatus() throws IOException;

    TlsCredentials getCredentials() throws IOException;

    TlsKeyExchange getKeyExchange() throws IOException;

    NewSessionTicket getNewSessionTicket() throws IOException;

    int getSelectedCipherSuite() throws IOException;

    short getSelectedCompressionMethod() throws IOException;

    Hashtable getServerExtensions() throws IOException;

    Vector getServerSupplementalData() throws IOException;

    ProtocolVersion getServerVersion() throws IOException;

    void init(TlsServerContext arg1);

    void notifyClientCertificate(Certificate arg1) throws IOException;

    void notifyClientVersion(ProtocolVersion arg1) throws IOException;

    void notifyFallback(boolean arg1) throws IOException;

    void notifyOfferedCipherSuites(int[] arg1) throws IOException;

    void notifyOfferedCompressionMethods(short[] arg1) throws IOException;

    void processClientExtensions(Hashtable arg1) throws IOException;

    void processClientSupplementalData(Vector arg1) throws IOException;
}

