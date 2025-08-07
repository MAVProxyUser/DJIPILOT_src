package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

final class DefaultDateTypeAdapter extends TypeAdapter {
    private static final String SIMPLE_NAME;
    private final List dateFormats;
    private final Class dateType;

    public DefaultDateTypeAdapter(int v, int v1) {
    }

    DefaultDateTypeAdapter(Class class0) {
    }

    DefaultDateTypeAdapter(Class class0, int v) {
    }

    public DefaultDateTypeAdapter(Class class0, int v, int v1) {
    }

    DefaultDateTypeAdapter(Class class0, String s) {
    }

    private Date deserializeToDate(String s) {
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
    }

    public Date read(JsonReader jsonReader0) throws IOException {
    }

    @Override
    public String toString() {
    }

    private static Class verifyDateType(Class class0) {
        if(class0 != Date.class && class0 != java.sql.Date.class && class0 != Timestamp.class) {
            throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + class0);
        }
        return class0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        this.write(jsonWriter0, ((Date)object0));
    }

    public void write(JsonWriter jsonWriter0, Date date0) throws IOException {
    }
}

