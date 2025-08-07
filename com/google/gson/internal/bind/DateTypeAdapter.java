package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;

public final class DateTypeAdapter extends TypeAdapter {
    public static final TypeAdapterFactory FACTORY;
    private final List dateFormats;

    static {
    }

    private Date deserializeToDate(String s) {
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
    }

    public Date read(JsonReader jsonReader0) throws IOException {
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        this.write(jsonWriter0, ((Date)object0));
    }

    public void write(JsonWriter jsonWriter0, Date date0) throws IOException {
        synchronized(this) {
            if(date0 == null) {
                jsonWriter0.nullValue();
                return;
            }
            goto label_5;
        }
        return;
        try {
        label_5:
            jsonWriter0.value(((DateFormat)this.dateFormats.get(0)).format(date0));
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    class com.google.gson.internal.bind.DateTypeAdapter.1 implements TypeAdapterFactory {
        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        }
    }

}

