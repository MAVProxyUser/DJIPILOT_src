package dji.thirdparty.org.java_websocket.framing;

import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidFrameException;
import dji.thirdparty.org.java_websocket.util.Charsetfunctions;
import java.nio.ByteBuffer;

public class CloseFrameBuilder extends FramedataImpl1 implements CloseFrame {
    private int code;
    static final ByteBuffer emptybytebuffer;
    private String reason;

    static {
        CloseFrameBuilder.emptybytebuffer = ByteBuffer.allocate(0);
    }

    public CloseFrameBuilder() {
    }

    public CloseFrameBuilder(int v) throws InvalidDataException {
        super(Opcode.CLOSING);
        this.setFin(true);
        this.setCodeAndMessage(v, "");
    }

    public CloseFrameBuilder(int v, String s) throws InvalidDataException {
        super(Opcode.CLOSING);
        this.setFin(true);
        this.setCodeAndMessage(v, s);
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.CloseFrame
    public int getCloseCode() {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.CloseFrame
    public String getMessage() {
        return this.reason;
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FramedataImpl1, dji.thirdparty.org.java_websocket.framing.Framedata
    public ByteBuffer getPayloadData() {
        return this.code == 1005 ? CloseFrameBuilder.emptybytebuffer : super.getPayloadData();
    }

    private void initCloseCode() throws InvalidFrameException {
    }

    private void initMessage() throws InvalidDataException {
        if(this.code == 1005) {
            this.reason = Charsetfunctions.stringUtf8(super.getPayloadData());
            return;
        }
        ByteBuffer byteBuffer0 = super.getPayloadData();
        int v = byteBuffer0.position();
        try {
            byteBuffer0.position(byteBuffer0.position() + 2);
            this.reason = Charsetfunctions.stringUtf8(byteBuffer0);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            try {
                throw new InvalidFrameException(illegalArgumentException0);
            }
            catch(Throwable throwable0) {
                byteBuffer0.position(v);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            byteBuffer0.position(v);
            throw throwable0;
        }
        byteBuffer0.position(v);
    }

    private void setCodeAndMessage(int v, String s) throws InvalidDataException {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FramedataImpl1
    public void setPayload(ByteBuffer byteBuffer0) throws InvalidDataException {
    }

    @Override  // dji.thirdparty.org.java_websocket.framing.FramedataImpl1
    public String toString() {
    }
}

