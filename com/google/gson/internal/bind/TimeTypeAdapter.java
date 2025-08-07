package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;

public final class TimeTypeAdapter extends TypeAdapter {
    public static final TypeAdapterFactory FACTORY;
    private final DateFormat format;

    static {
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
    }

    public Time read(JsonReader jsonReader0) throws IOException {
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        this.write(jsonWriter0, ((Time)object0));
    }

    public void write(JsonWriter jsonWriter0, Time time0) throws IOException {
    }

    class com.google.gson.internal.bind.TimeTypeAdapter.1 implements TypeAdapterFactory {
        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        }
    }

}

