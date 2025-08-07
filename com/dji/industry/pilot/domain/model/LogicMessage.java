package com.dji.industry.pilot.domain.model;

public class LogicMessage {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type ERROR;
        public static final enum Type GOOD;
        public static final enum Type OFFLINE;
        public static final enum Type WARNING;
        private static final Type[] dnc;
        private final int value;

        static {
            Type.OFFLINE = new Type("OFFLINE", 0, 0);
            Type.GOOD = new Type("GOOD", 1, 1);
            Type.WARNING = new Type("WARNING", 2, 2);
            Type.ERROR = new Type("ERROR", 3, 3);
            Type.dnc = new Type[]{Type.OFFLINE, Type.GOOD, Type.WARNING, Type.ERROR};
        }

        private Type(String s, int v, int v1) {
        }

        public static Type find(int v) {
        }

        public int getValue() {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
            return (Type[])Type.dnc.clone();
        }
    }

    private final String description;
    private final Type dnb;
    private final long flag;
    private final boolean shouldBlink;
    private final String title;

    public LogicMessage(Type logicMessage$Type0, String s, String s1) {
    }

    public LogicMessage(Type logicMessage$Type0, boolean z, String s, long v) {
    }

    public LogicMessage(Type logicMessage$Type0, boolean z, String s, String s1, long v) {
    }

    public Type aqd() {
        return this.dnb;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getDescription() {
    }

    public long getFlag() {
    }

    public String getTitle() {
    }

    @Override
    public int hashCode() {
    }

    public boolean shouldBlink() {
    }
}

