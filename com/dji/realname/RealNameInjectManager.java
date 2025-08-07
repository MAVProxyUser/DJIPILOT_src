package com.dji.realname;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RealNameInjectManager extends Enum {
    public static final enum RealNameInjectManager getInstance;
    private static final RealNameInjectManager[] hgY;
    IRealNameInject realNameInject;

    static {
    }

    private RealNameInjectManager(String s, int v) {
    }

    public IRealNameInject getRealNameInject() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.realNameInject;
    }

    public void setRealNameInject(IRealNameInject iRealNameInject0) {
    }

    public static RealNameInjectManager valueOf(String s) {
    }

    public static RealNameInjectManager[] values() {
    }
}

