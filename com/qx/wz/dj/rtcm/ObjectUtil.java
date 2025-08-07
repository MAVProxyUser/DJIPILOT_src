package com.qx.wz.dj.rtcm;

import java.util.Comparator;

public final class ObjectUtil {
    public static void checkNonNull(Object object0) {
        if(object0 != null) {
            return;
        }
        throw new NullPointerException();
    }

    public static void checkNonNull(Object object0, String s) {
    }

    public static int compare(Object object0, Object object1, Comparator comparator0) {
    }

    public static boolean equals(Object object0, Object object1) {
    }

    public static int hash(Object[] arr_object) {
    }

    public static int hashCode(Object object0) {
    }

    public static boolean isNull(Object object0) {
    }

    public static boolean nonNull(Object object0) {
        return object0 != null;
    }

    public static Object requireNonNull(Object object0) {
    }

    public static Object requireNonNull(Object object0, String s) {
    }

    public static String toString(Object object0) {
    }

    public static String toString(Object object0, String s) {
    }
}

