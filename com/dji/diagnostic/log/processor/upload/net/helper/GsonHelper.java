package com.dji.diagnostic.log.processor.upload.net.helper;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class GsonHelper {
    public static Gson Pd() {

        final class com.dji.diagnostic.log.processor.upload.net.helper.GsonHelper.1 extends TypeAdapter {
            public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0) throws IOException {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonWriter jsonWriter0, Integer integer0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            }
        }


        final class com.dji.diagnostic.log.processor.upload.net.helper.GsonHelper.2 extends TypeAdapter {
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonWriter jsonWriter0, Float float0) throws IOException {
            }

            public Float read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonWriter0, ((Float)object0));
            }
        }

    }
}

