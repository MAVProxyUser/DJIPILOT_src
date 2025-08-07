package androidx.annotation;

public @interface InspectableProperty {
    public @interface EnumEntry {
        String name();

        int value();
    }

    public @interface FlagEntry {
        int mask();

        String name();

        int target();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ValueType extends Enum {
        public static final enum ValueType COLOR;
        public static final enum ValueType GRAVITY;
        public static final enum ValueType INFERRED;
        public static final enum ValueType INT_ENUM;
        public static final enum ValueType INT_FLAG;
        private static final ValueType[] Kkkkkkk;
        public static final enum ValueType NONE;
        public static final enum ValueType RESOURCE_ID;

        static {
        }

        private ValueType(String s, int v) {
        }

        public static ValueType valueOf(String s) {
        }

        public static ValueType[] values() {
        }
    }

    int attributeId();

    EnumEntry[] enumMapping();

    FlagEntry[] flagMapping();

    boolean hasAttributeId();

    String name();

    ValueType valueType();
}

