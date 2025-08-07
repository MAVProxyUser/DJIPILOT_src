package com.facebook.stetho.inspector.network;

public class SimpleBinaryInspectorWebSocketFrame implements InspectorWebSocketFrame {
    private final byte[] mPayload;
    private final String mRequestId;

    public SimpleBinaryInspectorWebSocketFrame(String s, byte[] arr_b) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorWebSocketFrame
    public boolean mask() {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorWebSocketFrame
    public int opcode() {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorWebSocketFrame
    public String payloadData() {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorWebSocketFrame
    public String requestId() {
    }
}

