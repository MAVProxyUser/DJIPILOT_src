package dji.thirdparty.org.java_websocket.drafts;

import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshakeBuilder;

public class Draft_17 extends Draft_10 {
    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_10
    public HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake0) throws InvalidHandshakeException {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_10
    public Draft copyInstance() {
    }

    @Override  // dji.thirdparty.org.java_websocket.drafts.Draft_10
    public ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder clientHandshakeBuilder0) {
        super.postProcessHandshakeRequestAsClient(clientHandshakeBuilder0);
        clientHandshakeBuilder0.put("Sec-WebSocket-Version", "13");
        return clientHandshakeBuilder0;
    }
}

