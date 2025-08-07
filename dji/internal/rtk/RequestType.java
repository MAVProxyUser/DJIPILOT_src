package dji.internal.rtk;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RequestType extends Enum {
    public static final enum RequestType ACTIVATE_ACCOUNT;
    public static final enum RequestType ACTIVATE_PLAN_B;
    public static final enum RequestType DEVICE_BINDING;
    public static final enum RequestType RENEWAL_ORDER;
    public static final enum RequestType REQUEST_TO_USE;
    public static final enum RequestType RESET_DSS;
    public static final enum RequestType UNKNOWN;
    private static final RequestType[] jJz;
    private final int value;

    static {
        RequestType.DEVICE_BINDING = new RequestType("DEVICE_BINDING", 0, 1);
        RequestType.ACTIVATE_ACCOUNT = new RequestType("ACTIVATE_ACCOUNT", 1, 2);
        RequestType.REQUEST_TO_USE = new RequestType("REQUEST_TO_USE", 2, 3);
        RequestType.ACTIVATE_PLAN_B = new RequestType("ACTIVATE_PLAN_B", 3, 4);
        RequestType.RESET_DSS = new RequestType("RESET_DSS", 4, 5);
        RequestType.RENEWAL_ORDER = new RequestType("RENEWAL_ORDER", 5, 6);
        RequestType.UNKNOWN = new RequestType("UNKNOWN", 6, 0xFF);
        RequestType.jJz = new RequestType[]{RequestType.DEVICE_BINDING, RequestType.ACTIVATE_ACCOUNT, RequestType.REQUEST_TO_USE, RequestType.ACTIVATE_PLAN_B, RequestType.RESET_DSS, RequestType.RENEWAL_ORDER, RequestType.UNKNOWN};
    }

    private RequestType(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static RequestType find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static RequestType valueOf(String s) {
    }

    public static RequestType[] values() {
    }
}

