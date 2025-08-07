package dji.common.realname;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AppActivationState extends Enum {
    public interface AppActivationStateListener {
        void onUpdate(AppActivationState arg1);
    }

    private static final AppActivationState[] $VALUES;
    public static final enum AppActivationState ACTIVATED;
    public static final enum AppActivationState LOGIN_REQUIRED;
    public static final enum AppActivationState NOT_SUPPORTED;
    public static final enum AppActivationState UNKNOWN;

    static {
    }

    private AppActivationState(String s, int v) {
    }

    public static AppActivationState valueOf(String s) {
    }

    public static AppActivationState[] values() {
    }
}

