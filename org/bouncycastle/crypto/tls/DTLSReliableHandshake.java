package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

class DTLSReliableHandshake {
    static class Message {
        private final byte[] body;
        private final int message_seq;
        private final short msg_type;

        private Message(int v, short v1, byte[] arr_b) {
        }

        Message(int v, short v1, byte[] arr_b, org.bouncycastle.crypto.tls.DTLSReliableHandshake.1 dTLSReliableHandshake$10) {
            this(v, v1, arr_b);
        }

        public byte[] getBody() {
        }

        public int getSeq() {
            return this.message_seq;
        }

        public short getType() {
        }
    }

    static class RecordLayerBuffer extends ByteArrayOutputStream {
        RecordLayerBuffer(int v) {
        }

        void sendToRecordLayer(DTLSRecordLayer dTLSRecordLayer0) throws IOException {
        }
    }

    private static final int MAX_RECEIVE_AHEAD;
    private Hashtable currentInboundFlight;
    private TlsHandshakeHash handshakeHash;
    private int message_seq;
    private int next_receive_seq;
    private Vector outboundFlight;
    private Hashtable previousInboundFlight;
    private DTLSRecordLayer recordLayer;
    private boolean sending;

    DTLSReliableHandshake(TlsContext tlsContext0, DTLSRecordLayer dTLSRecordLayer0) {
        this.currentInboundFlight = new Hashtable();
        this.previousInboundFlight = null;
        this.outboundFlight = new Vector();
        this.sending = true;
        this.message_seq = 0;
        this.next_receive_seq = 0;
        this.recordLayer = dTLSRecordLayer0;
        this.handshakeHash = new DeferredHash();
        this.handshakeHash.init(tlsContext0);
    }

    static int access$100(DTLSReliableHandshake dTLSReliableHandshake0) {
    }

    static Hashtable access$200(DTLSReliableHandshake dTLSReliableHandshake0) {
    }

    static boolean access$300(Hashtable hashtable0) {
    }

    static void access$400(DTLSReliableHandshake dTLSReliableHandshake0) throws IOException {
    }

    static void access$500(Hashtable hashtable0) {
    }

    private static boolean checkAll(Hashtable hashtable0) {
    }

    private void checkInboundFlight() {
    }

    void finish() {

        class org.bouncycastle.crypto.tls.DTLSReliableHandshake.1 implements DTLSHandshakeRetransmit {
            org.bouncycastle.crypto.tls.DTLSReliableHandshake.1(DTLSReliableHandshake dTLSReliableHandshake0) {
            }

            @Override  // org.bouncycastle.crypto.tls.DTLSHandshakeRetransmit
            public void receivedHandshakeRecord(int v, byte[] arr_b, int v1, int v2) throws IOException {
            }
        }

    }

    TlsHandshakeHash getHandshakeHash() {
    }

    void notifyHelloComplete() {
        this.handshakeHash = this.handshakeHash.notifyPRFDetermined();
    }

    private void prepareInboundFlight() {
    }

    TlsHandshakeHash prepareToFinish() {
    }

    Message receiveMessage() throws IOException {
    }

    byte[] receiveMessageBody(short v) throws IOException {
    }

    private void resendOutboundFlight() throws IOException {
        this.recordLayer.resetWriteEpoch();
        for(int v = 0; v < this.outboundFlight.size(); ++v) {
            this.writeMessage(((Message)this.outboundFlight.elementAt(v)));
        }
    }

    private static void resetAll(Hashtable hashtable0) {
        Enumeration enumeration0 = hashtable0.elements();
        while(enumeration0.hasMoreElements()) {
            ((DTLSReassembler)enumeration0.nextElement()).reset();
        }
    }

    void resetHandshakeMessagesDigest() {
    }

    void sendMessage(short v, byte[] arr_b) throws IOException {
    }

    private Message updateHandshakeMessagesDigest(Message dTLSReliableHandshake$Message0) throws IOException {
    }

    private void writeHandshakeFragment(Message dTLSReliableHandshake$Message0, int v, int v1) throws IOException {
    }

    private void writeMessage(Message dTLSReliableHandshake$Message0) throws IOException {
    }
}

