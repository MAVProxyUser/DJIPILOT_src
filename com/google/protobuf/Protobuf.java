package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class Protobuf {
    private static final Protobuf INSTANCE;
    private final ConcurrentMap schemaCache;
    private final SchemaFactory schemaFactory;

    static {
    }

    private Protobuf() {
        this.schemaCache = new ConcurrentHashMap();
        this.schemaFactory = new ManifestSchemaFactory();
    }

    public static Protobuf getInstance() {
    }

    int getTotalSchemaSize() {
    }

    public boolean isInitialized(Object object0) {
    }

    public void makeImmutable(Object object0) {
        this.schemaFor(object0).makeImmutable(object0);
    }

    public void mergeFrom(Object object0, Reader reader0) throws IOException {
    }

    public void mergeFrom(Object object0, Reader reader0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public Schema registerSchema(Class class0, Schema schema0) {
        Internal.checkNotNull(class0, "messageType");
        Internal.checkNotNull(schema0, "schema");
        return (Schema)this.schemaCache.putIfAbsent(class0, schema0);
    }

    public Schema registerSchemaOverride(Class class0, Schema schema0) {
        Internal.checkNotNull(class0, "messageType");
        Internal.checkNotNull(schema0, "schema");
        return (Schema)this.schemaCache.put(class0, schema0);
    }

    public Schema schemaFor(Class class0) {
    }

    public Schema schemaFor(Object object0) {
    }

    public void writeTo(Object object0, Writer writer0) throws IOException {
    }
}

