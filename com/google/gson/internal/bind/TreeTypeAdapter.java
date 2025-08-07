package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

public final class TreeTypeAdapter extends TypeAdapter {
    final class GsonContextImpl implements JsonDeserializationContext, JsonSerializationContext {
        private GsonContextImpl(TreeTypeAdapter treeTypeAdapter0) {
        }

        GsonContextImpl(TreeTypeAdapter treeTypeAdapter0, com.google.gson.internal.bind.TreeTypeAdapter.1 treeTypeAdapter$10) {
        }

        @Override  // com.google.gson.JsonDeserializationContext
        public Object deserialize(JsonElement jsonElement0, Type type0) throws JsonParseException {
            return TreeTypeAdapter.this.gson.fromJson(jsonElement0, type0);
        }

        @Override  // com.google.gson.JsonSerializationContext
        public JsonElement serialize(Object object0) {
        }

        @Override  // com.google.gson.JsonSerializationContext
        public JsonElement serialize(Object object0, Type type0) {
        }
    }

    static final class SingleTypeFactory implements TypeAdapterFactory {
        private final JsonDeserializer deserializer;
        private final TypeToken exactType;
        private final Class hierarchyType;
        private final boolean matchRawType;
        private final JsonSerializer serializer;

        SingleTypeFactory(Object object0, TypeToken typeToken0, boolean z, Class class0) {
        }

        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
            boolean z;
            TypeToken typeToken1 = this.exactType;
            if(typeToken1 == null) {
                z = this.hierarchyType.isAssignableFrom(typeToken0.getRawType());
            }
            else if(!typeToken1.equals(typeToken0) && (!this.matchRawType || this.exactType.getType() != typeToken0.getRawType())) {
                z = false;
            }
            else {
                z = true;
            }
            return z ? new TreeTypeAdapter(this.serializer, this.deserializer, gson0, typeToken0, this) : null;
        }
    }

    private final GsonContextImpl context;
    private TypeAdapter delegate;
    private final JsonDeserializer deserializer;
    final Gson gson;
    private final JsonSerializer serializer;
    private final TypeAdapterFactory skipPast;
    private final TypeToken typeToken;

    public TreeTypeAdapter(JsonSerializer jsonSerializer0, JsonDeserializer jsonDeserializer0, Gson gson0, TypeToken typeToken0, TypeAdapterFactory typeAdapterFactory0) {
    }

    private TypeAdapter delegate() {
    }

    public static TypeAdapterFactory newFactory(TypeToken typeToken0, Object object0) {
    }

    public static TypeAdapterFactory newFactoryWithMatchRawType(TypeToken typeToken0, Object object0) {
    }

    public static TypeAdapterFactory newTypeHierarchyFactory(Class class0, Object object0) {
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
    }

    class com.google.gson.internal.bind.TreeTypeAdapter.1 {
    }

}

