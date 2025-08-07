package com.amazonaws.util;

import java.util.Collection;

public class ValidationUtils {
    public static void assertAllAreNull(String s, Object[] arr_object) {
    }

    public static int assertIsPositive(int v, String s) {
    }

    public static Collection assertNotEmpty(Collection collection0, String s) {
    }

    public static Object[] assertNotEmpty(Object[] arr_object, String s) {
    }

    public static Object assertNotNull(Object object0, String s) {
    }

    public static void assertParameterNotNull(Object object0, String s) {
        if(object0 != null) {
            return;
        }
        throw new IllegalArgumentException(s);
    }

    public static String assertStringNotEmpty(String s, String s1) {
    }
}

