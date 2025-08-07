package dji.thirdparty.org.java_websocket.drafts;

import dji.thirdparty.org.java_websocket.WebSocket.Role;
import dji.thirdparty.org.java_websocket.exceptions.IncompleteHandshakeException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidFrameException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.framing.CloseFrameBuilder;
import dji.thirdparty.org.java_websocket.framing.Framedata.Opcode;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.HandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Draft_76 extends Draft_75 {
    private static final byte[] closehandshake;
    private boolean failed;
    private final Random reuseableRandom;

    static {
    }

    public Draft_76() {
        this.failed = false;
        this.reuseableRandom = new Random();
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public HandshakeState acceptHandshakeAsClient(ClientHandshake clientHandshake0, ServerHandshake serverHandshake0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public Draft copyInstance() {
        return new Draft_76();
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public ByteBuffer createBinaryFrame(Framedata framedata0) {
        return framedata0.getOpcode() == Opcode.CLOSING ? ByteBuffer.wrap(Draft_76.closehandshake) : super.createBinaryFrame(framedata0);
    }

    public static byte[] createChallenge(String s, String s1, byte[] arr_b) throws InvalidHandshakeException {
    }

    private static String generateKey() {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public CloseHandshakeType getCloseHandshakeType() {
        return CloseHandshakeType.ONEWAY;
    }

    private static byte[] getPart(String s) throws InvalidHandshakeException {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder clientHandshakeBuilder0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public HandshakeBuilder postProcessHandshakeResponseAsServer(ClientHandshake clientHandshake0, ServerHandshakeBuilder serverHandshakeBuilder0) throws InvalidHandshakeException {
        serverHandshakeBuilder0.setHttpStatusMessage("WebSocket Protocol Handshake");
        serverHandshakeBuilder0.put("Upgrade", "WebSocket");
        serverHandshakeBuilder0.put("Connection", clientHandshake0.getFieldValue("Connection"));
        serverHandshakeBuilder0.put("Sec-WebSocket-Origin", clientHandshake0.getFieldValue("Origin"));
        serverHandshakeBuilder0.put("Sec-WebSocket-Location", "ws://" + clientHandshake0.getFieldValue("Host") + clientHandshake0.getResourceDescriptor());
        String s = clientHandshake0.getFieldValue("Sec-WebSocket-Key1");
        String s1 = clientHandshake0.getFieldValue("Sec-WebSocket-Key2");
        byte[] arr_b = clientHandshake0.getContent();
        if(s != null && s1 != null && arr_b != null && arr_b.length == 8) {
            serverHandshakeBuilder0.setContent(Draft_76.createChallenge(s, s1, arr_b));
            return serverHandshakeBuilder0;
        }
        throw new InvalidHandshakeException("Bad keys");
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_75
    public List translateFrame(ByteBuffer byteBuffer0) throws InvalidDataException {
        byteBuffer0.mark();
        List list0 = super.translateRegularFrame(byteBuffer0);
        if(list0 == null) {
            byteBuffer0.reset();
            List list1 = this.readyframes;
            this.readingState = true;
            if(this.currentFrame == null) {
                this.currentFrame = ByteBuffer.allocate(2);
                if(byteBuffer0.remaining() <= this.currentFrame.remaining()) {
                    this.currentFrame.put(byteBuffer0);
                    if(!this.currentFrame.hasRemaining()) {
                        if(Arrays.equals(this.currentFrame.array(), Draft_76.closehandshake)) {
                            list1.add(new CloseFrameBuilder(1000));
                            return list1;
                        }
                        throw new InvalidFrameException();
                    }
                    this.readyframes = new LinkedList();
                    return list1;
                }
                throw new InvalidFrameException();
            }
            throw new InvalidFrameException();
        }
        return list0;
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft
    public Handshakedata translateHandshake(ByteBuffer byteBuffer0) throws InvalidHandshakeException {
        Handshakedata handshakedata0 = Draft_76.translateHandshakeHttp(byteBuffer0, this.role);
        if(((((HandshakeBuilder)handshakedata0).hasFieldValue("Sec-WebSocket-Key1")) || this.role == Role.CLIENT) && !((HandshakeBuilder)handshakedata0).hasFieldValue("Sec-WebSocket-Version")) {
            byte[] arr_b = new byte[(this.role == Role.SERVER ? 8 : 16)];
            try {
                byteBuffer0.get(arr_b);
            }
            catch(BufferUnderflowException unused_ex) {
                throw new IncompleteHandshakeException(byteBuffer0.capacity() + 16);
            }
            ((HandshakeBuilder)handshakedata0).setContent(arr_b);
            return handshakedata0;
        }
        return handshakedata0;
    }
}

