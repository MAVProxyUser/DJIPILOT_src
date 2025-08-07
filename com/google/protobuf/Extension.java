package com.google.protobuf;

public abstract class Extension extends ExtensionLite {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExtensionType extends Enum {
        private static final ExtensionType[] $VALUES;
        public static final enum ExtensionType IMMUTABLE;
        public static final enum ExtensionType MUTABLE;
        public static final enum ExtensionType PROTO1;

        static {
        }

        private ExtensionType(String s, int v) {
        }

        public static ExtensionType valueOf(String s) {
            return (ExtensionType)Enum.valueOf(ExtensionType.class, s);
        }

        public static ExtensionType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MessageType extends Enum {
        private static final MessageType[] $VALUES;
        public static final enum MessageType PROTO1;
        public static final enum MessageType PROTO2;

        static {
        }

        private MessageType(String s, int v) {
            super(s, v);
        }

        public static MessageType valueOf(String s) {
        }

        public static MessageType[] values() {
        }
    }

    protected abstract Object fromReflectionType(Object arg1);

    public abstract FieldDescriptor getDescriptor();

    protected abstract ExtensionType getExtensionType();

    public abstract Message getMessageDefaultInstance();

    @Override  // com.google.protobuf.ExtensionLite
    public MessageLite getMessageDefaultInstance() {
    }

    public MessageType getMessageType() {
        return MessageType.PROTO2;
    }

    @Override  // com.google.protobuf.ExtensionLite
    final boolean isLite() {
    }

    protected abstract Object singularFromReflectionType(Object arg1);

    protected abstract Object singularToReflectionType(Object arg1);

    protected abstract Object toReflectionType(Object arg1);
}

