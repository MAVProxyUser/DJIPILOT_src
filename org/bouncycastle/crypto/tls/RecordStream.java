package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.util.io.SimpleOutputStream;

class RecordStream {
    private static int DEFAULT_PLAINTEXT_LIMIT;
    static final int TLS_HEADER_LENGTH_OFFSET;
    static final int TLS_HEADER_SIZE;
    static final int TLS_HEADER_TYPE_OFFSET;
    static final int TLS_HEADER_VERSION_OFFSET;
    private ByteArrayOutputStream buffer;
    private int ciphertextLimit;
    private int compressedLimit;
    private TlsProtocol handler;
    private TlsHandshakeHash handshakeHash;
    private SimpleOutputStream handshakeHashUpdater;
    private InputStream input;
    private OutputStream output;
    private TlsCipher pendingCipher;
    private TlsCompression pendingCompression;
    private int plaintextLimit;
    private TlsCipher readCipher;
    private TlsCompression readCompression;
    private long readSeqNo;
    private ProtocolVersion readVersion;
    private boolean restrictReadVersion;
    private TlsCipher writeCipher;
    private TlsCompression writeCompression;
    private long writeSeqNo;
    private ProtocolVersion writeVersion;

    static {
    }

    RecordStream(TlsProtocol tlsProtocol0, InputStream inputStream0, OutputStream outputStream0) {
    }

    static TlsHandshakeHash access$000(RecordStream recordStream0) {
    }

    private static void checkLength(int v, int v1, short v2) throws IOException {
        if(v <= v1) {
            return;
        }
        throw new TlsFatalAlert(v2);
    }

    void checkRecordHeader(byte[] arr_b) throws IOException {
    }

    private static void checkType(short v, short v1) throws IOException {
    }

    byte[] decodeAndVerify(short v, InputStream inputStream0, int v1) throws IOException {
    }

    void finaliseHandshake() throws IOException {
        if(this.readCompression == this.pendingCompression && this.writeCompression == this.pendingCompression && (this.readCipher == this.pendingCipher && this.writeCipher == this.pendingCipher)) {
            this.pendingCompression = null;
            this.pendingCipher = null;
            return;
        }
        throw new TlsFatalAlert(40);
    }

    void flush() throws IOException {
    }

    private byte[] getBufferContents() {
    }

    TlsHandshakeHash getHandshakeHash() {
    }

    OutputStream getHandshakeHashUpdater() {
    }

    int getPlaintextLimit() {
    }

    ProtocolVersion getReadVersion() {
    }

    void init(TlsContext tlsContext0) {
    }

    void notifyHelloComplete() {
    }

    TlsHandshakeHash prepareToFinish() {
    }

    boolean readRecord() throws IOException {
    }

    void receivedReadCipherSpec() throws IOException {
    }

    void safeClose() {
    }

    void sentWriteCipherSpec() throws IOException {
        TlsCompression tlsCompression0 = this.pendingCompression;
        if(tlsCompression0 != null) {
            TlsCipher tlsCipher0 = this.pendingCipher;
            if(tlsCipher0 != null) {
                this.writeCompression = tlsCompression0;
                this.writeCipher = tlsCipher0;
                this.writeSeqNo = 0L;
                return;
            }
        }
        throw new TlsFatalAlert(40);
    }

    void setPendingConnectionState(TlsCompression tlsCompression0, TlsCipher tlsCipher0) {
    }

    void setPlaintextLimit(int v) {
    }

    void setReadVersion(ProtocolVersion protocolVersion0) {
        this.readVersion = protocolVersion0;
    }

    void setRestrictReadVersion(boolean z) {
    }

    void setWriteVersion(ProtocolVersion protocolVersion0) {
    }

    void writeRecord(short v, byte[] arr_b, int v1, int v2) throws IOException {
    }

    class org.bouncycastle.crypto.tls.RecordStream.1 extends SimpleOutputStream {
        org.bouncycastle.crypto.tls.RecordStream.1(RecordStream recordStream0) {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

}

