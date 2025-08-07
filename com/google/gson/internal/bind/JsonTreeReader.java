package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map.Entry;

public final class JsonTreeReader extends JsonReader {
    private static final Object SENTINEL_CLOSED;
    private static final Reader UNREADABLE_READER;
    private int[] pathIndices;
    private String[] pathNames;
    private Object[] stack;
    private int stackSize;

    static {
    }

    public JsonTreeReader(JsonElement jsonElement0) {
    }

    @Override  // com.google.gson.stream.JsonReader
    public void beginArray() throws IOException {
        this.expect(JsonToken.BEGIN_ARRAY);
        this.push(((JsonArray)this.peekStack()).iterator());
        this.pathIndices[this.stackSize - 1] = 0;
    }

    @Override  // com.google.gson.stream.JsonReader
    public void beginObject() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public void close() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public void endArray() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public void endObject() throws IOException {
        this.expect(JsonToken.END_OBJECT);
        this.popStack();
        this.popStack();
        int v = this.stackSize;
        if(v > 0) {
            ++this.pathIndices[v - 1];
        }
    }

    private void expect(JsonToken jsonToken0) throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public String getPath() {
    }

    @Override  // com.google.gson.stream.JsonReader
    public boolean hasNext() throws IOException {
    }

    private String locationString() {
    }

    @Override  // com.google.gson.stream.JsonReader
    public boolean nextBoolean() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public double nextDouble() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public int nextInt() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public long nextLong() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public String nextName() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public void nextNull() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public String nextString() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public JsonToken peek() throws IOException {
    }

    private Object peekStack() {
    }

    private Object popStack() {
    }

    public void promoteNameToValue() throws IOException {
        this.expect(JsonToken.NAME);
        Object object0 = ((Iterator)this.peekStack()).next();
        Map.Entry map$Entry0 = (Map.Entry)object0;
        this.push(map$Entry0.getValue());
        this.push(new JsonPrimitive(((String)map$Entry0.getKey())));
    }

    private void push(Object object0) {
    }

    @Override  // com.google.gson.stream.JsonReader
    public void skipValue() throws IOException {
    }

    @Override  // com.google.gson.stream.JsonReader
    public String toString() {
    }

    class com.google.gson.internal.bind.JsonTreeReader.1 extends Reader {
        @Override
        public void close() throws IOException {
        }

        @Override
        public int read(char[] arr_c, int v, int v1) throws IOException {
            throw new AssertionError();
        }
    }

}

