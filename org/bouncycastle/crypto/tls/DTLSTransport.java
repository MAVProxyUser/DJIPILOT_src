package org.bouncycastle.crypto.tls;

import java.io.IOException;

public class DTLSTransport implements DatagramTransport {
    private final DTLSRecordLayer recordLayer;

    DTLSTransport(DTLSRecordLayer dTLSRecordLayer0) {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public void close() throws IOException {
        this.recordLayer.close();
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int getReceiveLimit() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int getSendLimit() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int receive(byte[] arr_b, int v, int v1, int v2) throws IOException {
        try {
            return this.recordLayer.receive(arr_b, v, v1, v2);
        }
        catch(TlsFatalAlert tlsFatalAlert0) {
            this.recordLayer.fail(tlsFatalAlert0.getAlertDescription());
            throw tlsFatalAlert0;
        }
        catch(IOException iOException0) {
            this.recordLayer.fail(80);
            throw iOException0;
        }
        catch(RuntimeException runtimeException0) {
            this.recordLayer.fail(80);
            throw new TlsFatalAlert(80, runtimeException0);
        }
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public void send(byte[] arr_b, int v, int v1) throws IOException {
        try {
            this.recordLayer.send(arr_b, v, v1);
            return;
        }
        catch(TlsFatalAlert tlsFatalAlert0) {
            this.recordLayer.fail(tlsFatalAlert0.getAlertDescription());
            throw tlsFatalAlert0;
        }
        catch(IOException iOException0) {
            this.recordLayer.fail(80);
            throw iOException0;
        }
        catch(RuntimeException runtimeException0) {
            this.recordLayer.fail(80);
            throw new TlsFatalAlert(80, runtimeException0);
        }
    }
}

