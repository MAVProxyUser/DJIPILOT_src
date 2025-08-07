package com.google.protobuf;

import java.io.IOException;
import java.util.Map.Entry;

public class MapEntryLite {
    static class Metadata {
        public final Object defaultKey;
        public final Object defaultValue;
        public final FieldType keyType;
        public final FieldType valueType;

        public Metadata(FieldType wireFormat$FieldType0, Object object0, FieldType wireFormat$FieldType1, Object object1) {
        }
    }

    private static final int KEY_FIELD_NUMBER;
    private static final int VALUE_FIELD_NUMBER;
    private final Object key;
    private final Metadata metadata;
    private final Object value;

    private MapEntryLite(Metadata mapEntryLite$Metadata0, Object object0, Object object1) {
        this.metadata = mapEntryLite$Metadata0;
        this.key = object0;
        this.value = object1;
    }

    private MapEntryLite(FieldType wireFormat$FieldType0, Object object0, FieldType wireFormat$FieldType1, Object object1) {
    }

    public int computeMessageSize(int v, Object object0, Object object1) {
    }

    static int computeSerializedSize(Metadata mapEntryLite$Metadata0, Object object0, Object object1) {
    }

    public Object getKey() {
        return this.key;
    }

    Metadata getMetadata() {
    }

    public Object getValue() {
    }

    public static MapEntryLite newDefaultInstance(FieldType wireFormat$FieldType0, Object object0, FieldType wireFormat$FieldType1, Object object1) {
    }

    static Map.Entry parseEntry(CodedInputStream codedInputStream0, Metadata mapEntryLite$Metadata0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public Map.Entry parseEntry(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    static Object parseField(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, FieldType wireFormat$FieldType0, Object object0) throws IOException {
    }

    public void parseInto(MapFieldLite mapFieldLite0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public void serializeTo(CodedOutputStream codedOutputStream0, int v, Object object0, Object object1) throws IOException {
    }

    static void writeTo(CodedOutputStream codedOutputStream0, Metadata mapEntryLite$Metadata0, Object object0, Object object1) throws IOException {
    }

    class com.google.protobuf.MapEntryLite.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            com.google.protobuf.MapEntryLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[FieldType.values().length];
            try {
                com.google.protobuf.MapEntryLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.MESSAGE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.MapEntryLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.ENUM.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.MapEntryLite.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.GROUP.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

