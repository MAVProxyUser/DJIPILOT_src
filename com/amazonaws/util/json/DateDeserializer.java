package com.amazonaws.util.json;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class DateDeserializer implements JsonDeserializer, JsonSerializer {
    private final List dateFormats;
    private final SimpleDateFormat mIso8601DateFormat;
    private SimpleDateFormat mSimpleDateFormat;

    public DateDeserializer(String[] arr_s) {
    }

    @Override  // com.google.gson.JsonDeserializer
    public Object deserialize(JsonElement jsonElement0, Type type0, JsonDeserializationContext jsonDeserializationContext0) throws JsonParseException {
        return this.deserialize(jsonElement0, type0, jsonDeserializationContext0);
    }

    public Date deserialize(JsonElement jsonElement0, Type type0, JsonDeserializationContext jsonDeserializationContext0) {
    }

    @Override  // com.google.gson.JsonSerializer
    public JsonElement serialize(Object object0, Type type0, JsonSerializationContext jsonSerializationContext0) {
    }

    public JsonElement serialize(Date date0, Type type0, JsonSerializationContext jsonSerializationContext0) {
    }
}

