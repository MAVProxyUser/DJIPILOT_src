package com.amazonaws.util;

import java.util.jar.JarFile;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Classes extends Enum {
    private static final Classes[] $VALUES;

    static {
        Classes.$VALUES = new Classes[0];
    }

    private Classes(String s, int v) {
    }

    public static Class childClassOf(Class class0, Object object0) {
    }

    public static JarFile jarFileOf(Class class0) {
    }

    public static Classes valueOf(String s) {
    }

    public static Classes[] values() {
    }
}

