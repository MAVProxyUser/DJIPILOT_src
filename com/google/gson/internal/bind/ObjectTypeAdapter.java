package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class ObjectTypeAdapter extends TypeAdapter {
    public static final TypeAdapterFactory FACTORY;
    private final Gson gson;

    static {
    }

    ObjectTypeAdapter(Gson gson0) {
        this.gson = gson0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
        switch(com.google.gson.internal.bind.ObjectTypeAdapter.2.$SwitchMap$com$google$gson$stream$JsonToken[jsonReader0.peek().ordinal()]) {
            case 1: {
                Object object0 = new ArrayList();
                jsonReader0.beginArray();
                while(jsonReader0.hasNext()) {
                    ((List)object0).add(this.read(jsonReader0));
                }
                jsonReader0.endArray();
                return object0;
            }
            case 2: {
                Object object1 = new LinkedTreeMap();
                jsonReader0.beginObject();
                while(jsonReader0.hasNext()) {
                    ((Map)object1).put(jsonReader0.nextName(), this.read(jsonReader0));
                }
                jsonReader0.endObject();
                return object1;
            }
            case 3: {
                return jsonReader0.nextString();
            }
            case 4: {
                return jsonReader0.nextDouble();
            }
            case 5: {
                return Boolean.valueOf(jsonReader0.nextBoolean());
            }
            case 6: {
                jsonReader0.nextNull();
                return null;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
    }

    class com.google.gson.internal.bind.ObjectTypeAdapter.2 {
        static final int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
        }
    }


    class com.google.gson.internal.bind.ObjectTypeAdapter.1 implements TypeAdapterFactory {
        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        }
    }

}

