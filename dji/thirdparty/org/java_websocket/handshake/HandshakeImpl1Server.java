package dji.thirdparty.org.java_websocket.handshake;

public class HandshakeImpl1Server extends HandshakedataImpl1 implements ServerHandshakeBuilder {
    private short httpstatus;
    private String httpstatusmessage;

    @Override  // dji.thirdparty.org.java_websocket.handshake.ServerHandshake
    public short getHttpStatus() {
        return this.httpstatus;
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.ServerHandshake
    public String getHttpStatusMessage() {
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder
    public void setHttpStatus(short v) {
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder
    public void setHttpStatusMessage(String s) {
    }
}

