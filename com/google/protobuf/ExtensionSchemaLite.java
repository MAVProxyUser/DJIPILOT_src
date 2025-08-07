package com.google.protobuf;

import java.io.IOException;
import java.util.Map.Entry;

final class ExtensionSchemaLite extends ExtensionSchema {
    @Override  // com.google.protobuf.ExtensionSchema
    int extensionNumber(Map.Entry map$Entry0) {
        return ((ExtensionDescriptor)map$Entry0.getKey()).getNumber();
    }

    @Override  // com.google.protobuf.ExtensionSchema
    Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite0, MessageLite messageLite0, int v) {
        return extensionRegistryLite0.findLiteExtensionByNumber(messageLite0, v);
    }

    @Override  // com.google.protobuf.ExtensionSchema
    FieldSet getExtensions(Object object0) {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    FieldSet getMutableExtensions(Object object0) {
        return ((ExtendableMessage)object0).ensureExtensionsAreMutable();
    }

    @Override  // com.google.protobuf.ExtensionSchema
    boolean hasExtensions(MessageLite messageLite0) {
    }

    @Override  // com.google.protobuf.ExtensionSchema
    void makeImmutable(Object object0) {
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

    class com.google.protobuf.ExtensionSchemaLite.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[FieldType.values().length];
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.DOUBLE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FLOAT.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT64.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT64.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT32.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED64.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED32.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BOOL.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT32.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED32.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED64.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT32.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT64.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.ENUM.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BYTES.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.STRING.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.GROUP.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.ExtensionSchemaLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.MESSAGE.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

