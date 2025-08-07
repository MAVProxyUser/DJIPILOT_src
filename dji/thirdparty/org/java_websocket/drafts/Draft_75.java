package dji.thirdparty.org.java_websocket.drafts;

import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.framing.Framedata.Opcode;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.HandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Random;

public class Draft_75 extends Draft {
    public static final byte CR;
    public static final byte END_OF_FRAME;
    public static final byte LF;
    public static final byte START_OF_FRAME;
    protected ByteBuffer currentFrame;
    private boolean inframe;
    protected boolean readingState;
    protected List readyframes;
    private final Random reuseableRandom;

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public HandshakeState acceptHandshakeAsClient(ClientHandshake clientHandshake0, ServerHandshake serverHandshake0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public Draft copyInstance() {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public ByteBuffer createBinaryFrame(Framedata framedata0) {
        if(framedata0.getOpcode() == Opcode.TEXT) {
            ByteBuffer byteBuffer0 = framedata0.getPayloadData();
            ByteBuffer byteBuffer1 = ByteBuffer.allocate(byteBuffer0.remaining() + 2);
            byteBuffer1.put(0);
            byteBuffer0.mark();
            byteBuffer1.put(byteBuffer0);
            byteBuffer0.reset();
            byteBuffer1.put(-1);
            byteBuffer1.flip();
            return byteBuffer1;
        }
        throw new RuntimeException("only text frames supported");
    }

    public ByteBuffer createBuffer() {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public List createFrames(String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public List createFrames(ByteBuffer byteBuffer0, boolean z) {
        throw new RuntimeException("not yet implemented");
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public CloseHandshakeType getCloseHandshakeType() {
    }

    public ByteBuffer increaseBuffer(ByteBuffer byteBuffer0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder clientHandshakeBuilder0) throws InvalidHandshakeException {
        clientHandshakeBuilder0.put("Upgrade", "WebSocket");
        clientHandshakeBuilder0.put("Connection", "Upgrade");
        if(!clientHandshakeBuilder0.hasFieldValue("Origin")) {
            clientHandshakeBuilder0.put("Origin", "random" + this.reuseableRandom.nextInt());
        }
        return clientHandshakeBuilder0;
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public HandshakeBuilder postProcessHandshakeResponseAsServer(ClientHandshake clientHandshake0, ServerHandshakeBuilder serverHandshakeBuilder0) throws InvalidHandshakeException {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public void reset() {
        this.readingState = false;
        this.currentFrame = null;
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public List translateFrame(ByteBuffer byteBuffer0) throws InvalidDataException {
    }

    protected List translateRegularFrame(ByteBuffer byteBuffer0) throws InvalidDataException {
    }
}

