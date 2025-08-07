package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;

public final class MapTypeAdapterFactory implements TypeAdapterFactory {
    final class Adapter extends TypeAdapter {
        private final ObjectConstructor constructor;
        private final TypeAdapter keyTypeAdapter;
        private final TypeAdapter valueTypeAdapter;

        public Adapter(MapTypeAdapterFactory mapTypeAdapterFactory0, Gson gson0, Type type0, TypeAdapter typeAdapter0, Type type1, TypeAdapter typeAdapter1, ObjectConstructor objectConstructor0) {
        }

        private String keyToString(JsonElement jsonElement0) {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public Map read(JsonReader jsonReader0) throws IOException {
            JsonToken jsonToken0 = jsonReader0.peek();
            if(jsonToken0 == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            Map map0 = (Map)this.constructor.construct();
            if(jsonToken0 == JsonToken.BEGIN_ARRAY) {
                jsonReader0.beginArray();
                while(jsonReader0.hasNext()) {
                    jsonReader0.beginArray();
                    Object object0 = this.keyTypeAdapter.read(jsonReader0);
                    if(map0.put(object0, this.valueTypeAdapter.read(jsonReader0)) == null) {
                        jsonReader0.endArray();
                        continue;
                    }
                    throw new JsonSyntaxException("duplicate key: " + object0);
                }
                jsonReader0.endArray();
                return map0;
            }
            jsonReader0.beginObject();
            while(jsonReader0.hasNext()) {
                JsonReaderInternalAccess.INSTANCE.promoteNameToValue(jsonReader0);
                Object object1 = this.keyTypeAdapter.read(jsonReader0);
                if(map0.put(object1, this.valueTypeAdapter.read(jsonReader0)) == null) {
                    continue;
                }
                throw new JsonSyntaxException("duplicate key: " + object1);
            }
            jsonReader0.endObject();
            return map0;
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Map map0) throws IOException {
        }
    }

    final boolean complexMapKeySerialization;
    private final ConstructorConstructor constructorConstructor;

    public MapTypeAdapterFactory(ConstructorConstructor constructorConstructor0, boolean z) {
    }

    @Override  // com.google.gson.TypeAdapterFactory
    public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
    }

    private TypeAdapter getKeyAdapter(Gson gson0, Type type0) {
    }
}

