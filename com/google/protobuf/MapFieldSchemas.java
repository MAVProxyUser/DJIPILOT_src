package com.google.protobuf;

final class MapFieldSchemas {
    private static final MapFieldSchema FULL_SCHEMA;
    private static final MapFieldSchema LITE_SCHEMA;

    static {
        MapFieldSchemas.FULL_SCHEMA = MapFieldSchemas.loadSchemaForFullRuntime();
        MapFieldSchemas.LITE_SCHEMA = new MapFieldSchemaLite();
    }

    static MapFieldSchema full() {
    }

    static MapFieldSchema lite() {
    }

    private static MapFieldSchema loadSchemaForFullRuntime() {
    }
}

