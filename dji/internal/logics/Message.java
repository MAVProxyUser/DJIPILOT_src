package dji.internal.logics;

import android.text.TextUtils;

public class Message {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type ERROR;
        public static final enum Type GOOD;
        public static final enum Type OFFLINE;
        public static final enum Type WARNING;
        private final int value;

        static {
        }

        private Type(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public int getValue() {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private final String description;
    private final long flag;
    private final boolean shouldBlink;
    private String title;
    private final Type type;

    public Message(Type message$Type0, String s, String s1) {
    }

    public Message(Type message$Type0, boolean z, String s, long v) {
    }

    public Message(Type message$Type0, boolean z, String s, String s1, long v) {
    }

    public boolean equals(Type message$Type0, String s, String s1) {
        return this.type != message$Type0 ? false : (TextUtils.equals(s, this.title)) && (TextUtils.equals(s1, this.description));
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

    public Type getType() {
    }

    @Override
    public int hashCode() {
    }

    void setTitle(String s) {
    }

    public boolean shouldBlink() {
    }
}

