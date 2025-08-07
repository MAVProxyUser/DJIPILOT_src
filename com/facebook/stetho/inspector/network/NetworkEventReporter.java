package com.facebook.stetho.inspector.network;

import java.io.IOException;
import java.io.InputStream;

public interface NetworkEventReporter {
    public interface InspectorHeaders {
        String firstHeaderValue(String arg1);

        int headerCount();

        String headerName(int arg1);

        String headerValue(int arg1);
    }

    public interface InspectorRequest extends InspectorRequestCommon {
        byte[] body() throws IOException;

        Integer friendlyNameExtra();

        String method();

        String url();
    }

    public interface InspectorRequestCommon extends InspectorHeaders {
        String friendlyName();

        String id();
    }

    public interface InspectorResponse extends InspectorResponseCommon {
        int connectionId();

        boolean connectionReused();

        boolean fromDiskCache();

        String url();
    }

    public interface InspectorResponseCommon extends InspectorHeaders {
        String reasonPhrase();

        String requestId();

        int statusCode();
    }

    public interface InspectorWebSocketFrame {
        public static final int OPCODE_BINARY;
        public static final int OPCODE_CONNECTION_CLOSE;
        public static final int OPCODE_CONTINUATION;
        public static final int OPCODE_PING;
        public static final int OPCODE_PONG;
        public static final int OPCODE_TEXT;

        boolean mask();

        int opcode();

        String payloadData();

        String requestId();
    }

    public interface InspectorWebSocketRequest extends InspectorRequestCommon {
    }

    public interface InspectorWebSocketResponse extends InspectorResponseCommon {
        InspectorHeaders requestHeaders();
    }

    void dataReceived(String arg1, int arg2, int arg3);

    void dataSent(String arg1, int arg2, int arg3);

    void httpExchangeFailed(String arg1, String arg2);

    InputStream interpretResponseStream(String arg1, String arg2, String arg3, InputStream arg4, ResponseHandler arg5);

    boolean isEnabled();

    String nextRequestId();

    void requestWillBeSent(InspectorRequest arg1);

    void responseHeadersReceived(InspectorResponse arg1);

    void responseReadFailed(String arg1, String arg2);

    void responseReadFinished(String arg1);

    void webSocketClosed(String arg1);

    void webSocketCreated(String arg1, String arg2);

    void webSocketFrameError(String arg1, String arg2);

    void webSocketFrameReceived(InspectorWebSocketFrame arg1);

    void webSocketFrameSent(InspectorWebSocketFrame arg1);

    void webSocketHandshakeResponseReceived(InspectorWebSocketResponse arg1);

    void webSocketWillSendHandshakeRequest(InspectorWebSocketRequest arg1);
}

