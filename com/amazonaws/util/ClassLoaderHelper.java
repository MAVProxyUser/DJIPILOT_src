package com.amazonaws.util;

import java.io.InputStream;
import java.net.URL;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ClassLoaderHelper extends Enum {
    private static final ClassLoaderHelper[] $VALUES;

    static {
    }

    private ClassLoaderHelper(String s, int v) {
        super(s, v);
    }

    public static URL getResource(String s, boolean z, Class[] arr_class) {
    }

    public static URL getResource(String s, Class[] arr_class) {
    }

    public static InputStream getResourceAsStream(String s, boolean z, Class[] arr_class) {
    }

    public static InputStream getResourceAsStream(String s, Class[] arr_class) {
    }

    private static URL getResourceViaClasses(String s, Class[] arr_class) {
    }

    private static URL getResourceViaContext(String s) {
        ClassLoader classLoader0 = Thread.currentThread().getContextClassLoader();
        return classLoader0 == null ? null : classLoader0.getResource(s);
    }

    public static Class loadClass(String s, boolean z, Class[] arr_class) throws ClassNotFoundException {
    }

    public static Class loadClass(String s, Class[] arr_class) throws ClassNotFoundException {
    }

    private static Class loadClassViaClasses(String s, Class[] arr_class) {
        if(arr_class != null) {
            int v = 0;
            while(v < arr_class.length) {
                ClassLoader classLoader0 = arr_class[v].getClassLoader();
                if(classLoader0 != null) {
                    try {
                        return classLoader0.loadClass(s);
                    }
                    catch(ClassNotFoundException unused_ex) {
                        ++v;
                        continue;
                    }
                }
                ++v;
                continue;
            }
        }
        return null;
    }

    private static Class loadClassViaContext(String s) {
        ClassLoader classLoader0 = Thread.currentThread().getContextClassLoader();
        if(classLoader0 != null) {
            try {
                return classLoader0.loadClass(s);
            }
            catch(ClassNotFoundException unused_ex) {
                return null;
            }
        }
        return null;
    }

    public static ClassLoaderHelper valueOf(String s) {
    }

    public static ClassLoaderHelper[] values() {
        return (ClassLoaderHelper[])ClassLoaderHelper.$VALUES.clone();
    }
}

