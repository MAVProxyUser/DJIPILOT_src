package dji.thirdparty.org.java_websocket.framing;

import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import java.nio.ByteBuffer;

public interface FrameBuilder extends Framedata {
    void setFin(boolean arg1);

    void setOptcode(Opcode arg1);

    void setPayload(ByteBuffer arg1) throws InvalidDataException;

    void setTransferemasked(boolean arg1);
}

