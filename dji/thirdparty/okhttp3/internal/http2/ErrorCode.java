package dji.thirdparty.okhttp3.internal.http2;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ErrorCode extends Enum {
    private static final ErrorCode[] $VALUES;
    public static final enum ErrorCode CANCEL;
    public static final enum ErrorCode COMPRESSION_ERROR;
    public static final enum ErrorCode CONNECT_ERROR;
    public static final enum ErrorCode ENHANCE_YOUR_CALM;
    public static final enum ErrorCode FLOW_CONTROL_ERROR;
    public static final enum ErrorCode HTTP_1_1_REQUIRED;
    public static final enum ErrorCode INADEQUATE_SECURITY;
    public static final enum ErrorCode INTERNAL_ERROR;
    public static final enum ErrorCode NO_ERROR;
    public static final enum ErrorCode PROTOCOL_ERROR;
    public static final enum ErrorCode REFUSED_STREAM;
    public final int httpCode;

    static {
    }

    private ErrorCode(String s, int v, int v1) {
        super(s, v);
        this.httpCode = v1;
    }

    public static ErrorCode fromHttp2(int v) {
    }

    public static ErrorCode valueOf(String s) {
    }

    public static ErrorCode[] values() {
    }
}

