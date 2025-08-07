package dji.thirdparty.org.java_websocket;

import dji.thirdparty.org.java_websocket.drafts.Draft;
import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshakeBuilder;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

public interface WebSocketListener {
    String getFlashPolicy(WebSocket arg1);

    InetSocketAddress getLocalSocketAddress(WebSocket arg1);

    InetSocketAddress getRemoteSocketAddress(WebSocket arg1);

    void onWebsocketClose(WebSocket arg1, int arg2, String arg3, boolean arg4);

    void onWebsocketCloseInitiated(WebSocket arg1, int arg2, String arg3);

    void onWebsocketClosing(WebSocket arg1, int arg2, String arg3, boolean arg4);

    void onWebsocketError(WebSocket arg1, Exception arg2);

    void onWebsocketHandshakeReceivedAsClient(WebSocket arg1, ClientHandshake arg2, ServerHandshake arg3) throws InvalidDataException;

    ServerHandshakeBuilder onWebsocketHandshakeReceivedAsServer(WebSocket arg1, Draft arg2, ClientHandshake arg3) throws InvalidDataException;

    void onWebsocketHandshakeSentAsClient(WebSocket arg1, ClientHandshake arg2) throws InvalidDataException;

    void onWebsocketMessage(WebSocket arg1, String arg2);

    void onWebsocketMessage(WebSocket arg1, ByteBuffer arg2);

    void onWebsocketMessageFragment(WebSocket arg1, Framedata arg2);

    void onWebsocketOpen(WebSocket arg1, Handshakedata arg2);

    void onWebsocketPing(WebSocket arg1, Framedata arg2);

    void onWebsocketPong(WebSocket arg1, Framedata arg2);

    void onWriteDemand(WebSocket arg1);
}

