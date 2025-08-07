package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AppActivationState extends Enum {
    public interface AppActivationStateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationState arg1);
    }

    public static final enum AppActivationState ACTIVATED;
    public static final enum AppActivationState LOGIN_REQUIRED;
    public static final enum AppActivationState NOT_SUPPORTED;
    public static final enum AppActivationState UNKNOWN;
    private static final AppActivationState[] dkR;

    static {
    }

    private AppActivationState(String s, int v) {
        super(s, v);
    }

    public static AppActivationState valueOf(String s) {
    }

    public static AppActivationState[] values() {
    }
}

