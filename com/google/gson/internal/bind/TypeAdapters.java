package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.sql.Timestamp;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

public final class TypeAdapters {
    static final class EnumTypeAdapter extends TypeAdapter {
        private final Map constantToName;
        private final Map nameToConstant;

        public EnumTypeAdapter(Class class0) {
        }

        public Enum read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Enum enum0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    public static final TypeAdapter ATOMIC_BOOLEAN;
    public static final TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY;
    public static final TypeAdapter ATOMIC_INTEGER;
    public static final TypeAdapter ATOMIC_INTEGER_ARRAY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_FACTORY;
    public static final TypeAdapter BIG_DECIMAL;
    public static final TypeAdapter BIG_INTEGER;
    public static final TypeAdapter BIT_SET;
    public static final TypeAdapterFactory BIT_SET_FACTORY;
    public static final TypeAdapter BOOLEAN;
    public static final TypeAdapter BOOLEAN_AS_STRING;
    public static final TypeAdapterFactory BOOLEAN_FACTORY;
    public static final TypeAdapter BYTE;
    public static final TypeAdapterFactory BYTE_FACTORY;
    public static final TypeAdapter CALENDAR;
    public static final TypeAdapterFactory CALENDAR_FACTORY;
    public static final TypeAdapter CHARACTER;
    public static final TypeAdapterFactory CHARACTER_FACTORY;
    public static final TypeAdapter CLASS;
    public static final TypeAdapterFactory CLASS_FACTORY;
    public static final TypeAdapter CURRENCY;
    public static final TypeAdapterFactory CURRENCY_FACTORY;
    public static final TypeAdapter DOUBLE;
    public static final TypeAdapterFactory ENUM_FACTORY;
    public static final TypeAdapter FLOAT;
    public static final TypeAdapter INET_ADDRESS;
    public static final TypeAdapterFactory INET_ADDRESS_FACTORY;
    public static final TypeAdapter INTEGER;
    public static final TypeAdapterFactory INTEGER_FACTORY;
    public static final TypeAdapter JSON_ELEMENT;
    public static final TypeAdapterFactory JSON_ELEMENT_FACTORY;
    public static final TypeAdapter LOCALE;
    public static final TypeAdapterFactory LOCALE_FACTORY;
    public static final TypeAdapter LONG;
    public static final TypeAdapter NUMBER;
    public static final TypeAdapterFactory NUMBER_FACTORY;
    public static final TypeAdapter SHORT;
    public static final TypeAdapterFactory SHORT_FACTORY;
    public static final TypeAdapter STRING;
    public static final TypeAdapter STRING_BUFFER;
    public static final TypeAdapterFactory STRING_BUFFER_FACTORY;
    public static final TypeAdapter STRING_BUILDER;
    public static final TypeAdapterFactory STRING_BUILDER_FACTORY;
    public static final TypeAdapterFactory STRING_FACTORY;
    public static final TypeAdapterFactory TIMESTAMP_FACTORY;
    public static final TypeAdapter URI;
    public static final TypeAdapterFactory URI_FACTORY;
    public static final TypeAdapter URL;
    public static final TypeAdapterFactory URL_FACTORY;
    public static final TypeAdapter UUID;
    public static final TypeAdapterFactory UUID_FACTORY;

    static {
    }

    public static TypeAdapterFactory newFactory(TypeToken typeToken0, TypeAdapter typeAdapter0) {

        class com.google.gson.internal.bind.TypeAdapters.31 implements TypeAdapterFactory {
            final TypeToken val$type;
            final TypeAdapter val$typeAdapter;

            com.google.gson.internal.bind.TypeAdapters.31(TypeToken typeToken0, TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapterFactory
            public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
                return typeToken0.equals(this.val$type) ? this.val$typeAdapter : null;
            }
        }

    }

    public static TypeAdapterFactory newFactory(Class class0, TypeAdapter typeAdapter0) {

        class com.google.gson.internal.bind.TypeAdapters.32 implements TypeAdapterFactory {
            final Class val$type;
            final TypeAdapter val$typeAdapter;

            com.google.gson.internal.bind.TypeAdapters.32(Class class0, TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapterFactory
            public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
            }

            @Override
            public String toString() {
            }
        }

    }

    public static TypeAdapterFactory newFactory(Class class0, Class class1, TypeAdapter typeAdapter0) {

        class com.google.gson.internal.bind.TypeAdapters.33 implements TypeAdapterFactory {
            final Class val$boxed;
            final TypeAdapter val$typeAdapter;
            final Class val$unboxed;

            com.google.gson.internal.bind.TypeAdapters.33(Class class0, Class class1, TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapterFactory
            public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
            }

            @Override
            public String toString() {
                return "Factory[type=" + this.val$boxed.getName() + "+" + this.val$unboxed.getName() + ",adapter=" + this.val$typeAdapter + "]";
            }
        }

    }

    public static TypeAdapterFactory newFactoryForMultipleTypes(Class class0, Class class1, TypeAdapter typeAdapter0) {

        class com.google.gson.internal.bind.TypeAdapters.34 implements TypeAdapterFactory {
            final Class val$base;
            final Class val$sub;
            final TypeAdapter val$typeAdapter;

            com.google.gson.internal.bind.TypeAdapters.34(Class class0, Class class1, TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapterFactory
            public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
                Class class0 = typeToken0.getRawType();
                return class0 == this.val$base || class0 == this.val$sub ? this.val$typeAdapter : null;
            }

            @Override
            public String toString() {
            }
        }

    }

    public static TypeAdapterFactory newTypeHierarchyFactory(Class class0, TypeAdapter typeAdapter0) {

        class com.google.gson.internal.bind.TypeAdapters.35 implements TypeAdapterFactory {
            final Class val$clazz;
            final TypeAdapter val$typeAdapter;

            com.google.gson.internal.bind.TypeAdapters.35(Class class0, TypeAdapter typeAdapter0) {
            }

            @Override  // com.google.gson.TypeAdapterFactory
            public TypeAdapter create(Gson gson0, TypeToken typeToken0) {

                class com.google.gson.internal.bind.TypeAdapters.35.1 extends TypeAdapter {
                    final Class val$requestedType;

                    com.google.gson.internal.bind.TypeAdapters.35.1(com.google.gson.internal.bind.TypeAdapters.35 typeAdapters$350, Class class0) {
                    }

                    @Override  // com.google.gson.TypeAdapter
                    public Object read(JsonReader jsonReader0) throws IOException {
                    }

                    @Override  // com.google.gson.TypeAdapter
                    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
                    }
                }

            }

            @Override
            public String toString() {
            }
        }

    }

    class com.google.gson.internal.bind.TypeAdapters.36 {
        static final int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.10 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public AtomicIntegerArray read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, AtomicIntegerArray atomicIntegerArray0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.11 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.12 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            return (float)jsonReader0.nextDouble();
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((Number)object0));
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.13 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
            jsonWriter0.value(number0);
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.14 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
            JsonToken jsonToken0 = jsonReader0.peek();
            switch(com.google.gson.internal.bind.TypeAdapters.36.$SwitchMap$com$google$gson$stream$JsonToken[jsonToken0.ordinal()]) {
                case 1: 
                case 3: {
                    return new LazilyParsedNumber(jsonReader0.nextString());
                }
                case 4: {
                    jsonReader0.nextNull();
                    return null;
                }
                default: {
                    throw new JsonSyntaxException("Expecting number, got: " + jsonToken0);
                }
            }
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.15 extends TypeAdapter {
        public Character read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            String s = jsonReader0.nextString();
            if(s.length() == 1) {
                return Character.valueOf(s.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + s);
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Character character0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.16 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public String read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, String s) throws IOException {
            jsonWriter0.value(s);
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.17 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public BigDecimal read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, BigDecimal bigDecimal0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.18 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public BigInteger read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, BigInteger bigInteger0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.19 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public StringBuilder read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            return new StringBuilder(jsonReader0.nextString());
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, StringBuilder stringBuilder0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.1 extends TypeAdapter {
        public Class read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Class class0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.20 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public StringBuffer read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            return new StringBuffer(jsonReader0.nextString());
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, StringBuffer stringBuffer0) throws IOException {
            jsonWriter0.value((stringBuffer0 == null ? null : stringBuffer0.toString()));
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.21 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public URL read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((URL)object0));
        }

        public void write(JsonWriter jsonWriter0, URL uRL0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.22 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public URI read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, URI uRI0) throws IOException {
            jsonWriter0.value((uRI0 == null ? null : uRI0.toASCIIString()));
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.23 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public InetAddress read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, InetAddress inetAddress0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.24 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public UUID read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, UUID uUID0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.25 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public Currency read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Currency currency0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.26 implements TypeAdapterFactory {
        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
            return typeToken0.getRawType() != Timestamp.class ? null : new TypeAdapter(gson0.getAdapter(Date.class)) {
                final TypeAdapter val$dateTypeAdapter;

                @Override  // com.google.gson.TypeAdapter
                public Object read(JsonReader jsonReader0) throws IOException {
                }

                public Timestamp read(JsonReader jsonReader0) throws IOException {
                }

                @Override  // com.google.gson.TypeAdapter
                public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
                    this.write(jsonWriter0, ((Timestamp)object0));
                }

                public void write(JsonWriter jsonWriter0, Timestamp timestamp0) throws IOException {
                    this.val$dateTypeAdapter.write(jsonWriter0, timestamp0);
                }
            };
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.27 extends TypeAdapter {
        private static final String DAY_OF_MONTH;
        private static final String HOUR_OF_DAY;
        private static final String MINUTE;
        private static final String MONTH;
        private static final String SECOND;
        private static final String YEAR;

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public Calendar read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Calendar calendar0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.28 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public Locale read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Locale locale0) throws IOException {
            jsonWriter0.value((locale0 == null ? null : locale0.toString()));
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.29 extends TypeAdapter {
        public JsonElement read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, JsonElement jsonElement0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.2 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public BitSet read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((BitSet)object0));
        }

        public void write(JsonWriter jsonWriter0, BitSet bitSet0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.30 implements TypeAdapterFactory {
        com.google.gson.internal.bind.TypeAdapters.30() {
            super();
        }

        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.3 extends TypeAdapter {
        public Boolean read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Boolean boolean0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.4 extends TypeAdapter {
        public Boolean read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            return Boolean.valueOf(jsonReader0.nextString());
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Boolean boolean0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.5 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            try {
                return (byte)jsonReader0.nextInt();
            }
            catch(NumberFormatException numberFormatException0) {
                throw new JsonSyntaxException(numberFormatException0);
            }
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((Number)object0));
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.6 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.7 extends TypeAdapter {
        public Number read(JsonReader jsonReader0) throws IOException {
            if(jsonReader0.peek() == JsonToken.NULL) {
                jsonReader0.nextNull();
                return null;
            }
            try {
                return jsonReader0.nextInt();
            }
            catch(NumberFormatException numberFormatException0) {
                throw new JsonSyntaxException(numberFormatException0);
            }
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public void write(JsonWriter jsonWriter0, Number number0) throws IOException {
            jsonWriter0.value(number0);
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.8 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public AtomicInteger read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, AtomicInteger atomicInteger0) throws IOException {
        }
    }


    class com.google.gson.internal.bind.TypeAdapters.9 extends TypeAdapter {
        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public AtomicBoolean read(JsonReader jsonReader0) throws IOException {
            return new AtomicBoolean(jsonReader0.nextBoolean());
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, AtomicBoolean atomicBoolean0) throws IOException {
            jsonWriter0.value(atomicBoolean0.get());
        }
    }

}

