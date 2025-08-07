package org.parboiled.common;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.List;

public final class Utils {
    public static final Boolean[] EMPTY_BOOLEAN_OBJECT_ARRAY;
    public static final Byte[] EMPTY_BYTE_OBJECT_ARRAY;
    public static final Character[] EMPTY_CHARACTER_OBJECT_ARRAY;
    public static final Double[] EMPTY_DOUBLE_OBJECT_ARRAY;
    public static final Float[] EMPTY_FLOAT_OBJECT_ARRAY;
    public static final Integer[] EMPTY_INTEGER_OBJECT_ARRAY;
    public static final Long[] EMPTY_LONG_OBJECT_ARRAY;
    public static final Short[] EMPTY_SHORT_OBJECT_ARRAY;

    static {
    }

    public static Object[] arrayOf(Object object0, Object object1, Object[] arr_object) {
        Preconditions.checkArgNotNull(arr_object, "moreElements");
        Object[] arr_object1 = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), arr_object.length + 2);
        arr_object1[0] = object0;
        arr_object1[1] = object1;
        System.arraycopy(arr_object, 0, arr_object1, 2, arr_object.length);
        return arr_object1;
    }

    public static Object[] arrayOf(Object object0, Object[] arr_object) {
    }

    public static Object[] arrayOf(Object[] arr_object, Object object0) {
    }

    public static boolean equal(Object object0, Object object1) {
    }

    public static Constructor findConstructor(Class class0, Object[] arr_object) {
    }

    public static Class getClass(Type type0) {
    }

    public static List getTypeArguments(Class class0, Class class1) {
    }

    public static String humanize(long v) {
    }

    public static boolean isBoxedType(Class class0, Class class1) {
    }

    public static Boolean[] toObjectArray(boolean[] arr_z) {
    }

    public static Byte[] toObjectArray(byte[] arr_b) {
    }

    public static Character[] toObjectArray(char[] arr_c) {
    }

    public static Double[] toObjectArray(double[] arr_f) {
        if(arr_f == null) {
            return null;
        }
        if(arr_f.length == 0) {
            return Utils.EMPTY_DOUBLE_OBJECT_ARRAY;
        }
        Double[] arr_double = new Double[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_double[v] = (double)arr_f[v];
        }
        return arr_double;
    }

    public static Float[] toObjectArray(float[] arr_f) {
        if(arr_f == null) {
            return null;
        }
        if(arr_f.length == 0) {
            return Utils.EMPTY_FLOAT_OBJECT_ARRAY;
        }
        Float[] arr_float = new Float[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_float[v] = (float)arr_f[v];
        }
        return arr_float;
    }

    public static Integer[] toObjectArray(int[] arr_v) {
    }

    public static Long[] toObjectArray(long[] arr_v) {
        if(arr_v == null) {
            return null;
        }
        if(arr_v.length == 0) {
            return Utils.EMPTY_LONG_OBJECT_ARRAY;
        }
        Long[] arr_long = new Long[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_long[v] = (long)arr_v[v];
        }
        return arr_long;
    }

    public static Short[] toObjectArray(short[] arr_v) {
    }

    public static String toString(Object object0) {
        return object0 == null ? "" : object0.toString();
    }
}

