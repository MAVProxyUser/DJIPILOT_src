package com.google.protobuf;

final class ExtensionRegistryFactory {
    static final Class EXTENSION_REGISTRY_CLASS;
    static final String FULL_REGISTRY_CLASS_NAME;

    static {
    }

    public static ExtensionRegistryLite create() {
    }

    public static ExtensionRegistryLite createEmpty() {
    }

    private static final ExtensionRegistryLite invokeSubclassFactory(String s) throws Exception {
    }

    static boolean isFullRegistry(ExtensionRegistryLite extensionRegistryLite0) {
        return ExtensionRegistryFactory.EXTENSION_REGISTRY_CLASS != null && (ExtensionRegistryFactory.EXTENSION_REGISTRY_CLASS.isAssignableFrom(extensionRegistryLite0.getClass()));
    }

    static Class reflectExtensionRegistry() {
    }
}

