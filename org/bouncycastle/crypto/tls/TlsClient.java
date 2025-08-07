package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public interface TlsClient extends TlsPeer {
    TlsAuthentication getAuthentication() throws IOException;

    int[] getCipherSuites();

    Hashtable getClientExtensions() throws IOException;

    ProtocolVersion getClientHelloRecordLayerVersion();

    Vector getClientSupplementalData() throws IOException;

    ProtocolVersion getClientVersion();

    short[] getCompressionMethods();

    TlsKeyExchange getKeyExchange() throws IOException;

    TlsSession getSessionToResume();

    void init(TlsClientContext arg1);

    boolean isFallback();

    void notifyNewSessionTicket(NewSessionTicket arg1) throws IOException;

    void notifySelectedCipherSuite(int arg1);

    void notifySelectedCompressionMethod(short arg1);

    void notifyServerVersion(ProtocolVersion arg1) throws IOException;

    void notifySessionID(byte[] arg1);

    void processServerExtensions(Hashtable arg1) throws IOException;

    void processServerSupplementalData(Vector arg1) throws IOException;
}

