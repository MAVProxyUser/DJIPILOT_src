package dji.thirdparty.okhttp3.internal.ws;

import java.io.IOException;
import java.net.ProtocolException;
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

