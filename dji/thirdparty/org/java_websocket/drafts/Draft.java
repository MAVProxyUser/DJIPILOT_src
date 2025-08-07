package dji.thirdparty.org.java_websocket.drafts;

import dji.thirdparty.org.java_websocket.WebSocket.Role;
import dji.thirdparty.org.java_websocket.exceptions.IncompleteHandshakeException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.exceptions.LimitExedeedException;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.HandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.HandshakeImpl1Client;
import dji.thirdparty.org.java_websocket.handshake.HandshakeImpl1Server;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder;
import java.nio.ByteBuffer;
import java.util.List;

public abstract class Draft {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CloseHandshakeType extends Enum {
        private static final CloseHandshakeType[] $VALUES;
        public static final enum CloseHandshakeType NONE;
        public static final enum CloseHandshakeType ONEWAY;
        public static final enum CloseHandshakeType TWOWAY;

        static {
        }

        private CloseHandshakeType(String s, int v) {
        }

        public static CloseHandshakeType valueOf(String s) {
        }

        public static CloseHandshakeType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HandshakeState extends Enum {
        private static final HandshakeState[] $VALUES;
        public static final enum HandshakeState MATCHED;
        public static final enum HandshakeState NOT_MATCHED;

        static {
        }

        private HandshakeState(String s, int v) {
            super(s, v);
        }

        public static HandshakeState valueOf(String s) {
        }

        public static HandshakeState[] values() {
        }
    }

    public static final byte[] FLASH_POLICY_REQUEST;
    public static int INITIAL_FAMESIZE;
    public static int MAX_FAME_SIZE;
    protected Role role;

    static {
    }

    public abstract HandshakeState acceptHandshakeAsClient(ClientHandshake arg1, ServerHandshake arg2) throws InvalidHandshakeException;

    public abstract HandshakeState acceptHandshakeAsServer(ClientHandshake arg1) throws InvalidHandshakeException;

    protected boolean basicAccept(Handshakedata handshakedata0) {
    }

    public int checkAlloc(int v) throws LimitExedeedException, InvalidDataException {
    }

    public abstract Draft copyInstance();

    public abstract ByteBuffer createBinaryFrame(Framedata arg1);

    public abstract List createFrames(String arg1, boolean arg2);

    public abstract List createFrames(ByteBuffer arg1, boolean arg2);

    public List createHandshake(Handshakedata handshakedata0, Role webSocket$Role0) {
    }

    public List createHandshake(Handshakedata handshakedata0, Role webSocket$Role0, boolean z) {
    }

    public abstract CloseHandshakeType getCloseHandshakeType();

    public abstract ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder arg1) throws InvalidHandshakeException;

    public abstract HandshakeBuilder postProcessHandshakeResponseAsServer(ClientHandshake arg1, ServerHandshakeBuilder arg2) throws InvalidHandshakeException;

    public static ByteBuffer readLine(ByteBuffer byteBuffer0) {
    }

    public static String readStringLine(ByteBuffer byteBuffer0) {
    }

    public abstract void reset();

    public void setParseMode(Role webSocket$Role0) {
        this.role = webSocket$Role0;
    }

    public abstract List translateFrame(ByteBuffer arg1) throws InvalidDataException;

    public Handshakedata translateHandshake(ByteBuffer byteBuffer0) throws InvalidHandshakeException {
    }

    public static HandshakeBuilder translateHandshakeHttp(ByteBuffer byteBuffer0, Role webSocket$Role0) throws InvalidHandshakeException, IncompleteHandshakeException {
        HandshakeBuilder handshakeBuilder0;
        String s = Draft.readStringLine(byteBuffer0);
        if(s != null) {
            String[] arr_s = s.split(" ", 3);
            if(arr_s.length == 3) {
                if(webSocket$Role0 == Role.CLIENT) {
                    handshakeBuilder0 = new HandshakeImpl1Server();
                    ((ServerHandshakeBuilder)handshakeBuilder0).setHttpStatus(Short.parseShort(arr_s[1]));
                    ((ServerHandshakeBuilder)handshakeBuilder0).setHttpStatusMessage(arr_s[2]);
                }
                else {
                    handshakeBuilder0 = new HandshakeImpl1Client();
                    ((ClientHandshakeBuilder)handshakeBuilder0).setResourceDescriptor(arr_s[1]);
                }
                String s1 = Draft.readStringLine(byteBuffer0);
                while(s1 != null && s1.length() > 0) {
                    String[] arr_s1 = s1.split(":", 2);
                    if(arr_s1.length == 2) {
                        handshakeBuilder0.put(arr_s1[0], arr_s1[1].replaceFirst("^ +", ""));
                        s1 = Draft.readStringLine(byteBuffer0);
                        continue;
                    }
                    throw new InvalidHandshakeException("not an http header");
                }
                if(s1 != null) {
                    return handshakeBuilder0;
                }
                throw new IncompleteHandshakeException();
            }
            throw new InvalidHandshakeException();
        }
        throw new IncompleteHandshakeException(byteBuffer0.capacity() + 0x80);
    }
}

