package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public abstract class GeneratedMessage extends AbstractMessage implements Serializable {
    public static abstract class Builder extends com.google.protobuf.AbstractMessage.Builder {
        class BuilderParentImpl implements BuilderParent {
            private BuilderParentImpl(Builder generatedMessage$Builder0) {
            }

            BuilderParentImpl(Builder generatedMessage$Builder0, com.google.protobuf.GeneratedMessage.1 generatedMessage$10) {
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

        protected Builder(BuilderParent generatedMessage$BuilderParent0) {
        }

        static Map access$900(Builder generatedMessage$Builder0) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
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
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        public Builder clone() {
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
            return this.internalGetFieldAccessorTable().getOneof(descriptors$OneofDescriptor0).get(this);
        }

        protected BuilderParent getParentForChildren() {
            if(this.meAsParent == null) {
                this.meAsParent = new BuilderParentImpl(this, null);
            }
            return this.meAsParent;
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
            return this.internalGetFieldAccessorTable().getField(descriptors$FieldDescriptor0).getRepeated(this, v);
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder getRepeatedFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0, int v) {
            return this.internalGetFieldAccessorTable().getField(descriptors$FieldDescriptor0).getRepeatedBuilder(this, v);
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.internalGetFieldAccessorTable().getField(descriptors$FieldDescriptor0).has(this);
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
            return this.isClean;
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            Iterator iterator0 = this.getDescriptorForType().getFields().iterator();
        label_1:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)object0;
                if((descriptors$FieldDescriptor0.isRequired()) && !this.hasField(descriptors$FieldDescriptor0)) {
                    return false;
                }
                if(descriptors$FieldDescriptor0.getJavaType() != JavaType.MESSAGE) {
                    continue;
                }
                if(descriptors$FieldDescriptor0.isRepeated()) {
                    Iterator iterator1 = ((List)this.getField(descriptors$FieldDescriptor0)).iterator();
                    while(true) {
                    label_9:
                        if(!iterator1.hasNext()) {
                            continue label_1;
                        }
                        Object object1 = iterator1.next();
                        if(((Message)object1).isInitialized()) {
                            goto label_9;
                        }
                        return false;
                    }
                    return false;
                }
                if(!this.hasField(descriptors$FieldDescriptor0) || (((Message)this.getField(descriptors$FieldDescriptor0)).isInitialized())) {
                    continue;
                }
                return false;
            }
            return true;
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        protected void markClean() {
            this.isClean = true;
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            this.unknownFields = UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFieldSet0).build();
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder newBuilderForField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        protected void onBuilt() {
        }

        protected final void onChanged() {
        }

        protected boolean parseUnknownField(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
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
            return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }
    }

    public interface BuilderParent extends com.google.protobuf.AbstractMessage.BuilderParent {
    }

    static abstract class CachedDescriptorRetriever implements ExtensionDescriptorRetriever {
        private volatile FieldDescriptor descriptor;

        private CachedDescriptorRetriever() {
        }

        CachedDescriptorRetriever(com.google.protobuf.GeneratedMessage.1 generatedMessage$10) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtensionDescriptorRetriever
        public FieldDescriptor getDescriptor() {
            if(this.descriptor == null) {
                synchronized(this) {
                    if(this.descriptor == null) {
                        this.descriptor = this.loadDescriptor();
                    }
                    return this.descriptor;
                }
            }
            return this.descriptor;
        }

        protected abstract FieldDescriptor loadDescriptor();
    }

    public static abstract class ExtendableBuilder extends Builder implements ExtendableMessageOrBuilder {
        private FieldSet extensions;

        protected ExtendableBuilder() {
            this.extensions = FieldSet.emptySet();
        }

        protected ExtendableBuilder(BuilderParent generatedMessage$BuilderParent0) {
            super(generatedMessage$BuilderParent0);
            this.extensions = FieldSet.emptySet();
        }

        static FieldSet access$400(ExtendableBuilder generatedMessage$ExtendableBuilder0) {
        }

        public final ExtendableBuilder addExtension(Extension extension0, Object object0) {
        }

        public final ExtendableBuilder addExtension(ExtensionLite extensionLite0, Object object0) {
        }

        public ExtendableBuilder addExtension(GeneratedExtension generatedMessage$GeneratedExtension0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public ExtendableBuilder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        private FieldSet buildExtensions() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
            return this.clear();
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Builder clear() {
        }

        public ExtendableBuilder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        public final ExtendableBuilder clearExtension(Extension extension0) {
        }

        public final ExtendableBuilder clearExtension(ExtensionLite extensionLite0) {
        }

        public ExtendableBuilder clearExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public ExtendableBuilder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Builder clone() {
            return this.clone();
        }

        public ExtendableBuilder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.Message.Builder clone() {
            return this.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
            return this.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        private void ensureExtensionsIsMutable() {
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder, com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0, int v) {
            return this.getExtension(extension0, v);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final int getExtensionCount(Extension extension0) {
            return this.getExtensionCount(extension0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final int getExtensionCount(ExtensionLite extensionLite0) {
            Extension extension0 = GeneratedMessage.access$500(extensionLite0);
            this.verifyExtensionContainingType(extension0);
            FieldDescriptor descriptors$FieldDescriptor0 = extension0.getDescriptor();
            return this.extensions.getRepeatedFieldCount(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final int getExtensionCount(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder, com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder, com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder, com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final boolean hasExtension(Extension extension0) {
            return this.hasExtension(extension0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final boolean hasExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final boolean hasExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder, com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        void internalSetExtensionSet(FieldSet fieldSet0) {
            this.extensions = fieldSet0;
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder, com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        protected final void mergeExtensionFields(ExtendableMessage generatedMessage$ExtendableMessage0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        protected boolean parseUnknownField(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
            return MessageReflection.mergeFieldFrom(codedInputStream0, unknownFieldSet$Builder0, extensionRegistryLite0, this.getDescriptorForType(), new BuilderAdapter(this), v);
        }

        public final ExtendableBuilder setExtension(Extension extension0, int v, Object object0) {
            return this.setExtension(extension0, v, object0);
        }

        public final ExtendableBuilder setExtension(Extension extension0, Object object0) {
            return this.setExtension(extension0, object0);
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite0, int v, Object object0) {
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite0, Object object0) {
        }

        public ExtendableBuilder setExtension(GeneratedExtension generatedMessage$GeneratedExtension0, int v, Object object0) {
        }

        public ExtendableBuilder setExtension(GeneratedExtension generatedMessage$GeneratedExtension0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public ExtendableBuilder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public ExtendableBuilder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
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

    public static abstract class ExtendableMessage extends GeneratedMessage implements ExtendableMessageOrBuilder {
        public class ExtensionWriter {
            private final Iterator iter;
            private final boolean messageSetWireFormat;
            private Map.Entry next;

            private ExtensionWriter(ExtendableMessage generatedMessage$ExtendableMessage0, boolean z) {
            }

            ExtensionWriter(ExtendableMessage generatedMessage$ExtendableMessage0, boolean z, com.google.protobuf.GeneratedMessage.1 generatedMessage$10) {
            }

            public void writeUntil(int v, CodedOutputStream codedOutputStream0) throws IOException {
            }
        }

        private final FieldSet extensions;
        private static final long serialVersionUID;

        protected ExtendableMessage() {
        }

        protected ExtendableMessage(ExtendableBuilder generatedMessage$ExtendableBuilder0) {
        }

        static FieldSet access$600(ExtendableMessage generatedMessage$ExtendableMessage0) {
            return generatedMessage$ExtendableMessage0.extensions;
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        protected int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet() {
        }

        @Override  // com.google.protobuf.GeneratedMessage, com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
            Map map0 = GeneratedMessage.access$800(this, false);
            map0.putAll(this.getExtensionFields());
            return Collections.unmodifiableMap(map0);
        }

        @Override  // com.google.protobuf.GeneratedMessage
        public Map getAllFieldsRaw() {
            Map map0 = GeneratedMessage.access$800(this, false);
            map0.putAll(this.getExtensionFields());
            return Collections.unmodifiableMap(map0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(Extension extension0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(ExtensionLite extensionLite0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
            return this.getExtension(generatedMessage$GeneratedExtension0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final Object getExtension(GeneratedExtension generatedMessage$GeneratedExtension0, int v) {
            return this.getExtension(generatedMessage$GeneratedExtension0, v);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final int getExtensionCount(Extension extension0) {
            return this.getExtensionCount(extension0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final int getExtensionCount(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final int getExtensionCount(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        protected Map getExtensionFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessage, com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage, com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessage, com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
            if(descriptors$FieldDescriptor0.isExtension()) {
                this.verifyContainingType(descriptors$FieldDescriptor0);
                return this.extensions.getRepeatedFieldCount(descriptors$FieldDescriptor0);
            }
            return super.getRepeatedFieldCount(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final boolean hasExtension(Extension extension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final boolean hasExtension(ExtensionLite extensionLite0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage$ExtendableMessageOrBuilder
        public final boolean hasExtension(GeneratedExtension generatedMessage$GeneratedExtension0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage, com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessage, com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        @Override  // com.google.protobuf.GeneratedMessage
        protected void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        protected ExtensionWriter newExtensionWriter() {
        }

        protected ExtensionWriter newMessageSetExtensionWriter() {
        }

        @Override  // com.google.protobuf.GeneratedMessage
        protected boolean parseUnknownField(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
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

            Object get(GeneratedMessage arg1);

            com.google.protobuf.Message.Builder getBuilder(Builder arg1);

            Object getRaw(Builder arg1);

            Object getRaw(GeneratedMessage arg1);

            Object getRepeated(Builder arg1, int arg2);

            Object getRepeated(GeneratedMessage arg1, int arg2);

            com.google.protobuf.Message.Builder getRepeatedBuilder(Builder arg1, int arg2);

            int getRepeatedCount(Builder arg1);

            int getRepeatedCount(GeneratedMessage arg1);

            Object getRepeatedRaw(Builder arg1, int arg2);

            Object getRepeatedRaw(GeneratedMessage arg1, int arg2);

            boolean has(Builder arg1);

            boolean has(GeneratedMessage arg1);

            com.google.protobuf.Message.Builder newBuilder();

            void set(Builder arg1, Object arg2);

            void setRepeated(Builder arg1, int arg2, Object arg3);
        }

        static class MapFieldAccessor implements FieldAccessor {
            private final FieldDescriptor field;
            private final Message mapEntryMessageDefaultInstance;

            MapFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void addRepeated(Builder generatedMessage$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void clear(Builder generatedMessage$Builder0) {
                this.getMutableMapField(generatedMessage$Builder0).getMutableList().clear();
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object get(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object get(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessage$Builder0) {
            }

            private MapField getMapField(Builder generatedMessage$Builder0) {
            }

            private MapField getMapField(GeneratedMessage generatedMessage0) {
            }

            private MapField getMutableMapField(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRaw(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRaw(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeated(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeated(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessage$Builder0, int v) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(GeneratedMessage generatedMessage0) {
                return this.getMapField(generatedMessage0).getList().size();
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public boolean has(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public boolean has(GeneratedMessage generatedMessage0) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
                return this.mapEntryMessageDefaultInstance.newBuilderForType();
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void set(Builder generatedMessage$Builder0, Object object0) {
                this.clear(generatedMessage$Builder0);
                for(Object object1: ((List)object0)) {
                    this.addRepeated(generatedMessage$Builder0, object1);
                }
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void setRepeated(Builder generatedMessage$Builder0, int v, Object object0) {
            }
        }

        static class OneofAccessor {
            private final Method caseMethod;
            private final Method caseMethodBuilder;
            private final Method clearMethod;
            private final Descriptor descriptor;

            OneofAccessor(Descriptor descriptors$Descriptor0, String s, Class class0, Class class1) {
                this.descriptor = descriptors$Descriptor0;
                this.caseMethod = GeneratedMessage.access$1100(class0, "get" + s + "Case", new Class[0]);
                this.caseMethodBuilder = GeneratedMessage.access$1100(class1, "get" + s + "Case", new Class[0]);
                this.clearMethod = GeneratedMessage.access$1100(class1, "clear" + s, new Class[0]);
            }

            public void clear(Builder generatedMessage$Builder0) {
            }

            public FieldDescriptor get(Builder generatedMessage$Builder0) {
            }

            public FieldDescriptor get(GeneratedMessage generatedMessage0) {
            }

            public boolean has(Builder generatedMessage$Builder0) {
                return ((EnumLite)GeneratedMessage.invokeOrDie(this.caseMethodBuilder, generatedMessage$Builder0, new Object[0])).getNumber() != 0;
            }

            public boolean has(GeneratedMessage generatedMessage0) {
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

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public void addRepeated(Builder generatedMessage$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public Object get(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public Object get(GeneratedMessage generatedMessage0) {
                ArrayList arrayList0 = new ArrayList();
                int v = this.getRepeatedCount(generatedMessage0);
                for(int v1 = 0; v1 < v; ++v1) {
                    arrayList0.add(this.getRepeated(generatedMessage0, v1));
                }
                return Collections.unmodifiableList(arrayList0);
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public Object getRepeated(Builder generatedMessage$Builder0, int v) {
                if(this.supportUnknownEnumValue) {
                    int v1 = (int)(((Integer)GeneratedMessage.invokeOrDie(this.getRepeatedValueMethodBuilder, generatedMessage$Builder0, new Object[]{v})));
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(v1);
                }
                Object object0 = super.getRepeated(generatedMessage$Builder0, v);
                return GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, object0, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public Object getRepeated(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public void setRepeated(Builder generatedMessage$Builder0, int v, Object object0) {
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

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void addRepeated(Builder generatedMessage$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void clear(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object get(Builder generatedMessage$Builder0) {
                return GeneratedMessage.invokeOrDie(this.getMethodBuilder, generatedMessage$Builder0, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object get(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRaw(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRaw(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeated(Builder generatedMessage$Builder0, int v) {
                return GeneratedMessage.invokeOrDie(this.getRepeatedMethodBuilder, generatedMessage$Builder0, new Object[]{v});
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeated(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(Builder generatedMessage$Builder0) {
                return (int)(((Integer)GeneratedMessage.invokeOrDie(this.getCountMethodBuilder, generatedMessage$Builder0, new Object[0])));
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(GeneratedMessage generatedMessage0) {
                return (int)(((Integer)GeneratedMessage.invokeOrDie(this.getCountMethod, generatedMessage0, new Object[0])));
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public boolean has(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public boolean has(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void set(Builder generatedMessage$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void setRepeated(Builder generatedMessage$Builder0, int v, Object object0) {
            }
        }

        static final class RepeatedMessageFieldAccessor extends RepeatedFieldAccessor {
            private final Method getBuilderMethodBuilder;
            private final Method newBuilderMethod;

            RepeatedMessageFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1) {
                super(descriptors$FieldDescriptor0, s, class0, class1);
                this.newBuilderMethod = GeneratedMessage.access$1100(this.type, "newBuilder", new Class[0]);
                this.getBuilderMethodBuilder = GeneratedMessage.access$1100(class1, "get" + s + "Builder", new Class[]{Integer.TYPE});
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public void addRepeated(Builder generatedMessage$Builder0, Object object0) {
                super.addRepeated(generatedMessage$Builder0, this.coerceType(object0));
            }

            private Object coerceType(Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessage$Builder0, int v) {
                return (com.google.protobuf.Message.Builder)GeneratedMessage.invokeOrDie(this.getBuilderMethodBuilder, generatedMessage$Builder0, new Object[]{v});
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
                return (com.google.protobuf.Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$RepeatedFieldAccessor
            public void setRepeated(Builder generatedMessage$Builder0, int v, Object object0) {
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

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public Object get(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public Object get(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public void set(Builder generatedMessage$Builder0, Object object0) {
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

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void addRepeated(Builder generatedMessage$Builder0, Object object0) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void clear(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object get(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object get(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessage$Builder0) {
            }

            private int getOneofFieldNumber(Builder generatedMessage$Builder0) {
            }

            private int getOneofFieldNumber(GeneratedMessage generatedMessage0) {
                return ((EnumLite)GeneratedMessage.invokeOrDie(this.caseMethod, generatedMessage0, new Object[0])).getNumber();
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRaw(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRaw(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeated(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeated(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder getRepeatedBuilder(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public int getRepeatedCount(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(Builder generatedMessage$Builder0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public Object getRepeatedRaw(GeneratedMessage generatedMessage0, int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public boolean has(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public boolean has(GeneratedMessage generatedMessage0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void set(Builder generatedMessage$Builder0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$FieldAccessor
            public void setRepeated(Builder generatedMessage$Builder0, int v, Object object0) {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }
        }

        static final class SingularMessageFieldAccessor extends SingularFieldAccessor {
            private final Method getBuilderMethodBuilder;
            private final Method newBuilderMethod;

            SingularMessageFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1, String s1) {
            }

            private Object coerceType(Object object0) {
                return this.type.isInstance(object0) ? object0 : ((com.google.protobuf.Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new Object[0])).mergeFrom(((Message)object0)).buildPartial();
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public com.google.protobuf.Message.Builder getBuilder(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public com.google.protobuf.Message.Builder newBuilder() {
                return (com.google.protobuf.Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public void set(Builder generatedMessage$Builder0, Object object0) {
            }
        }

        static final class SingularStringFieldAccessor extends SingularFieldAccessor {
            private final Method getBytesMethod;
            private final Method getBytesMethodBuilder;
            private final Method setBytesMethodBuilder;

            SingularStringFieldAccessor(FieldDescriptor descriptors$FieldDescriptor0, String s, Class class0, Class class1, String s1) {
                super(descriptors$FieldDescriptor0, s, class0, class1, s1);
                this.getBytesMethod = GeneratedMessage.access$1100(class0, "get" + s + "Bytes", new Class[0]);
                this.getBytesMethodBuilder = GeneratedMessage.access$1100(class1, "get" + s + "Bytes", new Class[0]);
                this.setBytesMethodBuilder = GeneratedMessage.access$1100(class1, "set" + s + "Bytes", new Class[]{ByteString.class});
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public Object getRaw(Builder generatedMessage$Builder0) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public Object getRaw(GeneratedMessage generatedMessage0) {
                return GeneratedMessage.invokeOrDie(this.getBytesMethod, generatedMessage0, new Object[0]);
            }

            @Override  // com.google.protobuf.GeneratedMessage$FieldAccessorTable$SingularFieldAccessor
            public void set(Builder generatedMessage$Builder0, Object object0) {
                if((object0 instanceof ByteString)) {
                    GeneratedMessage.invokeOrDie(this.setBytesMethodBuilder, generatedMessage$Builder0, new Object[]{object0});
                    return;
                }
                super.set(generatedMessage$Builder0, object0);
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

        static Descriptor access$000(FieldAccessorTable generatedMessage$FieldAccessorTable0) {
        }

        static boolean access$1300(FileDescriptor descriptors$FileDescriptor0) {
            return FieldAccessorTable.supportFieldPresence(descriptors$FileDescriptor0);
        }

        public FieldAccessorTable ensureFieldAccessorsInitialized(Class class0, Class class1) {
        }

        private FieldAccessor getField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private OneofAccessor getOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            if(descriptors$OneofDescriptor0.getContainingType() == this.descriptor) {
                return this.oneofs[descriptors$OneofDescriptor0.getIndex()];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        private boolean isMapFieldEnabled(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private static boolean supportFieldPresence(FileDescriptor descriptors$FileDescriptor0) {
        }
    }

    public static class GeneratedExtension extends Extension {
        private ExtensionDescriptorRetriever descriptorRetriever;
        private final Method enumGetValueDescriptor;
        private final Method enumValueOf;
        private final ExtensionType extensionType;
        private final Message messageDefaultInstance;
        private final Class singularType;

        GeneratedExtension(ExtensionDescriptorRetriever generatedMessage$ExtensionDescriptorRetriever0, Class class0, Message message0, ExtensionType extension$ExtensionType0) {
        }

        @Override  // com.google.protobuf.Extension
        protected Object fromReflectionType(Object object0) {
        }

        @Override  // com.google.protobuf.ExtensionLite
        public Object getDefaultValue() {
        }

        @Override  // com.google.protobuf.Extension
        public FieldDescriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.Extension
        protected ExtensionType getExtensionType() {
        }

        @Override  // com.google.protobuf.ExtensionLite
        public FieldType getLiteType() {
            return this.getDescriptor().getLiteType();
        }

        @Override  // com.google.protobuf.Extension
        public Message getMessageDefaultInstance() {
        }

        @Override  // com.google.protobuf.Extension
        public MessageLite getMessageDefaultInstance() {
        }

        @Override  // com.google.protobuf.ExtensionLite
        public int getNumber() {
        }

        public void internalInit(FieldDescriptor descriptors$FieldDescriptor0) {

            class com.google.protobuf.GeneratedMessage.GeneratedExtension.1 implements ExtensionDescriptorRetriever {
                final FieldDescriptor val$descriptor;

                com.google.protobuf.GeneratedMessage.GeneratedExtension.1(GeneratedExtension generatedMessage$GeneratedExtension0, FieldDescriptor descriptors$FieldDescriptor0) {
                }

                @Override  // com.google.protobuf.GeneratedMessage$ExtensionDescriptorRetriever
                public FieldDescriptor getDescriptor() {
                }
            }

        }

        @Override  // com.google.protobuf.ExtensionLite
        public boolean isRepeated() {
        }

        @Override  // com.google.protobuf.Extension
        protected Object singularFromReflectionType(Object object0) {
        }

        @Override  // com.google.protobuf.Extension
        protected Object singularToReflectionType(Object object0) {
            return com.google.protobuf.GeneratedMessage.5.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[this.getDescriptor().getJavaType().ordinal()] == 2 ? GeneratedMessage.invokeOrDie(this.enumGetValueDescriptor, object0, new Object[0]) : object0;
        }

        @Override  // com.google.protobuf.Extension
        protected Object toReflectionType(Object object0) {
        }
    }

    protected static boolean alwaysUseFieldBuilders;
    private static final long serialVersionUID;
    protected UnknownFieldSet unknownFields;

    static {
    }

    protected GeneratedMessage() {
    }

    protected GeneratedMessage(Builder generatedMessage$Builder0) {
    }

    static Method access$1100(Class class0, String s, Class[] arr_class) {
    }

    static Extension access$500(ExtensionLite extensionLite0) {
    }

    static Map access$800(GeneratedMessage generatedMessage0, boolean z) {
    }

    private static Extension checkNotLite(ExtensionLite extensionLite0) {
    }

    protected static int computeStringSize(int v, Object object0) {
    }

    protected static int computeStringSizeNoTag(Object object0) {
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
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        return this.internalGetFieldAccessorTable().getField(descriptors$FieldDescriptor0).get(this);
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
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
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
        return this.internalGetFieldAccessorTable().getOneof(descriptors$OneofDescriptor0).has(this);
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

    @Override  // com.google.protobuf.AbstractMessage
    protected com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.AbstractMessage.BuilderParent abstractMessage$BuilderParent0) {
        return this.newBuilderForType(new BuilderParent(abstractMessage$BuilderParent0) {
            final com.google.protobuf.AbstractMessage.BuilderParent val$parent;

            @Override  // com.google.protobuf.AbstractMessage$BuilderParent
            public void markDirty() {
            }
        });
    }

    protected abstract com.google.protobuf.Message.Builder newBuilderForType(BuilderParent arg1);

    public static GeneratedExtension newFileScopedGeneratedExtension(Class class0, Message message0) {
    }

    public static GeneratedExtension newFileScopedGeneratedExtension(Class class0, Message message0, String s, String s1) {
        return new GeneratedExtension(new CachedDescriptorRetriever(class0, s, s1) {
            final String val$descriptorOuterClass;
            final String val$extensionName;
            final Class val$singularType;

            @Override  // com.google.protobuf.GeneratedMessage$CachedDescriptorRetriever
            protected FieldDescriptor loadDescriptor() {
            }
        }, class0, message0, ExtensionType.MUTABLE);
    }

    public static GeneratedExtension newMessageScopedGeneratedExtension(Message message0, int v, Class class0, Message message1) {

        final class com.google.protobuf.GeneratedMessage.2 extends CachedDescriptorRetriever {
            final int val$descriptorIndex;
            final Message val$scope;

            com.google.protobuf.GeneratedMessage.2(Message message0, int v) {
                this.val$scope = message0;
                this.val$descriptorIndex = v;
                super(null);
            }

            @Override  // com.google.protobuf.GeneratedMessage$CachedDescriptorRetriever
            public FieldDescriptor loadDescriptor() {
            }
        }

    }

    public static GeneratedExtension newMessageScopedGeneratedExtension(Message message0, String s, Class class0, Message message1) {

        final class com.google.protobuf.GeneratedMessage.3 extends CachedDescriptorRetriever {
            final String val$name;
            final Message val$scope;

            com.google.protobuf.GeneratedMessage.3(Message message0, String s) {
            }

            @Override  // com.google.protobuf.GeneratedMessage$CachedDescriptorRetriever
            protected FieldDescriptor loadDescriptor() {
            }
        }

    }

    protected static Message parseDelimitedWithIOException(Parser parser0, InputStream inputStream0) throws IOException {
    }

    protected static Message parseDelimitedWithIOException(Parser parser0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    protected boolean parseUnknownField(CodedInputStream codedInputStream0, com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0, ExtensionRegistryLite extensionRegistryLite0, int v) throws IOException {
    }

    protected static Message parseWithIOException(Parser parser0, CodedInputStream codedInputStream0) throws IOException {
    }

    protected static Message parseWithIOException(Parser parser0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    protected static Message parseWithIOException(Parser parser0, InputStream inputStream0) throws IOException {
        try {
            return (Message)parser0.parseFrom(inputStream0);
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.unwrapIOException();
        }
    }

    protected static Message parseWithIOException(Parser parser0, InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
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

    class com.google.protobuf.GeneratedMessage.5 {
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType;

        static {
            com.google.protobuf.GeneratedMessage.5.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = new int[JavaType.values().length];
            try {
                com.google.protobuf.GeneratedMessage.5.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[JavaType.MESSAGE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.GeneratedMessage.5.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[JavaType.ENUM.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

