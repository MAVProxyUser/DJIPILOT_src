package dji.thirdparty.org.java_websocket;

import dji.thirdparty.org.java_websocket.drafts.Draft;
import java.net.Socket;
import java.util.List;

public interface WebSocketFactory {
    WebSocket createWebSocket(WebSocketAdapter arg1, Draft arg2, Socket arg3);

    WebSocket createWebSocket(WebSocketAdapter arg1, List arg2, Socket arg3);
}

