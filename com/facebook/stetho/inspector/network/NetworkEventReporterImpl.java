package com.facebook.stetho.inspector.network;

import com.facebook.stetho.inspector.console.CLog;
import com.facebook.stetho.inspector.protocol.module.Console.MessageLevel;
import com.facebook.stetho.inspector.protocol.module.Console.MessageSource;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketFrame;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketHandshakeResponseReceivedParams;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketRequest;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketResponse;
import com.facebook.stetho.inspector.protocol.module.Network.WebSocketWillSendHandshakeRequestParams;
import com.facebook.stetho.inspector.protocol.module.Page.ResourceType;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.json.JSONObject;

public class NetworkEventReporterImpl implements NetworkEventReporter {
    private final AtomicInteger mNextRequestId;
    private ResourceTypeHelper mResourceTypeHelper;
    private static NetworkEventReporter sInstance;

    private static WebSocketFrame convertFrame(InspectorWebSocketFrame networkEventReporter$InspectorWebSocketFrame0) {
        WebSocketFrame network$WebSocketFrame0 = new WebSocketFrame();
        network$WebSocketFrame0.opcode = networkEventReporter$InspectorWebSocketFrame0.opcode();
        network$WebSocketFrame0.mask = networkEventReporter$InspectorWebSocketFrame0.mask();
        network$WebSocketFrame0.payloadData = networkEventReporter$InspectorWebSocketFrame0.payloadData();
        return network$WebSocketFrame0;
    }

    static AsyncPrettyPrinter createPrettyPrinterForResponse(InspectorResponse networkEventReporter$InspectorResponse0, AsyncPrettyPrinterRegistry asyncPrettyPrinterRegistry0) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void dataReceived(String s, int v, int v1) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void dataSent(String s, int v, int v1) {
    }

    private static ResourceType determineResourceType(AsyncPrettyPrinter asyncPrettyPrinter0, String s, ResourceTypeHelper resourceTypeHelper0) {
    }

    private static JSONObject formatHeadersAsJSON(InspectorHeaders networkEventReporter$InspectorHeaders0) {
    }

    public static NetworkEventReporter get() {
    }

    private String getContentType(InspectorHeaders networkEventReporter$InspectorHeaders0) {
    }

    @Nullable
    private NetworkPeerManager getPeerManagerIfEnabled() {
        NetworkPeerManager networkPeerManager0 = NetworkPeerManager.getInstanceOrNull();
        return networkPeerManager0 == null || !networkPeerManager0.hasRegisteredPeers() ? null : networkPeerManager0;
    }

    @Nonnull
    private ResourceTypeHelper getResourceTypeHelper() {
        if(this.mResourceTypeHelper == null) {
            this.mResourceTypeHelper = new ResourceTypeHelper();
        }
        return this.mResourceTypeHelper;
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void httpExchangeFailed(String s, String s1) {
    }

    @Nullable
    private static AsyncPrettyPrinter initAsyncPrettyPrinterForResponse(InspectorResponse networkEventReporter$InspectorResponse0, NetworkPeerManager networkPeerManager0) {
        AsyncPrettyPrinter asyncPrettyPrinter0 = NetworkEventReporterImpl.createPrettyPrinterForResponse(networkEventReporter$InspectorResponse0, networkPeerManager0.getAsyncPrettyPrinterRegistry());
        if(asyncPrettyPrinter0 != null) {
            networkPeerManager0.getResponseBodyFileManager().associateAsyncPrettyPrinterWithId(networkEventReporter$InspectorResponse0.requestId(), asyncPrettyPrinter0);
        }
        return asyncPrettyPrinter0;
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public InputStream interpretResponseStream(String s, @Nullable String s1, @Nullable String s2, @Nullable InputStream inputStream0, ResponseHandler responseHandler0) {
        NetworkPeerManager networkPeerManager0 = this.getPeerManagerIfEnabled();
        if(networkPeerManager0 != null) {
            ResourceType page$ResourceType0 = null;
            if(inputStream0 == null) {
                responseHandler0.onEOF();
                return null;
            }
            if(s1 != null) {
                page$ResourceType0 = this.getResourceTypeHelper().determineResourceType(s1);
            }
            try {
                return DecompressionHelper.teeInputWithDecompression(networkPeerManager0, s, inputStream0, networkPeerManager0.getResponseBodyFileManager().openResponseBodyFile(s, page$ResourceType0 != null && page$ResourceType0 == ResourceType.IMAGE), s2, responseHandler0);
            }
            catch(IOException unused_ex) {
                CLog.writeToConsole(networkPeerManager0, MessageLevel.ERROR, MessageSource.NETWORK, "Error writing response body data for request #" + s);
            }
        }
        return inputStream0;
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public boolean isEnabled() {
        return this.getPeerManagerIfEnabled() != null;
    }

    private void loadingFailed(String s, String s1) {
    }

    private void loadingFinished(String s) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public String nextRequestId() {
    }

    private static String readBodyAsString(NetworkPeerManager networkPeerManager0, InspectorRequest networkEventReporter$InspectorRequest0) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void requestWillBeSent(InspectorRequest networkEventReporter$InspectorRequest0) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void responseHeadersReceived(InspectorResponse networkEventReporter$InspectorResponse0) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void responseReadFailed(String s, String s1) {
        this.loadingFailed(s, s1);
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void responseReadFinished(String s) {
    }

    private static long stethoNow() {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketClosed(String s) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketCreated(String s, String s1) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketFrameError(String s, String s1) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketFrameReceived(InspectorWebSocketFrame networkEventReporter$InspectorWebSocketFrame0) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketFrameSent(InspectorWebSocketFrame networkEventReporter$InspectorWebSocketFrame0) {
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketHandshakeResponseReceived(InspectorWebSocketResponse networkEventReporter$InspectorWebSocketResponse0) {
        if(this.getPeerManagerIfEnabled() != null) {
            WebSocketHandshakeResponseReceivedParams network$WebSocketHandshakeResponseReceivedParams0 = new WebSocketHandshakeResponseReceivedParams();
            network$WebSocketHandshakeResponseReceivedParams0.requestId = networkEventReporter$InspectorWebSocketResponse0.requestId();
            network$WebSocketHandshakeResponseReceivedParams0.timestamp = ((double)NetworkEventReporterImpl.stethoNow()) / 1000.0;
            WebSocketResponse network$WebSocketResponse0 = new WebSocketResponse();
            network$WebSocketResponse0.headers = NetworkEventReporterImpl.formatHeadersAsJSON(networkEventReporter$InspectorWebSocketResponse0);
            network$WebSocketResponse0.headersText = null;
            if(networkEventReporter$InspectorWebSocketResponse0.requestHeaders() != null) {
                network$WebSocketResponse0.requestHeaders = NetworkEventReporterImpl.formatHeadersAsJSON(networkEventReporter$InspectorWebSocketResponse0.requestHeaders());
                network$WebSocketResponse0.requestHeadersText = null;
            }
            network$WebSocketResponse0.status = networkEventReporter$InspectorWebSocketResponse0.statusCode();
            network$WebSocketResponse0.statusText = networkEventReporter$InspectorWebSocketResponse0.reasonPhrase();
            network$WebSocketHandshakeResponseReceivedParams0.response = network$WebSocketResponse0;
        }
    }

    @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter
    public void webSocketWillSendHandshakeRequest(InspectorWebSocketRequest networkEventReporter$InspectorWebSocketRequest0) {
        NetworkPeerManager networkPeerManager0 = this.getPeerManagerIfEnabled();
        if(networkPeerManager0 != null) {
            WebSocketWillSendHandshakeRequestParams network$WebSocketWillSendHandshakeRequestParams0 = new WebSocketWillSendHandshakeRequestParams();
            network$WebSocketWillSendHandshakeRequestParams0.requestId = networkEventReporter$InspectorWebSocketRequest0.id();
            network$WebSocketWillSendHandshakeRequestParams0.timestamp = ((double)NetworkEventReporterImpl.stethoNow()) / 1000.0;
            network$WebSocketWillSendHandshakeRequestParams0.wallTime = ((double)System.currentTimeMillis()) / 1000.0;
            WebSocketRequest network$WebSocketRequest0 = new WebSocketRequest();
            network$WebSocketRequest0.headers = NetworkEventReporterImpl.formatHeadersAsJSON(networkEventReporter$InspectorWebSocketRequest0);
            network$WebSocketWillSendHandshakeRequestParams0.request = network$WebSocketRequest0;
            networkPeerManager0.sendNotificationToPeers("Network.webSocketWillSendHandshakeRequest", network$WebSocketWillSendHandshakeRequestParams0);
        }
    }
}

