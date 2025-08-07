package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

class MessageReflection {
    static class BuilderAdapter implements MergeTarget {
        private final Builder builder;

        public BuilderAdapter(Builder message$Builder0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            this.builder.addRepeatedField(descriptors$FieldDescriptor0, object0);
            return this;
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public ExtensionInfo findExtensionByName(ExtensionRegistry extensionRegistry0, String s) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public ExtensionInfo findExtensionByNumber(ExtensionRegistry extensionRegistry0, Descriptor descriptors$Descriptor0, int v) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object finish() {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public ContainerType getContainerType() {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.builder.getField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Utf8Validation getUtf8Validation(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget newEmptyTargetForField(FieldDescriptor descriptors$FieldDescriptor0, Message message0) {
            return message0 == null ? new BuilderAdapter(this.builder.newBuilderForField(descriptors$FieldDescriptor0)) : new BuilderAdapter(message0.newBuilderForType());
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget newMergeTargetForField(FieldDescriptor descriptors$FieldDescriptor0, Message message0) {
            Builder message$Builder0 = message0 == null ? this.builder.newBuilderForField(descriptors$FieldDescriptor0) : message0.newBuilderForType();
            if(!descriptors$FieldDescriptor0.isRepeated()) {
                Message message1 = (Message)this.getField(descriptors$FieldDescriptor0);
                if(message1 != null) {
                    message$Builder0.mergeFrom(message1);
                }
            }
            return new BuilderAdapter(message$Builder0);
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object parseGroup(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, FieldDescriptor descriptors$FieldDescriptor0, Message message0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object parseMessage(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, FieldDescriptor descriptors$FieldDescriptor0, Message message0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object parseMessageFromBytes(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0, FieldDescriptor descriptors$FieldDescriptor0, Message message0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }
    }

    static class ExtensionAdapter implements MergeTarget {
        private final FieldSet extensions;

        ExtensionAdapter(FieldSet fieldSet0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public ExtensionInfo findExtensionByName(ExtensionRegistry extensionRegistry0, String s) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public ExtensionInfo findExtensionByNumber(ExtensionRegistry extensionRegistry0, Descriptor descriptors$Descriptor0, int v) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object finish() {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public ContainerType getContainerType() {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.extensions.getField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
            return null;
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Utf8Validation getUtf8Validation(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget newEmptyTargetForField(FieldDescriptor descriptors$FieldDescriptor0, Message message0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget newMergeTargetForField(FieldDescriptor descriptors$FieldDescriptor0, Message message0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object parseGroup(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, FieldDescriptor descriptors$FieldDescriptor0, Message message0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object parseMessage(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, FieldDescriptor descriptors$FieldDescriptor0, Message message0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public Object parseMessageFromBytes(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0, FieldDescriptor descriptors$FieldDescriptor0, Message message0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.MessageReflection$MergeTarget
        public MergeTarget setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }
    }

    interface MergeTarget {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class ContainerType extends Enum {
            private static final ContainerType[] $VALUES;
            public static final enum ContainerType EXTENSION_SET;
            public static final enum ContainerType MESSAGE;

            static {
            }

            private ContainerType(String s, int v) {
                super(s, v);
            }

            public static ContainerType valueOf(String s) {
            }

            public static ContainerType[] values() {
                return (ContainerType[])ContainerType.$VALUES.clone();
            }
        }

        MergeTarget addRepeatedField(FieldDescriptor arg1, Object arg2);

        MergeTarget clearField(FieldDescriptor arg1);

        MergeTarget clearOneof(OneofDescriptor arg1);

        ExtensionInfo findExtensionByName(ExtensionRegistry arg1, String arg2);

        ExtensionInfo findExtensionByNumber(ExtensionRegistry arg1, Descriptor arg2, int arg3);

        Object finish();

        ContainerType getContainerType();

        Descriptor getDescriptorForType();

        Object getField(FieldDescriptor arg1);

        FieldDescriptor getOneofFieldDescriptor(OneofDescriptor arg1);

        Utf8Validation getUtf8Validation(FieldDescriptor arg1);

        boolean hasField(FieldDescriptor arg1);

        boolean hasOneof(OneofDescriptor arg1);

        MergeTarget newEmptyTargetForField(FieldDescriptor arg1, Message arg2);

        MergeTarget newMergeTargetForField(FieldDescriptor arg1, Message arg2);

        Object parseGroup(CodedInputStream arg1, ExtensionRegistryLite arg2, FieldDescriptor arg3, Message arg4) throws IOException;

        Object parseMessage(CodedInputStream arg1, ExtensionRegistryLite arg2, FieldDescriptor arg3, Message arg4) throws IOException;

        Object parseMessageFromBytes(ByteString arg1, ExtensionRegistryLite arg2, FieldDescriptor arg3, Message arg4) throws IOException;

        MergeTarget setField(FieldDescriptor arg1, Object arg2);

        MergeTarget setRepeatedField(FieldDescriptor arg1, int arg2, Object arg3);
    }

    static String delimitWithCommas(List list0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: list0) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(((String)object0));
        }
        return stringBuilder0.toString();
    }

    private static void eagerlyMergeMessageSetExtension(CodedInputStream codedInputStream0, ExtensionInfo extensionRegistry$ExtensionInfo0, ExtensionRegistryLite extensionRegistryLite0, MergeTarget messageReflection$MergeTarget0) throws IOException {
        Object object0 = messageReflection$MergeTarget0.parseMessage(codedInputStream0, extensionRegistryLite0, extensionRegistry$ExtensionInfo0.descriptor, extensionRegistry$ExtensionInfo0.defaultInstance);
        messageReflection$MergeTarget0.setField(extensionRegistry$ExtensionInfo0.descriptor, object0);
    }

    static List findMissingFields(MessageOrBuilder messageOrBuilder0) {
    }

    private static void findMissingFields(MessageOrBuilder messageOrBuilder0, String s, List list0) {
    }

    static int getSerializedSize(Message message0, Map map0) {
        boolean z = message0.getDescriptorForType().getOptions().getMessageSetWireFormat();
        Iterator iterator0 = map0.entrySet().iterator();
        int v;
        for(v = 0; iterator0.hasNext(); v += (!z || !descriptors$FieldDescriptor0.isExtension() || descriptors$FieldDescriptor0.getType() != Type.MESSAGE || (descriptors$FieldDescriptor0.isRepeated()) ? FieldSet.computeFieldSize(descriptors$FieldDescriptor0, object1) : CodedOutputStream.computeMessageSetExtensionSize(descriptors$FieldDescriptor0.getNumber(), ((Message)object1)))) {
            Object object0 = iterator0.next();
            FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)((Map.Entry)object0).getKey();
            Object object1 = ((Map.Entry)object0).getValue();
        }
        UnknownFieldSet unknownFieldSet0 = message0.getUnknownFields();
        return z ? v + unknownFieldSet0.getSerializedSizeAsMessageSet() : v + unknownFieldSet0.getSerializedSize();
    }

    static boolean isInitialized(MessageOrBuilder messageOrBuilder0) {
    }

    static boolean mergeFieldFrom(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, Descriptor descriptors$Descriptor0, MergeTarget messageReflection$MergeTarget0, int v) throws IOException {
    }

    private static void mergeMessageSetExtensionFromBytes(ByteString byteString0, ExtensionInfo extensionRegistry$ExtensionInfo0, ExtensionRegistryLite extensionRegistryLite0, MergeTarget messageReflection$MergeTarget0) throws IOException {
    }

    private static void mergeMessageSetExtensionFromCodedStream(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, Descriptor descriptors$Descriptor0, MergeTarget messageReflection$MergeTarget0) throws IOException {
    }

    private static String subMessagePrefix(String s, FieldDescriptor descriptors$FieldDescriptor0, int v) {
    }

    static void writeMessageTo(Message message0, Map map0, CodedOutputStream codedOutputStream0, boolean z) throws IOException {
    }

    class com.google.protobuf.MessageReflection.1 {
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
        }
    }

}

