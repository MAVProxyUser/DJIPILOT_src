package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.inspector.console.ConsolePeerManager;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.annotation.JsonValue;
import org.json.JSONObject;

public class Console implements ChromeDevtoolsDomain {
    public static class CallFrame {
        public int columnNumber;
        public String functionName;
        public int lineNumber;
        public String url;

        public CallFrame() {
        }

        public CallFrame(String s, String s1, int v, int v1) {
        }
    }

    public static class ConsoleMessage {
        public MessageLevel level;
        public MessageSource source;
        public String text;

    }

    public static class MessageAddedRequest {
        public ConsoleMessage message;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MessageLevel extends Enum {
        private static final MessageLevel[] $VALUES;
        public static final enum MessageLevel DEBUG;
        public static final enum MessageLevel ERROR;
        public static final enum MessageLevel LOG;
        public static final enum MessageLevel WARNING;
        private final String mProtocolValue;

        static {
        }

        private MessageLevel(String s, int v, String s1) {
        }

        public String getProtocolValue() {
        }

        public static MessageLevel valueOf(String s) {
        }

        public static MessageLevel[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MessageSource extends Enum {
        private static final MessageSource[] $VALUES;
        public static final enum MessageSource APPCACHE;
        public static final enum MessageSource CONSOLE_API;
        public static final enum MessageSource CSS;
        public static final enum MessageSource JAVASCRIPT;
        public static final enum MessageSource NETWORK;
        public static final enum MessageSource OTHER;
        public static final enum MessageSource RENDERING;
        public static final enum MessageSource SECURITY;
        public static final enum MessageSource STORAGE;
        public static final enum MessageSource XML;
        private final String mProtocolValue;

        static {
        }

        private MessageSource(String s, int v, String s1) {
        }

        @JsonValue
        public String getProtocolValue() {
            return this.mProtocolValue;
        }

        public static MessageSource valueOf(String s) {
        }

        public static MessageSource[] values() {
        }
    }

    @ChromeDevtoolsMethod
    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        ConsolePeerManager.getOrCreateInstance().removePeer(jsonRpcPeer0);
    }

    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }
}

