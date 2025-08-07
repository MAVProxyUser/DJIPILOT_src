package com.dji.active;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActiveInjectManager extends Enum {
    IActiveInject activeInject;
    private static final ActiveInjectManager[] bGl;
    public static final enum ActiveInjectManager getInstance;

    static {
    }

    private ActiveInjectManager(String s, int v) {
    }

    public IActiveInject getActiveInject() {
    }

    public void setActiveInject(IActiveInject iActiveInject0) {
    }

    public static ActiveInjectManager valueOf(String s) {
    }

    public static ActiveInjectManager[] values() {
    }
}

