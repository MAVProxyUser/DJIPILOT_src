package okhttp3.internal.ws;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer.UnsafeCursor;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

final class WebSocketReader {
    public interface FrameCallback {
        void onReadClose(int arg1, String arg2);

        void onReadMessage(String arg1) throws IOException;

        void onReadMessage(ByteString arg1) throws IOException;

        void onReadPing(ByteString arg1);

        void onReadPong(ByteString arg1);
    }

    boolean closed;
    private final Buffer controlFrameBuffer;
    final FrameCallback frameCallback;
    long frameLength;
    final boolean isClient;
    boolean isControlFrame;
    boolean isFinalFrame;
    private final UnsafeCursor maskCursor;
    private final byte[] maskKey;
    private final Buffer messageFrameBuffer;
    int opcode;
    final BufferedSource source;

    WebSocketReader(boolean z, BufferedSource bufferedSource0, FrameCallback webSocketReader$FrameCallback0) {
        this.controlFrameBuffer = new Buffer();
        this.messageFrameBuffer = new Buffer();
        if(bufferedSource0 != null) {
            if(webSocketReader$FrameCallback0 != null) {
                this.isClient = z;
                this.source = bufferedSource0;
                this.frameCallback = webSocketReader$FrameCallback0;
                UnsafeCursor buffer$UnsafeCursor0 = null;
                this.maskKey = z ? null : new byte[4];
                if(!z) {
                    buffer$UnsafeCursor0 = new UnsafeCursor();
                }
                this.maskCursor = buffer$UnsafeCursor0;
                return;
            }
            throw new NullPointerException("frameCallback == null");
        }
        throw new NullPointerException("source == null");
    }

    void processNextFrame() throws IOException {
        this.readHeader();
        if(this.isControlFrame) {
            this.readControlFrame();
            return;
        }
        this.readMessageFrame();
    }

    private void readControlFrame() throws IOException {
    }

    private void readHeader() throws IOException {
        int v1;
        if(!this.closed) {
            long v = this.source.timeout().timeoutNanos();
            this.source.timeout().clearTimeout();
            try {
                v1 = this.source.readByte();
            }
            catch(Throwable throwable0) {
                this.source.timeout().timeout(v, TimeUnit.NANOSECONDS);
                throw throwable0;
            }
            this.source.timeout().timeout(v, TimeUnit.NANOSECONDS);
            this.opcode = v1 & 0xFF & 15;
            boolean z = true;
            this.isFinalFrame = (v1 & 0xFF & 0x80) != 0;
            this.isControlFrame = (v1 & 0xFF & 8) != 0;
            if((this.isControlFrame) && !this.isFinalFrame) {
                throw new ProtocolException("Control frames must be final.");
            }
            if((v1 & 0xFF & 0x40) == 0 && (v1 & 0xFF & 0x20) == 0 && (v1 & 0xFF & 16) == 0) {
                int v2 = this.source.readByte() & 0xFF;
                if((v2 & 0x80) == 0) {
                    z = false;
                }
                boolean z1 = this.isClient;
                if(z == z1) {
                    throw new ProtocolException((z1 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked."));
                }
                this.frameLength = (long)(v2 & 0x7F);
                long v3 = this.frameLength;
                if(v3 == 0x7EL) {
                    this.frameLength = ((long)this.source.readShort()) & 0xFFFFL;
                }
                else if(v3 == 0x7FL) {
                    this.frameLength = this.source.readLong();
                    if(this.frameLength >= 0L) {
                        goto label_31;
                    }
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            label_31:
                if((this.isControlFrame) && this.frameLength > 0x7DL) {
                    throw new ProtocolException("Control frame must be less than 125B.");
                }
                if(z) {
                    this.source.readFully(this.maskKey);
                }
                return;
            }
            throw new ProtocolException("Reserved flags are unsupported.");
        }
        throw new IOException("closed");
    }

    private void readMessage() throws IOException {
        while(!this.closed) {
            long v = this.frameLength;
            if(v > 0L) {
                this.source.readFully(this.messageFrameBuffer, v);
                if(!this.isClient) {
                    this.messageFrameBuffer.readAndWriteUnsafe(this.maskCursor);
                    this.maskCursor.seek(this.messageFrameBuffer.size() - this.frameLength);
                    WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            if(this.isFinalFrame) {
                return;
            }
            this.readUntilNonControlFrame();
            if(this.opcode == 0) {
                continue;
            }
            throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.opcode));
        }
        throw new IOException("closed");
    }

    private void readMessageFrame() throws IOException {
    }

    private void readUntilNonControlFrame() throws IOException {
    }
}

