package com.mapbox.geojson.internal.typeadapters;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map;

public final class RuntimeTypeAdapterFactory implements TypeAdapterFactory {
    private final Class baseType;
    private final Map labelToSubtype;
    private final boolean maintainType;
    private final Map subtypeToLabel;
    private final String typeFieldName;

    private RuntimeTypeAdapterFactory(Class class0, String s, boolean z) {
    }

    static boolean access$000(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0) {
    }

    static String access$100(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0) {
    }

    static Class access$200(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0) {
    }

    static Map access$300(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0) {
    }

    @Override  // com.google.gson.TypeAdapterFactory
    public TypeAdapter create(Gson gson0, TypeToken typeToken0) {

        class com.mapbox.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.1 extends TypeAdapter {
            final Map val$labelToDelegate;
            final Map val$subtypeToDelegate;

            com.mapbox.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.1(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0, Map map0, Map map1) {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            }
        }

    }

    public static RuntimeTypeAdapterFactory of(Class class0) {
    }

    public static RuntimeTypeAdapterFactory of(Class class0, String s) {
        return new RuntimeTypeAdapterFactory(class0, s, false);
    }

    public static RuntimeTypeAdapterFactory of(Class class0, String s, boolean z) {
        return new RuntimeTypeAdapterFactory(class0, s, z);
    }

    public RuntimeTypeAdapterFactory registerSubtype(Class class0) {
    }

    public RuntimeTypeAdapterFactory registerSubtype(Class class0, String s) {
    }
}

