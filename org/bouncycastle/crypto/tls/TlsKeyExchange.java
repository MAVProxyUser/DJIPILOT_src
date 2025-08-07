package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public interface TlsKeyExchange {
    void generateClientKeyExchange(OutputStream arg1) throws IOException;

    byte[] generatePremasterSecret() throws IOException;

    byte[] generateServerKeyExchange() throws IOException;

    void init(TlsContext arg1);

    void processClientCertificate(Certificate arg1) throws IOException;

    void processClientCredentials(TlsCredentials arg1) throws IOException;

    void processClientKeyExchange(InputStream arg1) throws IOException;

    void processServerCertificate(Certificate arg1) throws IOException;

    void processServerCredentials(TlsCredentials arg1) throws IOException;

    void processServerKeyExchange(InputStream arg1) throws IOException;

    boolean requiresServerKeyExchange();

    void skipClientCredentials() throws IOException;

    void skipServerCredentials() throws IOException;

    void skipServerKeyExchange() throws IOException;

    void validateCertificateRequest(CertificateRequest arg1) throws IOException;
}

