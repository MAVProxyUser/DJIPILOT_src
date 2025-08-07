package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;

public abstract class TypeAdapter {
    public final Object fromJson(Reader reader0) throws IOException {
    }

    public final Object fromJson(String s) throws IOException {
    }

    public final Object fromJsonTree(JsonElement jsonElement0) {
    }

    public final TypeAdapter nullSafe() {
        return new TypeAdapter() {
            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            }
        };
    }

    public abstract Object read(JsonReader arg1) throws IOException;

    public final String toJson(Object object0) {
        StringWriter stringWriter0 = new StringWriter();
        try {
            this.toJson(stringWriter0, object0);
            return stringWriter0.toString();
        }
        catch(IOException iOException0) {
            throw new AssertionError(iOException0);
        }
    }

    public final void toJson(Writer writer0, Object object0) throws IOException {
    }

    public final JsonElement toJsonTree(Object object0) {
    }

    public abstract void write(JsonWriter arg1, Object arg2) throws IOException;
}

