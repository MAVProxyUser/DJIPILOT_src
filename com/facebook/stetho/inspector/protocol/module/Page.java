package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import com.facebook.stetho.inspector.domstorage.SharedPreferencesHelper;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.inspector.screencast.ScreencastDispatcher;
import com.facebook.stetho.json.ObjectMapper;
import com.facebook.stetho.json.annotation.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class Page implements ChromeDevtoolsDomain {
    static class ExecutionContextCreatedParams {
        public ExecutionContextDescription context;

        private ExecutionContextCreatedParams() {
        }

        ExecutionContextCreatedParams(com.facebook.stetho.inspector.protocol.module.Page.1 page$10) {
        }
    }

    static class ExecutionContextDescription {
        public String frameId;
        public int id;

        private ExecutionContextDescription() {
        }

        ExecutionContextDescription(com.facebook.stetho.inspector.protocol.module.Page.1 page$10) {
        }
    }

    static class Frame {
        public String id;
        public String loaderId;
        public String mimeType;
        public String name;
        public String parentId;
        public String securityOrigin;
        public String url;

        private Frame() {
        }

        Frame(com.facebook.stetho.inspector.protocol.module.Page.1 page$10) {
        }
    }

    static class FrameResourceTree {
        public List childFrames;
        public Frame frame;
        public List resources;

        private FrameResourceTree() {
        }

        FrameResourceTree(com.facebook.stetho.inspector.protocol.module.Page.1 page$10) {
        }
    }

    static class GetResourceTreeParams implements JsonRpcResult {
        public FrameResourceTree frameTree;

        private GetResourceTreeParams() {
        }

        GetResourceTreeParams(com.facebook.stetho.inspector.protocol.module.Page.1 page$10) {
        }
    }

    static class Resource {
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ResourceType extends Enum {
        private static final ResourceType[] $VALUES;
        public static final enum ResourceType DOCUMENT;
        public static final enum ResourceType FONT;
        public static final enum ResourceType IMAGE;
        public static final enum ResourceType OTHER;
        public static final enum ResourceType SCRIPT;
        public static final enum ResourceType STYLESHEET;
        public static final enum ResourceType WEBSOCKET;
        public static final enum ResourceType XHR;
        private final String mProtocolValue;

        static {
        }

        private ResourceType(String s, int v, String s1) {
        }

        @JsonValue
        public String getProtocolValue() {
            return this.mProtocolValue;
        }

        public static ResourceType valueOf(String s) {
        }

        public static ResourceType[] values() {
        }
    }

    public static class ScreencastFrameEvent {
        public String data;
        public ScreencastFrameEventMetadata metadata;

    }

    public static class ScreencastFrameEventMetadata {
        public int deviceHeight;
        public int deviceWidth;
        public int offsetTop;
        public int pageScaleFactor;
        public int scrollOffsetX;
        public int scrollOffsetY;

    }

    public static class StartScreencastRequest {
        public String format;
        public int maxHeight;
        public int maxWidth;
        public int quality;

    }

    private final Context mContext;
    private final ObjectMapper mObjectMapper;
    private ScreencastDispatcher mScreencastDispatcher;

    public Page(Context context0) {
        this.mObjectMapper = new ObjectMapper();
        this.mContext = context0;
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult canScreencast(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        return new SimpleBooleanResult(true);
    }

    public void clearDeviceOrientationOverride(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void clearGeolocationOverride(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    private static FrameResourceTree createSimpleFrameResourceTree(String s, String s1, String s2, String s3) {
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getResourceTree(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        String s;
        Iterator iterator0 = SharedPreferencesHelper.getSharedPreferenceTags(this.mContext).iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            s = (String)object0;
        }
        else {
            s = "";
        }
        FrameResourceTree page$FrameResourceTree0 = Page.createSimpleFrameResourceTree("1", null, "Stetho", s);
        if(page$FrameResourceTree0.childFrames == null) {
            page$FrameResourceTree0.childFrames = new ArrayList();
        }
        for(int v = 1; iterator0.hasNext(); ++v) {
            String s1 = "1." + v;
            Object object1 = iterator0.next();
            page$FrameResourceTree0.childFrames.add(Page.createSimpleFrameResourceTree(s1, "1", "Child #" + s1, ((String)object1)));
        }
        JsonRpcResult jsonRpcResult0 = new GetResourceTreeParams(null);
        jsonRpcResult0.frameTree = page$FrameResourceTree0;
        return jsonRpcResult0;
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult hasTouchInputs(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        return new SimpleBooleanResult(false);
    }

    private void notifyExecutionContexts(JsonRpcPeer jsonRpcPeer0) {
        ExecutionContextDescription page$ExecutionContextDescription0 = new ExecutionContextDescription(null);
        page$ExecutionContextDescription0.frameId = "1";
        page$ExecutionContextDescription0.id = 1;
        ExecutionContextCreatedParams page$ExecutionContextCreatedParams0 = new ExecutionContextCreatedParams(null);
        page$ExecutionContextCreatedParams0.context = page$ExecutionContextDescription0;
        jsonRpcPeer0.invokeMethod("Runtime.executionContextCreated", page$ExecutionContextCreatedParams0, null);
    }

    public void screencastFrameAck(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    private void sendWelcomeMessage(JsonRpcPeer jsonRpcPeer0) {
    }

    @ChromeDevtoolsMethod
    public void setDeviceMetricsOverride(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void setEmulatedMedia(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void setShowViewportSizeOnResize(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void setTouchEmulationEnabled(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void startScreencast(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void stopScreencast(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    class com.facebook.stetho.inspector.protocol.module.Page.1 {
    }

}

