package com.google.protobuf;

import java.io.IOException;
import java.util.Map.Entry;

public final class ExtensionSchemaFull extends ExtensionSchema {
    private static final long EXTENSION_FIELD_OFFSET;

    static {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    int extensionNumber(Map.Entry map$Entry0) {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite0, MessageLite messageLite0, int v) {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    public FieldSet getExtensions(Object object0) {
        return (FieldSet)UnsafeUtil.getObject(object0, ExtensionSchemaFull.EXTENSION_FIELD_OFFSET);
    }

    private static long getExtensionsFieldOffset() {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    FieldSet getMutableExtensions(Object object0) {
        FieldSet fieldSet0 = this.getExtensions(object0);
        if(fieldSet0.isImmutable()) {
            fieldSet0 = fieldSet0.clone();
            this.setExtensions(object0, fieldSet0);
        }
        return fieldSet0;
    }

    @Override  // com.google.protobuf.ExtensionSchema
    boolean hasExtensions(MessageLite messageLite0) {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    void makeImmutable(Object object0) {
        this.getExtensions(object0).makeImmutable();
    }

    @Override  // com.google.protobuf.ExtensionSchema
    Object parseExtension(Reader reader0, Object object0, ExtensionRegistryLite extensionRegistryLite0, FieldSet fieldSet0, Object object1, UnknownFieldSchema unknownFieldSchema0) throws IOException {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    void parseLengthPrefixedMessageSetItem(Reader reader0, Object object0, ExtensionRegistryLite extensionRegistryLite0, FieldSet fieldSet0) throws IOException {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    void parseMessageSetItem(ByteString byteString0, Object object0, ExtensionRegistryLite extensionRegistryLite0, FieldSet fieldSet0) throws IOException {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    void serializeExtension(Writer writer0, Map.Entry map$Entry0) throws IOException {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    void setExtensions(Object object0, FieldSet fieldSet0) {
    }

    class com.google.protobuf.ExtensionSchemaFull.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
        }
    }

}

