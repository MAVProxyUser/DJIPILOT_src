package kotlin.collections;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public class ArraysKt___ArraysJvmKt extends ArraysKt__ArraysKt {
    public static final SortedSet Illllllllllllllllll(int[] arr_v) {
    }

    public static final Integer[] Illlllllllllllllllll(int[] arr_v) {
    }

    private static final int[] Illllllllllllllllllll(int[] arr_v) {
    }

    private static final String Illlllllllllllllllllll(int[] arr_v) {
    }

    private static final String Illllllllllllllllllllll(int[] arr_v) {
    }

    private static final int Illlllllllllllllllllllll(int[] arr_v) {
    }

    private static final int Illllllllllllllllllllllll(int[] arr_v) {
    }

    public static final List Illlllllllllllllllllllllll(int[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$asList");
        return new ArraysKt___ArraysJvmKt.asList.3(arr_v);
    }

    private static final byte Illllllllllllllllllllllllllll(byte[] arr_b, int v) {
    }

    private static final Object[] Kk(Object[] arr_object) {
    }

    private static final String Kkk(Object[] arr_object) {
    }

    private static final String Kkkk(Object[] arr_object) {
    }

    private static final int Kkkkk(Object[] arr_object) {
    }

    private static final byte[] Kkkkk(byte[] arr_b, int v, int v1) {
    }

    private static final int Kkkkkk(Object[] arr_object) {
    }

    private static final String Kkkkkkk(Object[] arr_object) {
    }

    private static final String Kkkkkkkk(Object[] arr_object) {
    }

    private static final int Kkkkkkkkk(Object[] arr_object) {
        return PlatformImplementationsKt.O0000000000(1, 3, 0) ? ArraysKt.Kkkkkkkkkkkkk(arr_object) : Arrays.deepHashCode(arr_object);
    }

    private static final int Kkkkkkkkkk(Object[] arr_object) {
    }

    public static final SortedSet Wwwwww(float[] arr_f) {
    }

    public static final Float[] Wwwwwww(float[] arr_f) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$toTypedArray");
        Float[] arr_float = new Float[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_float[v] = (float)arr_f[v];
        }
        return arr_float;
    }

    private static final float[] Wwwwwwww(float[] arr_f) {
    }

    private static final String Wwwwwwwww(float[] arr_f) {
    }

    private static final String Wwwwwwwwww(float[] arr_f) {
    }

    private static final int Wwwwwwwwwww(float[] arr_f) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final int Wwwwwwwwwwww(float[] arr_f) {
        return Arrays.hashCode(arr_f);
    }

    public static final List Wwwwwwwwwwwww(float[] arr_f) {
    }

    public static final SortedSet Wwwwwwwwwwwwww(long[] arr_v) {
    }

    public static final Long[] Wwwwwwwwwwwwwww(long[] arr_v) {
    }

    private static final long[] Wwwwwwwwwwwwwwww(long[] arr_v) {
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, size)");
        return arr_v1;
    }

    private static final String Wwwwwwwwwwwwwwwww(long[] arr_v) {
        String s = Arrays.toString(arr_v);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.util.Arrays.toString(this)");
        return s;
    }

    private static final String Wwwwwwwwwwwwwwwwww(long[] arr_v) {
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwww(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$toSortedSet");
        return (SortedSet)ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, new TreeSet());
    }

    private static final int Wwwwwwwwwwwwwwwwwww(long[] arr_v) {
    }

    public static final Short[] Wwwwwwwwwwwwwwwwwww(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$toTypedArray");
        Short[] arr_short = new Short[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_short[v] = (short)arr_v[v];
        }
        return arr_short;
    }

    private static final int Wwwwwwwwwwwwwwwwwwww(long[] arr_v) {
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$plus");
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length + 1);
        arr_v1[arr_v.length] = v;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "result");
        return arr_v1;
    }

    private static final short[] Wwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
        String s = Arrays.toString(arr_v);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.util.Arrays.toString(this)");
        return s;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwww(long[] arr_v) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v1, "elements");
        int[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + arr_v1.length);
        System.arraycopy(arr_v1, 0, arr_v2, arr_v.length, arr_v1.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v2, "result");
        return arr_v2;
    }

    public static final Double[] Wwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private static final double[] Wwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
        String s = Arrays.toString(arr_f);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.util.Arrays.toString(this)");
        return s;
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final int Wwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
        return Arrays.hashCode(arr_v);
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c, "$this$toSortedSet");
        return (SortedSet)ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_c, new TreeSet());
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b1, "elements");
        byte[] arr_b2 = Arrays.copyOf(arr_b, arr_b.length + arr_b1.length);
        System.arraycopy(arr_b1, 0, arr_b2, arr_b.length, arr_b1.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b2, "result");
        return arr_b2;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
        return arr_object[v];
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
    }

    public static final double[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1) {
    }

    public static final Boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
    }

    public static final Character[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        return Arrays.equals(arr_b, arr_b1);
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1) {
        return Arrays.equals(arr_f, arr_f1);
    }

    private static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    public static final float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object1, "elements");
        Object[] arr_object2 = Arrays.copyOf(arr_object, arr_object.length + arr_object1.length);
        System.arraycopy(arr_object1, 0, arr_object2, arr_object.length, arr_object1.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_object2, "result");
        return arr_object2;
    }

    private static final boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
        boolean[] arr_z1 = Arrays.copyOf(arr_z, arr_z.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_z1, "java.util.Arrays.copyOf(this, size)");
        return arr_z1;
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
        String s = Arrays.toString(arr_z);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.util.Arrays.toString(this)");
        return s;
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1) {
        return Arrays.equals(arr_f, arr_f1);
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1) {
        return Arrays.equals(arr_object, arr_object1);
    }

    private static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    private static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
    }

    private static final short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    private static final double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, int v) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1) {
        return ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, arr_object1);
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
    }

    public static final boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean[] arr_z1) {
    }

    private static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
        return Arrays.hashCode(arr_z);
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, int v) {
        return arr_z[v];
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean[] arr_z1) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b) {
    }

    public static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char[] arr_c1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c1, "elements");
        char[] arr_c2 = Arrays.copyOf(arr_c, arr_c.length + arr_c1.length);
        System.arraycopy(arr_c1, 0, arr_c2, arr_c.length, arr_c1.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_c2, "result");
        return arr_c2;
    }

    private static final float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, int v1) {
        return ArraysKt.copyOfRange(arr_f, v, v1);
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$plus");
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length + 1);
        arr_v1[arr_v.length] = v;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "result");
        return arr_v1;
    }

    private static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, Function1 function10) {
        BigInteger bigInteger0 = BigInteger.valueOf(0L);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigInteger0, "BigInteger.valueOf(this.toLong())");
        for(int v = 0; v < arr_f.length; ++v) {
            bigInteger0 = bigInteger0.add(((BigInteger)function10.invoke(Float.valueOf(arr_f[v]))));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigInteger0, "this.add(other)");
        }
        return bigInteger0;
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Function1 function10) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function1 function10) {
        BigInteger bigInteger0 = BigInteger.valueOf(0L);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigInteger0, "BigInteger.valueOf(this.toLong())");
        for(int v = 0; v < arr_v.length; ++v) {
            bigInteger0 = bigInteger0.add(((BigInteger)function10.invoke(Short.valueOf(arr_v[v]))));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigInteger0, "this.add(other)");
        }
        return bigInteger0;
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable[] arr_comparable) {
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Comparator comparator0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$fill");
        Arrays.fill(arr_b, v, v1, b);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char c, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char c, int v, int v1, int v2, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double f, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double f, int v, int v1, int v2, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_f.length;
        }
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f, f, v, v1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$fill");
        Arrays.fill(arr_v, v1, v2, v);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0, int v, int v1, int v2, Object object1) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_object.length;
        }
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, object0, v, v1);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$fill");
        Arrays.fill(arr_v, v1, v2, v);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char[] arr_c1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean[] arr_z1) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0) {
    }

    private static final double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, int v, int v1) {
    }

    public static final float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0) {
    }

    private static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0) {
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0) {
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$plus");
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length + 1);
        arr_v1[arr_v.length] = v;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "result");
        return arr_v1;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char c, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char c, int v, int v1, int v2, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double f, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double f, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_f.length;
        }
        return ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f, f, v, v1);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$binarySearch");
        return Arrays.binarySearch(arr_f, v, v1, f);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f, int v, int v1, int v2, Object object0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "$this$binarySearch");
        return Arrays.binarySearch(arr_object, v, v1, object0);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0, int v, int v1, int v2, Object object1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0, Comparator comparator0, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0, Comparator comparator0, int v, int v1, int v2, Object object1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function1 function10) {
        BigDecimal bigDecimal0 = BigDecimal.valueOf(0L);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigDecimal0, "BigDecimal.valueOf(this.toLong())");
        for(int v = 0; v < arr_b.length; ++v) {
            bigDecimal0 = bigDecimal0.add(((BigDecimal)function10.invoke(Byte.valueOf(arr_b[v]))));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigDecimal0, "this.add(other)");
        }
        return bigDecimal0;
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Collection collection0, Class class0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Class class0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "$this$filterIsInstance");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(class0, "klass");
        return (List)ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, new ArrayList(), class0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1, int v2, Object object0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable[] arr_comparable) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable[] arr_comparable, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable[] arr_comparable, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_object.length;
        }
        ArraysKt.sort(arr_object, v, v1);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Comparator comparator0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Comparator comparator0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Comparator comparator0, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_v.length;
        }
        ArraysKt.sort(arr_v, v, v1);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean z, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_z, "$this$fill");
        Arrays.fill(arr_z, v, v1, z);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean z, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_z.length;
        }
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_z, z, v, v1);
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char[] arr_c1) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$copyInto");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b1, "destination");
        System.arraycopy(arr_b, v1, arr_b1, v, v2 - v1);
        return arr_b1;
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_b.length;
        }
        return ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, arr_b1, v, v1, v2);
    }

    public static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char c) {
    }

    private static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v, int v1) {
    }

    public static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, Collection collection0) {
    }

    public static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char[] arr_c1, int v, int v1, int v2) {
    }

    public static char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, char[] arr_c1, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double f) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$plus");
        double[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length + 1);
        arr_f1[arr_f.length] = f;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_f1, "result");
        return arr_f1;
    }

    public static final double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        int v = arr_f.length;
        double[] arr_f1 = Arrays.copyOf(arr_f, collection0.size() + v);
        for(Object object0: collection0) {
            arr_f1[v] = ((Number)object0).doubleValue();
            ++v;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_f1, "result");
        return arr_f1;
    }

    public static final double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1, int v, int v1, int v2) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        int v = arr_f.length;
        float[] arr_f1 = Arrays.copyOf(arr_f, collection0.size() + v);
        for(Object object0: collection0) {
            arr_f1[v] = ((Number)object0).floatValue();
            ++v;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_f1, "result");
        return arr_f1;
    }

    public static final float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, int v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$copyInto");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f1, "destination");
        System.arraycopy(arr_f, v1, arr_f1, v, v2 - v1);
        return arr_f1;
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int v, int v1, int v2) {
    }

    public static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
    }

    private static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1, int v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$copyInto");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v1, "destination");
        System.arraycopy(arr_v, v1, arr_v1, v, v2 - v1);
        return arr_v1;
    }

    public static long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Collection collection0) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2) {
    }

    public static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2, int v3, Object object0) {
    }

    private static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1) {
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1, int v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$copyInto");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v1, "destination");
        System.arraycopy(arr_v, v1, arr_v1, v, v2 - v1);
        return arr_v1;
    }

    public static short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
    }

    private static final boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, int v, int v1) {
        if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
            return ArraysKt.copyOfRange(arr_z, v, v1);
        }
        if(v1 <= arr_z.length) {
            boolean[] arr_z1 = Arrays.copyOfRange(arr_z, v, v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_z1, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
            return arr_z1;
        }
        throw new IndexOutOfBoundsException("toIndex: " + v1 + ", size: " + arr_z.length);
    }

    public static final boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_z, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        int v = arr_z.length;
        boolean[] arr_z1 = Arrays.copyOf(arr_z, collection0.size() + v);
        for(Object object0: collection0) {
            arr_z1[v] = ((Boolean)object0).booleanValue();
            ++v;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_z1, "result");
        return arr_z1;
    }

    public static final boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean z) {
    }

    public static final boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean[] arr_z1, int v, int v1, int v2) {
    }

    public static boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, boolean[] arr_z1, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final List Xx(byte[] arr_b) {
    }

    public static final SortedSet Zzzzz(byte[] arr_b) {
    }

    public static final Byte[] Zzzzzz(byte[] arr_b) {
    }

    private static final byte[] Zzzzzzz(byte[] arr_b) {
    }

    private static final String Zzzzzzzz(byte[] arr_b) {
        String s = Arrays.toString(arr_b);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.util.Arrays.toString(this)");
        return s;
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final String Zzzzzzzzz(byte[] arr_b) {
        String s = Arrays.toString(arr_b);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "java.util.Arrays.toString(this)");
        return s;
    }

    private static final int Zzzzzzzzzz(byte[] arr_b) {
    }

    private static final int Zzzzzzzzzzz(byte[] arr_b) {
    }

    public static final List asList(Object[] arr_object) {
    }

    public static final int binarySearch(int[] arr_v, int v, int v1, int v2) {
    }

    private static final byte[] copyOf(byte[] arr_b, int v) {
    }

    private static final char[] copyOf(char[] arr_c, int v) {
    }

    private static final double[] copyOf(double[] arr_f, int v) {
    }

    private static final float[] copyOf(float[] arr_f, int v) {
    }

    private static final int[] copyOf(int[] arr_v, int v) {
    }

    private static final long[] copyOf(long[] arr_v, int v) {
    }

    private static final Object[] copyOf(Object[] arr_object, int v) {
    }

    private static final short[] copyOf(short[] arr_v, int v) {
    }

    private static final boolean[] copyOf(boolean[] arr_z, int v) {
        boolean[] arr_z1 = Arrays.copyOf(arr_z, v);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_z1, "java.util.Arrays.copyOf(this, newSize)");
        return arr_z1;
    }

    public static final byte[] copyOfRange(byte[] arr_b, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$copyOfRangeImpl");
        ArraysKt.ee(v1, arr_b.length);
        byte[] arr_b1 = Arrays.copyOfRange(arr_b, v, v1);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b1, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return arr_b1;
    }

    public static final char[] copyOfRange(char[] arr_c, int v, int v1) {
    }

    public static final double[] copyOfRange(double[] arr_f, int v, int v1) {
    }

    public static final float[] copyOfRange(float[] arr_f, int v, int v1) {
    }

    public static final int[] copyOfRange(int[] arr_v, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$copyOfRangeImpl");
        ArraysKt.ee(v1, arr_v.length);
        int[] arr_v1 = Arrays.copyOfRange(arr_v, v, v1);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return arr_v1;
    }

    public static final long[] copyOfRange(long[] arr_v, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$copyOfRangeImpl");
        ArraysKt.ee(v1, arr_v.length);
        long[] arr_v1 = Arrays.copyOfRange(arr_v, v, v1);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return arr_v1;
    }

    public static final Object[] copyOfRange(Object[] arr_object, int v, int v1) {
    }

    public static final short[] copyOfRange(short[] arr_v, int v, int v1) {
    }

    public static final boolean[] copyOfRange(boolean[] arr_z, int v, int v1) {
    }

    public static final void fill(int[] arr_v, int v, int v1, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$fill");
        Arrays.fill(arr_v, v1, v2, v);
    }

    public static final void sort(byte[] arr_b) {
    }

    public static final void sort(byte[] arr_b, int v, int v1) {
    }

    public static final void sort(char[] arr_c) {
    }

    public static final void sort(char[] arr_c, int v, int v1) {
    }

    public static final void sort(double[] arr_f) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_f, "$this$sort");
        if(arr_f.length > 1) {
            Arrays.sort(arr_f);
        }
    }

    public static final void sort(double[] arr_f, int v, int v1) {
    }

    public static final void sort(float[] arr_f) {
    }

    public static final void sort(float[] arr_f, int v, int v1) {
    }

    public static final void sort(int[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sort");
        if(arr_v.length > 1) {
            Arrays.sort(arr_v);
        }
    }

    public static final void sort(int[] arr_v, int v, int v1) {
    }

    public static final void sort(long[] arr_v) {
    }

    public static final void sort(long[] arr_v, int v, int v1) {
    }

    public static final void sort(Object[] arr_object) {
    }

    public static final void sort(Object[] arr_object, int v, int v1) {
    }

    public static final void sort(short[] arr_v) {
    }

    public static final void sort(short[] arr_v, int v, int v1) {
    }
}

