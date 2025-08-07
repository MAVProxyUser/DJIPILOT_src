package org.bouncycastle.crypto.tls;

import java.io.IOException;

class DTLSRecordLayer implements DatagramTransport {
    private static final int MAX_FRAGMENT_LENGTH;
    private static final int RECORD_HEADER_LENGTH;
    private static final long RETRANSMIT_TIMEOUT;
    private static final long TCP_MSL;
    private volatile boolean closed;
    private final TlsContext context;
    private DTLSEpoch currentEpoch;
    private volatile boolean failed;
    private volatile boolean inHandshake;
    private final TlsPeer peer;
    private DTLSEpoch pendingEpoch;
    private volatile int plaintextLimit;
    private DTLSEpoch readEpoch;
    private volatile ProtocolVersion readVersion;
    private final ByteQueue recordQueue;
    private DTLSHandshakeRetransmit retransmit;
    private DTLSEpoch retransmitEpoch;
    private long retransmitExpiry;
    private final DatagramTransport transport;
    private DTLSEpoch writeEpoch;
    private volatile ProtocolVersion writeVersion;

    DTLSRecordLayer(DatagramTransport datagramTransport0, TlsContext tlsContext0, TlsPeer tlsPeer0, short v) {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public void close() throws IOException {
    }

    private void closeTransport() {
        if(!this.closed) {
            try {
                if(!this.failed) {
                    this.warn(0, null);
                }
                this.transport.close();
            }
            catch(Exception unused_ex) {
            }
            this.closed = true;
        }
    }

    void fail(short v) {
    }

    void failed() {
    }

    private static long getMacSequenceNumber(int v, long v1) {
        return (((long)v) & 0xFFFFFFFFL) << 0x30 | v1;
    }

    ProtocolVersion getReadVersion() {
        return this.readVersion;
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int getReceiveLimit() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int getSendLimit() throws IOException {
    }

    void handshakeSuccessful(DTLSHandshakeRetransmit dTLSHandshakeRetransmit0) {
    }

    void initPendingEpoch(TlsCipher tlsCipher0) {
    }

    private void raiseAlert(short v, short v1, String s, Throwable throwable0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int receive(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    private int receiveRecord(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    void resetWriteEpoch() {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public void send(byte[] arr_b, int v, int v1) throws IOException {
    }

    private void sendRecord(short v, byte[] arr_b, int v1, int v2) throws IOException {
        if(this.writeVersion == null) {
            return;
        }
        if(v2 <= this.plaintextLimit) {
            if(v2 < 1 && v != 23) {
                throw new TlsFatalAlert(80);
            }
            int v3 = this.writeEpoch.getEpoch();
            long v4 = this.writeEpoch.allocateSequenceNumber();
            byte[] arr_b1 = this.writeEpoch.getCipher().encodePlaintext(DTLSRecordLayer.getMacSequenceNumber(v3, v4), v, arr_b, v1, v2);
            byte[] arr_b2 = new byte[arr_b1.length + 13];
            TlsUtils.writeUint8(v, arr_b2, ((short)0));
            TlsUtils.writeVersion(this.writeVersion, arr_b2, 1);
            TlsUtils.writeUint16(v3, arr_b2, 3);
            TlsUtils.writeUint48(v4, arr_b2, 5);
            TlsUtils.writeUint16(arr_b1.length, arr_b2, 11);
            System.arraycopy(arr_b1, 0, arr_b2, 13, arr_b1.length);
            this.transport.send(arr_b2, 0, arr_b2.length);
            return;
        }
        throw new TlsFatalAlert(80);
    }

    void setPlaintextLimit(int v) {
        this.plaintextLimit = v;
    }

    void setReadVersion(ProtocolVersion protocolVersion0) {
    }

    void setWriteVersion(ProtocolVersion protocolVersion0) {
    }

    void warn(short v, String s) throws IOException {
    }
}

