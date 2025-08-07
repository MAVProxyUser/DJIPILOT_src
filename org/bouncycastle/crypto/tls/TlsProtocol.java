package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.crypto.prng.RandomGenerator;
import org.bouncycastle.util.Arrays;

public abstract class TlsProtocol {
    class HandshakeMessage extends ByteArrayOutputStream {
        HandshakeMessage(short v) throws IOException {
            this(tlsProtocol0, v, 60);
        }

        HandshakeMessage(TlsProtocol tlsProtocol0, short v, int v1) throws IOException {
        }

        void writeToRecordStream() throws IOException {
        }
    }

    protected static final short ADS_MODE_0_N;
    protected static final short ADS_MODE_0_N_FIRSTONLY;
    protected static final short ADS_MODE_1_Nsub1;
    protected static final short CS_CERTIFICATE_REQUEST;
    protected static final short CS_CERTIFICATE_STATUS;
    protected static final short CS_CERTIFICATE_VERIFY;
    protected static final short CS_CLIENT_CERTIFICATE;
    protected static final short CS_CLIENT_FINISHED;
    protected static final short CS_CLIENT_HELLO;
    protected static final short CS_CLIENT_KEY_EXCHANGE;
    protected static final short CS_CLIENT_SUPPLEMENTAL_DATA;
    protected static final short CS_END;
    protected static final short CS_SERVER_CERTIFICATE;
    protected static final short CS_SERVER_FINISHED;
    protected static final short CS_SERVER_HELLO;
    protected static final short CS_SERVER_HELLO_DONE;
    protected static final short CS_SERVER_KEY_EXCHANGE;
    protected static final short CS_SERVER_SESSION_TICKET;
    protected static final short CS_SERVER_SUPPLEMENTAL_DATA;
    protected static final short CS_START;
    protected static final Integer EXT_RenegotiationInfo;
    protected static final Integer EXT_SessionTicket;
    private static final String TLS_ERROR_MESSAGE;
    private ByteQueue alertQueue;
    protected boolean allowCertificateStatus;
    private volatile boolean appDataReady;
    private volatile boolean appDataSplitEnabled;
    private volatile int appDataSplitMode;
    private ByteQueue applicationDataQueue;
    protected boolean blocking;
    protected Hashtable clientExtensions;
    private volatile boolean closed;
    protected short connection_state;
    protected boolean expectSessionTicket;
    private byte[] expected_verify_data;
    private volatile boolean failedWithError;
    private ByteQueue handshakeQueue;
    protected ByteQueueInputStream inputBuffers;
    protected int[] offeredCipherSuites;
    protected short[] offeredCompressionMethods;
    protected ByteQueueOutputStream outputBuffer;
    protected Certificate peerCertificate;
    protected boolean receivedChangeCipherSpec;
    RecordStream recordStream;
    protected boolean resumedSession;
    protected SecureRandom secureRandom;
    protected boolean secure_renegotiation;
    protected SecurityParameters securityParameters;
    protected Hashtable serverExtensions;
    protected SessionParameters sessionParameters;
    private TlsInputStream tlsInputStream;
    private TlsOutputStream tlsOutputStream;
    protected TlsSession tlsSession;

    static {
    }

    public TlsProtocol(InputStream inputStream0, OutputStream outputStream0, SecureRandom secureRandom0) {
    }

    public TlsProtocol(SecureRandom secureRandom0) {
    }

    protected int applicationDataAvailable() {
    }

    protected void applyMaxFragmentLengthExtension() throws IOException {
    }

    protected static void assertEmpty(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    protected void blockForHandshake() throws IOException {
        if(this.blocking) {
            while(this.connection_state != 16) {
                if(!this.closed) {
                    this.safeReadRecord();
                    continue;
                }
                throw new TlsFatalAlert(80);
            }
        }
    }

    protected void checkReceivedChangeCipherSpec(boolean z) throws IOException {
        if(z == this.receivedChangeCipherSpec) {
            return;
        }
        throw new TlsFatalAlert(10);
    }

    protected void cleanupHandshake() {
        byte[] arr_b = this.expected_verify_data;
        if(arr_b != null) {
            Arrays.fill(arr_b, 0);
            this.expected_verify_data = null;
        }
        this.securityParameters.clear();
        this.peerCertificate = null;
        this.offeredCipherSuites = null;
        this.offeredCompressionMethods = null;
        this.clientExtensions = null;
        this.serverExtensions = null;
        this.resumedSession = false;
        this.receivedChangeCipherSpec = false;
        this.secure_renegotiation = false;
        this.allowCertificateStatus = false;
        this.expectSessionTicket = false;
    }

    public void close() throws IOException {
    }

    public void closeInput() throws IOException {
        if(!this.blocking) {
            if(this.closed) {
                return;
            }
            if(this.inputBuffers.available() <= 0) {
                if(!this.appDataReady) {
                    throw new TlsFatalAlert(40);
                }
                throw new TlsNoCloseNotifyException();
            }
            throw new EOFException();
        }
        throw new IllegalStateException("Cannot use closeInput() in blocking mode!");
    }

    protected void completeHandshake() throws IOException {
    }

    protected static byte[] createRandomBlock(boolean z, RandomGenerator randomGenerator0) {
    }

    protected static byte[] createRenegotiationInfo(byte[] arr_b) throws IOException {
    }

    protected byte[] createVerifyData(boolean z) {
    }

    protected static void establishMasterSecret(TlsContext tlsContext0, TlsKeyExchange tlsKeyExchange0) throws IOException {
    }

    protected void failWithError(short v, short v1, String s, Throwable throwable0) throws IOException {
    }

    protected void flush() throws IOException {
    }

    public int getAvailableInputBytes() {
    }

    public int getAvailableOutputBytes() {
    }

    protected abstract TlsContext getContext();

    abstract AbstractTlsContext getContextAdmin();

    protected static byte[] getCurrentPRFHash(TlsContext tlsContext0, TlsHandshakeHash tlsHandshakeHash0, byte[] arr_b) {
    }

    public InputStream getInputStream() {
    }

    public OutputStream getOutputStream() {
        if(this.blocking) {
            return this.tlsOutputStream;
        }
        throw new IllegalStateException("Cannot use OutputStream in non-blocking mode! Use offerOutput() instead.");
    }

    protected static int getPRFAlgorithm(TlsContext tlsContext0, int v) throws IOException {
    }

    protected abstract TlsPeer getPeer();

    protected void handleChangeCipherSpecMessage() throws IOException {
    }

    protected void handleClose(boolean z) throws IOException {
    }

    protected abstract void handleHandshakeMessage(short arg1, ByteArrayInputStream arg2) throws IOException;

    protected void handleWarningMessage(short v) throws IOException {
    }

    protected void invalidateSession() {
    }

    public boolean isClosed() {
    }

    public void offerInput(byte[] arr_b) throws IOException {
    }

    public void offerOutput(byte[] arr_b, int v, int v1) throws IOException {
    }

    private void processAlertQueue() throws IOException {
    }

    private void processApplicationDataQueue() {
    }

    private void processChangeCipherSpec(byte[] arr_b, int v, int v1) throws IOException {
    }

    protected void processFinishedMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    private void processHandshakeQueue(ByteQueue byteQueue0) throws IOException {
    }

    protected short processMaxFragmentLengthExtension(Hashtable hashtable0, Hashtable hashtable1, short v) throws IOException {
        short v1 = TlsExtensionsUtils.getMaxFragmentLengthExtension(hashtable1);
        if(v1 >= 0 && (!MaxFragmentLength.isValid(v1) || !this.resumedSession && v1 != TlsExtensionsUtils.getMaxFragmentLengthExtension(hashtable0))) {
            throw new TlsFatalAlert(v);
        }
        return v1;
    }

    protected void processRecord(short v, byte[] arr_b, int v1, int v2) throws IOException {
    }

    protected void raiseAlert(short v, short v1, String s, Throwable throwable0) throws IOException {
    }

    protected void raiseWarning(short v, String s) throws IOException {
        this.raiseAlert(1, v, s, null);
    }

    protected int readApplicationData(byte[] arr_b, int v, int v1) throws IOException {
        if(v1 < 1) {
            return 0;
        }
        while(this.applicationDataQueue.available() == 0) {
            if(this.closed) {
                if(!this.failedWithError) {
                    return -1;
                }
                throw new IOException("Internal TLS error, this could be an attack");
            }
            this.safeReadRecord();
        }
        int v2 = Math.min(v1, this.applicationDataQueue.available());
        this.applicationDataQueue.removeData(arr_b, v, v2, 0);
        return v2;
    }

    protected static Hashtable readExtensions(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    public int readInput(byte[] arr_b, int v, int v1) {
        if(!this.blocking) {
            try {
                return this.readApplicationData(arr_b, v, Math.min(v1, this.applicationDataAvailable()));
            }
            catch(IOException iOException0) {
                throw new RuntimeException(iOException0.toString());
            }
        }
        throw new IllegalStateException("Cannot use readInput() in blocking mode! Use getInputStream() instead.");
    }

    public int readOutput(byte[] arr_b, int v, int v1) {
    }

    protected static Vector readSupplementalDataMessage(ByteArrayInputStream byteArrayInputStream0) throws IOException {
    }

    protected void refuseRenegotiation() throws IOException {
        if(!TlsUtils.isSSL(this.getContext())) {
            this.raiseWarning(100, "Renegotiation not supported");
            return;
        }
        throw new TlsFatalAlert(40);
    }

    protected void safeCheckRecordHeader(byte[] arr_b) throws IOException {
        try {
            this.recordStream.checkRecordHeader(arr_b);
            return;
        }
        catch(TlsFatalAlert tlsFatalAlert0) {
            this.failWithError(2, tlsFatalAlert0.getAlertDescription(), "Failed to read record", tlsFatalAlert0);
            throw tlsFatalAlert0;
        }
        catch(IOException iOException0) {
            this.failWithError(2, 80, "Failed to read record", iOException0);
            throw iOException0;
        }
        catch(RuntimeException runtimeException0) {
            this.failWithError(2, 80, "Failed to read record", runtimeException0);
            throw runtimeException0;
        }
    }

    protected void safeReadRecord() throws IOException {
    }

    protected void safeWriteRecord(short v, byte[] arr_b, int v1, int v2) throws IOException {
    }

    protected void sendCertificateMessage(Certificate certificate0) throws IOException {
    }

    protected void sendChangeCipherSpecMessage() throws IOException {
    }

    protected void sendFinishedMessage() throws IOException {
    }

    protected void sendSupplementalDataMessage(Vector vector0) throws IOException {
    }

    protected void setAppDataSplitMode(int v) {
    }

    protected void writeData(byte[] arr_b, int v, int v1) throws IOException {
    }

    protected static void writeExtensions(OutputStream outputStream0, Hashtable hashtable0) throws IOException {
    }

    protected void writeHandshakeMessage(byte[] arr_b, int v, int v1) throws IOException {
    }

    protected static void writeSelectedExtensions(OutputStream outputStream0, Hashtable hashtable0, boolean z) throws IOException {
    }

    protected static void writeSupplementalData(OutputStream outputStream0, Vector vector0) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        for(int v = 0; v < vector0.size(); ++v) {
            SupplementalDataEntry supplementalDataEntry0 = (SupplementalDataEntry)vector0.elementAt(v);
            int v1 = supplementalDataEntry0.getDataType();
            TlsUtils.checkUint16(v1);
            TlsUtils.writeUint16(v1, byteArrayOutputStream0);
            TlsUtils.writeOpaque16(supplementalDataEntry0.getData(), byteArrayOutputStream0);
        }
        TlsUtils.writeOpaque24(byteArrayOutputStream0.toByteArray(), outputStream0);
    }
}

