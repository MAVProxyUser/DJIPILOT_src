package com.dji.industry.pilot.upgrade2.firmware.models;

public class ComponentVersion {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type ADAPTERS;
        public static final enum Type AIRCRAFT;
        public static final enum Type BATTERY;
        public static final enum Type CAMERA;
        public static final enum Type GIMBAL;
        public static final enum Type REMOTE_CONTROLLER;
        public static final enum Type UNKNOWN;
        private static final Type[] gBI;
        int value;

        static {
        }

        private Type(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
            return (Type[])Type.gBI.clone();
        }
    }

    private Type gBD;
    private int gBE;
    private String gBF;
    private boolean gBG;
    private boolean gBH;
    private String mName;
    private String mVersion;

    public ComponentVersion(Type componentVersion$Type0, int v, String s, String s1, String s2, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type componentVersion$Type0) {
    }

    public int apl() {
        return this.gBE;
    }

    public Type bMm() {
        return this.gBD;
    }

    public String bMn() {
    }

    public boolean bMo() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getName() {
    }

    public String getVersion() {
        return this.mVersion;
    }

    @Override
    public int hashCode() {
    }

    public boolean isLatest() {
    }

    public void lM(String s) {
    }

    public void la(boolean z) {
    }

    public void lb(boolean z) {
    }

    public void setIconRes(int v) {
    }

    public void setName(String s) {
    }

    public void setVersion(String s) {
        this.mVersion = s;
    }
}

