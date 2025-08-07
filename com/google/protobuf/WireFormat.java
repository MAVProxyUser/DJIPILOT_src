package com.google.protobuf;

import java.io.IOException;

public final class WireFormat {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static class FieldType extends Enum {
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
            FieldType.DOUBLE = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            FieldType.FLOAT = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            FieldType.INT64 = new FieldType("INT64", 2, JavaType.LONG, 0);
            FieldType.UINT64 = new FieldType("UINT64", 3, JavaType.LONG, 0);
            FieldType.INT32 = new FieldType("INT32", 4, JavaType.INT, 0);
            FieldType.FIXED64 = new FieldType("FIXED64", 5, JavaType.LONG, 1);
            FieldType.FIXED32 = new FieldType("FIXED32", 6, JavaType.INT, 5);
            FieldType.BOOL = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            FieldType.STRING = new FieldType("STRING", 8, JavaType.STRING, 2) {
                @Override  // com.google.protobuf.WireFormat$FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            FieldType.GROUP = new FieldType("GROUP", 9, JavaType.MESSAGE, 3) {
                @Override  // com.google.protobuf.WireFormat$FieldType
                public boolean isPackable() {
                }
            };
            FieldType.MESSAGE = new FieldType("MESSAGE", 10, JavaType.MESSAGE, 2) {
                @Override  // com.google.protobuf.WireFormat$FieldType
                public boolean isPackable() {
                }
            };
            FieldType.BYTES = new FieldType("BYTES", 11, JavaType.BYTE_STRING, 2) {
                {
                    super(s, v, wireFormat$JavaType0, v1, null);
                }

                @Override  // com.google.protobuf.WireFormat$FieldType
                public boolean isPackable() {
                }
            };
            FieldType.UINT32 = new FieldType("UINT32", 12, JavaType.INT, 0);
            FieldType.ENUM = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            FieldType.SFIXED32 = new FieldType("SFIXED32", 14, JavaType.INT, 5);
            FieldType.SFIXED64 = new FieldType("SFIXED64", 15, JavaType.LONG, 1);
            FieldType.SINT32 = new FieldType("SINT32", 16, JavaType.INT, 0);
            FieldType.SINT64 = new FieldType("SINT64", 17, JavaType.LONG, 0);
            FieldType.$VALUES = new FieldType[]{FieldType.DOUBLE, FieldType.FLOAT, FieldType.INT64, FieldType.UINT64, FieldType.INT32, FieldType.FIXED64, FieldType.FIXED32, FieldType.BOOL, FieldType.STRING, FieldType.GROUP, FieldType.MESSAGE, FieldType.BYTES, FieldType.UINT32, FieldType.ENUM, FieldType.SFIXED32, FieldType.SFIXED64, FieldType.SINT32, FieldType.SINT64};
        }

        private FieldType(String s, int v, JavaType wireFormat$JavaType0, int v1) {
        }

        FieldType(String s, int v, JavaType wireFormat$JavaType0, int v1, com.google.protobuf.WireFormat.1 wireFormat$10) {
        }

        public JavaType getJavaType() {
        }

        public int getWireType() {
        }

        public boolean isPackable() {
        }

        public static FieldType valueOf(String s) {
            return (FieldType)Enum.valueOf(FieldType.class, s);
        }

        public static FieldType[] values() {
            return (FieldType[])FieldType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JavaType extends Enum {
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
            super(s, v);
            this.defaultDefault = object0;
        }

        Object getDefaultDefault() {
        }

        public static JavaType valueOf(String s) {
        }

        public static JavaType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static abstract class Utf8Validation extends Enum {
        private static final Utf8Validation[] $VALUES;
        public static final enum Utf8Validation LAZY;
        public static final enum Utf8Validation LOOSE;
        public static final enum Utf8Validation STRICT;

        static {
        }

        private Utf8Validation(String s, int v) {
        }

        Utf8Validation(String s, int v, com.google.protobuf.WireFormat.1 wireFormat$10) {
        }

        abstract Object readString(CodedInputStream arg1) throws IOException;

        public static Utf8Validation valueOf(String s) {
            return (Utf8Validation)Enum.valueOf(Utf8Validation.class, s);
        }

        public static Utf8Validation[] values() {
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.protobuf.WireFormat.Utf8Validation.1 extends Utf8Validation {
            com.google.protobuf.WireFormat.Utf8Validation.1(String s, int v) {
            }

            @Override  // com.google.protobuf.WireFormat$Utf8Validation
            Object readString(CodedInputStream codedInputStream0) throws IOException {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.protobuf.WireFormat.Utf8Validation.2 extends Utf8Validation {
            com.google.protobuf.WireFormat.Utf8Validation.2(String s, int v) {
            }

            @Override  // com.google.protobuf.WireFormat$Utf8Validation
            Object readString(CodedInputStream codedInputStream0) throws IOException {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.google.protobuf.WireFormat.Utf8Validation.3 extends Utf8Validation {
            com.google.protobuf.WireFormat.Utf8Validation.3(String s, int v) {
            }

            @Override  // com.google.protobuf.WireFormat$Utf8Validation
            Object readString(CodedInputStream codedInputStream0) throws IOException {
            }
        }

    }

    static final int FIXED32_SIZE;
    static final int FIXED64_SIZE;
    static final int MAX_VARINT32_SIZE;
    static final int MAX_VARINT64_SIZE;
    static final int MAX_VARINT_SIZE;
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

    public static int getTagWireType(int v) {
    }

    static int makeTag(int v, int v1) {
    }

    static Object readPrimitiveField(CodedInputStream codedInputStream0, FieldType wireFormat$FieldType0, Utf8Validation wireFormat$Utf8Validation0) throws IOException {
    }

    class com.google.protobuf.WireFormat.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
        }
    }

}

