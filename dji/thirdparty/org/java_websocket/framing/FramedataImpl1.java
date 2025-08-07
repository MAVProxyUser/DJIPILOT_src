package dji.thirdparty.org.java_websocket.framing;

import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidFrameException;
import dji.thirdparty.org.java_websocket.util.Charsetfunctions;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class FramedataImpl1 implements FrameBuilder {
    protected static byte[] emptyarray;
    protected boolean fin;
    protected Opcode optcode;
    protected boolean transferemasked;
    private ByteBuffer unmaskedpayload;

    static {
    }

    public FramedataImpl1() {
    }

    public FramedataImpl1(Opcode framedata$Opcode0) {
        this.optcode = framedata$Opcode0;
        this.unmaskedpayload = ByteBuffer.wrap(FramedataImpl1.emptyarray);
    }

    public FramedataImpl1(Framedata framedata0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.Framedata
    public void append(Framedata framedata0) throws InvalidFrameException {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.Framedata
    public Opcode getOpcode() {
        return this.optcode;
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.Framedata
    public ByteBuffer getPayloadData() {
        return this.unmaskedpayload;
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.Framedata
    public boolean getTransfereMasked() {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.Framedata
    public boolean isFin() {
        return this.fin;
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FrameBuilder
    public void setFin(boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FrameBuilder
    public void setOptcode(Opcode framedata$Opcode0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FrameBuilder
    public void setPayload(ByteBuffer byteBuffer0) throws InvalidDataException {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FrameBuilder
    public void setTransferemasked(boolean z) {
    }

    @Override
    public String toString() {
        return "Framedata{ optcode:" + this.getOpcode() + ", fin:" + this.isFin() + ", payloadlength:" + this.unmaskedpayload.limit() + ", payload:" + Arrays.toString(Charsetfunctions.utf8Bytes(new String(this.unmaskedpayload.array()))) + "}";
    }
}

