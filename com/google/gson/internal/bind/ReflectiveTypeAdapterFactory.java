package com.google.gson.internal.bind;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    public static final class Adapter extends TypeAdapter {
        private final Map boundFields;
        private final ObjectConstructor constructor;

        Adapter(ObjectConstructor objectConstructor0, Map map0) {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    static abstract class BoundField {
        final boolean deserialized;
        final String name;
        final boolean serialized;

        protected BoundField(String s, boolean z, boolean z1) {
        }

        abstract void read(JsonReader arg1, Object arg2) throws IOException, IllegalAccessException;

        abstract void write(JsonWriter arg1, Object arg2) throws IOException, IllegalAccessException;

        abstract boolean writeField(Object arg1) throws IOException, IllegalAccessException;
    }

    private final ReflectionAccessor accessor;
    private final ConstructorConstructor constructorConstructor;
    private final Excluder excluder;
    private final FieldNamingStrategy fieldNamingPolicy;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor0, FieldNamingStrategy fieldNamingStrategy0, Excluder excluder0, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory0) {
    }

    @Override  // com.google.gson.TypeAdapterFactory
    public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        Class class0 = typeToken0.getRawType();
        return !Object.class.isAssignableFrom(class0) ? null : new Adapter(this.constructorConstructor.get(typeToken0), this.getBoundFields(gson0, typeToken0, class0));
    }

    private BoundField createBoundField(Gson gson0, Field field0, String s, TypeToken typeToken0, boolean z, boolean z1) {

        class com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1 extends BoundField {
            final Gson val$context;
            final Field val$field;
            final TypeToken val$fieldType;
            final boolean val$isPrimitive;
            final boolean val$jsonAdapterPresent;
            final TypeAdapter val$typeAdapter;

            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1(ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory0, String s, boolean z, boolean z1, Field field0, boolean z2, TypeAdapter typeAdapter0, Gson gson0, TypeToken typeToken0, boolean z3) {
            }

            @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField
            void read(JsonReader jsonReader0, Object object0) throws IOException, IllegalAccessException {
            }

            @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField
            void write(JsonWriter jsonWriter0, Object object0) throws IOException, IllegalAccessException {
            }

            @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField
            public boolean writeField(Object object0) throws IOException, IllegalAccessException {
            }
        }

    }

    static boolean excludeField(Field field0, boolean z, Excluder excluder0) {
    }

    public boolean excludeField(Field field0, boolean z) {
    }

    private Map getBoundFields(Gson gson0, TypeToken typeToken0, Class class0) {
    }

    private List getFieldNames(Field field0) {
    }
}

