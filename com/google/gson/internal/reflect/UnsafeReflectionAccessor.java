package com.google.gson.internal.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

final class UnsafeReflectionAccessor extends ReflectionAccessor {
    private final Field overrideField;
    private final Object theUnsafe;
    private static Class unsafeClass;

    private static Field getOverrideField() {
        return AccessibleObject.class.getDeclaredField("override");
    }

    private static Object getUnsafeInstance() {
    }

    @Override  // com.google.gson.internal.reflect.ReflectionAccessor
    public void makeAccessible(AccessibleObject accessibleObject0) {
    }

    boolean makeAccessibleWithUnsafe(AccessibleObject accessibleObject0) {
    }
}

