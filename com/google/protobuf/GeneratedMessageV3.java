package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public abstract class GeneratedMessageV3 extends AbstractMessage implements Serializable {
    public static abstract class Builder extends com.google.protobuf.AbstractMessage.Builder {
        class BuilderParentImpl implements BuilderParent {
            private BuilderParentImpl(Builder generatedMessageV3$Builder0) {
            }

            BuilderParentImpl(Builder generatedMessageV3$Builder0, com.google.protobuf.GeneratedMessageV3.1 generatedMessageV3$10) {
            }

            @Override  // com.google.protobuf.AbstractMessage$BuilderParent
            public void markDirty() {
            }
        }

        private BuilderParent builderParent;
        private boolean isClean;
        private BuilderParentImpl meAsParent;
        private UnknownFieldSet unknownFields;

        protected Builder() {
        }

        protected Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        static Map access$900(Builder generatedMessageV3$Builder0) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
            return this.clear();
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            this.internalGetFieldAccessorTable().getField(descriptors$FieldDescriptor0).clear(this);
            return this;
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        public Builder clone() {
            Builder generatedMessageV3$Builder0 = (Builder)this.getDefaultInstanceForType().newBuilderForType();
            generatedMessageV3$Builder0.mergeFrom(this.buildPartial());
            return generatedMessageV3$Builder0;
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        void dispose() {
            this.builderParent = null;
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
            return Collections.unmodifiableMap(this.getAllFieldsMutable());
        }

        private Map getAllFieldsMutable() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder getFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        protected BuilderParent getParentForChildren() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder getRepeatedFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        protected abstract FieldAccessorTable internalGetFieldAccessorTable();

        protected MapField internalGetMapField(int v) {
        }

        protected MapField internalGetMutableMapField(int v) {
            throw new RuntimeException("No map fields found in " + this.getClass().getName());
        }

        protected boolean isClean() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        protected void markClean() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFieldSet0).build());
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder newBuilderForField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        protected void onBuilt() {
            if(this.builderParent != null) {
                this.markClean();
            }
        }

        protected final void onChanged() {
            if(this.isClean) {
                BuilderParent generatedMessageV3$BuilderParent0 = this.builderParent;
                if(generatedMessageV3$BuilderParent0 != null) {
                    generatedMessageV3$BuilderParent0.markDirty();
                    this.isClean = false;
                }
            }
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        private Builder setUnknownFieldsInternal(UnknownFieldSet unknownFieldSet0) {
        }

        protected Builder setUnknownFieldsProto3(UnknownFieldSet unknownFieldSet0) {
        }
    }

    public interface BuilderParent extends com.google.protobuf.AbstractMessage.BuilderParent {
    }

    public static abstract class ExtendableBuilder extends Builder implements ExtendableMessageOrBuilder {
        private FieldSet extensions;

        protected ExtendableBuilder() {
            this.extensions = FieldSet.emptySet();
        }

        protected ExtendableBuilder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        static FieldSet access$400(ExtendableBuilder generatedMessageV3$ExtendableBuilder0) {
        }

        public final ExtendableBuilder addExtension(Extension extension0, Object object0) {
        }

        public final ExtendableBuilder addExtension(ExtensionLite extensionLite0, Object object0) {
        }

        public ExtendableBuilder addExtension(GeneratedExtension generatedMessage$GeneratedExtension0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public ExtendableBuilder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        private FieldSet buildExtensions() {
            this.extensions.makeImmutable();
            return this.extensions;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
            return this.clear();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Builder clear() {
        }

        public ExtendableBuilder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
            return this.clear();
        }

        public final ExtendableBuilder clearExtension(Extension extension0) {
        }

        public final ExtendableBuilder clearExtension(ExtensionLite extensionLite0) {
        }

        public ExtendableBuilder clearExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public ExtendableBuilder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            if(descriptors$FieldDescriptor0.isExtension()) {
                this.verifyContainingType(descriptors$FieldDescriptor0);
                this.ensureExtensionsIsMutable();
                this.extensions.clearField(descriptors$FieldDescriptor0);
                this.onChanged();
                return this;
            }
            return (ExtendableBuilder)super.clearField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private void ensureExtensionsIsMutable() {
        }

        protected boolean extensionsAreInitialized() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0) {
            return this.getExtension(extension0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0, int v) {
            return this.getExtension(extension0, v);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0) {
            Extension extension0 = GeneratedMessageV3.access$500(extensionLite0);
            this.verifyExtensionContainingType(extension0);
            FieldDescriptor descriptors$FieldDescriptor0 = extension0.getDescriptor();
            Object object0 = this.extensions.getField(descriptors$FieldDescriptor0);
            if(object0 == null) {
                if(descriptors$FieldDescriptor0.isRepeated()) {
                    return Collections.emptyList();
                }
                return descriptors$FieldDescriptor0.getJavaType() == JavaType.MESSAGE ? extension0.getMessageDefaultInstance() : extension0.fromReflectionType(descriptors$FieldDescriptor0.getDefaultValue());
            }
            return extension0.fromReflectionType(object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
            return this.getExtension(generatedMessage$GeneratedExtension0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0, int v) {
            return this.getExtension(generatedMessage$GeneratedExtension0, v);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final int getExtensionCount(Extension extension0) {
            return this.getExtensionCount(extension0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final int getExtensionCount(ExtensionLite extensionLite0) {
            Extension extension0 = GeneratedMessageV3.access$500(extensionLite0);
            this.verifyExtensionContainingType(extension0);
            FieldDescriptor descriptors$FieldDescriptor0 = extension0.getDescriptor();
            return this.extensions.getRepeatedFieldCount(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final int getExtensionCount(GeneratedExtension generatedMessage$GeneratedExtension0) {
            return this.getExtensionCount(generatedMessage$GeneratedExtension0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
            if(descriptors$FieldDescriptor0.isExtension()) {
                this.verifyContainingType(descriptors$FieldDescriptor0);
                Object object0 = this.extensions.getField(descriptors$FieldDescriptor0);
                if(object0 == null) {
                    return descriptors$FieldDescriptor0.getJavaType() == JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(descriptors$FieldDescriptor0.getMessageType()) : descriptors$FieldDescriptor0.getDefaultValue();
                }
                return object0;
            }
            return super.getField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final boolean hasExtension(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final boolean hasExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final boolean hasExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        void internalSetExtensionSet(FieldSet fieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        protected final void mergeExtensionFields(ExtendableMessage generatedMessageV3$ExtendableMessage0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder newBuilderForField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public final ExtendableBuilder setExtension(Extension extension0, int v, Object object0) {
        }

        public final ExtendableBuilder setExtension(Extension extension0, Object object0) {
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite0, int v, Object object0) {
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite0, Object object0) {
        }

        public ExtendableBuilder setExtension(GeneratedExtension generatedMessage$GeneratedExtension0, int v, Object object0) {
        }

        public ExtendableBuilder setExtension(GeneratedExtension generatedMessage$GeneratedExtension0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public ExtendableBuilder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public ExtendableBuilder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        private void verifyContainingType(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private void verifyExtensionContainingType(Extension extension0) {
            if(extension0.getDescriptor().getContainingType() == this.getDescriptorForType()) {
                return;
            }
            throw new IllegalArgumentException("Extension is for type \"" + extension0.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + this.getDescriptorForType().getFullName() + "\".");
        }
    }

    public static abstract class ExtendableMessage extends GeneratedMessageV3 implements ExtendableMessageOrBuilder {
        public class ExtensionWriter {
            private final Iterator iter;
            private final boolean messageSetWireFormat;
            private Map.Entry next;

            private ExtensionWriter(ExtendableMessage generatedMessageV3$ExtendableMessage0, boolean z) {
            }

            ExtensionWriter(ExtendableMessage generatedMessageV3$ExtendableMessage0, boolean z, com.google.protobuf.GeneratedMessageV3.1 generatedMessageV3$10) {
            }

            public void writeUntil(int v, CodedOutputStream codedOutputStream0) throws IOException {
                while(this.next != null && ((FieldDescriptor)this.next.getKey()).getNumber() < v) {
                    FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)this.next.getKey();
                    if(!this.messageSetWireFormat || descriptors$FieldDescriptor0.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE || (descriptors$FieldDescriptor0.isRepeated())) {
                        FieldSet.writeField(descriptors$FieldDescriptor0, this.next.getValue(), codedOutputStream0);
                    }
                    else if((this.next instanceof LazyEntry)) {
                        codedOutputStream0.writeRawMessageSetExtension(descriptors$FieldDescriptor0.getNumber(), ((LazyEntry)this.next).getField().toByteString());
                    }
                    else {
                        codedOutputStream0.writeMessageSetExtension(descriptors$FieldDescriptor0.getNumber(), ((Message)this.next.getValue()));
                    }
                    if(this.iter.hasNext()) {
                        Object object0 = this.iter.next();
                        this.next = (Map.Entry)object0;
                        continue;
                    }
                    this.next = null;
                }
            }
        }

        final FieldSet extensions;
        private static final long serialVersionUID;

        protected ExtendableMessage() {
            this.extensions = FieldSet.newFieldSet();
        }

        protected ExtendableMessage(ExtendableBuilder generatedMessageV3$ExtendableBuilder0) {
        }

        static FieldSet access$600(ExtendableMessage generatedMessageV3$ExtendableMessage0) {
        }

        protected boolean extensionsAreInitialized() {
        }

        protected int extensionsSerializedSize() {
        }

        protected int extensionsSerializedSizeAsMessageSet() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Map getAllFieldsRaw() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0, int v) {
            return this.getExtension(extension0, v);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final int getExtensionCount(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final int getExtensionCount(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final int getExtensionCount(GeneratedExtension generatedMessage$GeneratedExtension0) {
            return this.getExtensionCount(generatedMessage$GeneratedExtension0);
        }

        protected Map getExtensionFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final boolean hasExtension(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final boolean hasExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$ExtendableMessageOrBuilder
        public final boolean hasExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        protected void makeExtensionsImmutable() {
        }

        protected ExtensionWriter newExtensionWriter() {
        }

        protected ExtensionWriter newMessageSetExtensionWriter() {
            return new ExtensionWriter(this, true, null);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        protected boolean parseUnknownField(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        protected boolean parseUnknownFieldProto3(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        }

        private void verifyContainingType(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private void verifyExtensionContainingType(Extension extension0) {
            if(extension0.getDescriptor().getContainingType() == this.getDescriptorForType()) {
                return;
            }
            throw new IllegalArgumentException("Extension is for type \"" + extension0.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + this.getDescriptorForType().getFullName() + "\".");
        }
    }

    public interface ExtendableMessageOrBuilder extends MessageOrBuilder {
        @Override  // com.google.protobuf.MessageOrBuilder
        Message getDefaultInstanceForType();

        Object getExtension(Extension arg1);

        Object getExtension(Extension arg1, int arg2);

        Object getExtension(ExtensionLite arg1);

        Object getExtension(ExtensionLite arg1, int arg2);

        Object getExtension(GeneratedExtension arg1);

        Object getExtension(GeneratedExtension arg1, int arg2);

        int getExtensionCount(Extension arg1);

        int getExtensionCount(ExtensionLite arg1);

        int getExtensionCount(GeneratedExtension arg1);

        boolean hasExtension(Extension arg1);

        boolean hasExtension(ExtensionLite arg1);

        boolean hasExtension(GeneratedExtension arg1);
    }

    interface ExtensionDescriptorRetriever {
        FieldDescriptor getDescriptor();
    }

    public static final class FieldAccessorTable {
        interface FieldAccessor {
            void addRepeated(Builder arg1, Object arg2);

            void clear(Builder arg1);

            Object get(Builder arg1);

            Object get(GeneratedMessageV3 arg1);

            com.google.protobuf.Message.Builder getBuilder(Builder arg1);

            Object getRaw(Builder arg1);

            Object getRaw(GeneratedMessageV3 arg1);

            Object getRepeated(Builder arg1, int arg2);

            Object getRepeated(GeneratedMessageV3 arg1, int arg2);

            com.google.protobuf.Message.Builder getRepeatedBuilder(Builder arg1, int arg2);

            int getRepeatedCount(Builder arg1);

            int getRepeatedCount(GeneratedMessageV3 arg1);

            Object getRepeatedRaw(Builder arg1, int arg2);

            Object getRepeatedRaw(GeneratedMessageV3 arg1, int arg2);

            boolean has(Builder arg1);

            boolean has(GeneratedMessageV3 arg1);

            com.google.protobuf.Message.Builder newBuilder();

            void set(Builder arg1, Object arg2);

            void setRepeated(Builder arg1, int arg2, Object arg3);
        }

        static class MapFieldAccessor implements FieldAccessor {
            private final FieldDescriptor field;
            private final Message mapEntryMessageDefaultInstance;

            MapFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void addRepeated(Builder generatedMessageV3$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void clear(Builder generatedMessageV3$Builder0) {
                this.getMutableMapField(generatedMessageV3$Builder0).getMutableList().clear();
            }

            private Message coerceType(Message message0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object get(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object get(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessageV3$Builder0) {
            }

            private MapField getMapField(Builder generatedMessageV3$Builder0) {
            }

            private MapField getMapField(GeneratedMessageV3 generatedMessageV30) {
            }

            private MapField getMutableMapField(Builder generatedMessageV3$Builder0) {
                return generatedMessageV3$Builder0.internalGetMutableMapField(this.field.getNumber());
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRaw(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRaw(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeated(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeated(GeneratedMessageV3 generatedMessageV30, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessageV3$Builder0, int v) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(GeneratedMessageV3 generatedMessageV30) {
                return this.getMapField(generatedMessageV30).getList().size();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV30, int v) {
                return this.getRepeated(generatedMessageV30, v);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public boolean has(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public boolean has(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
                return this.mapEntryMessageDefaultInstance.newBuilderForType();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void set(Builder generatedMessageV3$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void setRepeated(Builder generatedMessageV3$Builder0, int v, Object object0) {
                this.getMutableMapField(generatedMessageV3$Builder0).getMutableList().set(v, this.coerceType(((Message)object0)));
            }
        }

        static class OneofAccessor {
            private final Method caseMethod;
            private final Method caseMethodBuilder;
            private final Method clearMethod;
            private final Descriptor descriptor;

            OneofAccessor(Descriptor descriptors$Descriptor0, String s, Class class0, Class class1) {
            }

            public void clear(Builder generatedMessageV3$Builder0) {
            }

            public FieldDescriptor get(Builder generatedMessageV3$Builder0) {
            }

            public FieldDescriptor get(GeneratedMessageV3 generatedMessageV30) {
            }

            public boolean has(Builder generatedMessageV3$Builder0) {
                return ((EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, generatedMessageV3$Builder0, new Object[0])).getNumber() != 0;
            }

            public boolean has(GeneratedMessageV3 generatedMessageV30) {
            }
        }

        static final class RepeatedEnumFieldAccessor extends RepeatedFieldAccessor {
            private Method addRepeatedValueMethod;
            private EnumDescriptor enumDescriptor;
            private Method getRepeatedValueMethod;
            private Method getRepeatedValueMethodBuilder;
            private final Method getValueDescriptorMethod;
            private Method setRepeatedValueMethod;
            private boolean supportUnknownEnumValue;
            private final Method valueOfMethod;

            RepeatedEnumFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public void addRepeated(Builder generatedMessageV3$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public Object get(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public Object get(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public Object getRepeated(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public Object getRepeated(GeneratedMessageV3 generatedMessageV30, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public void setRepeated(Builder generatedMessageV3$Builder0, int v, Object object0) {
                if(this.supportUnknownEnumValue) {
                    GeneratedMessageV3.invokeOrDie(this.setRepeatedValueMethod, generatedMessageV3$Builder0, new Object[]{v, ((EnumValueDescriptor)object0).getNumber()});
                    return;
                }
                super.setRepeated(generatedMessageV3$Builder0, v, GeneratedMessageV3.invokeOrDie(this.valueOfMethod, null, new Object[]{object0}));
            }
        }

        static class RepeatedFieldAccessor implements FieldAccessor {
            protected final Method addRepeatedMethod;
            protected final Method clearMethod;
            protected final Method getCountMethod;
            protected final Method getCountMethodBuilder;
            protected final Method getMethod;
            protected final Method getMethodBuilder;
            protected final Method getRepeatedMethod;
            protected final Method getRepeatedMethodBuilder;
            protected final Method setRepeatedMethod;
            protected final Class type;

            RepeatedFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void addRepeated(Builder generatedMessageV3$Builder0, Object object0) {
                GeneratedMessageV3.invokeOrDie(this.addRepeatedMethod, generatedMessageV3$Builder0, new Object[]{object0});
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void clear(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object get(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object get(GeneratedMessageV3 generatedMessageV30) {
                return GeneratedMessageV3.invokeOrDie(this.getMethod, generatedMessageV30, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRaw(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRaw(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeated(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeated(GeneratedMessageV3 generatedMessageV30, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessageV3$Builder0, int v) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV30, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public boolean has(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public boolean has(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void set(Builder generatedMessageV3$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void setRepeated(Builder generatedMessageV3$Builder0, int v, Object object0) {
                GeneratedMessageV3.invokeOrDie(this.setRepeatedMethod, generatedMessageV3$Builder0, new Object[]{v, object0});
            }
        }

        static final class RepeatedMessageFieldAccessor extends RepeatedFieldAccessor {
            private final Method getBuilderMethodBuilder;
            private final Method newBuilderMethod;

            RepeatedMessageFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public void addRepeated(Builder generatedMessageV3$Builder0, Object object0) {
            }

            private Object coerceType(Object object0) {
                return this.type.isInstance(object0) ? object0 : ((com.google.protobuf.Message.Builder)GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, null, new Object[0])).mergeFrom(((Message)object0)).build();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
                return (com.google.protobuf.Message.Builder)GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, null, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$RepeatedFieldAccessor
            public void setRepeated(Builder generatedMessageV3$Builder0, int v, Object object0) {
                super.setRepeated(generatedMessageV3$Builder0, v, this.coerceType(object0));
            }
        }

        static final class SingularEnumFieldAccessor extends SingularFieldAccessor {
            private EnumDescriptor enumDescriptor;
            private Method getValueDescriptorMethod;
            private Method getValueMethod;
            private Method getValueMethodBuilder;
            private Method setValueMethod;
            private boolean supportUnknownEnumValue;
            private Method valueOfMethod;

            SingularEnumFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1, String s1) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public Object get(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public Object get(GeneratedMessageV3 generatedMessageV30) {
                if(this.supportUnknownEnumValue) {
                    int v = (int)(((Integer)GeneratedMessageV3.invokeOrDie(this.getValueMethod, generatedMessageV30, new Object[0])));
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(v);
                }
                return GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.get(generatedMessageV30), new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public void set(Builder generatedMessageV3$Builder0, Object object0) {
                if(this.supportUnknownEnumValue) {
                    GeneratedMessageV3.invokeOrDie(this.setValueMethod, generatedMessageV3$Builder0, new Object[]{((EnumValueDescriptor)object0).getNumber()});
                    return;
                }
                super.set(generatedMessageV3$Builder0, GeneratedMessageV3.invokeOrDie(this.valueOfMethod, null, new Object[]{object0}));
            }
        }

        static class SingularFieldAccessor implements FieldAccessor {
            protected final Method caseMethod;
            protected final Method caseMethodBuilder;
            protected final Method clearMethod;
            protected final FieldDescriptor field;
            protected final Method getMethod;
            protected final Method getMethodBuilder;
            protected final boolean hasHasMethod;
            protected final Method hasMethod;
            protected final Method hasMethodBuilder;
            protected final boolean isOneofField;
            protected final Method setMethod;
            protected final Class type;

            SingularFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1, String s1) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void addRepeated(Builder generatedMessageV3$Builder0, Object object0) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void clear(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object get(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object get(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessageV3$Builder0) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            private int getOneofFieldNumber(Builder generatedMessageV3$Builder0) {
            }

            private int getOneofFieldNumber(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRaw(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRaw(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeated(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeated(GeneratedMessageV3 generatedMessageV30, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(Builder generatedMessageV3$Builder0) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(Builder generatedMessageV3$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV30, int v) {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public boolean has(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public boolean has(GeneratedMessageV3 generatedMessageV30) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void set(Builder generatedMessageV3$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$FieldAccessor
            public void setRepeated(Builder generatedMessageV3$Builder0, int v, Object object0) {
            }
        }

        static final class SingularMessageFieldAccessor extends SingularFieldAccessor {
            private final Method getBuilderMethodBuilder;
            private final Method newBuilderMethod;

            SingularMessageFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1, String s1) {
            }

            private Object coerceType(Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessageV3$Builder0) {
                return (com.google.protobuf.Message.Builder)GeneratedMessageV3.invokeOrDie(this.getBuilderMethodBuilder, generatedMessageV3$Builder0, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public void set(Builder generatedMessageV3$Builder0, Object object0) {
            }
        }

        static final class SingularStringFieldAccessor extends SingularFieldAccessor {
            private final Method getBytesMethod;
            private final Method getBytesMethodBuilder;
            private final Method setBytesMethodBuilder;

            SingularStringFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1, String s1) {
                super(descriptors$FieldDescriptor0, s, class0, class1, s1);
                this.getBytesMethod = GeneratedMessageV3.getMethodOrDie(class0, "get" + s + "Bytes", new Class[0]);
                this.getBytesMethodBuilder = GeneratedMessageV3.getMethodOrDie(class1, "get" + s + "Bytes", new Class[0]);
                this.setBytesMethodBuilder = GeneratedMessageV3.getMethodOrDie(class1, "set" + s + "Bytes", new Class[]{ByteString.class});
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public Object getRaw(Builder generatedMessageV3$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public Object getRaw(GeneratedMessageV3 generatedMessageV30) {
                return GeneratedMessageV3.invokeOrDie(this.getBytesMethod, generatedMessageV30, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$FieldAccessorTable$SingularFieldAccessor
            public void set(Builder generatedMessageV3$Builder0, Object object0) {
            }
        }

        private String[] camelCaseNames;
        private final Descriptor descriptor;
        private final FieldAccessor[] fields;
        private volatile boolean initialized;
        private final OneofAccessor[] oneofs;

        public FieldAccessorTable(Descriptor descriptors$Descriptor0, String[] arr_s) {
        }

        public FieldAccessorTable(Descriptor descriptors$Descriptor0, String[] arr_s, Class class0, Class class1) {
        }

        static Descriptor access$000(FieldAccessorTable generatedMessageV3$FieldAccessorTable0) {
        }

        static OneofAccessor access$100(FieldAccessorTable generatedMessageV3$FieldAccessorTable0, OneofDescriptor descriptors$OneofDescriptor0) {
            return generatedMessageV3$FieldAccessorTable0.getOneof(descriptors$OneofDescriptor0);
        }

        static boolean access$1200(FileDescriptor descriptors$FileDescriptor0) {
        }

        public FieldAccessorTable ensureFieldAccessorsInitialized(Class class0, Class class1) {
        }

        private FieldAccessor getField(FieldDescriptor descriptors$FieldDescriptor0) {
            if(descriptors$FieldDescriptor0.getContainingType() == this.descriptor) {
                if(!descriptors$FieldDescriptor0.isExtension()) {
                    return this.fields[descriptors$FieldDescriptor0.getIndex()];
                }
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }

        private OneofAccessor getOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        private static boolean supportFieldPresence(FileDescriptor descriptors$FileDescriptor0) {
            return descriptors$FileDescriptor0.getSyntax() == Syntax.PROTO2;
        }
    }

    public static final class UnusedPrivateParameter {
        static final UnusedPrivateParameter INSTANCE;

        static {
            UnusedPrivateParameter.INSTANCE = new UnusedPrivateParameter();
        }
    }

    public static boolean alwaysUseFieldBuilders;
    private static final long serialVersionUID;
    public UnknownFieldSet unknownFields;

    static {
    }

    protected GeneratedMessageV3() {
    }

    protected GeneratedMessageV3(Builder generatedMessageV3$Builder0) {
    }

    static Extension access$500(ExtensionLite extensionLite0) {
    }

    static Map access$800(GeneratedMessageV3 generatedMessageV30, boolean z) {
    }

    protected static boolean canUseUnsafe() {
    }

    private static Extension checkNotLite(ExtensionLite extensionLite0) {
    }

    protected static int computeStringSize(int v, Object object0) {
    }

    protected static int computeStringSizeNoTag(Object object0) {
    }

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

    static void enableAlwaysUseFieldBuildersForTesting() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Map getAllFields() {
    }

    private Map getAllFieldsMutable(boolean z) {
    }

    Map getAllFieldsRaw() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Descriptor getDescriptorForType() {
        return FieldAccessorTable.access$000(this.internalGetFieldAccessorTable());
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    Object getFieldRaw(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    private static Method getMethodOrDie(Class class0, String s, Class[] arr_class) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
    }

    @Override  // com.google.protobuf.Message, com.google.protobuf.MessageLite
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        return this.internalGetFieldAccessorTable().getField(descriptors$FieldDescriptor0).getRepeated(this, v);
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
    }

    protected abstract FieldAccessorTable internalGetFieldAccessorTable();

    protected MapField internalGetMapField(int v) {
    }

    private static Object invokeOrDie(Method method0, Object object0, Object[] arr_object) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean isInitialized() {
    }

    protected void makeExtensionsImmutable() {
    }

    private static void maybeSerializeBooleanEntryTo(CodedOutputStream codedOutputStream0, Map map0, MapEntry mapEntry0, int v, boolean z) throws IOException {
    }

    protected static BooleanList mutableCopy(BooleanList internal$BooleanList0) {
    }

    protected static DoubleList mutableCopy(DoubleList internal$DoubleList0) {
    }

    protected static FloatList mutableCopy(FloatList internal$FloatList0) {
    }

    protected static IntList mutableCopy(IntList internal$IntList0) {
    }

    protected static LongList mutableCopy(LongList internal$LongList0) {
    }

    protected static BooleanList newBooleanList() {
        return new BooleanArrayList();
    }

    @Override  // com.google.protobuf.AbstractMessage
    protected com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.AbstractMessage.BuilderParent abstractMessage$BuilderParent0) {

        class com.google.protobuf.GeneratedMessageV3.1 implements BuilderParent {
            final com.google.protobuf.AbstractMessage.BuilderParent val$parent;

            com.google.protobuf.GeneratedMessageV3.1(GeneratedMessageV3 generatedMessageV30, com.google.protobuf.AbstractMessage.BuilderParent abstractMessage$BuilderParent0) {
            }

            @Override  // com.google.protobuf.AbstractMessage$BuilderParent
            public void markDirty() {
            }
        }

    }

    protected abstract com.google.protobuf.Message.Builder newBuilderForType(BuilderParent arg1);

    protected static DoubleList newDoubleList() {
        return new DoubleArrayList();
    }

    protected static FloatList newFloatList() {
    }

    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    protected static IntList newIntList() {
    }

    protected static LongList newLongList() {
    }

    public static Message parseDelimitedWithIOException(Parser parser0, InputStream inputStream0) throws IOException {
    }

    public static Message parseDelimitedWithIOException(Parser parser0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    protected boolean parseUnknownField(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        return codedInputStream0.shouldDiscardUnknownFields() ? codedInputStream0.skipField(v) : unknownFieldSet$Builder0.mergeFieldFrom(v, codedInputStream0);
    }

    protected boolean parseUnknownFieldProto3(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
        return this.parseUnknownField(codedInputStream0, unknownFieldSet$Builder0, extensionRegistryLite0, v);
    }

    public static Message parseWithIOException(Parser parser0, CodedInputStream codedInputStream0) throws IOException {
    }

    public static Message parseWithIOException(Parser parser0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Message parseWithIOException(Parser parser0, InputStream inputStream0) throws IOException {
        try {
            return (Message)parser0.parseFrom(inputStream0);
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.unwrapIOException();
        }
    }

    public static Message parseWithIOException(Parser parser0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    protected static void serializeBooleanMapTo(CodedOutputStream codedOutputStream0, MapField mapField0, MapEntry mapEntry0, int v) throws IOException {
    }

    protected static void serializeIntegerMapTo(CodedOutputStream codedOutputStream0, MapField mapField0, MapEntry mapEntry0, int v) throws IOException {
    }

    protected static void serializeLongMapTo(CodedOutputStream codedOutputStream0, MapField mapField0, MapEntry mapEntry0, int v) throws IOException {
        Map map0 = mapField0.getMap();
        if(!codedOutputStream0.isSerializationDeterministic()) {
            GeneratedMessageV3.serializeMapTo(codedOutputStream0, map0, mapEntry0, v);
            return;
        }
        long[] arr_v = new long[map0.size()];
        Iterator iterator0 = map0.keySet().iterator();
        for(int v2 = 0; iterator0.hasNext(); ++v2) {
            Object object0 = iterator0.next();
            arr_v[v2] = (long)(((Long)object0));
        }
        Arrays.sort(arr_v);
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            long v3 = arr_v[v1];
            codedOutputStream0.writeMessage(v, mapEntry0.newBuilderForType().setKey(Long.valueOf(v3)).setValue(map0.get(Long.valueOf(v3))).build());
        }
    }

    private static void serializeMapTo(CodedOutputStream codedOutputStream0, Map map0, MapEntry mapEntry0, int v) throws IOException {
    }

    protected static void serializeStringMapTo(CodedOutputStream codedOutputStream0, MapField mapField0, MapEntry mapEntry0, int v) throws IOException {
    }

    protected Object writeReplace() throws ObjectStreamException {
    }

    protected static void writeString(CodedOutputStream codedOutputStream0, int v, Object object0) throws IOException {
    }

    protected static void writeStringNoTag(CodedOutputStream codedOutputStream0, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }
}

