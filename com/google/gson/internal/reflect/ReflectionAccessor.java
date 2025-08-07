package com.google.gson.internal.reflect;

import com.google.gson.internal.JavaVersion;
import java.lang.reflect.AccessibleObject;

public abstract class ReflectionAccessor {
    private static final ReflectionAccessor instance;

    static {
        PreJava9ReflectionAccessor preJava9ReflectionAccessor0 = JavaVersion.getMajorJavaVersion() < 9 ? new PreJava9ReflectionAccessor() : new UnsafeReflectionAccessor();
        ReflectionAccessor.instance = preJava9ReflectionAccessor0;
    }

    public static ReflectionAccessor getInstance() {
    }

    public abstract void makeAccessible(AccessibleObject arg1);
}

