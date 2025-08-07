package com.google.firebase.encoders.json;

import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;

final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {
    private boolean active;
    private JsonValueObjectEncoderContext childContext;
    private final ObjectEncoder fallbackEncoder;
    private final boolean ignoreNullValues;
    private final JsonWriter jsonWriter;
    private final Map objectEncoders;
    private final Map valueEncoders;

    private JsonValueObjectEncoderContext(JsonValueObjectEncoderContext jsonValueObjectEncoderContext0) {
    }

    JsonValueObjectEncoderContext(Writer writer0, Map map0, Map map1, ObjectEncoder objectEncoder0, boolean z) {
        this.childContext = null;
        this.active = true;
        this.jsonWriter = new JsonWriter(writer0);
        this.objectEncoders = map0;
        this.valueEncoders = map1;
        this.fallbackEncoder = objectEncoder0;
        this.ignoreNullValues = z;
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(String s, double f) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(String s, int v) throws IOException {
        return this.add(s, v);
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(String s, long v) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(String s, Object object0) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(String s, boolean z) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(double f) throws IOException {
        return this.add(f);
    }

    @Override  // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(int v) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(long v) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(String s) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(boolean z) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(byte[] arr_b) throws IOException {
    }

    public JsonValueObjectEncoderContext add(double f) throws IOException {
    }

    public JsonValueObjectEncoderContext add(int v) throws IOException {
        this.maybeUnNest();
        this.jsonWriter.value(((long)v));
        return this;
    }

    public JsonValueObjectEncoderContext add(long v) throws IOException {
        this.maybeUnNest();
        this.jsonWriter.value(v);
        return this;
    }

    JsonValueObjectEncoderContext add(Object object0, boolean z) throws IOException {
    }

    public JsonValueObjectEncoderContext add(String s) throws IOException {
    }

    public JsonValueObjectEncoderContext add(String s, double f) throws IOException {
    }

    public JsonValueObjectEncoderContext add(String s, int v) throws IOException {
    }

    public JsonValueObjectEncoderContext add(String s, long v) throws IOException {
    }

    public JsonValueObjectEncoderContext add(String s, Object object0) throws IOException {
    }

    public JsonValueObjectEncoderContext add(String s, boolean z) throws IOException {
        this.maybeUnNest();
        this.jsonWriter.name(s);
        return this.add(z);
    }

    public JsonValueObjectEncoderContext add(boolean z) throws IOException {
        this.maybeUnNest();
        this.jsonWriter.value(z);
        return this;
    }

    public JsonValueObjectEncoderContext add(byte[] arr_b) throws IOException {
    }

    private boolean cannotBeInline(Object object0) {
    }

    void close() throws IOException {
    }

    JsonValueObjectEncoderContext doEncode(ObjectEncoder objectEncoder0, Object object0, boolean z) throws IOException {
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext inline(Object object0) throws IOException {
    }

    private JsonValueObjectEncoderContext internalAdd(String s, Object object0) throws IOException, EncodingException {
        this.maybeUnNest();
        this.jsonWriter.name(s);
        if(object0 == null) {
            this.jsonWriter.nullValue();
            return this;
        }
        return this.add(object0, false);
    }

    private JsonValueObjectEncoderContext internalAddIgnoreNullValues(String s, Object object0) throws IOException, EncodingException {
    }

    private void maybeUnNest() throws IOException {
    }

    @Override  // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext nested(String s) throws IOException {
    }
}

