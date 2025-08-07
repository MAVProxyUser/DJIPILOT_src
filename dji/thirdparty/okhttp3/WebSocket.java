package dji.thirdparty.okhttp3;

import javax.annotation.Nullable;
import okio.ByteString;

public interface WebSocket {
    public interface Factory {
        WebSocket newWebSocket(Request arg1, WebSocketListener arg2);
    }

    void cancel();

    boolean close(int arg1, @Nullable String arg2);

    long queueSize();

    Request request();

    boolean send(String arg1);

    boolean send(ByteString arg1);
}

