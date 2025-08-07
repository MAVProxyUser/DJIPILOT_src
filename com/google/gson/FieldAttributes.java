package com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Collection;

public final class FieldAttributes {
    private final Field field;

    public FieldAttributes(Field field0) {
    }

    Object get(Object object0) throws IllegalAccessException {
        return this.field.get(object0);
    }

    public Annotation getAnnotation(Class class0) {
    }

    public Collection getAnnotations() {
    }

    public Class getDeclaredClass() {
    }

    public Type getDeclaredType() {
    }

    public Class getDeclaringClass() {
    }

    public String getName() {
    }

    public boolean hasModifier(int v) {
    }

    boolean isSynthetic() {
    }
}

