package dji.thirdparty.afinal.core;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

public class Arrays {
    static class ArrayList extends AbstractList implements Serializable, List, RandomAccess {
        private final Object[] a;
        private static final long serialVersionUID;

        ArrayList(Object[] arr_object) {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Object get(int v) {
            return this.a[v];
        }

        @Override
        public int indexOf(Object object0) {
        }

        @Override
        public int lastIndexOf(Object object0) {
        }

        @Override
        public Object set(int v, Object object0) {
        }

        @Override
        public int size() {
        }

        @Override
        public Object[] toArray() {
            return (Object[])this.a.clone();
        }

        @Override
        public Object[] toArray(Object[] arr_object) {
        }
    }

    static final boolean $assertionsDisabled;

    static {
    }

    public static List asList(Object[] arr_object) {
    }

    public static int binarySearch(byte[] arr_b, byte b) {
        return Arrays.binarySearch(arr_b, 0, arr_b.length, b);
    }

    public static int binarySearch(byte[] arr_b, int v, int v1, byte b) {
    }

    public static int binarySearch(char[] arr_c, char c) {
    }

    public static int binarySearch(char[] arr_c, int v, int v1, char c) {
        Arrays.checkBinarySearchBounds(v, v1, arr_c.length);
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            int v4 = arr_c[v3];
            if(v4 < c) {
                v = v3 + 1;
                continue;
            }
            if(v4 > c) {
                v2 = v3 - 1;
                continue;
            }
            return v3;
        }
        return ~v;
    }

    public static int binarySearch(double[] arr_f, double f) {
    }

    public static int binarySearch(double[] arr_f, int v, int v1, double f) {
        Arrays.checkBinarySearchBounds(v, v1, arr_f.length);
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            double f1 = arr_f[v3];
            if(f1 >= f) {
                int v4 = Double.compare(f1, f);
                if(v4 <= 0) {
                    if(f1 != 0.0 && v4 == 0) {
                        return v3;
                    }
                    int v5 = Long.compare(Double.doubleToLongBits(f1), Double.doubleToLongBits(f));
                    if(v5 < 0) {
                        goto label_18;
                    }
                    if(v5 <= 0) {
                        return v3;
                    }
                }
                v2 = v3 - 1;
                continue;
            }
        label_18:
            v = v3 + 1;
        }
        return ~v;
    }

    public static int binarySearch(float[] arr_f, float f) {
    }

    public static int binarySearch(float[] arr_f, int v, int v1, float f) {
    }

    public static int binarySearch(int[] arr_v, int v) {
    }

    public static int binarySearch(int[] arr_v, int v, int v1, int v2) {
    }

    public static int binarySearch(long[] arr_v, int v, int v1, long v2) {
    }

    public static int binarySearch(long[] arr_v, long v) {
        return Arrays.binarySearch(arr_v, 0, arr_v.length, v);
    }

    public static int binarySearch(Object[] arr_object, int v, int v1, Object object0) {
    }

    public static int binarySearch(Object[] arr_object, int v, int v1, Object object0, Comparator comparator0) {
    }

    public static int binarySearch(Object[] arr_object, Object object0) {
    }

    public static int binarySearch(Object[] arr_object, Object object0, Comparator comparator0) {
        return Arrays.binarySearch(arr_object, 0, arr_object.length, object0, comparator0);
    }

    public static int binarySearch(short[] arr_v, int v, int v1, short v2) {
        Arrays.checkBinarySearchBounds(v, v1, arr_v.length);
        int v3 = v1 - 1;
        while(v <= v3) {
            int v4 = v + v3 >>> 1;
            int v5 = arr_v[v4];
            if(v5 < v2) {
                v = v4 + 1;
                continue;
            }
            if(v5 > v2) {
                v3 = v4 - 1;
                continue;
            }
            return v4;
        }
        return ~v;
    }

    public static int binarySearch(short[] arr_v, short v) {
    }

    private static void checkBinarySearchBounds(int v, int v1, int v2) {
    }

    public static byte[] copyOf(byte[] arr_b, int v) {
        if(v >= 0) {
            return Arrays.copyOfRange(arr_b, 0, v);
        }
        throw new NegativeArraySizeException();
    }

    public static char[] copyOf(char[] arr_c, int v) {
    }

    public static double[] copyOf(double[] arr_f, int v) {
    }

    public static float[] copyOf(float[] arr_f, int v) {
        if(v >= 0) {
            return Arrays.copyOfRange(arr_f, 0, v);
        }
        throw new NegativeArraySizeException();
    }

    public static int[] copyOf(int[] arr_v, int v) {
    }

    public static long[] copyOf(long[] arr_v, int v) {
    }

    public static Object[] copyOf(Object[] arr_object, int v) {
    }

    public static Object[] copyOf(Object[] arr_object, int v, Class class0) {
    }

    public static short[] copyOf(short[] arr_v, int v) {
    }

    public static boolean[] copyOf(boolean[] arr_z, int v) {
        if(v >= 0) {
            return Arrays.copyOfRange(arr_z, 0, v);
        }
        throw new NegativeArraySizeException();
    }

    public static byte[] copyOfRange(byte[] arr_b, int v, int v1) {
        if(v <= v1) {
            if(v >= 0 && v <= arr_b.length) {
                int v2 = v1 - v;
                byte[] arr_b1 = new byte[v2];
                System.arraycopy(arr_b, v, arr_b1, 0, Math.min(v2, arr_b.length - v));
                return arr_b1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    public static char[] copyOfRange(char[] arr_c, int v, int v1) {
    }

    public static double[] copyOfRange(double[] arr_f, int v, int v1) {
    }

    public static float[] copyOfRange(float[] arr_f, int v, int v1) {
    }

    public static int[] copyOfRange(int[] arr_v, int v, int v1) {
    }

    public static long[] copyOfRange(long[] arr_v, int v, int v1) {
    }

    public static Object[] copyOfRange(Object[] arr_object, int v, int v1) {
        if(v <= v1) {
            if(v >= 0 && v <= arr_object.length) {
                int v2 = v1 - v;
                Object[] arr_object1 = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v2);
                System.arraycopy(arr_object, v, arr_object1, 0, Math.min(v2, arr_object.length - v));
                return arr_object1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    public static Object[] copyOfRange(Object[] arr_object, int v, int v1, Class class0) {
    }

    public static short[] copyOfRange(short[] arr_v, int v, int v1) {
    }

    public static boolean[] copyOfRange(boolean[] arr_z, int v, int v1) {
    }

    public static boolean deepEquals(Object[] arr_object, Object[] arr_object1) {
        if(arr_object == arr_object1) {
            return true;
        }
        if(arr_object != null && arr_object1 != null && arr_object.length == arr_object1.length) {
            for(int v = 0; v < arr_object.length; ++v) {
                if(!Arrays.deepEqualsElements(arr_object[v], arr_object1[v])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private static boolean deepEqualsElements(Object object0, Object object1) {
    }

    public static int deepHashCode(Object[] arr_object) {
    }

    private static int deepHashCodeElement(Object object0) {
    }

    public static String deepToString(Object[] arr_object) {
    }

    private static void deepToStringImpl(Object[] arr_object, Object[] arr_object1, StringBuilder stringBuilder0) {
    }

    private static boolean deepToStringImplContains(Object[] arr_object, Object object0) {
    }

    public static boolean equals(byte[] arr_b, byte[] arr_b1) {
    }

    public static boolean equals(char[] arr_c, char[] arr_c1) {
    }

    public static boolean equals(double[] arr_f, double[] arr_f1) {
    }

    public static boolean equals(float[] arr_f, float[] arr_f1) {
    }

    public static boolean equals(int[] arr_v, int[] arr_v1) {
    }

    public static boolean equals(long[] arr_v, long[] arr_v1) {
    }

    public static boolean equals(Object[] arr_object, Object[] arr_object1) {
    }

    public static boolean equals(short[] arr_v, short[] arr_v1) {
        if(arr_v == arr_v1) {
            return true;
        }
        if(arr_v != null && arr_v1 != null && arr_v.length == arr_v1.length) {
            for(int v = 0; v < arr_v.length; ++v) {
                if(arr_v[v] != arr_v1[v]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean equals(boolean[] arr_z, boolean[] arr_z1) {
    }

    public static void fill(byte[] arr_b, byte b) {
    }

    public static void fill(int[] arr_v, int v) {
    }

    public static void fill(Object[] arr_object, Object object0) {
    }

    public static void fill(boolean[] arr_z, boolean z) {
    }

    public static int hashCode(byte[] arr_b) {
        if(arr_b == null) {
            return 0;
        }
        int v1 = 1;
        for(int v = 0; v < arr_b.length; ++v) {
            v1 = v1 * 0x1F + arr_b[v];
        }
        return v1;
    }

    public static int hashCode(char[] arr_c) {
    }

    public static int hashCode(double[] arr_f) {
    }

    public static int hashCode(float[] arr_f) {
        if(arr_f == null) {
            return 0;
        }
        int v1 = 1;
        for(int v = 0; v < arr_f.length; ++v) {
            v1 = v1 * 0x1F + Float.floatToIntBits(arr_f[v]);
        }
        return v1;
    }

    public static int hashCode(int[] arr_v) {
    }

    public static int hashCode(long[] arr_v) {
        if(arr_v == null) {
            return 0;
        }
        int v1 = 1;
        for(int v = 0; v < arr_v.length; ++v) {
            long v2 = arr_v[v];
            v1 = v1 * 0x1F + ((int)(v2 ^ v2 >>> 0x20));
        }
        return v1;
    }

    public static int hashCode(Object[] arr_object) {
    }

    public static int hashCode(short[] arr_v) {
        if(arr_v == null) {
            return 0;
        }
        int v1 = 1;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 = v1 * 0x1F + arr_v[v];
        }
        return v1;
    }

    public static int hashCode(boolean[] arr_z) {
    }

    public static String toString(byte[] arr_b) {
    }

    public static String toString(char[] arr_c) {
        if(arr_c == null) {
            return "null";
        }
        if(arr_c.length == 0) {
            return "[]";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_c.length * 3);
        stringBuilder0.append('[');
        stringBuilder0.append(arr_c[0]);
        for(int v = 1; v < arr_c.length; ++v) {
            stringBuilder0.append(", ");
            stringBuilder0.append(arr_c[v]);
        }
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }

    public static String toString(double[] arr_f) {
    }

    public static String toString(float[] arr_f) {
    }

    public static String toString(int[] arr_v) {
        if(arr_v == null) {
            return "null";
        }
        if(arr_v.length == 0) {
            return "[]";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_v.length * 6);
        stringBuilder0.append('[');
        stringBuilder0.append(arr_v[0]);
        for(int v = 1; v < arr_v.length; ++v) {
            stringBuilder0.append(", ");
            stringBuilder0.append(arr_v[v]);
        }
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }

    public static String toString(long[] arr_v) {
    }

    public static String toString(Object[] arr_object) {
    }

    public static String toString(short[] arr_v) {
    }

    public static String toString(boolean[] arr_z) {
    }
}

