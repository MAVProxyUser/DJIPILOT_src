package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import com.facebook.stetho.inspector.console.RuntimeRepl;
import com.facebook.stetho.inspector.console.RuntimeReplFactory;
import com.facebook.stetho.inspector.helper.ObjectIdMapper;
import com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.json.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import org.json.JSONException;
import org.json.JSONObject;

public class Runtime implements ChromeDevtoolsDomain {
    static class CallArgument {
        public String objectId;
        public ObjectType type;
        public Object value;

    }

    static class CallFunctionOnRequest {
        public List arguments;
        public Boolean doNotPauseOnExceptionsAndMuteConsole;
        public String functionDeclaration;
        public Boolean generatePreview;
        public String objectId;
        public Boolean returnByValue;

    }

    static class CallFunctionOnResponse implements JsonRpcResult {
        public RemoteObject result;
        public Boolean wasThrown;

        private CallFunctionOnResponse() {
        }

        CallFunctionOnResponse(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
        }
    }

    static class EvaluateRequest implements JsonRpcResult {
        public String expression;
        public String objectGroup;

    }

    static class EvaluateResponse implements JsonRpcResult {
        public ExceptionDetails exceptionDetails;
        public RemoteObject result;
        public boolean wasThrown;

        private EvaluateResponse() {
        }

        EvaluateResponse(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
        }
    }

    static class ExceptionDetails {
        public String text;

        private ExceptionDetails() {
        }

        ExceptionDetails(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
        }
    }

    static class GetPropertiesRequest implements JsonRpcResult {
        public String objectId;
        public boolean ownProperties;

    }

    static class GetPropertiesResponse implements JsonRpcResult {
        public List result;

        private GetPropertiesResponse() {
        }

        GetPropertiesResponse(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
        }
    }

    static class ObjectProtoContainer {
        public final Object object;

        public ObjectProtoContainer(Object object0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ObjectSubType extends Enum {
        private static final ObjectSubType[] $VALUES;
        public static final enum ObjectSubType ARRAY;
        public static final enum ObjectSubType DATE;
        public static final enum ObjectSubType ERROR;
        public static final enum ObjectSubType GENERATOR;
        public static final enum ObjectSubType ITERATOR;
        public static final enum ObjectSubType MAP;
        public static final enum ObjectSubType NODE;
        public static final enum ObjectSubType NULL;
        public static final enum ObjectSubType REGEXP;
        public static final enum ObjectSubType SET;
        private final String mProtocolValue;

        static {
            ObjectSubType.ARRAY = new ObjectSubType("ARRAY", 0, "array");
            ObjectSubType.NULL = new ObjectSubType("NULL", 1, "null");
            ObjectSubType.NODE = new ObjectSubType("NODE", 2, "node");
            ObjectSubType.REGEXP = new ObjectSubType("REGEXP", 3, "regexp");
            ObjectSubType.DATE = new ObjectSubType("DATE", 4, "date");
            ObjectSubType.MAP = new ObjectSubType("MAP", 5, "map");
            ObjectSubType.SET = new ObjectSubType("SET", 6, "set");
            ObjectSubType.ITERATOR = new ObjectSubType("ITERATOR", 7, "iterator");
            ObjectSubType.GENERATOR = new ObjectSubType("GENERATOR", 8, "generator");
            ObjectSubType.ERROR = new ObjectSubType("ERROR", 9, "error");
            ObjectSubType.$VALUES = new ObjectSubType[]{ObjectSubType.ARRAY, ObjectSubType.NULL, ObjectSubType.NODE, ObjectSubType.REGEXP, ObjectSubType.DATE, ObjectSubType.MAP, ObjectSubType.SET, ObjectSubType.ITERATOR, ObjectSubType.GENERATOR, ObjectSubType.ERROR};
        }

        private ObjectSubType(String s, int v, String s1) {
            super(s, v);
            this.mProtocolValue = s1;
        }

        public String getProtocolValue() {
        }

        public static ObjectSubType valueOf(String s) {
        }

        public static ObjectSubType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ObjectType extends Enum {
        private static final ObjectType[] $VALUES;
        public static final enum ObjectType BOOLEAN;
        public static final enum ObjectType FUNCTION;
        public static final enum ObjectType NUMBER;
        public static final enum ObjectType OBJECT;
        public static final enum ObjectType STRING;
        public static final enum ObjectType SYMBOL;
        public static final enum ObjectType UNDEFINED;
        private final String mProtocolValue;

        static {
        }

        private ObjectType(String s, int v, String s1) {
            super(s, v);
            this.mProtocolValue = s1;
        }

        public String getProtocolValue() {
        }

        public static ObjectType valueOf(String s) {
            return (ObjectType)Enum.valueOf(ObjectType.class, s);
        }

        public static ObjectType[] values() {
        }
    }

    static class PropertyDescriptor {
        public final boolean configurable;
        public final boolean enumerable;
        public final boolean isOwn;
        public String name;
        public RemoteObject value;
        public final boolean writable;

        private PropertyDescriptor() {
        }

        PropertyDescriptor(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
        }
    }

    public static class RemoteObject {
        public String className;
        public String description;
        public String objectId;
        public ObjectSubType subtype;
        public ObjectType type;
        public Object value;

    }

    static class Session {
        private final ObjectMapper mObjectMapper;
        private final ObjectIdMapper mObjects;
        private RuntimeRepl mRepl;

        private Session() {
        }

        Session(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
        }

        private List arrayToList(Object object0) {
        }

        private EvaluateResponse buildExceptionResponse(Object object0) {
        }

        private EvaluateResponse buildNormalResponse(Object object0) {
        }

        public EvaluateResponse evaluate(RuntimeReplFactory runtimeReplFactory0, JSONObject jSONObject0) {
        }

        public Object getObjectOrThrow(String s) throws JsonRpcException {
        }

        public ObjectIdMapper getObjects() {
        }

        public GetPropertiesResponse getProperties(JSONObject jSONObject0) throws JsonRpcException {
        }

        private GetPropertiesResponse getPropertiesForIterable(Iterable iterable0, boolean z) {
            String s;
            int v1;
            GetPropertiesResponse runtime$GetPropertiesResponse0 = new GetPropertiesResponse(null);
            ArrayList arrayList0 = new ArrayList();
            int v = 0;
            for(Object object0: iterable0) {
                PropertyDescriptor runtime$PropertyDescriptor0 = new PropertyDescriptor(null);
                if(z) {
                    v1 = v + 1;
                    s = String.valueOf(v);
                }
                else {
                    v1 = v;
                    s = null;
                }
                runtime$PropertyDescriptor0.name = s;
                runtime$PropertyDescriptor0.value = this.objectForRemote(object0);
                arrayList0.add(runtime$PropertyDescriptor0);
                v = v1;
            }
            runtime$GetPropertiesResponse0.result = arrayList0;
            return runtime$GetPropertiesResponse0;
        }

        private GetPropertiesResponse getPropertiesForMap(Object object0) {
        }

        private GetPropertiesResponse getPropertiesForObject(Object object0) {
        }

        private GetPropertiesResponse getPropertiesForProtoContainer(ObjectProtoContainer runtime$ObjectProtoContainer0) {
        }

        @Nonnull
        private RuntimeRepl getRepl(RuntimeReplFactory runtimeReplFactory0) {
            RuntimeRepl runtimeRepl0;
            synchronized(this) {
                if(this.mRepl == null) {
                    this.mRepl = runtimeReplFactory0.newInstance();
                }
                runtimeRepl0 = this.mRepl;
            }
            return runtimeRepl0;
        }

        public RemoteObject objectForRemote(Object object0) {
        }
    }

    private final ObjectMapper mObjectMapper;
    private final RuntimeReplFactory mReplFactory;
    private static final Map sSessions;

    static {
    }

    public Runtime() {

        class com.facebook.stetho.inspector.protocol.module.Runtime.1 implements RuntimeReplFactory {
            @Override  // com.facebook.stetho.inspector.console.RuntimeReplFactory
            public RuntimeRepl newInstance() {

                class com.facebook.stetho.inspector.protocol.module.Runtime.1.1 implements RuntimeRepl {
                    com.facebook.stetho.inspector.protocol.module.Runtime.1.1(com.facebook.stetho.inspector.protocol.module.Runtime.1 runtime$10) {
                    }

                    @Override  // com.facebook.stetho.inspector.console.RuntimeRepl
                    public Object evaluate(String s) throws Throwable {
                        return "Not supported with legacy Runtime module";
                    }
                }

            }
        }

    }

    public Runtime(Context context0) {
    }

    public Runtime(RuntimeReplFactory runtimeReplFactory0) {
        this.mObjectMapper = new ObjectMapper();
        this.mReplFactory = runtimeReplFactory0;
    }

    static Map access$100() {
    }

    static String access$300(Object object0) {
    }

    public CallFunctionOnResponse callFunctionOn(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JsonRpcException {
    }

    public JsonRpcResult evaluate(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public JsonRpcResult getProperties(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JsonRpcException {
    }

    private static String getPropertyClassName(Object object0) {
    }

    private static Session getSession(JsonRpcPeer jsonRpcPeer0) {

        final class com.facebook.stetho.inspector.protocol.module.Runtime.2 implements DisconnectReceiver {
            final JsonRpcPeer val$peer;

            com.facebook.stetho.inspector.protocol.module.Runtime.2(JsonRpcPeer jsonRpcPeer0) {
            }

            @Override  // com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver
            public void onDisconnect() {
                Runtime.access$100().remove(this.val$peer);
            }
        }

    }

    public static int mapObject(JsonRpcPeer jsonRpcPeer0, Object object0) {
    }

    public void releaseObject(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JSONException {
    }

    public void releaseObjectGroup(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }
}

