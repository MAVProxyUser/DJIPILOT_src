package com.google.android.gms.common.util;

import java.util.ArrayList;
import java.util.Collection;

public final class ArrayUtils {
    public static Object[] appendToArray(Object[] arr_object, Object object0) {
    }

    public static Object[] concat(Object[][] arr2_object) {
    }

    public static byte[] concatByteArrays(byte[][] arr2_b) {
    }

    public static boolean contains(int[] arr_v, int v) {
    }

    public static boolean contains(Object[] arr_object, Object object0) {
    }

    public static ArrayList newArrayList() {
    }

    public static Object[] removeAll(Object[] arr_object, Object[] arr_object1) {
    }

    public static ArrayList toArrayList(Object[] arr_object) {
    }

    public static int[] toPrimitiveArray(Collection collection0) {
        int v = 0;
        if(collection0 != null && collection0.size() != 0) {
            int[] arr_v = new int[collection0.size()];
            for(Object object0: collection0) {
                arr_v[v] = (int)(((Integer)object0));
                ++v;
            }
            return arr_v;
        }
        return new int[0];
    }

    public static Integer[] toWrapperArray(int[] arr_v) {
    }

    public static void writeArray(StringBuilder stringBuilder0, double[] arr_f) {
    }

    public static void writeArray(StringBuilder stringBuilder0, float[] arr_f) {
    }

    public static void writeArray(StringBuilder stringBuilder0, int[] arr_v) {
    }

    public static void writeArray(StringBuilder stringBuilder0, long[] arr_v) {
        for(int v = 0; v < arr_v.length; ++v) {
            if(v != 0) {
                stringBuilder0.append(",");
            }
            stringBuilder0.append(Long.toString(arr_v[v]));
        }
    }

    public static void writeArray(StringBuilder stringBuilder0, Object[] arr_object) {
    }

    public static void writeArray(StringBuilder stringBuilder0, boolean[] arr_z) {
    }

    public static void writeStringArray(StringBuilder stringBuilder0, String[] arr_s) {
    }
}

