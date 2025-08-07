package com.google.gson.internal.bind;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;

public final class JsonTreeWriter extends JsonWriter {
    private static final JsonPrimitive SENTINEL_CLOSED;
    private static final Writer UNWRITABLE_WRITER;
    private String pendingName;
    private JsonElement product;
    private final List stack;

    static {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter beginArray() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter beginObject() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public void close() throws IOException {
        if(this.stack.isEmpty()) {
            this.stack.add(JsonTreeWriter.SENTINEL_CLOSED);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter endArray() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter endObject() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public void flush() throws IOException {
    }

    public JsonElement get() {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter name(String s) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter nullValue() throws IOException {
    }

    private JsonElement peek() {
    }

    private void put(JsonElement jsonElement0) {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter value(double f) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter value(long v) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter value(Boolean boolean0) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter value(Number number0) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter value(String s) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonWriter
    public JsonWriter value(boolean z) throws IOException {
    }

    class com.google.gson.internal.bind.JsonTreeWriter.1 extends Writer {
        @Override
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override
        public void write(char[] arr_c, int v, int v1) {
        }
    }

}

