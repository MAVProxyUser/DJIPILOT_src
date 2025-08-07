package com.google.gson;

import com.google.gson.internal.Excluder;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public final class GsonBuilder {
    private boolean complexMapKeySerialization;
    private String datePattern;
    private int dateStyle;
    private boolean escapeHtmlChars;
    private Excluder excluder;
    private final List factories;
    private FieldNamingStrategy fieldNamingPolicy;
    private boolean generateNonExecutableJson;
    private final List hierarchyFactories;
    private final Map instanceCreators;
    private boolean lenient;
    private LongSerializationPolicy longSerializationPolicy;
    private boolean prettyPrinting;
    private boolean serializeNulls;
    private boolean serializeSpecialFloatingPointValues;
    private int timeStyle;

    public GsonBuilder() {
    }

    GsonBuilder(Gson gson0) {
    }

    public GsonBuilder addDeserializationExclusionStrategy(ExclusionStrategy exclusionStrategy0) {
    }

    public GsonBuilder addSerializationExclusionStrategy(ExclusionStrategy exclusionStrategy0) {
    }

    private void addTypeAdaptersForDate(String s, int v, int v1, List list0) {
    }

    public Gson create() {
    }

    public GsonBuilder disableHtmlEscaping() {
    }

    public GsonBuilder disableInnerClassSerialization() {
        this.excluder = this.excluder.disableInnerClassSerialization();
        return this;
    }

    public GsonBuilder enableComplexMapKeySerialization() {
        this.complexMapKeySerialization = true;
        return this;
    }

    public GsonBuilder excludeFieldsWithModifiers(int[] arr_v) {
    }

    public GsonBuilder excludeFieldsWithoutExposeAnnotation() {
    }

    public GsonBuilder generateNonExecutableJson() {
    }

    public GsonBuilder registerTypeAdapter(Type type0, Object object0) {
    }

    public GsonBuilder registerTypeAdapterFactory(TypeAdapterFactory typeAdapterFactory0) {
    }

    public GsonBuilder registerTypeHierarchyAdapter(Class class0, Object object0) {
    }

    public GsonBuilder serializeNulls() {
    }

    public GsonBuilder serializeSpecialFloatingPointValues() {
    }

    public GsonBuilder setDateFormat(int v) {
    }

    public GsonBuilder setDateFormat(int v, int v1) {
        this.dateStyle = v;
        this.timeStyle = v1;
        this.datePattern = null;
        return this;
    }

    public GsonBuilder setDateFormat(String s) {
    }

    public GsonBuilder setExclusionStrategies(ExclusionStrategy[] arr_exclusionStrategy) {
        for(int v = 0; v < arr_exclusionStrategy.length; ++v) {
            this.excluder = this.excluder.withExclusionStrategy(arr_exclusionStrategy[v], true, true);
        }
        return this;
    }

    public GsonBuilder setFieldNamingPolicy(FieldNamingPolicy fieldNamingPolicy0) {
        this.fieldNamingPolicy = fieldNamingPolicy0;
        return this;
    }

    public GsonBuilder setFieldNamingStrategy(FieldNamingStrategy fieldNamingStrategy0) {
    }

    public GsonBuilder setLenient() {
    }

    public GsonBuilder setLongSerializationPolicy(LongSerializationPolicy longSerializationPolicy0) {
    }

    public GsonBuilder setPrettyPrinting() {
    }

    public GsonBuilder setVersion(double f) {
    }
}

