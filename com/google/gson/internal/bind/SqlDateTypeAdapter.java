package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;

public final class SqlDateTypeAdapter extends TypeAdapter {
    public static final TypeAdapterFactory FACTORY;
    private final DateFormat format;

    static {
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
    }

    public Date read(JsonReader jsonReader0) throws IOException {
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
    }

    public void write(JsonWriter jsonWriter0, Date date0) throws IOException {
    }

    class com.google.gson.internal.bind.SqlDateTypeAdapter.1 implements TypeAdapterFactory {
        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        }
    }

}

