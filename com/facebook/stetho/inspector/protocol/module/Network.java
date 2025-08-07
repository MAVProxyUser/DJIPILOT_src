package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.network.AsyncPrettyPrinterInitializer;
import com.facebook.stetho.inspector.network.NetworkPeerManager;
import com.facebook.stetho.inspector.network.ResponseBodyFileManager;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import java.io.IOException;
import java.util.List;
import org.json.JSONObject;

public class Network implements ChromeDevtoolsDomain {
    public static class DataReceivedParams {
        public int dataLength;
        public int encodedDataLength;
        public String requestId;
        public double timestamp;

    }

    static class GetResponseBodyResponse implements JsonRpcResult {
        public boolean base64Encoded;
        public String body;

        private GetResponseBodyResponse() {
        }

        GetResponseBodyResponse(com.facebook.stetho.inspector.protocol.module.Network.1 network$10) {
        }
    }

    public static class Initiator {
        public List stackTrace;
        public InitiatorType type;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InitiatorType extends Enum {
        private static final InitiatorType[] $VALUES;
        public static final enum InitiatorType OTHER;
        public static final enum InitiatorType PARSER;
        public static final enum InitiatorType SCRIPT;
        private final String mProtocolValue;

        static {
        }

        private InitiatorType(String s, int v, String s1) {
        }

        public String getProtocolValue() {
        }

        public static InitiatorType valueOf(String s) {
            return (InitiatorType)Enum.valueOf(InitiatorType.class, s);
        }

        public static InitiatorType[] values() {
        }
    }

    public static class LoadingFailedParams {
        public String errorText;
        public String requestId;
        public double timestamp;
        public ResourceType type;

    }

    public static class LoadingFinishedParams {
        public String requestId;
        public double timestamp;

    }

    public static class Request {
        public JSONObject headers;
        public String method;
        public String postData;
        public String url;

    }

    public static class RequestWillBeSentParams {
        public String documentURL;
        public String frameId;
        public Initiator initiator;
        public String loaderId;
        public Response redirectResponse;
        public Request request;
        public String requestId;
        public double timestamp;
        public ResourceType type;

    }

    public static class ResourceTiming {
        public double connectionEnd;
        public double connectionStart;
        public double dnsEnd;
        public double dnsStart;
        public double proxyEnd;
        public double proxyStart;
        public double receivedHeadersEnd;
        public double requestTime;
        public double sendEnd;
        public double sendStart;
        public double sslEnd;
        public double sslStart;

    }

    public static class Response {
        public int connectionId;
        public boolean connectionReused;
        public Boolean fromDiskCache;
        public JSONObject headers;
        public String headersText;
        public String mimeType;
        public JSONObject requestHeaders;
        public String requestHeadersTest;
        public int status;
        public String statusText;
        public ResourceTiming timing;
        public String url;

    }

    public static class ResponseReceivedParams {
        public String frameId;
        public String loaderId;
        public String requestId;
        public Response response;
        public double timestamp;
        public ResourceType type;

    }

    public static class WebSocketClosedParams {
        public String requestId;
        public double timestamp;

    }

    public static class WebSocketCreatedParams {
        public String requestId;
        public String url;

    }

    public static class WebSocketFrame {
        public boolean mask;
        public int opcode;
        public String payloadData;

    }

    public static class WebSocketFrameErrorParams {
        public String errorMessage;
        public String requestId;
        public double timestamp;

    }

    public static class WebSocketFrameReceivedParams {
        public String requestId;
        public WebSocketFrame response;
        public double timestamp;

    }

    public static class WebSocketFrameSentParams {
        public String requestId;
        public WebSocketFrame response;
        public double timestamp;

    }

    public static class WebSocketHandshakeResponseReceivedParams {
        public String requestId;
        public WebSocketResponse response;
        public double timestamp;

    }

    public static class WebSocketRequest {
        public JSONObject headers;

    }

    public static class WebSocketResponse {
        public JSONObject headers;
        public String headersText;
        public JSONObject requestHeaders;
        public String requestHeadersText;
        public int status;
        public String statusText;

    }

    public static class WebSocketWillSendHandshakeRequestParams {
        public WebSocketRequest request;
        public String requestId;
        public double timestamp;
        public double wallTime;

    }

    private final NetworkPeerManager mNetworkPeerManager;
    private final ResponseBodyFileManager mResponseBodyFileManager;

    public Network(Context context0) {
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public JsonRpcResult getResponseBody(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JsonRpcException {
    }

    private GetResponseBodyResponse readResponseBody(String s) throws IOException, JsonRpcException {
    }

    public void setPrettyPrinterInitializer(AsyncPrettyPrinterInitializer asyncPrettyPrinterInitializer0) {
        Util.throwIfNull(asyncPrettyPrinterInitializer0);
        this.mNetworkPeerManager.setPrettyPrinterInitializer(asyncPrettyPrinterInitializer0);
    }

    @ChromeDevtoolsMethod
    public void setUserAgentOverride(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    class com.facebook.stetho.inspector.protocol.module.Network.1 {
    }

}

