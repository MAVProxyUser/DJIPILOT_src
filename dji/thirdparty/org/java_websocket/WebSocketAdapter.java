package dji.thirdparty.org.java_websocket;

import dji.thirdparty.org.java_websocket.drafts.Draft;
import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.framing.Framedata.Opcode;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.framing.FramedataImpl1;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder;

public abstract class WebSocketAdapter implements WebSocketListener {
    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public String getFlashPolicy(WebSocket webSocket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketHandshakeReceivedAsClient(WebSocket webSocket0, ClientHandshake clientHandshake0, ServerHandshake serverHandshake0) throws InvalidDataException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public ServerHandshakeBuilder onWebsocketHandshakeReceivedAsServer(WebSocket webSocket0, Draft draft0, ClientHandshake clientHandshake0) throws InvalidDataException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketHandshakeSentAsClient(WebSocket webSocket0, ClientHandshake clientHandshake0) throws InvalidDataException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketMessageFragment(WebSocket webSocket0, Framedata framedata0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketPing(WebSocket webSocket0, Framedata framedata0) {
        FramedataImpl1 framedataImpl10 = new FramedataImpl1(framedata0);
        framedataImpl10.setOptcode(Opcode.PONG);
        webSocket0.sendFrame(framedataImpl10);
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketPong(WebSocket webSocket0, Framedata framedata0) {
    }
}

