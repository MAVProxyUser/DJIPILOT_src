package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public abstract class GeneratedMessageLite extends AbstractMessageLite {
    public static abstract class Builder extends com.google.protobuf.AbstractMessageLite.Builder {
        private final GeneratedMessageLite defaultInstance;
        protected GeneratedMessageLite instance;
        protected boolean isBuilt;

        protected Builder(GeneratedMessageLite generatedMessageLite0) {
        }

        public final GeneratedMessageLite build() {
            GeneratedMessageLite generatedMessageLite0 = this.buildPartial();
            if(generatedMessageLite0.isInitialized()) {
                return generatedMessageLite0;
            }
            throw Builder.newUninitializedMessageException(generatedMessageLite0);
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public GeneratedMessageLite buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
            return this.buildPartial();
        }

        public final Builder clear() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
            return this.clear();
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        public Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public Object clone() throws CloneNotSupportedException {
            return this.clone();
        }

        protected void copyOnWrite() {
        }

        public GeneratedMessageLite getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        protected com.google.protobuf.AbstractMessageLite.Builder internalMergeFrom(AbstractMessageLite abstractMessageLite0) {
        }

        protected Builder internalMergeFrom(GeneratedMessageLite generatedMessageLite0) {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            this.copyOnWrite();
            try {
                Protobuf.getInstance().schemaFor(this.instance).mergeFrom(this.instance, CodedInputStreamReader.forCodedInput(codedInputStream0), extensionRegistryLite0);
                return this;
            }
            catch(RuntimeException runtimeException0) {
                if((runtimeException0.getCause() instanceof IOException)) {
                    throw (IOException)runtimeException0.getCause();
                }
                throw runtimeException0;
            }
        }

        public Builder mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        }

        public Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, v, v1, ExtensionRegistryLite.getEmptyRegistry());
        }

        public Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        private void mergeFromInstance(GeneratedMessageLite generatedMessageLite0, GeneratedMessageLite generatedMessageLite1) {
        }
    }

    public static class DefaultInstanceBasedParser extends AbstractParser {
        private final GeneratedMessageLite defaultInstance;

        public DefaultInstanceBasedParser(GeneratedMessageLite generatedMessageLite0) {
        }

        public GeneratedMessageLite parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public GeneratedMessageLite parsePartialFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractParser
        public MessageLite parsePartialFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.parsePartialFrom(codedInputStream0, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.AbstractParser
        public Object parsePartialFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.parsePartialFrom(arr_b, v, v1, extensionRegistryLite0);
        }
    }

    public static abstract class ExtendableBuilder extends Builder implements ExtendableMessageOrBuilder {
        protected ExtendableBuilder(ExtendableMessage generatedMessageLite$ExtendableMessage0) {
        }

        public final ExtendableBuilder addExtension(ExtensionLite extensionLite0, Object object0) {
            GeneratedExtension generatedMessageLite$GeneratedExtension0 = GeneratedMessageLite.access$000(extensionLite0);
            this.verifyExtensionContainingType(generatedMessageLite$GeneratedExtension0);
            this.copyOnWrite();
            FieldSet fieldSet0 = this.ensureExtensionsAreMutable();
            Object object1 = generatedMessageLite$GeneratedExtension0.singularToFieldSetType(object0);
            fieldSet0.addRepeatedField(generatedMessageLite$GeneratedExtension0.descriptor, object1);
            return this;
        }

        public final ExtendableMessage buildPartial() {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$Builder
        public GeneratedMessageLite buildPartial() {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$Builder
        public MessageLite buildPartial() {
        }

        public final ExtendableBuilder clearExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$Builder
        protected void copyOnWrite() {
            if(!this.isBuilt) {
                return;
            }
            super.copyOnWrite();
            ExtendableMessage generatedMessageLite$ExtendableMessage0 = (ExtendableMessage)this.instance;
            generatedMessageLite$ExtendableMessage0.extensions = ((ExtendableMessage)this.instance).extensions.clone();
        }

        private FieldSet ensureExtensionsAreMutable() {
            FieldSet fieldSet0 = ((ExtendableMessage)this.instance).extensions;
            if(fieldSet0.isImmutable()) {
                fieldSet0 = fieldSet0.clone();
                ((ExtendableMessage)this.instance).extensions = fieldSet0;
            }
            return fieldSet0;
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0, int v) {
            return ((ExtendableMessage)this.instance).getExtension(extensionLite0, v);
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final int getExtensionCount(ExtensionLite extensionLite0) {
            return ((ExtendableMessage)this.instance).getExtensionCount(extensionLite0);
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final boolean hasExtension(ExtensionLite extensionLite0) {
        }

        void internalSetExtensionSet(FieldSet fieldSet0) {
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite0, int v, Object object0) {
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite0, Object object0) {
        }

        private void verifyExtensionContainingType(GeneratedExtension generatedMessageLite$GeneratedExtension0) {
        }
    }

    public static abstract class ExtendableMessage extends GeneratedMessageLite implements ExtendableMessageOrBuilder {
        public class ExtensionWriter {
            private final Iterator iter;
            private final boolean messageSetWireFormat;
            private Map.Entry next;

            private ExtensionWriter(boolean z) {
                this.iter = ExtendableMessage.this.extensions.iterator();
                if(this.iter.hasNext()) {
                    Object object0 = this.iter.next();
                    this.next = (Map.Entry)object0;
                }
                this.messageSetWireFormat = z;
            }

            ExtensionWriter(ExtendableMessage generatedMessageLite$ExtendableMessage0, boolean z, com.google.protobuf.GeneratedMessageLite.1 generatedMessageLite$10) {
            }

            public void writeUntil(int v, CodedOutputStream codedOutputStream0) throws IOException {
            }
        }

        protected FieldSet extensions;

        private void eagerlyMergeMessageSetExtension(CodedInputStream codedInputStream0, GeneratedExtension generatedMessageLite$GeneratedExtension0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        }

        FieldSet ensureExtensionsAreMutable() {
        }

        protected boolean extensionsAreInitialized() {
        }

        protected int extensionsSerializedSize() {
        }

        protected int extensionsSerializedSizeAsMessageSet() {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final int getExtensionCount(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite$ExtendableMessageOrBuilder
        public final boolean hasExtension(ExtensionLite extensionLite0) {
        }

        protected final void mergeExtensionFields(ExtendableMessage generatedMessageLite$ExtendableMessage0) {
        }

        private void mergeMessageSetExtensionFromBytes(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0, GeneratedExtension generatedMessageLite$GeneratedExtension0) throws IOException {
        }

        private void mergeMessageSetExtensionFromCodedStream(MessageLite messageLite0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite
        public com.google.protobuf.MessageLite.Builder newBuilderForType() {
        }

        protected ExtensionWriter newExtensionWriter() {
        }

        protected ExtensionWriter newMessageSetExtensionWriter() {
        }

        private boolean parseExtension(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, GeneratedExtension generatedMessageLite$GeneratedExtension0, int v, int v1) throws IOException {
        }

        protected boolean parseUnknownField(MessageLite messageLite0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        }

        protected boolean parseUnknownFieldAsMessageSet(MessageLite messageLite0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        }

        @Override  // com.google.protobuf.GeneratedMessageLite
        public com.google.protobuf.MessageLite.Builder toBuilder() {
        }

        private void verifyExtensionContainingType(GeneratedExtension generatedMessageLite$GeneratedExtension0) {
        }
    }

    public interface ExtendableMessageOrBuilder extends MessageLiteOrBuilder {
        Object getExtension(ExtensionLite arg1);

        Object getExtension(ExtensionLite arg1, int arg2);

        int getExtensionCount(ExtensionLite arg1);

        boolean hasExtension(ExtensionLite arg1);
    }

    static final class ExtensionDescriptor implements FieldDescriptorLite {
        final EnumLiteMap enumTypeMap;
        final boolean isPacked;
        final boolean isRepeated;
        final int number;
        final FieldType type;

        ExtensionDescriptor(EnumLiteMap internal$EnumLiteMap0, int v, FieldType wireFormat$FieldType0, boolean z, boolean z1) {
        }

        public int compareTo(ExtensionDescriptor generatedMessageLite$ExtensionDescriptor0) {
            return this.number - generatedMessageLite$ExtensionDescriptor0.number;
        }

        @Override
        public int compareTo(Object object0) {
            return this.compareTo(((ExtensionDescriptor)object0));
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public EnumLiteMap getEnumType() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public JavaType getLiteJavaType() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public FieldType getLiteType() {
            return this.type;
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public int getNumber() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public com.google.protobuf.MessageLite.Builder internalMergeFrom(com.google.protobuf.MessageLite.Builder messageLite$Builder0, MessageLite messageLite0) {
            return ((Builder)messageLite$Builder0).mergeFrom(((GeneratedMessageLite)messageLite0));
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public boolean isPacked() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public boolean isRepeated() {
        }
    }

    public static class GeneratedExtension extends ExtensionLite {
        final MessageLite containingTypeDefaultInstance;
        final Object defaultValue;
        final ExtensionDescriptor descriptor;
        final MessageLite messageDefaultInstance;

        GeneratedExtension(MessageLite messageLite0, Object object0, MessageLite messageLite1, ExtensionDescriptor generatedMessageLite$ExtensionDescriptor0, Class class0) {
        }

        Object fromFieldSetType(Object object0) {
        }

        public MessageLite getContainingTypeDefaultInstance() {
        }

        @Override  // com.google.protobuf.ExtensionLite
        public Object getDefaultValue() {
        }

        @Override  // com.google.protobuf.ExtensionLite
        public FieldType getLiteType() {
            return this.descriptor.getLiteType();
        }

        @Override  // com.google.protobuf.ExtensionLite
        public MessageLite getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        @Override  // com.google.protobuf.ExtensionLite
        public int getNumber() {
        }

        @Override  // com.google.protobuf.ExtensionLite
        public boolean isRepeated() {
        }

        Object singularFromFieldSetType(Object object0) {
        }

        Object singularToFieldSetType(Object object0) {
        }

        Object toFieldSetType(Object object0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MethodToInvoke extends Enum {
        private static final MethodToInvoke[] $VALUES;
        public static final enum MethodToInvoke BUILD_MESSAGE_INFO;
        public static final enum MethodToInvoke GET_DEFAULT_INSTANCE;
        public static final enum MethodToInvoke GET_MEMOIZED_IS_INITIALIZED;
        public static final enum MethodToInvoke GET_PARSER;
        public static final enum MethodToInvoke NEW_BUILDER;
        public static final enum MethodToInvoke NEW_MUTABLE_INSTANCE;
        public static final enum MethodToInvoke SET_MEMOIZED_IS_INITIALIZED;

        static {
        }

        private MethodToInvoke(String s, int v) {
        }

        public static MethodToInvoke valueOf(String s) {
        }

        public static MethodToInvoke[] values() {
        }
    }

    public static final class SerializedForm implements Serializable {
        private final byte[] asBytes;
        private final Class messageClass;
        private final String messageClassName;
        private static final long serialVersionUID;

        SerializedForm(MessageLite messageLite0) {
        }

        public static SerializedForm of(MessageLite messageLite0) {
        }

        protected Object readResolve() throws ObjectStreamException {
        }

        private Object readResolveFallback() throws ObjectStreamException {
        }

        private Class resolveMessageClass() throws ClassNotFoundException {
        }
    }

    private static Map defaultInstanceMap;
    protected int memoizedSerializedSize;
    protected UnknownFieldSetLite unknownFields;

    static {
    }

    public GeneratedMessageLite() {
        this.unknownFields = UnknownFieldSetLite.getDefaultInstance();
        this.memoizedSerializedSize = -1;
    }

    static GeneratedExtension access$000(ExtensionLite extensionLite0) {
    }

    Object buildMessageInfo() throws Exception {
    }

    private static GeneratedExtension checkIsLite(ExtensionLite extensionLite0) {
    }

    private static GeneratedMessageLite checkMessageInitialized(GeneratedMessageLite generatedMessageLite0) throws InvalidProtocolBufferException {
        if(generatedMessageLite0 != null && !generatedMessageLite0.isInitialized()) {
            throw generatedMessageLite0.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLite0);
        }
        return generatedMessageLite0;
    }

    protected final Builder createBuilder() {
    }

    protected final Builder createBuilder(GeneratedMessageLite generatedMessageLite0) {
    }

    protected Object dynamicMethod(MethodToInvoke generatedMessageLite$MethodToInvoke0) {
    }

    protected Object dynamicMethod(MethodToInvoke generatedMessageLite$MethodToInvoke0, Object object0) {
    }

    protected abstract Object dynamicMethod(MethodToInvoke arg1, Object arg2, Object arg3);

    protected static BooleanList emptyBooleanList() {
    }

    protected static DoubleList emptyDoubleList() {
    }

    protected static FloatList emptyFloatList() {
    }

    protected static IntList emptyIntList() {
        return IntArrayList.emptyList();
    }

    protected static LongList emptyLongList() {
    }

    protected static ProtobufList emptyProtobufList() {
    }

    private final void ensureUnknownFieldsInitialized() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    static GeneratedMessageLite getDefaultInstance(Class class0) {
    }

    public final GeneratedMessageLite getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.AbstractMessageLite
    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize;
    }

    static Method getMethodOrDie(Class class0, String s, Class[] arr_class) {
    }

    @Override  // com.google.protobuf.MessageLite
    public final Parser getParserForType() {
    }

    @Override  // com.google.protobuf.MessageLite
    public int getSerializedSize() {
    }

    @Override
    public int hashCode() {
    }

    static Object invokeOrDie(Method method0, Object object0, Object[] arr_object) {
    }

    protected static final boolean isInitialized(GeneratedMessageLite generatedMessageLite0, boolean z) {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return GeneratedMessageLite.isInitialized(this, Boolean.TRUE.booleanValue());
    }

    protected void makeImmutable() {
    }

    protected void mergeLengthDelimitedField(int v, ByteString byteString0) {
    }

    protected final void mergeUnknownFields(UnknownFieldSetLite unknownFieldSetLite0) {
    }

    protected void mergeVarintField(int v, int v1) {
    }

    protected static BooleanList mutableCopy(BooleanList internal$BooleanList0) {
    }

    protected static DoubleList mutableCopy(DoubleList internal$DoubleList0) {
    }

    protected static FloatList mutableCopy(FloatList internal$FloatList0) {
    }

    protected static IntList mutableCopy(IntList internal$IntList0) {
        int v = internal$IntList0.size();
        return v == 0 ? internal$IntList0.mutableCopyWithCapacity(10) : internal$IntList0.mutableCopyWithCapacity(v * 2);
    }

    protected static LongList mutableCopy(LongList internal$LongList0) {
    }

    protected static ProtobufList mutableCopy(ProtobufList internal$ProtobufList0) {
    }

    public final Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    protected static Object newMessageInfo(MessageLite messageLite0, String s, Object[] arr_object) {
    }

    public static GeneratedExtension newRepeatedGeneratedExtension(MessageLite messageLite0, MessageLite messageLite1, EnumLiteMap internal$EnumLiteMap0, int v, FieldType wireFormat$FieldType0, boolean z, Class class0) {
        return new GeneratedExtension(messageLite0, Collections.emptyList(), messageLite1, new ExtensionDescriptor(internal$EnumLiteMap0, v, wireFormat$FieldType0, true, z), class0);
    }

    public static GeneratedExtension newSingularGeneratedExtension(MessageLite messageLite0, Object object0, MessageLite messageLite1, EnumLiteMap internal$EnumLiteMap0, int v, FieldType wireFormat$FieldType0, Class class0) {
    }

    protected static GeneratedMessageLite parseDelimitedFrom(GeneratedMessageLite generatedMessageLite0, InputStream inputStream0) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.checkMessageInitialized(GeneratedMessageLite.parsePartialDelimitedFrom(generatedMessageLite0, inputStream0, ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static GeneratedMessageLite parseDelimitedFrom(GeneratedMessageLite generatedMessageLite0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, ByteString byteString0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, CodedInputStream codedInputStream0) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(generatedMessageLite0, codedInputStream0, ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.checkMessageInitialized(GeneratedMessageLite.parsePartialFrom(generatedMessageLite0, CodedInputStream.newInstance(inputStream0), extensionRegistryLite0));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, byte[] arr_b) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite generatedMessageLite0, byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.checkMessageInitialized(GeneratedMessageLite.parsePartialFrom(generatedMessageLite0, arr_b, 0, arr_b.length, extensionRegistryLite0));
    }

    private static GeneratedMessageLite parsePartialDelimitedFrom(GeneratedMessageLite generatedMessageLite0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    private static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite generatedMessageLite0, ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    protected static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite generatedMessageLite0, CodedInputStream codedInputStream0) throws InvalidProtocolBufferException {
    }

    static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite generatedMessageLite0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite generatedMessageLite0, byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    private static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite generatedMessageLite0, byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    protected boolean parseUnknownField(int v, CodedInputStream codedInputStream0) throws IOException {
    }

    protected static void registerDefaultInstance(Class class0, GeneratedMessageLite generatedMessageLite0) {
    }

    @Override  // com.google.protobuf.AbstractMessageLite
    void setMemoizedSerializedSize(int v) {
    }

    public final Builder toBuilder() {
        Builder generatedMessageLite$Builder0 = (Builder)this.dynamicMethod(MethodToInvoke.NEW_BUILDER);
        generatedMessageLite$Builder0.mergeFrom(this);
        return generatedMessageLite$Builder0;
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    class com.google.protobuf.GeneratedMessageLite.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            com.google.protobuf.GeneratedMessageLite.1.$SwitchMap$com$google$protobuf$WireFormat$JavaType = new int[JavaType.values().length];
            try {
                com.google.protobuf.GeneratedMessageLite.1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[JavaType.MESSAGE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.GeneratedMessageLite.1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[JavaType.ENUM.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

