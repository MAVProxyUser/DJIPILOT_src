package com.google.protobuf;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class ExtensionRegistry extends ExtensionRegistryLite {
    static final class DescriptorIntPair {
        private final Descriptor descriptor;
        private final int number;

        DescriptorIntPair(Descriptor descriptors$Descriptor0, int v) {
        }

        static Descriptor access$000(DescriptorIntPair extensionRegistry$DescriptorIntPair0) {
            return extensionRegistry$DescriptorIntPair0.descriptor;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            return this.descriptor.hashCode() * 0xFFFF + this.number;
        }
    }

    public static final class ExtensionInfo {
        public final Message defaultInstance;
        public final FieldDescriptor descriptor;

        private ExtensionInfo(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private ExtensionInfo(FieldDescriptor descriptors$FieldDescriptor0, Message message0) {
            this.descriptor = descriptors$FieldDescriptor0;
            this.defaultInstance = message0;
        }

        ExtensionInfo(FieldDescriptor descriptors$FieldDescriptor0, Message message0, com.google.protobuf.ExtensionRegistry.1 extensionRegistry$10) {
        }
    }

    static final ExtensionRegistry EMPTY_REGISTRY;
    private final Map immutableExtensionsByName;
    private final Map immutableExtensionsByNumber;
    private final Map mutableExtensionsByName;
    private final Map mutableExtensionsByNumber;

    static {
    }

    private ExtensionRegistry() {
    }

    private ExtensionRegistry(ExtensionRegistry extensionRegistry0) {
        super(extensionRegistry0);
        this.immutableExtensionsByName = Collections.unmodifiableMap(extensionRegistry0.immutableExtensionsByName);
        this.mutableExtensionsByName = Collections.unmodifiableMap(extensionRegistry0.mutableExtensionsByName);
        this.immutableExtensionsByNumber = Collections.unmodifiableMap(extensionRegistry0.immutableExtensionsByNumber);
        this.mutableExtensionsByNumber = Collections.unmodifiableMap(extensionRegistry0.mutableExtensionsByNumber);
    }

    ExtensionRegistry(boolean z) {
    }

    private void add(ExtensionInfo extensionRegistry$ExtensionInfo0, ExtensionType extension$ExtensionType0) {
    }

    public void add(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    public void add(FieldDescriptor descriptors$FieldDescriptor0, Message message0) {
    }

    public void add(Extension extension0) {
    }

    public void add(GeneratedExtension generatedMessage$GeneratedExtension0) {
        this.add(generatedMessage$GeneratedExtension0);
    }

    public ExtensionInfo findExtensionByName(String s) {
    }

    @Deprecated
    public ExtensionInfo findExtensionByNumber(Descriptor descriptors$Descriptor0, int v) {
        return this.findImmutableExtensionByNumber(descriptors$Descriptor0, v);
    }

    public ExtensionInfo findImmutableExtensionByName(String s) {
    }

    public ExtensionInfo findImmutableExtensionByNumber(Descriptor descriptors$Descriptor0, int v) {
    }

    public ExtensionInfo findMutableExtensionByName(String s) {
    }

    public ExtensionInfo findMutableExtensionByNumber(Descriptor descriptors$Descriptor0, int v) {
        DescriptorIntPair extensionRegistry$DescriptorIntPair0 = new DescriptorIntPair(descriptors$Descriptor0, v);
        return (ExtensionInfo)this.mutableExtensionsByNumber.get(extensionRegistry$DescriptorIntPair0);
    }

    public Set getAllImmutableExtensionsByExtendedType(String s) {
    }

    public Set getAllMutableExtensionsByExtendedType(String s) {
    }

    public static ExtensionRegistry getEmptyRegistry() {
        return ExtensionRegistry.EMPTY_REGISTRY;
    }

    public ExtensionRegistry getUnmodifiable() {
    }

    @Override  // com.google.protobuf.ExtensionRegistryLite
    public ExtensionRegistryLite getUnmodifiable() {
    }

    static ExtensionInfo newExtensionInfo(Extension extension0) {
        if(extension0.getDescriptor().getJavaType() == JavaType.MESSAGE) {
            if(extension0.getMessageDefaultInstance() != null) {
                return new ExtensionInfo(extension0.getDescriptor(), extension0.getMessageDefaultInstance(), null);
            }
            throw new IllegalStateException("Registered message-type extension had null default instance: " + extension0.getDescriptor().getFullName());
        }
        return new ExtensionInfo(extension0.getDescriptor(), null, null);
    }

    public static ExtensionRegistry newInstance() {
    }

    class com.google.protobuf.ExtensionRegistry.1 {
        static final int[] $SwitchMap$com$google$protobuf$Extension$ExtensionType;

        static {
        }
    }

}

