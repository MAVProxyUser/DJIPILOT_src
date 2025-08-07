package com.facebook.stetho.inspector.jsonrpc.protocol;

import org.json.JSONObject;

public class JsonRpcError {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ErrorCode extends Enum {
        private static final ErrorCode[] $VALUES;
        public static final enum ErrorCode INTERNAL_ERROR;
        public static final enum ErrorCode INVALID_PARAMS;
        public static final enum ErrorCode INVALID_REQUEST;
        public static final enum ErrorCode METHOD_NOT_FOUND;
        public static final enum ErrorCode PARSER_ERROR;
        private final int mProtocolValue;

        static {
            ErrorCode.PARSER_ERROR = new ErrorCode("PARSER_ERROR", 0, -32700);
            ErrorCode.INVALID_REQUEST = new ErrorCode("INVALID_REQUEST", 1, -32600);
            ErrorCode.METHOD_NOT_FOUND = new ErrorCode("METHOD_NOT_FOUND", 2, 0xFFFF80A7);
            ErrorCode.INVALID_PARAMS = new ErrorCode("INVALID_PARAMS", 3, 0xFFFF80A6);
            ErrorCode.INTERNAL_ERROR = new ErrorCode("INTERNAL_ERROR", 4, 0xFFFF80A5);
            ErrorCode.$VALUES = new ErrorCode[]{ErrorCode.PARSER_ERROR, ErrorCode.INVALID_REQUEST, ErrorCode.METHOD_NOT_FOUND, ErrorCode.INVALID_PARAMS, ErrorCode.INTERNAL_ERROR};
        }

        private ErrorCode(String s, int v, int v1) {
            super(s, v);
            this.mProtocolValue = v1;
        }

        public int getProtocolValue() {
        }

        public static ErrorCode valueOf(String s) {
        }

        public static ErrorCode[] values() {
            return (ErrorCode[])ErrorCode.$VALUES.clone();
        }
    }

    public ErrorCode code;
    public JSONObject data;
    public String message;

    public JsonRpcError() {
    }

    public JsonRpcError(ErrorCode jsonRpcError$ErrorCode0, String s, JSONObject jSONObject0) {
    }
}

