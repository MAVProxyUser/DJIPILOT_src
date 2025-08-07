package com.google.gson;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SqlDateTypeAdapter;
import com.google.gson.internal.bind.TimeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class Gson {
    static class FutureTypeAdapter extends TypeAdapter {
        private TypeAdapter delegate;

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            TypeAdapter typeAdapter0 = this.delegate;
            if(typeAdapter0 != null) {
                return typeAdapter0.read(jsonReader0);
            }
            throw new IllegalStateException();
        }

        public void setDelegate(TypeAdapter typeAdapter0) {
            if(this.delegate == null) {
                this.delegate = typeAdapter0;
                return;
            }
            throw new AssertionError();
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    static final boolean DEFAULT_COMPLEX_MAP_KEYS;
    static final boolean DEFAULT_ESCAPE_HTML;
    static final boolean DEFAULT_JSON_NON_EXECUTABLE;
    static final boolean DEFAULT_LENIENT;
    static final boolean DEFAULT_PRETTY_PRINT;
    static final boolean DEFAULT_SERIALIZE_NULLS;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES;
    private static final String JSON_NON_EXECUTABLE_PREFIX;
    private static final TypeToken NULL_KEY_SURROGATE;
    final List builderFactories;
    final List builderHierarchyFactories;
    private final ThreadLocal calls;
    final boolean complexMapKeySerialization;
    private final ConstructorConstructor constructorConstructor;
    final String datePattern;
    final int dateStyle;
    final Excluder excluder;
    final List factories;
    final FieldNamingStrategy fieldNamingStrategy;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final Map instanceCreators;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    final boolean lenient;
    final LongSerializationPolicy longSerializationPolicy;
    final boolean prettyPrinting;
    final boolean serializeNulls;
    final boolean serializeSpecialFloatingPointValues;
    final int timeStyle;
    private final Map typeTokenCache;

    static {
    }

    public Gson() {
    }

    Gson(Excluder excluder0, FieldNamingStrategy fieldNamingStrategy0, Map map0, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, LongSerializationPolicy longSerializationPolicy0, String s, int v, int v1, List list0, List list1, List list2) {
        this.calls = new ThreadLocal();
        this.typeTokenCache = new ConcurrentHashMap();
        this.excluder = excluder0;
        this.fieldNamingStrategy = fieldNamingStrategy0;
        this.instanceCreators = map0;
        this.constructorConstructor = new ConstructorConstructor(map0);
        this.serializeNulls = z;
        this.complexMapKeySerialization = z1;
        this.generateNonExecutableJson = z2;
        this.htmlSafe = z3;
        this.prettyPrinting = z4;
        this.lenient = z5;
        this.serializeSpecialFloatingPointValues = z6;
        this.longSerializationPolicy = longSerializationPolicy0;
        this.datePattern = s;
        this.dateStyle = v;
        this.timeStyle = v1;
        this.builderFactories = list0;
        this.builderHierarchyFactories = list1;
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(TypeAdapters.JSON_ELEMENT_FACTORY);
        arrayList0.add(ObjectTypeAdapter.FACTORY);
        arrayList0.add(excluder0);
        arrayList0.addAll(list2);
        arrayList0.add(TypeAdapters.STRING_FACTORY);
        arrayList0.add(TypeAdapters.INTEGER_FACTORY);
        arrayList0.add(TypeAdapters.BOOLEAN_FACTORY);
        arrayList0.add(TypeAdapters.BYTE_FACTORY);
        arrayList0.add(TypeAdapters.SHORT_FACTORY);
        TypeAdapter typeAdapter0 = Gson.longAdapter(longSerializationPolicy0);
        arrayList0.add(TypeAdapters.newFactory(Long.TYPE, Long.class, typeAdapter0));
        Class class0 = Double.TYPE;
        TypeAdapter typeAdapter1 = this.doubleAdapter(z6);
        arrayList0.add(TypeAdapters.newFactory(class0, Double.class, typeAdapter1));
        Class class1 = Float.TYPE;
        TypeAdapter typeAdapter2 = this.floatAdapter(z6);
        arrayList0.add(TypeAdapters.newFactory(class1, Float.class, typeAdapter2));
        arrayList0.add(TypeAdapters.NUMBER_FACTORY);
        arrayList0.add(TypeAdapters.ATOMIC_INTEGER_FACTORY);
        arrayList0.add(TypeAdapters.ATOMIC_BOOLEAN_FACTORY);
        TypeAdapter typeAdapter3 = Gson.atomicLongAdapter(typeAdapter0);
        arrayList0.add(TypeAdapters.newFactory(AtomicLong.class, typeAdapter3));
        TypeAdapter typeAdapter4 = Gson.atomicLongArrayAdapter(typeAdapter0);
        arrayList0.add(TypeAdapters.newFactory(AtomicLongArray.class, typeAdapter4));
        arrayList0.add(TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY);
        arrayList0.add(TypeAdapters.CHARACTER_FACTORY);
        arrayList0.add(TypeAdapters.STRING_BUILDER_FACTORY);
        arrayList0.add(TypeAdapters.STRING_BUFFER_FACTORY);
        arrayList0.add(TypeAdapters.newFactory(BigDecimal.class, TypeAdapters.BIG_DECIMAL));
        arrayList0.add(TypeAdapters.newFactory(BigInteger.class, TypeAdapters.BIG_INTEGER));
        arrayList0.add(TypeAdapters.URL_FACTORY);
        arrayList0.add(TypeAdapters.URI_FACTORY);
        arrayList0.add(TypeAdapters.UUID_FACTORY);
        arrayList0.add(TypeAdapters.CURRENCY_FACTORY);
        arrayList0.add(TypeAdapters.LOCALE_FACTORY);
        arrayList0.add(TypeAdapters.INET_ADDRESS_FACTORY);
        arrayList0.add(TypeAdapters.BIT_SET_FACTORY);
        arrayList0.add(DateTypeAdapter.FACTORY);
        arrayList0.add(TypeAdapters.CALENDAR_FACTORY);
        arrayList0.add(TimeTypeAdapter.FACTORY);
        arrayList0.add(SqlDateTypeAdapter.FACTORY);
        arrayList0.add(TypeAdapters.TIMESTAMP_FACTORY);
        arrayList0.add(ArrayTypeAdapter.FACTORY);
        arrayList0.add(TypeAdapters.CLASS_FACTORY);
        arrayList0.add(new CollectionTypeAdapterFactory(this.constructorConstructor));
        arrayList0.add(new MapTypeAdapterFactory(this.constructorConstructor, z1));
        this.jsonAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(this.constructorConstructor);
        arrayList0.add(this.jsonAdapterFactory);
        arrayList0.add(TypeAdapters.ENUM_FACTORY);
        arrayList0.add(new ReflectiveTypeAdapterFactory(this.constructorConstructor, fieldNamingStrategy0, excluder0, this.jsonAdapterFactory));
        this.factories = Collections.unmodifiableList(arrayList0);
    }

    private static void assertFullConsumption(Object object0, JsonReader jsonReader0) {
    }

    private static TypeAdapter atomicLongAdapter(TypeAdapter typeAdapter0) {

        class com.google.gson.Gson.4 extends TypeAdapter {
            final TypeAdapter val$longAdapter;

            com.google.gson.Gson.4(TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
                return this.read(jsonReader0);
            }

            public AtomicLong read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
                this.write(jsonWriter0, ((AtomicLong)object0));
            }

            public void write(JsonWriter jsonWriter0, AtomicLong atomicLong0) throws IOException {
            }
        }

    }

    private static TypeAdapter atomicLongArrayAdapter(TypeAdapter typeAdapter0) {

        class com.google.gson.Gson.5 extends TypeAdapter {
            final TypeAdapter val$longAdapter;

            com.google.gson.Gson.5(TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            public AtomicLongArray read(JsonReader jsonReader0) throws IOException {
                ArrayList arrayList0 = new ArrayList();
                jsonReader0.beginArray();
                while(jsonReader0.hasNext()) {
                    arrayList0.add(Long.valueOf(((Number)this.val$longAdapter.read(jsonReader0)).longValue()));
                }
                jsonReader0.endArray();
                int v = arrayList0.size();
                AtomicLongArray atomicLongArray0 = new AtomicLongArray(v);
                for(int v1 = 0; v1 < v; ++v1) {
                    atomicLongArray0.set(v1, ((Long)arrayList0.get(v1)).longValue());
                }
                return atomicLongArray0;
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
                this.write(jsonWriter0, ((AtomicLongArray)object0));
            }

            public void write(JsonWriter jsonWriter0, AtomicLongArray atomicLongArray0) throws IOException {
                jsonWriter0.beginArray();
                int v = atomicLongArray0.length();
                for(int v1 = 0; v1 < v; ++v1) {
                    Long long0 = atomicLongArray0.get(v1);
                    this.val$longAdapter.write(jsonWriter0, long0);
                }
                jsonWriter0.endArray();
            }
        }

    }

    static void checkValidFloatingPoint(double f) {
        if(!Double.isNaN(f) && !Double.isInfinite(f)) {
            return;
        }
        throw new IllegalArgumentException(f + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    private TypeAdapter doubleAdapter(boolean z) {
        return z ? TypeAdapters.DOUBLE : new TypeAdapter() {
            public Double read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
                return this.read(jsonReader0);
            }

            public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            }
        };
    }

    public Excluder excluder() {
    }

    public FieldNamingStrategy fieldNamingStrategy() {
    }

    private TypeAdapter floatAdapter(boolean z) {

        class com.google.gson.Gson.2 extends TypeAdapter {
            com.google.gson.Gson.2() {
                Gson.this = gson0;
            }

            public Float read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
                return this.read(jsonReader0);
            }

            public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            }
        }

    }

    public Object fromJson(JsonElement jsonElement0, Class class0) throws JsonSyntaxException {
    }

    public Object fromJson(JsonElement jsonElement0, Type type0) throws JsonSyntaxException {
        return jsonElement0 == null ? null : this.fromJson(new JsonTreeReader(jsonElement0), type0);
    }

    public Object fromJson(JsonReader jsonReader0, Type type0) throws JsonIOException, JsonSyntaxException {
    }

    public Object fromJson(Reader reader0, Class class0) throws JsonSyntaxException, JsonIOException {
    }

    public Object fromJson(Reader reader0, Type type0) throws JsonIOException, JsonSyntaxException {
    }

    public Object fromJson(String s, Class class0) throws JsonSyntaxException {
        return Primitives.wrap(class0).cast(this.fromJson(s, class0));
    }

    public Object fromJson(String s, Type type0) throws JsonSyntaxException {
    }

    public TypeAdapter getAdapter(TypeToken typeToken0) {
        TypeAdapter typeAdapter2;
        TypeAdapter typeAdapter0 = (TypeAdapter)this.typeTokenCache.get((typeToken0 == null ? Gson.NULL_KEY_SURROGATE : typeToken0));
        if(typeAdapter0 != null) {
            return typeAdapter0;
        }
        Map map0 = (Map)this.calls.get();
        int v = 0;
        if(map0 == null) {
            map0 = new HashMap();
            this.calls.set(map0);
            v = 1;
        }
        TypeAdapter typeAdapter1 = (FutureTypeAdapter)map0.get(typeToken0);
        if(typeAdapter1 != null) {
            return typeAdapter1;
        }
        try {
            FutureTypeAdapter gson$FutureTypeAdapter0 = new FutureTypeAdapter();
            map0.put(typeToken0, gson$FutureTypeAdapter0);
            Iterator iterator0 = this.factories.iterator();
            while(true) {
            label_15:
                if(!iterator0.hasNext()) {
                    throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + typeToken0);
                }
                Object object0 = iterator0.next();
                typeAdapter2 = ((TypeAdapterFactory)object0).create(this, typeToken0);
                if(typeAdapter2 == null) {
                    goto label_15;
                }
                gson$FutureTypeAdapter0.setDelegate(typeAdapter2);
                this.typeTokenCache.put(typeToken0, typeAdapter2);
                break;
            }
        }
        catch(Throwable throwable0) {
            goto label_27;
        }
        map0.remove(typeToken0);
        if(v != 0) {
            this.calls.remove();
        }
        return typeAdapter2;
        try {
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + typeToken0);
        }
        catch(Throwable throwable0) {
        }
    label_27:
        map0.remove(typeToken0);
        if(v != 0) {
            this.calls.remove();
        }
        throw throwable0;
    }

    public TypeAdapter getAdapter(Class class0) {
    }

    public TypeAdapter getDelegateAdapter(TypeAdapterFactory typeAdapterFactory0, TypeToken typeToken0) {
    }

    public boolean htmlSafe() {
    }

    private static TypeAdapter longAdapter(LongSerializationPolicy longSerializationPolicy0) {

        class com.google.gson.Gson.3 extends TypeAdapter {
            public Number read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
                if(number0 == null) {
                    jsonWriter0.nullValue();
                    return;
                }
                jsonWriter0.value(number0.toString());
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
                this.write(jsonWriter0, ((Number)object0));
            }
        }

    }

    public GsonBuilder newBuilder() {
    }

    public JsonReader newJsonReader(Reader reader0) {
    }

    public JsonWriter newJsonWriter(Writer writer0) throws IOException {
        if(this.generateNonExecutableJson) {
            writer0.write(")]}\'\n");
        }
        JsonWriter jsonWriter0 = new JsonWriter(writer0);
        if(this.prettyPrinting) {
            jsonWriter0.setIndent("  ");
        }
        jsonWriter0.setSerializeNulls(this.serializeNulls);
        return jsonWriter0;
    }

    public boolean serializeNulls() {
    }

    public String toJson(JsonElement jsonElement0) {
    }

    public String toJson(Object object0) {
    }

    public String toJson(Object object0, Type type0) {
        StringWriter stringWriter0 = new StringWriter();
        this.toJson(object0, type0, stringWriter0);
        return stringWriter0.toString();
    }

    public void toJson(JsonElement jsonElement0, JsonWriter jsonWriter0) throws JsonIOException {
    }

    public void toJson(JsonElement jsonElement0, Appendable appendable0) throws JsonIOException {
    }

    public void toJson(Object object0, Appendable appendable0) throws JsonIOException {
    }

    public void toJson(Object object0, Type type0, JsonWriter jsonWriter0) throws JsonIOException {
        TypeAdapter typeAdapter0 = this.getAdapter(TypeToken.get(type0));
        boolean z = jsonWriter0.isLenient();
        jsonWriter0.setLenient(true);
        boolean z1 = jsonWriter0.isHtmlSafe();
        jsonWriter0.setHtmlSafe(this.htmlSafe);
        boolean z2 = jsonWriter0.getSerializeNulls();
        jsonWriter0.setSerializeNulls(this.serializeNulls);
        try {
            try {
                typeAdapter0.write(jsonWriter0, object0);
            }
            catch(IOException iOException0) {
                throw new JsonIOException(iOException0);
            }
            catch(AssertionError assertionError0) {
                AssertionError assertionError1 = new AssertionError("AssertionError (GSON 2.8.6): " + assertionError0.getMessage());
                assertionError1.initCause(assertionError0);
                throw assertionError1;
            label_16:
                jsonWriter0.setLenient(z);
                jsonWriter0.setHtmlSafe(z1);
                jsonWriter0.setSerializeNulls(z2);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_16;
        }
        jsonWriter0.setLenient(z);
        jsonWriter0.setHtmlSafe(z1);
        jsonWriter0.setSerializeNulls(z2);
    }

    public void toJson(Object object0, Type type0, Appendable appendable0) throws JsonIOException {
    }

    public JsonElement toJsonTree(Object object0) {
        return object0 == null ? JsonNull.INSTANCE : this.toJsonTree(object0, object0.getClass());
    }

    public JsonElement toJsonTree(Object object0, Type type0) {
        JsonTreeWriter jsonTreeWriter0 = new JsonTreeWriter();
        this.toJson(object0, type0, jsonTreeWriter0);
        return jsonTreeWriter0.get();
    }

    @Override
    public String toString() {
    }
}

