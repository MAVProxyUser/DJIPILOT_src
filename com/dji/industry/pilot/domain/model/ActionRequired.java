package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActionRequired extends Enum {
    public static final enum ActionRequired FLY_CAUTIOUSLY;
    public static final enum ActionRequired NO_ACTION_REQUIRED;
    public static final enum ActionRequired RESTART;
    private static final ActionRequired[] dkF;
    private final int value;

    static {
    }

    private ActionRequired(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.value == v;
    }

    public static ActionRequired find(int v) {
        ActionRequired actionRequired0 = ActionRequired.NO_ACTION_REQUIRED;
        for(int v1 = 0; v1 < ActionRequired.values().length; ++v1) {
            if(ActionRequired.values()[v1]._equals(v)) {
                return ActionRequired.values()[v1];
            }
        }
        return actionRequired0;
    }

    public int value() {
    }

    public static ActionRequired valueOf(String s) {
        return (ActionRequired)Enum.valueOf(ActionRequired.class, s);
    }

    public static ActionRequired[] values() {
    }
}

