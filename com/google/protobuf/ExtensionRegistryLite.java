package com.google.protobuf;

import java.util.Map;

public class ExtensionRegistryLite {
    static final class ObjectIntPair {
        private final int number;
        private final Object object;

        ObjectIntPair(Object object0, int v) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    static final ExtensionRegistryLite EMPTY_REGISTRY_LITE;
    static final String EXTENSION_CLASS_NAME;
    private static volatile boolean eagerlyParseMessageSets;
    private static volatile ExtensionRegistryLite emptyRegistry;
    private static final Class extensionClass;
    private final Map extensionsByNumber;

    static {
        ExtensionRegistryLite.extensionClass = ExtensionRegistryLite.resolveExtensionClass();
        ExtensionRegistryLite.EMPTY_REGISTRY_LITE = new ExtensionRegistryLite(true);
    }

    ExtensionRegistryLite() {
    }

    ExtensionRegistryLite(ExtensionRegistryLite extensionRegistryLite0) {
    }

    ExtensionRegistryLite(boolean z) {
    }

    public final void add(ExtensionLite extensionLite0) {
        Class class0 = extensionLite0.getClass();
        if(GeneratedExtension.class.isAssignableFrom(class0)) {
            this.add(((GeneratedExtension)extensionLite0));
        }
        if(ExtensionRegistryFactory.isFullRegistry(this)) {
            try {
                this.getClass().getMethod("add", ExtensionRegistryLite.extensionClass).invoke(this, extensionLite0);
                return;
            }
            catch(Exception exception0) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", extensionLite0), exception0);
            }
        }
    }

    public final void add(GeneratedExtension generatedMessageLite$GeneratedExtension0) {
    }

    public GeneratedExtension findLiteExtensionByNumber(MessageLite messageLite0, int v) {
        ObjectIntPair extensionRegistryLite$ObjectIntPair0 = new ObjectIntPair(messageLite0, v);
        return (GeneratedExtension)this.extensionsByNumber.get(extensionRegistryLite$ObjectIntPair0);
    }

    public static ExtensionRegistryLite getEmptyRegistry() {
        ExtensionRegistryLite extensionRegistryLite0 = ExtensionRegistryLite.emptyRegistry;
        if(extensionRegistryLite0 == null) {
            Class class0 = ExtensionRegistryLite.class;
            synchronized(class0) {
                extensionRegistryLite0 = ExtensionRegistryLite.emptyRegistry;
                if(extensionRegistryLite0 == null) {
                    extensionRegistryLite0 = ExtensionRegistryFactory.createEmpty();
                    ExtensionRegistryLite.emptyRegistry = extensionRegistryLite0;
                }
                return extensionRegistryLite0;
            }
        }
        return extensionRegistryLite0;
    }

    public ExtensionRegistryLite getUnmodifiable() {
        return new ExtensionRegistryLite(this);
    }

    public static boolean isEagerlyParseMessageSets() {
        return ExtensionRegistryLite.eagerlyParseMessageSets;
    }

    public static ExtensionRegistryLite newInstance() {
    }

    static Class resolveExtensionClass() {
    }

    public static void setEagerlyParseMessageSets(boolean z) {
        ExtensionRegistryLite.eagerlyParseMessageSets = z;
    }
}

