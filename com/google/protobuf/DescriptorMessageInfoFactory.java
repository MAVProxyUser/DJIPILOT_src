package com.google.protobuf;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public final class DescriptorMessageInfoFactory implements MessageInfoFactory {
    static class IsInitializedCheckAnalyzer {
        static class Node {
            StronglyConnectedComponent component;
            final Descriptor descriptor;
            final int index;
            int lowLink;

            Node(Descriptor descriptors$Descriptor0, int v) {
            }
        }

        static class StronglyConnectedComponent {
            final List messages;
            boolean needsIsInitializedCheck;

            private StronglyConnectedComponent() {
            }

            StronglyConnectedComponent(com.google.protobuf.DescriptorMessageInfoFactory.1 descriptorMessageInfoFactory$10) {
            }
        }

        private int index;
        private final Map nodeCache;
        private final Map resultCache;
        private final Stack stack;

        private void analyze(StronglyConnectedComponent descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$StronglyConnectedComponent0) {
        }

        private Node dfs(Descriptor descriptors$Descriptor0) {
            int v = this.index;
            this.index = v + 1;
            Node descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0 = new Node(descriptors$Descriptor0, v);
            this.stack.push(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0);
            this.nodeCache.put(descriptors$Descriptor0, descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0);
            for(Object object0: descriptors$Descriptor0.getFields()) {
                FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)object0;
                if(descriptors$FieldDescriptor0.getJavaType() != JavaType.MESSAGE) {
                    continue;
                }
                Descriptor descriptors$Descriptor1 = descriptors$FieldDescriptor0.getMessageType();
                Node descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node1 = (Node)this.nodeCache.get(descriptors$Descriptor1);
                if(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node1 == null) {
                    Node descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node2 = this.dfs(descriptors$FieldDescriptor0.getMessageType());
                    descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0.lowLink = Math.min(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0.lowLink, descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node2.lowLink);
                    continue;
                }
                if(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node1.component != null) {
                    continue;
                }
                descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0.lowLink = Math.min(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0.lowLink, descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node1.lowLink);
            }
            if(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0.index == descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0.lowLink) {
                StronglyConnectedComponent descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$StronglyConnectedComponent0 = new StronglyConnectedComponent(null);
                do {
                    Node descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node3 = (Node)this.stack.pop();
                    descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node3.component = descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$StronglyConnectedComponent0;
                    descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$StronglyConnectedComponent0.messages.add(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node3.descriptor);
                }
                while(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node3 != descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0);
                this.analyze(descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$StronglyConnectedComponent0);
            }
            return descriptorMessageInfoFactory$IsInitializedCheckAnalyzer$Node0;
        }

        public boolean needsIsInitializedCheck(Descriptor descriptors$Descriptor0) {
        }
    }

    static final class OneofState {
        private OneofInfo[] oneofs;

        private OneofState() {
        }

        OneofState(com.google.protobuf.DescriptorMessageInfoFactory.1 descriptorMessageInfoFactory$10) {
        }

        OneofInfo getOneof(Class class0, OneofDescriptor descriptors$OneofDescriptor0) {
        }

        private static OneofInfo newInfo(Class class0, OneofDescriptor descriptors$OneofDescriptor0) {
        }
    }

    private static final String GET_DEFAULT_INSTANCE_METHOD_NAME;
    private static final DescriptorMessageInfoFactory instance;
    private static IsInitializedCheckAnalyzer isInitializedCheckAnalyzer;
    private static final Set specialFieldNames;

    static {
    }

    static String access$200(String s) {
    }

    static Field access$300(Class class0, String s) {
    }

    private static Field bitField(Class class0, int v) {
    }

    private static FieldInfo buildOneofMember(Class class0, FieldDescriptor descriptors$FieldDescriptor0, OneofState descriptorMessageInfoFactory$OneofState0, boolean z, EnumVerifier internal$EnumVerifier0) {
    }

    private static Field cachedSizeField(Class class0, FieldDescriptor descriptors$FieldDescriptor0) {
        return DescriptorMessageInfoFactory.field(class0, DescriptorMessageInfoFactory.getCachedSizeFieldName(descriptors$FieldDescriptor0));
    }

    private static MessageInfo convert(Class class0, Descriptor descriptors$Descriptor0) {
    }

    private static StructuralMessageInfo convertProto2(Class class0, Descriptor descriptors$Descriptor0) {

        final class com.google.protobuf.DescriptorMessageInfoFactory.1 implements EnumVerifier {
            final FieldDescriptor val$fd;

            com.google.protobuf.DescriptorMessageInfoFactory.1(FieldDescriptor descriptors$FieldDescriptor0) {
            }

            @Override  // com.google.protobuf.Internal$EnumVerifier
            public boolean isInRange(int v) {
            }
        }


        final class com.google.protobuf.DescriptorMessageInfoFactory.2 implements EnumVerifier {
            final FieldDescriptor val$valueField;

            com.google.protobuf.DescriptorMessageInfoFactory.2(FieldDescriptor descriptors$FieldDescriptor0) {
            }

            @Override  // com.google.protobuf.Internal$EnumVerifier
            public boolean isInRange(int v) {
                return this.val$valueField.getEnumType().findValueByNumber(v) != null;
            }
        }

    }

    private static StructuralMessageInfo convertProto3(Class class0, Descriptor descriptors$Descriptor0) {
        List list0 = descriptors$Descriptor0.getFields();
        Builder structuralMessageInfo$Builder0 = StructuralMessageInfo.newBuilder(list0.size());
        structuralMessageInfo$Builder0.withDefaultInstance(DescriptorMessageInfoFactory.getDefaultInstance(class0));
        structuralMessageInfo$Builder0.withSyntax(ProtoSyntax.PROTO3);
        OneofState descriptorMessageInfoFactory$OneofState0 = new OneofState(null);
        for(int v = 0; v < list0.size(); ++v) {
            FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)list0.get(v);
            if(descriptors$FieldDescriptor0.getContainingOneof() != null) {
                structuralMessageInfo$Builder0.withField(DescriptorMessageInfoFactory.buildOneofMember(class0, descriptors$FieldDescriptor0, descriptorMessageInfoFactory$OneofState0, true, null));
            }
            else if(descriptors$FieldDescriptor0.isMapField()) {
                structuralMessageInfo$Builder0.withField(FieldInfo.forMapField(DescriptorMessageInfoFactory.field(class0, descriptors$FieldDescriptor0), descriptors$FieldDescriptor0.getNumber(), SchemaUtil.getMapDefaultEntry(class0, descriptors$FieldDescriptor0.getName()), null));
            }
            else if((descriptors$FieldDescriptor0.isRepeated()) && descriptors$FieldDescriptor0.getJavaType() == JavaType.MESSAGE) {
                structuralMessageInfo$Builder0.withField(FieldInfo.forRepeatedMessageField(DescriptorMessageInfoFactory.field(class0, descriptors$FieldDescriptor0), descriptors$FieldDescriptor0.getNumber(), DescriptorMessageInfoFactory.getFieldType(descriptors$FieldDescriptor0), DescriptorMessageInfoFactory.getTypeForRepeatedMessageField(class0, descriptors$FieldDescriptor0)));
            }
            else if(descriptors$FieldDescriptor0.isPacked()) {
                structuralMessageInfo$Builder0.withField(FieldInfo.forPackedField(DescriptorMessageInfoFactory.field(class0, descriptors$FieldDescriptor0), descriptors$FieldDescriptor0.getNumber(), DescriptorMessageInfoFactory.getFieldType(descriptors$FieldDescriptor0), DescriptorMessageInfoFactory.cachedSizeField(class0, descriptors$FieldDescriptor0)));
            }
            else {
                structuralMessageInfo$Builder0.withField(FieldInfo.forField(DescriptorMessageInfoFactory.field(class0, descriptors$FieldDescriptor0), descriptors$FieldDescriptor0.getNumber(), DescriptorMessageInfoFactory.getFieldType(descriptors$FieldDescriptor0), true));
            }
        }
        return structuralMessageInfo$Builder0.build();
    }

    private static Descriptor descriptorForType(Class class0) {
    }

    private static Field field(Class class0, FieldDescriptor descriptors$FieldDescriptor0) {
        return DescriptorMessageInfoFactory.field(class0, DescriptorMessageInfoFactory.getFieldName(descriptors$FieldDescriptor0));
    }

    private static Field field(Class class0, String s) {
    }

    private static String getCachedSizeFieldName(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    private static Message getDefaultInstance(Class class0) {
    }

    static String getFieldName(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    private static FieldType getFieldType(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    public static DescriptorMessageInfoFactory getInstance() {
        return DescriptorMessageInfoFactory.instance;
    }

    private static Class getOneofStoredType(Class class0, FieldDescriptor descriptors$FieldDescriptor0, FieldType fieldType0) {
    }

    private static Class getOneofStoredTypeForMessage(Class class0, FieldDescriptor descriptors$FieldDescriptor0) {
    }

    private static Class getTypeForRepeatedMessageField(Class class0, FieldDescriptor descriptors$FieldDescriptor0) {
        try {
            return class0.getDeclaredMethod(DescriptorMessageInfoFactory.getterForField((descriptors$FieldDescriptor0.getType() == Type.GROUP ? descriptors$FieldDescriptor0.getMessageType().getName() : descriptors$FieldDescriptor0.getName())), Integer.TYPE).getReturnType();
        }
        catch(Exception exception0) {
            throw new RuntimeException(exception0);
        }
    }

    private static String getterForField(String s) {
    }

    @Override  // com.google.protobuf.MessageInfoFactory
    public boolean isSupported(Class class0) {
    }

    @Override  // com.google.protobuf.MessageInfoFactory
    public MessageInfo messageInfoFor(Class class0) {
    }

    private static boolean needsIsInitializedCheck(Descriptor descriptors$Descriptor0) {
    }

    private static String snakeCaseToCamelCase(String s) {
    }

    class com.google.protobuf.DescriptorMessageInfoFactory.3 {
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax;
        static final int[] $SwitchMap$com$google$protobuf$JavaType;

        static {
            com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[Type.values().length];
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.BOOL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.BYTES.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.DOUBLE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.ENUM.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.FIXED32.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.FIXED64.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.FLOAT.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.GROUP.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.INT32.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.INT64.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.MESSAGE.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.SFIXED32.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.SFIXED64.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.SINT32.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.SINT64.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.STRING.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.UINT32.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Type.UINT64.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType = new int[com.google.protobuf.JavaType.values().length];
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.BOOLEAN.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.BYTE_STRING.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.DOUBLE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.FLOAT.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.ENUM.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.INT.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.LONG.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.STRING.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.MESSAGE.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax = new int[Syntax.values().length];
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[Syntax.PROTO2.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.DescriptorMessageInfoFactory.3.$SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[Syntax.PROTO3.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

