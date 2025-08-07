package dji.thirdparty.org.java_websocket.drafts;

import dji.thirdparty.org.java_websocket.WebSocket.Role;
import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidFrameException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.exceptions.LimitExedeedException;
import dji.thirdparty.org.java_websocket.framing.Framedata.Opcode;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.HandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Random;

public class Draft_10 extends Draft {
    class IncompleteException extends Throwable {
        private int preferedsize;
        private static final long serialVersionUID;

        public IncompleteException(Draft_10 draft_100, int v) {
        }

        public int getPreferedSize() {
            return this.preferedsize;
        }
    }

    static final boolean $assertionsDisabled;
    private Framedata fragmentedframe;
    private ByteBuffer incompleteframe;
    private final Random reuseableRandom;

    static {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public HandshakeState acceptHandshakeAsClient(ClientHandshake clientHandshake0, ServerHandshake serverHandshake0) throws InvalidHandshakeException {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake0) throws InvalidHandshakeException {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public Draft copyInstance() {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public ByteBuffer createBinaryFrame(Framedata framedata0) {
        int v2;
        ByteBuffer byteBuffer0 = framedata0.getPayloadData();
        int v1 = this.role == Role.CLIENT ? 1 : 0;
        if(byteBuffer0.remaining() <= 0x7D) {
            v2 = 1;
        }
        else {
            v2 = byteBuffer0.remaining() > 0xFFFF ? 8 : 2;
        }
        ByteBuffer byteBuffer1 = ByteBuffer.allocate((v2 <= 1 ? v2 : v2 + 1) + 1 + (v1 == 0 ? 0 : 4) + byteBuffer0.remaining());
        int v3 = this.fromOpcode(framedata0.getOpcode());
        int v4 = 0xFFFFFF80;
        byteBuffer1.put(((byte)(((byte)(framedata0.isFin() ? 0xFFFFFF80 : 0)) | v3)));
        byte[] arr_b = this.toByteArray(((long)byteBuffer0.remaining()), v2);
        if(v2 == 1) {
            int v5 = arr_b[0];
            if(v1 == 0) {
                v4 = 0;
            }
            byteBuffer1.put(((byte)(v5 | v4)));
            goto label_29;
        }
        if(v2 == 2) {
            if(v1 == 0) {
                v4 = 0;
            }
            byteBuffer1.put(((byte)(v4 | 0x7E)));
            byteBuffer1.put(arr_b);
            goto label_29;
        }
        if(v2 == 8) {
            if(v1 == 0) {
                v4 = 0;
            }
            byteBuffer1.put(((byte)(v4 | 0x7F)));
            byteBuffer1.put(arr_b);
        label_29:
            if(v1 == 0) {
                byteBuffer1.put(byteBuffer0);
            }
            else {
                ByteBuffer byteBuffer2 = ByteBuffer.allocate(4);
                byteBuffer2.putInt(this.reuseableRandom.nextInt());
                byteBuffer1.put(byteBuffer2.array());
                for(int v = 0; v < byteBuffer0.limit(); ++v) {
                    byteBuffer1.put(((byte)(byteBuffer0.get() ^ byteBuffer2.get(v % 4))));
                }
            }
            byteBuffer1.flip();
            return byteBuffer1;
        }
        throw new RuntimeException("Size representation not supported/specified");
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public List createFrames(String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public List createFrames(ByteBuffer byteBuffer0, boolean z) {
    }

    private byte fromOpcode(Opcode framedata$Opcode0) {
        if(framedata$Opcode0 == Opcode.CONTINUOUS) {
            return 0;
        }
        if(framedata$Opcode0 == Opcode.TEXT) {
            return 1;
        }
        if(framedata$Opcode0 == Opcode.BINARY) {
            return 2;
        }
        if(framedata$Opcode0 == Opcode.CLOSING) {
            return 8;
        }
        if(framedata$Opcode0 == Opcode.PING) {
            return 9;
        }
        if(framedata$Opcode0 == Opcode.PONG) {
            return 10;
        }
        throw new RuntimeException("Don\'t know how to handle " + framedata$Opcode0.toString());
    }

    private String generateFinalKey(String s) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public CloseHandshakeType getCloseHandshakeType() {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder clientHandshakeBuilder0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public HandshakeBuilder postProcessHandshakeResponseAsServer(ClientHandshake clientHandshake0, ServerHandshakeBuilder serverHandshakeBuilder0) throws InvalidHandshakeException {
        serverHandshakeBuilder0.put("Upgrade", "websocket");
        serverHandshakeBuilder0.put("Connection", clientHandshake0.getFieldValue("Connection"));
        serverHandshakeBuilder0.setHttpStatusMessage("Switching Protocols");
        String s = clientHandshake0.getFieldValue("Sec-WebSocket-Key");
        if(s != null) {
            serverHandshakeBuilder0.put("Sec-WebSocket-Accept", this.generateFinalKey(s));
            return serverHandshakeBuilder0;
        }
        throw new InvalidHandshakeException("missing Sec-WebSocket-Key");
    }

    public static int readVersion(Handshakedata handshakedata0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public void reset() {
    }

    private byte[] toByteArray(long v, int v1) {
    }

    private Opcode toOpcode(byte b) throws InvalidFrameException {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public List translateFrame(ByteBuffer byteBuffer0) throws LimitExedeedException, InvalidDataException {
    }

    public Framedata translateSingleFrame(ByteBuffer byteBuffer0) throws IncompleteException, InvalidDataException {
    }
}

