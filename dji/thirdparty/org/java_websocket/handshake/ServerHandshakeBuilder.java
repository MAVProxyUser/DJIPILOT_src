package dji.thirdparty.org.java_websocket.handshake;

public interface ServerHandshakeBuilder extends HandshakeBuilder, ServerHandshake {
    void setHttpStatus(short arg1);

    void setHttpStatusMessage(String arg1);
}

