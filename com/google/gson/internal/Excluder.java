package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

public final class Excluder implements TypeAdapterFactory, Cloneable {
    public static final Excluder DEFAULT;
    private static final double IGNORE_VERSIONS;
    private List deserializationStrategies;
    private int modifiers;
    private boolean requireExpose;
    private List serializationStrategies;
    private boolean serializeInnerClasses;
    private double version;

    static {
    }

    protected Excluder clone() {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return this.clone();
    }

    @Override  // com.google.gson.TypeAdapterFactory
    public TypeAdapter create(Gson gson0, TypeToken typeToken0) {

        class com.google.gson.internal.Excluder.1 extends TypeAdapter {
            private TypeAdapter delegate;
            final Gson val$gson;
            final boolean val$skipDeserialize;
            final boolean val$skipSerialize;
            final TypeToken val$type;

            com.google.gson.internal.Excluder.1(Excluder excluder0, boolean z, boolean z1, Gson gson0, TypeToken typeToken0) {
            }

            private TypeAdapter delegate() {
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader0) throws IOException {
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            }
        }

    }

    public Excluder disableInnerClassSerialization() {
    }

    public boolean excludeClass(Class class0, boolean z) {
    }

    private boolean excludeClassChecks(Class class0) {
    }

    private boolean excludeClassInStrategy(Class class0, boolean z) {
    }

    public boolean excludeField(Field field0, boolean z) {
        if((this.modifiers & field0.getModifiers()) != 0) {
            return true;
        }
        if(this.version != -1.0 && !this.isValidVersion(((Since)field0.getAnnotation(Since.class)), ((Until)field0.getAnnotation(Until.class)))) {
            return true;
        }
        if(field0.isSynthetic()) {
            return true;
        }
        if(this.requireExpose) {
            Expose expose0 = (Expose)field0.getAnnotation(Expose.class);
            if(expose0 == null) {
                return true;
            }
            if(!z) {
                goto label_12;
            }
            if(!expose0.serialize()) {
                return true;
            label_12:
                if(expose0.deserialize()) {
                    goto label_14;
                }
                return true;
            }
        }
    label_14:
        if(!this.serializeInnerClasses && (this.isInnerClass(field0.getType()))) {
            return true;
        }
        if(this.isAnonymousOrLocal(field0.getType())) {
            return true;
        }
        List list0 = z ? this.serializationStrategies : this.deserializationStrategies;
        if(!list0.isEmpty()) {
            FieldAttributes fieldAttributes0 = new FieldAttributes(field0);
            for(Object object0: list0) {
                if(!((ExclusionStrategy)object0).shouldSkipField(fieldAttributes0)) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    public Excluder excludeFieldsWithoutExposeAnnotation() {
    }

    private boolean isAnonymousOrLocal(Class class0) {
    }

    private boolean isInnerClass(Class class0) {
    }

    private boolean isStatic(Class class0) {
        return (class0.getModifiers() & 8) != 0;
    }

    private boolean isValidSince(Since since0) {
    }

    private boolean isValidUntil(Until until0) {
    }

    private boolean isValidVersion(Since since0, Until until0) {
    }

    public Excluder withExclusionStrategy(ExclusionStrategy exclusionStrategy0, boolean z, boolean z1) {
    }

    public Excluder withModifiers(int[] arr_v) {
    }

    public Excluder withVersion(double f) {
        Excluder excluder0 = this.clone();
        excluder0.version = f;
        return excluder0;
    }
}

