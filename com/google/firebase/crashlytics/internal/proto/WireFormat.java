package com.google.firebase.crashlytics.internal.proto;

final class WireFormat {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static class FieldType extends Enum {
        private static final FieldType[] $VALUES;
        public static final enum FieldType BOOL;
        public static final enum FieldType BYTES;
        public static final enum FieldType DOUBLE;
        public static final enum FieldType ENUM;
        public static final enum FieldType FIXED32;
        public static final enum FieldType FIXED64;
        public static final enum FieldType FLOAT;
        public static final enum FieldType GROUP;
        public static final enum FieldType INT32;
        public static final enum FieldType INT64;
        public static final enum FieldType MESSAGE;
        public static final enum FieldType SFIXED32;
        public static final enum FieldType SFIXED64;
        public static final enum FieldType SINT32;
        public static final enum FieldType SINT64;
        public static final enum FieldType STRING;
        public static final enum FieldType UINT32;
        public static final enum FieldType UINT64;
        private final JavaType javaType;
        private final int wireType;

        static {
        }

        private FieldType(String s, int v, JavaType wireFormat$JavaType0, int v1) {
            super(s, v);
            this.javaType = wireFormat$JavaType0;
            this.wireType = v1;
        }

        FieldType(String s, int v, JavaType wireFormat$JavaType0, int v1, com.google.firebase.crashlytics.internal.proto.WireFormat.1 wireFormat$10) {
            this(s, v, wireFormat$JavaType0, v1);
        }

        public JavaType getJavaType() {
        }

        public int getWireType() {
        }

        public boolean isPackable() {
        }

        public static FieldType valueOf(String s) {
        }

        public static FieldType[] values() {
            return (FieldType[])FieldType.$VALUES.clone();
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.1 extends FieldType {
            com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.1(String s, int v, JavaType wireFormat$JavaType0, int v1) {
            }

            @Override  // com.google.firebase.crashlytics.internal.proto.WireFormat$FieldType
            public boolean isPackable() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.2 extends FieldType {
            com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.2(String s, int v, JavaType wireFormat$JavaType0, int v1) {
            }

            @Override  // com.google.firebase.crashlytics.internal.proto.WireFormat$FieldType
            public boolean isPackable() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.3 extends FieldType {
            com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.3(String s, int v, JavaType wireFormat$JavaType0, int v1) {
            }

            @Override  // com.google.firebase.crashlytics.internal.proto.WireFormat$FieldType
            public boolean isPackable() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.4 extends FieldType {
            com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.4(String s, int v, JavaType wireFormat$JavaType0, int v1) {
            }

            @Override  // com.google.firebase.crashlytics.internal.proto.WireFormat$FieldType
            public boolean isPackable() {
            }
        }

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class JavaType extends Enum {
        private static final JavaType[] $VALUES;
        public static final enum JavaType BOOLEAN;
        public static final enum JavaType BYTE_STRING;
        public static final enum JavaType DOUBLE;
        public static final enum JavaType ENUM;
        public static final enum JavaType FLOAT;
        public static final enum JavaType INT;
        public static final enum JavaType LONG;
        public static final enum JavaType MESSAGE;
        public static final enum JavaType STRING;
        private final Object defaultDefault;

        static {
        }

        private JavaType(String s, int v, Object object0) {
        }

        Object getDefaultDefault() {
        }

        public static JavaType valueOf(String s) {
        }

        public static JavaType[] values() {
        }
    }

    static final int MESSAGE_SET_ITEM;
    static final int MESSAGE_SET_ITEM_END_TAG;
    static final int MESSAGE_SET_ITEM_TAG;
    static final int MESSAGE_SET_MESSAGE;
    static final int MESSAGE_SET_MESSAGE_TAG;
    static final int MESSAGE_SET_TYPE_ID;
    static final int MESSAGE_SET_TYPE_ID_TAG;
    static final int TAG_TYPE_BITS;
    static final int TAG_TYPE_MASK;
    public static final int WIRETYPE_END_GROUP;
    public static final int WIRETYPE_FIXED32;
    public static final int WIRETYPE_FIXED64;
    public static final int WIRETYPE_LENGTH_DELIMITED;
    public static final int WIRETYPE_START_GROUP;
    public static final int WIRETYPE_VARINT;

    static {
    }

    public static int getTagFieldNumber(int v) {
    }

    static int getTagWireType(int v) {
    }

    static int makeTag(int v, int v1) {
    }

    class com.google.firebase.crashlytics.internal.proto.WireFormat.1 {
    }

}

