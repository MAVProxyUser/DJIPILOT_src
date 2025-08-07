package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class KeyState extends Enum {
    private static final KeyState[] $VALUES;
    public static final enum KeyState Disabled;
    public static final enum KeyState Enabled;
    public static final enum KeyState PendingDeletion;
    public static final enum KeyState PendingImport;
    public static final enum KeyState Unavailable;
    private static final Map enumMap;
    private String value;

    static {
        KeyState.Enabled = new KeyState("Enabled", 0, "Enabled");
        KeyState.Disabled = new KeyState("Disabled", 1, "Disabled");
        KeyState.PendingDeletion = new KeyState("PendingDeletion", 2, "PendingDeletion");
        KeyState.PendingImport = new KeyState("PendingImport", 3, "PendingImport");
        KeyState.Unavailable = new KeyState("Unavailable", 4, "Unavailable");
        KeyState.$VALUES = new KeyState[]{KeyState.Enabled, KeyState.Disabled, KeyState.PendingDeletion, KeyState.PendingImport, KeyState.Unavailable};
        KeyState.enumMap = new HashMap();
        KeyState.enumMap.put("Enabled", KeyState.Enabled);
        KeyState.enumMap.put("Disabled", KeyState.Disabled);
        KeyState.enumMap.put("PendingDeletion", KeyState.PendingDeletion);
        KeyState.enumMap.put("PendingImport", KeyState.PendingImport);
        KeyState.enumMap.put("Unavailable", KeyState.Unavailable);
    }

    private KeyState(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public static KeyState fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static KeyState valueOf(String s) {
    }

    public static KeyState[] values() {
    }
}

