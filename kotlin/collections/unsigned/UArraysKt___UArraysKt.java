package kotlin.collections.unsigned;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexingIterable;
import kotlin.collections.UArraySortingKt;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.random.Random;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

public class UArraysKt___UArraysKt extends UArraysKt___UArraysJvmKt {
    private static final byte C(byte[] arr_b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$component1");
        return UByteArray.Kk(arr_b, 0);
    }

    private static final byte D(byte[] arr_b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$component2");
        return UByteArray.Kk(arr_b, 1);
    }

    private static final byte E(byte[] arr_b) {
    }

    private static final byte G(byte[] arr_b) {
    }

    private static final byte H(byte[] arr_b) {
    }

    private static final byte I(byte[] arr_b) {
    }

    private static final Comparable IIl(byte[] arr_b, Function1 function10) {
    }

    private static final Comparable IIl(int[] arr_v, Function1 function10) {
    }

    private static final Comparable IIl(long[] arr_v, Function1 function10) {
    }

    private static final Comparable IIl(short[] arr_v, Function1 function10) {
    }

    public static final String IIl(long[] arr_v) {
        if(arr_v != null) {
            String s = CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v), ", ", "[", "]", 0, null, null, 56, null);
            return s == null ? "null" : s;
        }
        return "null";
    }

    public static void IIl(short[] arr_v) {
    }

    private static final float IIll(byte[] arr_b, Function1 function10) {
        if(!UByteArray.Xxxxxxxx(arr_b)) {
            float f = ((Number)function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, 0)))).floatValue();
            int v = ArraysKt.sometimesNaive(arr_b);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    f = Math.min(f, ((Number)function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, v1)))).floatValue());
                    if(v1 == v) {
                        return f;
                    }
                }
            }
            return f;
        }
        throw new NoSuchElementException();
    }

    private static final float IIll(int[] arr_v, Function1 function10) {
    }

    private static final float IIll(long[] arr_v, Function1 function10) {
    }

    private static final float IIll(short[] arr_v, Function1 function10) {
    }

    public static final String IIll(long[] arr_v) {
    }

    public static final IntRange IIll(short[] arr_v) {
    }

    private static final double IIlll(byte[] arr_b, Function1 function10) {
    }

    private static final double IIlll(int[] arr_v, Function1 function10) {
    }

    private static final double IIlll(long[] arr_v, Function1 function10) {
    }

    private static final double IIlll(short[] arr_v, Function1 function10) {
    }

    public static final int IIlll(long[] arr_v) {
    }

    public static void IIlll(short[] arr_v) {
    }

    public static final int IIllll(long[] arr_v) {
    }

    private static final UByte IIllll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt IIllll(int[] arr_v, Function1 function10) {
    }

    private static final ULong IIllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort IIllll(short[] arr_v, Function1 function10) {
    }

    private static final short[] IIllll(short[] arr_v) {
    }

    public static final String IIlllll(short[] arr_v) {
    }

    private static final UByte IIlllll(byte[] arr_b, Function1 function10) {
    }

    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    private static final UInt IIlllll(int[] arr_v, Function1 function10) {
        if(UIntArray.Kkkk(arr_v)) {
            return null;
        }
        int v = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        int v1 = ArraysKt.IIll(arr_v);
        if(v1 != 0) {
            Comparable comparable0 = (Comparable)function10.invoke(UInt.Xr(v));
            if(1 <= v1) {
                for(int v2 = 1; true; ++v2) {
                    int v3 = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v2);
                    Comparable comparable1 = (Comparable)function10.invoke(UInt.Xr(v3));
                    if(comparable0.compareTo(comparable1) > 0) {
                        v = v3;
                        comparable0 = comparable1;
                    }
                    if(v2 == v1) {
                        break;
                    }
                }
            }
        }
        return UInt.Xr(v);
    }

    private static final ULong IIlllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort IIlllll(short[] arr_v, Function1 function10) {
    }

    private static final long[] IIlllll(long[] arr_v) {
    }

    private static final Comparable IIllllll(byte[] arr_b, Function1 function10) {
    }

    private static final Comparable IIllllll(int[] arr_v, Function1 function10) {
    }

    private static final Comparable IIllllll(long[] arr_v, Function1 function10) {
    }

    private static final Comparable IIllllll(short[] arr_v, Function1 function10) {
    }

    public static final String IIllllll(short[] arr_v) {
    }

    private static final long[] IIllllll(long[] arr_v) {
    }

    public static final int IIlllllll(short[] arr_v) {
    }

    private static final Float IIlllllll(byte[] arr_b, Function1 function10) {
    }

    private static final Float IIlllllll(int[] arr_v, Function1 function10) {
    }

    private static final Float IIlllllll(long[] arr_v, Function1 function10) {
    }

    private static final Float IIlllllll(short[] arr_v, Function1 function10) {
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        float f = ((Number)function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)))).floatValue();
        int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, ((Number)function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)))).floatValue());
                if(v1 == v) {
                    return f;
                }
            }
        }
        return f;
    }

    public static final List IIlllllll(long[] arr_v) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    public static final int IIllllllll(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$contentHashCode");
        return UArraysKt.IIlllllll(arr_v);
    }

    private static final Double IIllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final Double IIllllllll(int[] arr_v, Function1 function10) {
    }

    private static final Double IIllllllll(long[] arr_v, Function1 function10) {
        if(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        double f = ((Number)function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)))).doubleValue();
        int v = ArraysKt.Kkkkkkkkkkkk(arr_v);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, ((Number)function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)))).doubleValue());
                if(v1 == v) {
                    return f;
                }
            }
        }
        return f;
    }

    private static final Double IIllllllll(short[] arr_v, Function1 function10) {
    }

    public static final long[] IIllllllll(long[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sortedArrayDescending");
        if(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return arr_v;
        }
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, size)");
        long[] arr_v2 = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
        UArraysKt.Ill(arr_v2);
        return arr_v2;
    }

    private static final Comparable IIlllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final Comparable IIlllllllll(int[] arr_v, Function1 function10) {
        if(!UIntArray.Kkkk(arr_v)) {
            Comparable comparable0 = (Comparable)function10.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
            int v = ArraysKt.IIll(arr_v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Comparable comparable1 = (Comparable)function10.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                    if(comparable0.compareTo(comparable1) < 0) {
                        comparable0 = comparable1;
                    }
                    if(v1 == v) {
                        return comparable0;
                    }
                }
            }
            return comparable0;
        }
        throw new NoSuchElementException();
    }

    private static final Comparable IIlllllllll(long[] arr_v, Function1 function10) {
    }

    private static final Comparable IIlllllllll(short[] arr_v, Function1 function10) {
        if(!UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            Comparable comparable0 = (Comparable)function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
            int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Comparable comparable1 = (Comparable)function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                    if(comparable0.compareTo(comparable1) < 0) {
                        comparable0 = comparable1;
                    }
                    if(v1 == v) {
                        return comparable0;
                    }
                }
            }
            return comparable0;
        }
        throw new NoSuchElementException();
    }

    public static final long[] IIlllllllll(long[] arr_v) {
    }

    private static final short[] IIlllllllll(short[] arr_v) {
    }

    private static final float Il(byte[] arr_b, Function1 function10) {
    }

    private static final float Il(int[] arr_v, Function1 function10) {
    }

    private static final float Il(long[] arr_v, Function1 function10) {
    }

    private static final float Il(short[] arr_v, Function1 function10) {
        if(!UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            float f = ((Number)function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)))).floatValue();
            int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    f = Math.max(f, ((Number)function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)))).floatValue());
                    if(v1 == v) {
                        return f;
                    }
                }
            }
            return f;
        }
        throw new NoSuchElementException();
    }

    public static final List Il(long[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sorted");
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, size)");
        long[] arr_v2 = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
        UArraysKt.O00000(arr_v2);
        return UArraysKt.Illllllllllllllllllll(arr_v2);
    }

    private static final short[] Il(short[] arr_v) {
    }

    private static final double Ill(byte[] arr_b, Function1 function10) {
    }

    private static final double Ill(int[] arr_v, Function1 function10) {
    }

    private static final double Ill(long[] arr_v, Function1 function10) {
    }

    private static final double Ill(short[] arr_v, Function1 function10) {
    }

    public static final List Ill(short[] arr_v) {
    }

    public static final void Ill(long[] arr_v) {
    }

    private static final UByte Illl(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illl(int[] arr_v, Function1 function10) {
    }

    private static final ULong Illl(long[] arr_v, Function1 function10) {
    }

    private static final UShort Illl(short[] arr_v, Function1 function10) {
    }

    public static final void Illl(long[] arr_v) {
    }

    public static final short[] Illl(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sortedArrayDescending");
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return arr_v;
        }
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, size)");
        short[] arr_v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
        UArraysKt.Illllll(arr_v2);
        return arr_v2;
    }

    private static final UByte Illll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illll(int[] arr_v, Function1 function10) {
    }

    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "maxByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    private static final ULong Illll(long[] arr_v, Function1 function10) {
        if(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        long v = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        int v1 = ArraysKt.Kkkkkkkkkkkk(arr_v);
        if(v1 != 0) {
            Comparable comparable0 = (Comparable)function10.invoke(ULong.bs(v));
            if(1 <= v1) {
                for(int v2 = 1; true; ++v2) {
                    long v3 = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v2);
                    Comparable comparable1 = (Comparable)function10.invoke(ULong.bs(v3));
                    if(comparable0.compareTo(comparable1) < 0) {
                        v = v3;
                        comparable0 = comparable1;
                    }
                    if(v2 == v1) {
                        break;
                    }
                }
            }
        }
        return ULong.bs(v);
    }

    private static final UShort Illll(short[] arr_v, Function1 function10) {
    }

    private static final long[] Illll(long[] arr_v) {
    }

    public static final short[] Illll(short[] arr_v) {
    }

    public static final List Illlll(long[] arr_v) {
    }

    public static final List Illlll(short[] arr_v) {
    }

    private static final void Illlll(byte[] arr_b, Function1 function10) {
        for(int v = 0; v < arr_b.length; ++v) {
            function10.invoke(UByte.Kkkkk(arr_b[v]));
        }
    }

    private static final void Illlll(int[] arr_v, Function1 function10) {
    }

    private static final void Illlll(long[] arr_v, Function1 function10) {
    }

    private static final void Illlll(short[] arr_v, Function1 function10) {
    }

    private static final int Illllll(byte[] arr_b, Function1 function10) {
    }

    private static final int Illllll(int[] arr_v, Function1 function10) {
    }

    private static final int Illllll(long[] arr_v, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)function10.invoke(ULong.bs(arr_v[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    private static final int Illllll(short[] arr_v, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)function10.invoke(UShort.Illllllllllllll(arr_v[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    private static final void Illllll(long[] arr_v) {
    }

    public static final void Illllll(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sortDescending");
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v) > 1) {
            UArraysKt.O000000000(arr_v);
            ArraysKt.Wwww(arr_v);
        }
    }

    public static final ULong Illlllll(long[] arr_v) {
    }

    public static final void Illlllll(short[] arr_v) {
    }

    private static final boolean Illlllll(byte[] arr_b, Function1 function10) {
    }

    private static final boolean Illlllll(int[] arr_v, Function1 function10) {
    }

    private static final boolean Illlllll(long[] arr_v, Function1 function10) {
    }

    private static final boolean Illlllll(short[] arr_v, Function1 function10) {
    }

    private static final long Illllllll(long[] arr_v) {
    }

    private static final boolean Illllllll(byte[] arr_b, Function1 function10) {
    }

    private static final boolean Illllllll(int[] arr_v, Function1 function10) {
    }

    private static final boolean Illllllll(long[] arr_v, Function1 function10) {
    }

    private static final boolean Illllllll(short[] arr_v, Function1 function10) {
    }

    private static final short[] Illllllll(short[] arr_v) {
    }

    private static final List Illlllllll(byte[] arr_b, Function1 function10) {
    }

    private static final List Illlllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illlllllll(long[] arr_v, Function1 function10) {
    }

    public static final List Illlllllll(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$reversed");
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return CollectionsKt.emptyList();
        }
        List list0 = CollectionsKt.Kkkkkkk(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v));
        CollectionsKt.reverse(list0);
        return list0;
    }

    private static final List Illlllllll(short[] arr_v, Function1 function10) {
    }

    private static final ULong Illlllllll(long[] arr_v) {
    }

    private static final long Illllllllll(long[] arr_v) {
    }

    private static final Map Illllllllll(byte[] arr_b, Function1 function10) {
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            Object object0 = function10.invoke(UByte.Kkkkk(((byte)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = new ArrayList();
                map0.put(object0, object1);
            }
            ((List)object1).add(UByte.Kkkkk(((byte)v1)));
        }
        return map0;
    }

    private static final Map Illllllllll(int[] arr_v, Function1 function10) {
    }

    private static final Map Illllllllll(long[] arr_v, Function1 function10) {
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            Object object0 = function10.invoke(ULong.bs(v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = new ArrayList();
                map0.put(object0, object1);
            }
            ((List)object1).add(ULong.bs(v1));
        }
        return map0;
    }

    private static final Map Illllllllll(short[] arr_v, Function1 function10) {
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = function10.invoke(UShort.Illllllllllllll(((short)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = new ArrayList();
                map0.put(object0, object1);
            }
            ((List)object1).add(UShort.Illllllllllllll(((short)v1)));
        }
        return map0;
    }

    private static final void Illllllllll(short[] arr_v) {
    }

    private static final List Illlllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final List Illlllllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illlllllllll(long[] arr_v, Function1 function10) {
        Collection collection0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function10.invoke(ULong.bs(arr_v[v]))));
        }
        return (List)collection0;
    }

    private static final List Illlllllllll(short[] arr_v, Function1 function10) {
    }

    public static final ULong Illlllllllll(long[] arr_v) {
    }

    public static final UShort Illlllllllll(short[] arr_v) {
    }

    private static final long Illllllllllll(long[] arr_v) {
    }

    private static final Map Illllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final Map Illllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final Map Illllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final Map Illllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illllllllllll(short[] arr_v) {
        return UShort.Illlllllllllllll(ArraysKt.Wwwwww(arr_v));
    }

    private static final List Illlllllllllll(byte[] arr_b, Function1 function10) {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(!((Boolean)function10.invoke(UByte.Kkkkk(((byte)v1)))).booleanValue()) {
                return arrayList0;
            }
            arrayList0.add(UByte.Kkkkk(((byte)v1)));
        }
        return arrayList0;
    }

    private static final List Illlllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illlllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final List Illlllllllllll(short[] arr_v, Function1 function10) {
    }

    public static final ULong Illlllllllllll(long[] arr_v) {
    }

    private static final UShort Illlllllllllll(short[] arr_v) {
    }

    private static final long Illllllllllllll(long[] arr_v) {
    }

    private static final List Illllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final List Illllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final List Illllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illllllllllllll(short[] arr_v) {
    }

    private static final byte[] Illllllllllllll(byte[] arr_b, int v) {
    }

    private static final long Illlllllllllllll(long[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$component5");
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 4);
    }

    public static final List Illlllllllllllll(byte[] arr_b, int v) {
    }

    private static final List Illlllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final List Illlllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illlllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final List Illlllllllllllll(short[] arr_v, Function1 function10) {
    }

    public static final UShort Illlllllllllllll(short[] arr_v) {
    }

    private static final long Illllllllllllllll(long[] arr_v) {
    }

    public static final List Illllllllllllllll(byte[] arr_b, int v) {
    }

    private static final List Illllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final List Illllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final List Illllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illllllllllllllll(short[] arr_v) {
        return UShort.Illlllllllllllll(ArraysKt.Wwwwwwwwww(arr_v));
    }

    private static final long Illlllllllllllllll(long[] arr_v) {
    }

    public static final List Illlllllllllllllll(byte[] arr_b, int v) {
    }

    private static final List Illlllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final List Illlllllllllllllll(int[] arr_v, Function1 function10) {
        ArrayList arrayList0 = new ArrayList();
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            int v2 = arr_v[v];
            if(v1 != 0) {
                arrayList0.add(UInt.Xr(v2));
            }
            else if(!((Boolean)function10.invoke(UInt.Xr(v2))).booleanValue()) {
                arrayList0.add(UInt.Xr(v2));
                v1 = 1;
            }
        }
        return arrayList0;
    }

    private static final List Illlllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final List Illlllllllllllllll(short[] arr_v, Function1 function10) {
        ArrayList arrayList0 = new ArrayList();
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            int v2 = arr_v[v];
            if(v1 != 0) {
                arrayList0.add(UShort.Illllllllllllll(((short)v2)));
            }
            else if(!((Boolean)function10.invoke(UShort.Illllllllllllll(((short)v2)))).booleanValue()) {
                arrayList0.add(UShort.Illllllllllllll(((short)v2)));
                v1 = 1;
            }
        }
        return arrayList0;
    }

    public static final UShort Illlllllllllllllll(short[] arr_v) {
    }

    private static final long Illllllllllllllllll(long[] arr_v) {
    }

    public static final List Illllllllllllllllll(byte[] arr_b, int v) {
    }

    private static final List Illllllllllllllllll(byte[] arr_b, Function1 function10) {
        for(int v = ArraysKt.sometimesNaive(arr_b); v >= 0; --v) {
            if(!((Boolean)function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, v)))).booleanValue()) {
                return UArraysKt.Illllllllllllllll(arr_b, v + 1);
            }
        }
        return CollectionsKt.emptyList();
    }

    private static final List Illllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final List Illllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final List Illllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illllllllllllllllll(short[] arr_v) {
        return UShort.Illlllllllllllll(ArraysKt.Wwwwwwwwwwww(arr_v));
    }

    private static final long Illlllllllllllllllll(long[] arr_v) {
    }

    public static final UByte Illlllllllllllllllll(byte[] arr_b, int v) {
    }

    private static final UByte Illlllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illlllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final ULong Illlllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort Illlllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illlllllllllllllllll(short[] arr_v) {
    }

    private static final byte Illllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final int Illllllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final long Illllllllllllllllllll(long[] arr_v, Function1 function10) {
        int v = 0;
        ULong uLong0 = (ULong)0;
        int v1 = 0;
        while(v < arr_v.length) {
            long v2 = arr_v[v];
            if(((Boolean)function10.invoke(ULong.bs(v2))).booleanValue()) {
                if(v1 == 0) {
                    uLong0 = ULong.bs(v2);
                    v1 = 1;
                    goto label_11;
                }
                throw new IllegalArgumentException("Array contains more than one matching element.");
            }
        label_11:
            ++v;
        }
        if(v1 != 0) {
            if(uLong0 != null) {
                return uLong0.eos();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.ULong");
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final UByte Illllllllllllllllllll(byte[] arr_b, int v) {
    }

    private static final short Illllllllllllllllllll(short[] arr_v) {
    }

    private static final short Illllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final UByte Illlllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illlllllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final ULong Illlllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort Illlllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illlllllllllllllllllll(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$component3");
        return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 2);
    }

    private static final byte Illllllllllllllllllllll(byte[] arr_b, Function1 function10) {
        IntProgression intProgression0 = ArraysKt.Mm(arr_b);
        int v = intProgression0.getLast();
        int v1 = intProgression0.getFirst();
        if(v >= v1) {
            while(true) {
                byte b = UByteArray.Kk(arr_b, v);
                if(((Boolean)function10.invoke(UByte.Kkkkk(b))).booleanValue()) {
                    return b;
                }
                if(v == v1) {
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final int Illllllllllllllllllllll(int[] arr_v, Function1 function10) {
        IntProgression intProgression0 = ArraysKt.IIlllll(arr_v);
        int v = intProgression0.getLast();
        int v1 = intProgression0.getFirst();
        if(v >= v1) {
            while(true) {
                int v2 = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
                if(((Boolean)function10.invoke(UInt.Xr(v2))).booleanValue()) {
                    return v2;
                }
                if(v == v1) {
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final long Illllllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final short Illllllllllllllllllllll(short[] arr_v) {
    }

    private static final short Illllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final int Illlllllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final int Illlllllllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final int Illlllllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final int Illlllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final short Illlllllllllllllllllllll(short[] arr_v) {
    }

    public static final void Illlllllllllllllllllllll(byte[] arr_b, int v, int v1) {
    }

    private static final int Illllllllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final int Illllllllllllllllllllllll(int[] arr_v, Function1 function10) {
        int v = 0;
        while(v < arr_v.length) {
            if(!((Boolean)function10.invoke(UInt.Xr(UInt.Xq(arr_v[v])))).booleanValue()) {
                ++v;
                continue;
            }
            return v;
        }
        return -1;
    }

    private static final int Illllllllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final int Illllllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    public static final void Illllllllllllllllllllllll(byte[] arr_b, int v, int v1) {
    }

    private static final UByte Illlllllllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illlllllllllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final ULong Illlllllllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort Illlllllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final byte[] Illlllllllllllllllllllllll(byte[] arr_b, int v, int v1) {
        if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
            return UByteArray.Xxxxxxx(ArraysKt.copyOfRange(arr_b, v, v1));
        }
        if(v1 <= arr_b.length) {
            byte[] arr_b1 = Arrays.copyOfRange(arr_b, v, v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b1, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
            return UByteArray.Xxxxxxx(arr_b1);
        }
        throw new IndexOutOfBoundsException("toIndex: " + v1 + ", size: " + arr_b.length);
    }

    private static final byte Illllllllllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final int Illllllllllllllllllllllllll(int[] arr_v, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)function10.invoke(UInt.Xr(v1))).booleanValue()) {
                return v1;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final long Illllllllllllllllllllllllll(long[] arr_v, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)function10.invoke(ULong.bs(v1))).booleanValue()) {
                return v1;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final short Illllllllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final void Illllllllllllllllllllllllll(byte[] arr_b, int v, int v1) {
    }

    private static final UByte Illlllllllllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illlllllllllllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final ULong Illlllllllllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort Illlllllllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    private static final UByte Illllllllllllllllllllllllllll(byte[] arr_b, Function1 function10) {
    }

    private static final UInt Illllllllllllllllllllllllllll(int[] arr_v, Function1 function10) {
    }

    private static final ULong Illllllllllllllllllllllllllll(long[] arr_v, Function1 function10) {
    }

    private static final UShort Illllllllllllllllllllllllllll(short[] arr_v, Function1 function10) {
    }

    public static final UByte J(byte[] arr_b) {
    }

    private static final byte K(byte[] arr_b) {
    }

    private static final long Kkk(byte[] arr_b, Function1 function10) {
    }

    private static final long Kkk(int[] arr_v, Function1 function10) {
    }

    private static final long Kkk(long[] arr_v, Function1 function10) {
    }

    private static final long Kkk(short[] arr_v, Function1 function10) {
    }

    private static final int Kkkk(byte[] arr_b, Function1 function10) {
    }

    private static final int Kkkk(int[] arr_v, Function1 function10) {
    }

    private static final int Kkkk(long[] arr_v, Function1 function10) {
    }

    private static final int Kkkk(short[] arr_v, Function1 function10) {
    }

    private static final long Kkkkk(byte[] arr_b, Function1 function10) {
        long v = 0L;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            v += ((Number)function10.invoke(UByte.Kkkkk(arr_b[v1]))).longValue();
        }
        return v;
    }

    private static final long Kkkkk(int[] arr_v, Function1 function10) {
    }

    private static final long Kkkkk(long[] arr_v, Function1 function10) {
    }

    private static final long Kkkkk(short[] arr_v, Function1 function10) {
        long v = 0L;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v += ((Number)function10.invoke(UShort.Illllllllllllll(arr_v[v1]))).longValue();
        }
        return v;
    }

    private static final int Kkkkkk(byte[] arr_b, Function1 function10) {
    }

    private static final int Kkkkkk(int[] arr_v, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += ((Number)function10.invoke(UInt.Xr(arr_v[v]))).intValue();
        }
        return v1;
    }

    private static final int Kkkkkk(long[] arr_v, Function1 function10) {
    }

    private static final int Kkkkkk(short[] arr_v, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += ((Number)function10.invoke(UShort.Illllllllllllll(arr_v[v]))).intValue();
        }
        return v1;
    }

    private static final double Kkkkkkk(byte[] arr_b, Function1 function10) {
        double f = 0.0;
        for(int v = 0; v < arr_b.length; ++v) {
            f += ((Number)function10.invoke(UByte.Kkkkk(arr_b[v]))).doubleValue();
        }
        return f;
    }

    private static final double Kkkkkkk(int[] arr_v, Function1 function10) {
    }

    private static final double Kkkkkkk(long[] arr_v, Function1 function10) {
    }

    private static final double Kkkkkkk(short[] arr_v, Function1 function10) {
    }

    private static final int[] Kkkkkkkkkkkkkkkkkkkkkkkkk(int[] arr_v, int v) {
    }

    private static final int[] Kkkkkkkkkkkkkkkkkkkkkkkkkk(int[] arr_v, int v) {
    }

    public static final UByte L(byte[] arr_b) {
    }

    public static final UInt Ll(int[] arr_v) {
    }

    public static final UInt Lll(int[] arr_v) {
    }

    public static final UInt Llll(int[] arr_v) {
    }

    private static final boolean Lllll(int[] arr_v) {
    }

    public static final Iterable Llllll(int[] arr_v) {
    }

    private static final int[] Lllllll(int[] arr_v) {
    }

    public static final UInt[] Llllllll(int[] arr_v) {
    }

    private static final int[] Lllllllll(int[] arr_v) {
    }

    public static final void Llllllllll(int[] arr_v) {
    }

    public static final int Lllllllllll(int[] arr_v) {
    }

    public static void Llllllllllll(int[] arr_v) {
    }

    private static final byte M(byte[] arr_b) {
    }

    private static final UByte N(byte[] arr_b) {
    }

    private static final byte O(byte[] arr_b) {
    }

    public static final Iterable O0(long[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$withIndex");
        return new IndexingIterable(new UArraysKt___UArraysKt.withIndex.2(arr_v));
    }

    public static final UShort O0(short[] arr_v) {
    }

    public static final UShort O00(short[] arr_v) {
    }

    private static final long[] O00(long[] arr_v) {
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, size)");
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
    }

    public static final UShort O000(short[] arr_v) {
    }

    public static final ULong[] O000(long[] arr_v) {
    }

    private static final double O0000(byte[] arr_b, Function1 function10) {
    }

    private static final double O0000(int[] arr_v, Function1 function10) {
    }

    private static final double O0000(long[] arr_v, Function1 function10) {
    }

    private static final double O0000(short[] arr_v, Function1 function10) {
    }

    private static final boolean O0000(short[] arr_v) {
    }

    private static final long[] O0000(long[] arr_v) {
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, size)");
        return arr_v1;
    }

    private static final int O00000(byte[] arr_b, Function1 function10) {
    }

    private static final int O00000(int[] arr_v, Function1 function10) {
    }

    private static final int O00000(long[] arr_v, Function1 function10) {
    }

    private static final int O00000(short[] arr_v, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 = UInt.Xq(v1 + ((UInt)function10.invoke(UShort.Illllllllllllll(arr_v[v]))).eoo());
        }
        return v1;
    }

    public static final Iterable O00000(short[] arr_v) {
    }

    public static final void O00000(long[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sort");
        if(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v) > 1) {
            UArraySortingKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0, ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v));
        }
    }

    public static final int O000000(long[] arr_v) {
    }

    private static final byte[] O000000(byte[] arr_b, Function1 function10) {
    }

    private static final int[] O000000(int[] arr_v, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            function10.invoke(UInt.Xr(arr_v[v]));
        }
        return arr_v;
    }

    private static final long[] O000000(long[] arr_v, Function1 function10) {
    }

    private static final short[] O000000(short[] arr_v) {
    }

    private static final short[] O000000(short[] arr_v, Function1 function10) {
    }

    public static void O0000000(long[] arr_v) {
    }

    private static final boolean O0000000(byte[] arr_b, Function1 function10) {
    }

    private static final boolean O0000000(int[] arr_v, Function1 function10) {
    }

    private static final boolean O0000000(long[] arr_v, Function1 function10) {
    }

    private static final boolean O0000000(short[] arr_v, Function1 function10) {
    }

    public static final UShort[] O0000000(short[] arr_v) {
    }

    private static final Comparable O00000000(byte[] arr_b, Function1 function10) {
    }

    private static final Comparable O00000000(int[] arr_v, Function1 function10) {
    }

    private static final Comparable O00000000(long[] arr_v, Function1 function10) {
    }

    private static final Comparable O00000000(short[] arr_v, Function1 function10) {
    }

    public static final IntRange O00000000(long[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$indices");
        return ArraysKt.Kkkkkkkkkkkkkkk(arr_v);
    }

    private static final short[] O00000000(short[] arr_v) {
    }

    private static final Float O000000000(byte[] arr_b, Function1 function10) {
        if(UByteArray.Xxxxxxxx(arr_b)) {
            return null;
        }
        float f = ((Number)function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, 0)))).floatValue();
        int v = ArraysKt.sometimesNaive(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, ((Number)function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, v1)))).floatValue());
                if(v1 == v) {
                    return f;
                }
            }
        }
        return f;
    }

    private static final Float O000000000(int[] arr_v, Function1 function10) {
    }

    private static final Float O000000000(long[] arr_v, Function1 function10) {
    }

    private static final Float O000000000(short[] arr_v, Function1 function10) {
    }

    public static void O000000000(long[] arr_v) {
    }

    public static final void O000000000(short[] arr_v) {
    }

    public static final int O0000000000(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$lastIndex");
        return ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
    }

    private static final Double O0000000000(byte[] arr_b, Function1 function10) {
    }

    private static final Double O0000000000(int[] arr_v, Function1 function10) {
        if(UIntArray.Kkkk(arr_v)) {
            return null;
        }
        double f = ((Number)function10.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)))).doubleValue();
        int v = ArraysKt.IIll(arr_v);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, ((Number)function10.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)))).doubleValue());
                if(v1 == v) {
                    return f;
                }
            }
        }
        return f;
    }

    private static final Double O0000000000(long[] arr_v, Function1 function10) {
    }

    private static final Double O0000000000(short[] arr_v, Function1 function10) {
    }

    private static final long[] O0000000000(long[] arr_v) {
    }

    private static final int OO0(int[] arr_v) {
    }

    private static final int OO00(int[] arr_v) {
    }

    private static final int OO000(int[] arr_v) {
    }

    private static final long OO000(long[] arr_v) {
    }

    private static final boolean OO0000(long[] arr_v) {
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
    }

    public static final ULong OO00000(long[] arr_v) {
    }

    public static final ULong OO000000(long[] arr_v) {
    }

    private static final int OO0000000(short[] arr_v) {
    }

    public static final ULong OO0000000(long[] arr_v) {
    }

    public static final ULong OO00000000(long[] arr_v) {
    }

    private static final boolean OO00000000(short[] arr_v) {
    }

    public static final UShort OO000000000(short[] arr_v) {
    }

    private static final boolean OO000000000(long[] arr_v) {
    }

    public static final IntRange Ooo(int[] arr_v) {
    }

    public static void Oooo(int[] arr_v) {
    }

    private static final int[] Ooooo(int[] arr_v) {
    }

    public static final String Oooooo(int[] arr_v) {
    }

    public static final String Ooooooo(int[] arr_v) {
    }

    public static final int Oooooooo(int[] arr_v) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    public static final int Ooooooooo(int[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$contentHashCode");
        return UArraysKt.Oooooooo(arr_v);
    }

    private static final int[] Oooooooooo(int[] arr_v) {
        return UIntArray.Kkk(arr_v);
    }

    private static final int[] Ooooooooooo(int[] arr_v) {
    }

    public static final UByte Q(byte[] arr_b) {
    }

    private static final int QQO(int[] arr_v) {
    }

    private static final UInt QQOO(int[] arr_v) {
    }

    private static final int QQOOO(int[] arr_v) {
    }

    public static final UInt QQOOOO(int[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$lastOrNull");
        return UIntArray.Kkkk(arr_v) ? null : UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, UIntArray.Kkkkkk(arr_v) - 1));
    }

    private static final int QQOOOOO(int[] arr_v) {
    }

    public static final UInt QQOOOOOO(int[] arr_v) {
    }

    private static final int QQOOOOOOO(int[] arr_v) {
        return UInt.Xq(ArraysKt.Illllllllllll(arr_v));
    }

    private static final int QQOOOOOOOO(int[] arr_v) {
    }

    private static final int QQOOOOOOOOO(int[] arr_v) {
    }

    private static final void R(byte[] arr_b) {
    }

    public static final List S(byte[] arr_b) {
    }

    public static final List Ss(int[] arr_v) {
    }

    public static final int[] Sss(int[] arr_v) {
    }

    public static final int[] Ssss(int[] arr_v) {
    }

    public static final List Sssss(int[] arr_v) {
    }

    public static final void Ssssss(int[] arr_v) {
    }

    public static final void Sssssss(int[] arr_v) {
    }

    private static final int[] Ssssssss(int[] arr_v) {
    }

    public static final List Sssssssss(int[] arr_v) {
    }

    private static final void Ssssssssss(int[] arr_v) {
    }

    public static final UInt Sssssssssss(int[] arr_v) {
    }

    private static final byte[] T(byte[] arr_b) {
    }

    public static final void U(byte[] arr_b) {
    }

    private static final int Uuuuuuuuuu(int[] arr_v) {
    }

    private static final boolean Uuuuuuuuuuu(int[] arr_v) {
    }

    public static final UInt Uuuuuuuuuuuu(int[] arr_v) {
    }

    public static final void V(byte[] arr_b) {
    }

    public static final List W(byte[] arr_b) {
    }

    public static final List Www(int[] arr_v, int v) {
    }

    public static final List Wwww(int[] arr_v, int v) {
    }

    public static final List Wwwww(int[] arr_v, int v) {
    }

    public static final List Wwwwww(int[] arr_v, int v) {
    }

    private static final int Wwwwwww(int[] arr_v, int v) {
        return ArraysKt.Wwwwwwwwwwwwwwww(arr_v, v);
    }

    private static final int Wwwwwwww(int[] arr_v, int v) {
    }

    public static final UInt Wwwwwwwww(int[] arr_v, int v) {
    }

    private static final UInt Wwwwwwwwww(int[] arr_v, int v) {
    }

    private static final List Wwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    private static final UByte Wwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    private static final UInt Wwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final ULong Wwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final UShort Wwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
        int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
        while(v1 >= 0) {
            v2 = ((UShort)function20.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UShort.Illllllllllllll(((short)v2)))).eox();
            --v1;
        }
        return UShort.Illllllllllllll(((short)v2));
    }

    private static final byte Wwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
        int v = ArraysKt.sometimesNaive(arr_b);
        if(v >= 0) {
            int v1 = v - 1;
            byte b = UByteArray.Kk(arr_b, v);
            while(v1 >= 0) {
                b = ((UByte)function20.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, v1)), UByte.Kkkkk(b))).eoi();
                --v1;
            }
            return b;
        }
        throw new UnsupportedOperationException("Empty array can\'t be reduced.");
    }

    private static final int Wwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
        int v = ArraysKt.IIll(arr_v);
        if(v >= 0) {
            int v1 = v - 1;
            int v2 = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
            while(v1 >= 0) {
                v2 = ((UInt)function20.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UInt.Xr(v2))).eoo();
                --v1;
            }
            return v2;
        }
        throw new UnsupportedOperationException("Empty array can\'t be reduced.");
    }

    private static final long Wwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$zip");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v1, "other");
        int v = Math.min(UIntArray.Kkkkkk(arr_v), UIntArray.Kkkkkk(arr_v1));
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v1, v1);
            arrayList0.add(TuplesKt.Kkk(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UInt.Xr(v2)));
        }
        return arrayList0;
    }

    private static final short Wwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
        int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
        if(v >= 0) {
            int v1 = v - 1;
            short v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
            while(v1 >= 0) {
                v2 = ((UShort)function20.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UShort.Illllllllllllll(v2))).eox();
                --v1;
            }
            return v2;
        }
        throw new UnsupportedOperationException("Empty array can\'t be reduced.");
    }

    private static final short[] Wwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    private static final UByte Wwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
        if(UByteArray.Xxxxxxxx(arr_b)) {
            return null;
        }
        int v = UByteArray.Kk(arr_b, 0);
        int v1 = ArraysKt.sometimesNaive(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((UByte)function20.invoke(UByte.Kkkkk(((byte)v)), UByte.Kkkkk(UByteArray.Kk(arr_b, v2)))).eoi();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return UByte.Kkkkk(((byte)v));
    }

    private static final UInt Wwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final ULong Wwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final UShort Wwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    private static final int[] Wwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private static final long[] Wwwwwwwwwwwwwwwww(long[] arr_v, int v) {
        long[] arr_v1 = Arrays.copyOf(arr_v, v);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOf(this, newSize)");
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
    }

    private static final byte Wwwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    private static final int Wwwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final long Wwwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
        if(!ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            long v = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
            int v1 = ArraysKt.Kkkkkkkkkkkk(arr_v);
            if(1 <= v1) {
                for(int v2 = 1; true; ++v2) {
                    v = ((ULong)function20.invoke(ULong.bs(v), ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v2)))).eos();
                    if(v2 == v1) {
                        return v;
                    }
                }
            }
            return v;
        }
        throw new UnsupportedOperationException("Empty array can\'t be reduced.");
    }

    public static final List Wwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$takeLast");
        if(v >= 0) {
            if(v == 0) {
                return CollectionsKt.emptyList();
            }
            int v1 = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
            if(v >= v1) {
                return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v));
            }
            if(v == 1) {
                return CollectionsKt.listOf(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1 - 1)));
            }
            ArrayList arrayList0 = new ArrayList(v);
            for(int v2 = v1 - v; v2 < v1; ++v2) {
                arrayList0.add(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v2)));
            }
            return arrayList0;
        }
        throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
    }

    public static final List Wwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    private static final short Wwwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    public static final List Wwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private static final byte[] Wwwwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    private static final int[] Wwwwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final long[] Wwwwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final short[] Wwwwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$drop");
        if(v >= 0) {
            return UArraysKt.Wwwwwwwwwwwwwwwww(arr_v, RangesKt.eA(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v) - v, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
    }

    private static final void Wwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$zip");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b1, "other");
        int v = Math.min(UByteArray.Xxxxxxxxxx(arr_b), UByteArray.Xxxxxxxxxx(arr_b1));
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = UByteArray.Kk(arr_b1, v1);
            arrayList0.add(TuplesKt.Kkk(UByte.Kkkkk(UByteArray.Kk(arr_b, v1)), UByte.Kkkkk(((byte)v2))));
        }
        return arrayList0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
        Collection collection0 = new ArrayList(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v));
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            Integer integer0 = v1;
            ++v1;
            collection0.add(function20.invoke(integer0, UShort.Illllllllllllll(arr_v[v])));
        }
        return (List)collection0;
    }

    public static final UShort Wwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
        Collection collection0 = new ArrayList();
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            Integer integer0 = v1;
            ++v1;
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function20.invoke(integer0, UByte.Kkkkk(arr_b[v]))));
        }
        return (List)collection0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
        Collection collection0 = new ArrayList();
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            Integer integer0 = v1;
            ++v1;
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function20.invoke(integer0, ULong.bs(arr_v[v]))));
        }
        return (List)collection0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    private static final UShort Wwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    private static final byte[] Wwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
    }

    private static final int[] Wwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function2 function20) {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use runningReduceIndexed instead.", replaceWith = @ReplaceWith(expression = "runningReduceIndexed(operation)", imports = {}))
    private static final List Wwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function3 function30) {
        if(UIntArray.Kkkk(arr_v)) {
            return CollectionsKt.emptyList();
        }
        IntRef ref$IntRef0 = new IntRef();
        ref$IntRef0.element = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        ArrayList arrayList0 = new ArrayList(UIntArray.Kkkkkk(arr_v));
        arrayList0.add(UInt.Xr(ref$IntRef0.element));
        int v = UIntArray.Kkkkkk(arr_v);
        for(int v1 = 1; v1 < v; ++v1) {
            ref$IntRef0.element = ((UInt)function30.invoke(Integer.valueOf(v1), UInt.Xr(ref$IntRef0.element), UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)))).eoo();
            arrayList0.add(UInt.Xr(ref$IntRef0.element));
        }
        return arrayList0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function3 function30) {
    }

    private static final ULong Wwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        if(arr_b == null) {
            arr_b = null;
        }
        if(arr_b1 == null) {
            arr_b1 = null;
        }
        return Arrays.equals(arr_b, arr_b1);
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function3 function30) {
        if(UIntArray.Kkkk(arr_v)) {
            return CollectionsKt.emptyList();
        }
        int v = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        ArrayList arrayList0 = new ArrayList(UIntArray.Kkkkkk(arr_v));
        arrayList0.add(UInt.Xr(v));
        int v1 = UIntArray.Kkkkkk(arr_v);
        for(int v2 = 1; v2 < v1; ++v2) {
            v = ((UInt)function30.invoke(Integer.valueOf(v2), UInt.Xr(v), UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v2)))).eoo();
            arrayList0.add(UInt.Xr(v));
        }
        return arrayList0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function3 function30) {
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$contentEquals");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b1, "other");
        return UArraysKt.Wwwwwwwwwwwwwwwwwwwwwww(arr_b, arr_b1);
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    private static final UByte Wwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function3 function30) {
    }

    private static final UInt Wwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function3 function30) {
        int v = ArraysKt.IIll(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
        while(v1 >= 0) {
            v2 = ((UInt)function30.invoke(Integer.valueOf(v1), UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UInt.Xr(v2))).eoo();
            --v1;
        }
        return UInt.Xr(v2);
    }

    private static final ULong Wwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function3 function30) {
        int v = ArraysKt.Kkkkkkkkkkkk(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        long v2 = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
        while(v1 >= 0) {
            v2 = ((ULong)function30.invoke(Integer.valueOf(v1), ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), ULong.bs(v2))).eos();
            --v1;
        }
        return ULong.bs(v2);
    }

    private static final UShort Wwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function3 function30) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1) {
    }

    private static final byte Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function3 function30) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function3 function30) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$zip");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v1, "other");
        int v = Math.min(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v), UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1));
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, v1);
            arrayList0.add(TuplesKt.Kkk(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UShort.Illllllllllllll(((short)v2))));
        }
        return arrayList0;
    }

    public static final UByte Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0) {
    }

    public static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$minWithOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        if(UIntArray.Kkkk(arr_v)) {
            return null;
        }
        int v = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        int v1 = ArraysKt.IIll(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v2);
                if(comparator0.compare(UInt.Xr(v), UInt.Xr(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return UInt.Xr(v);
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$minWithOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        if(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        long v = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        int v1 = ArraysKt.Kkkkkkkkkkkk(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v2);
                if(comparator0.compare(ULong.bs(v), ULong.bs(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return ULong.bs(v);
    }

    public static final UShort Wwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0) {
    }

    private static final short Wwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function3 function30) {
        int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
        if(v >= 0) {
            int v1 = v - 1;
            short v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
            while(v1 >= 0) {
                v2 = ((UShort)function30.invoke(Integer.valueOf(v1), UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)), UShort.Illllllllllllll(v2))).eox();
                --v1;
            }
            return v2;
        }
        throw new UnsupportedOperationException("Empty array can\'t be reduced.");
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1) {
    }

    private static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$plus");
        return UByteArray.Xxxxxxx(ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, b));
    }

    private static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v) {
    }

    private static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$plus");
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, arr_v1));
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b) {
        return ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, b);
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v) {
        return ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0, Function1 function10) {
        if(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        Object object0 = function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
        int v = ArraysKt.Kkkkkkkkkkkk(arr_v);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                if(comparator0.compare(object0, object1) > 0) {
                    object0 = object1;
                }
                if(v1 == v) {
                    return object0;
                }
            }
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0, Function1 function10) {
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        Object object0 = function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
        int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = function10.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                if(comparator0.compare(object0, object1) > 0) {
                    object0 = object1;
                }
                if(v1 == v) {
                    return object0;
                }
            }
        }
        return object0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function3 function30) {
    }

    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "minWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final UByte Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$minWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        return UArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, comparator0);
    }

    private static final UByte Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function3 function30) {
    }

    public static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0) {
    }

    private static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function3 function30) {
        if(UIntArray.Kkkk(arr_v)) {
            return null;
        }
        int v = UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        int v1 = ArraysKt.IIll(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((UInt)function30.invoke(Integer.valueOf(v2), UInt.Xr(v), UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v2)))).eoo();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return UInt.Xr(v);
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0) {
    }

    private static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function3 function30) {
    }

    public static final UShort Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0) {
    }

    private static final UShort Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function3 function30) {
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return null;
        }
        int v = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        int v1 = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((UShort)function30.invoke(Integer.valueOf(v2), UShort.Illllllllllllll(((short)v)), UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v2)))).eox();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return UShort.Illllllllllllll(((short)v));
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    private static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1) {
        if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
            return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(ArraysKt.copyOfRange(arr_v, v, v1));
        }
        if(v1 <= arr_v.length) {
            long[] arr_v1 = Arrays.copyOfRange(arr_v, v, v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
            return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
        }
        throw new IndexOutOfBoundsException("toIndex: " + v1 + ", size: " + arr_v.length);
    }

    private static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1) {
    }

    private static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$plus");
        return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, arr_v1));
    }

    private static final byte Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function3 function30) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function3 function30) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0, Function1 function10) {
        if(!UByteArray.Xxxxxxxx(arr_b)) {
            Object object0 = function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, 0)));
            int v = ArraysKt.sometimesNaive(arr_b);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = function10.invoke(UByte.Kkkkk(UByteArray.Kk(arr_b, v1)));
                    if(comparator0.compare(object0, object1) > 0) {
                        object0 = object1;
                    }
                    if(v1 == v) {
                        return object0;
                    }
                }
            }
            return object0;
        }
        throw new NoSuchElementException();
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0, Function1 function10) {
        if(!UIntArray.Kkkk(arr_v)) {
            Object object0 = function10.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
            int v = ArraysKt.IIll(arr_v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = function10.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                    if(comparator0.compare(object0, object1) > 0) {
                        object0 = object1;
                    }
                    if(v1 == v) {
                        return object0;
                    }
                }
            }
            return object0;
        }
        throw new NoSuchElementException();
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0, Function1 function10) {
        if(!ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            Object object0 = function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
            int v = ArraysKt.Kkkkkkkkkkkk(arr_v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                    if(comparator0.compare(object0, object1) > 0) {
                        object0 = object1;
                    }
                    if(v1 == v) {
                        return object0;
                    }
                }
            }
            return object0;
        }
        throw new NoSuchElementException();
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function10.invoke(ULong.bs(arr_v[v]))));
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function10.invoke(UShort.Illllllllllllll(arr_v[v]))));
        }
        return collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Iterable iterable0) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Iterable iterable0) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Iterable iterable0) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Iterable iterable0) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function3 function30) {
        if(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return CollectionsKt.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v) + 1);
        arrayList0.add(object0);
        IntRange intRange0 = ArraysKt.Kkkkkkkkkkkkkkkkkkk(arr_v);
        int v = intRange0.getFirst();
        int v1 = intRange0.getLast();
        if(v <= v1) {
            while(true) {
                object0 = function30.invoke(Integer.valueOf(v), object0, UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v)));
                arrayList0.add(object0);
                if(v == v1) {
                    return arrayList0;
                }
                ++v;
            }
        }
        return arrayList0;
    }

    public static final UByte Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0) {
    }

    public static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0) {
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0) {
    }

    public static final UShort Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0) {
    }

    private static final short Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function3 function30) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
    }

    private static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function2 function20) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function2 function20) {
        for(int v = ArraysKt.IIll(arr_v); v >= 0; --v) {
            object0 = function20.invoke(UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v)), object0);
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function3 function30) {
        for(int v = ArraysKt.IIll(arr_v); v >= 0; --v) {
            object0 = function30.invoke(Integer.valueOf(v), UInt.Xr(UIntArray.Wwwwwwwwwwwwwwwwwwwwwww(arr_v, v)), object0);
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function2 function20) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function2 function20) {
        for(int v = ArraysKt.Kkkkkkkkkkkkkkkk(arr_v); v >= 0; --v) {
            object0 = function20.invoke(UShort.Illllllllllllll(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v)), object0);
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function2 function20) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            Integer integer0 = v1;
            ++v1;
            collection0.add(function20.invoke(integer0, ULong.bs(arr_v[v])));
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)function10.invoke(UShort.Illllllllllllll(((short)v1)))).booleanValue()) {
                collection0.add(UShort.Illllllllllllll(((short)v1)));
            }
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function2 function20) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            Integer integer0 = v1;
            ++v1;
            collection0.add(function20.invoke(integer0, UShort.Illllllllllllll(arr_v[v])));
        }
        return collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Iterable iterable0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Iterable iterable0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Iterable iterable0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Iterable iterable0) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Map map0, Function1 function10) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Map map0, Function1 function10) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Map map0, Function1 function10) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Map map0, Function1 function10) {
    }

    public static final UByte Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0) {
    }

    public static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0) {
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0) {
    }

    public static final UShort Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Random random0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Random random0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Random random0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Random random0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0) {
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function2 function20) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object object0, Function3 function30) {
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            Integer integer0 = v1;
            ++v1;
            object0 = function30.invoke(integer0, object0, UByte.Kkkkk(arr_b[v]));
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function2 function20) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function2 function20) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Comparator comparator0, Function1 function10) {
        if(!ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            Object object0 = function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0)));
            int v = ArraysKt.Kkkkkkkkkkkk(arr_v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = function10.invoke(ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v1)));
                    if(comparator0.compare(object0, object1) < 0) {
                        object0 = object1;
                    }
                    if(v1 == v) {
                        return object0;
                    }
                }
            }
            return object0;
        }
        throw new NoSuchElementException();
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function2 function20) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Comparator comparator0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)function10.invoke(UShort.Illllllllllllll(((short)v1)))).booleanValue()) {
                collection0.add(UShort.Illllllllllllll(((short)v1)));
            }
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Map map0, Function1 function10) {
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            map0.put(UByte.Kkkkk(((byte)v1)), function10.invoke(UByte.Kkkkk(((byte)v1))));
        }
        return map0;
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Map map0, Function1 function10) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Map map0, Function1 function10) {
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            map0.put(ULong.bs(v1), function10.invoke(ULong.bs(v1)));
        }
        return map0;
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Map map0, Function1 function10) {
    }

    public static final UByte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Random random0) {
    }

    public static final UInt Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Random random0) {
    }

    public static final ULong Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Random random0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$randomOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(random0, "random");
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v) ? null : ULong.bs(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, random0.nextInt(ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v))));
    }

    public static final UShort Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Random random0) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sliceArray");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "indices");
        return ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwww(ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, collection0));
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$sliceArray");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "indices");
        return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, collection0));
    }

    private static final byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, Function1 function10) {
    }

    public static final byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Random random0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Random random0) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, Function1 function10) {
        return v < 0 || v > ArraysKt.Kkkkkkkkkkkk(arr_v) ? ((ULong)function10.invoke(Integer.valueOf(v))).eos() : ULongArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v);
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Random random0) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0, Function2 function20) {
    }

    private static final short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, Function1 function10) {
    }

    public static final short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Random random0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "$this$random");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(random0, "random");
        if(!UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)) {
            return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, random0.nextInt(UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = UByteArray.Xxxxxxxxxx(arr_b);
        }
        UArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, b, v, v1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
        }
        UArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v, v1, v2);
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, IntRange intRange0) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, IntRange intRange0) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, IntRange intRange0) {
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, IntRange intRange0) {
    }

    private static final byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, Function1 function10) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, Function1 function10) {
    }

    private static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, IntRange intRange0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, IntRange intRange0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, IntRange intRange0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, IntRange intRange0) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Map map0, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Map map0, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Map map0, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Map map0, Function1 function10, Function1 function11) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Function1 function10, Function1 function11) {
    }

    private static final short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UByte[] arr_uByte) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UInt[] arr_uInt) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UShort[] arr_uShort) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_uShort, "$this$sum");
        int v1 = 0;
        for(int v = 0; v < arr_uShort.length; ++v) {
            v1 = UInt.Xq(v1 + UInt.Xq(arr_uShort[v].eox() & 0xFFFF));
        }
        return v1;
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULong[] arr_uLong) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Iterable iterable0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object[] arr_object) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Object[] arr_object, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Iterable iterable0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object[] arr_object) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object[] arr_object, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Iterable iterable0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object[] arr_object) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, Object[] arr_object, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Iterable iterable0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object[] arr_object) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object[] arr_object, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1, Function2 function20) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, int v1, int v2, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
        }
        UArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, v, v1);
    }

    private static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1, int v2) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = UByteArray.Xxxxxxxxxx(arr_b);
        }
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, arr_b1, v, v1, v2);
        return arr_b1;
    }

    private static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int v, int v1, int v2) {
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, arr_v1, v, v1, v2);
        return arr_v1;
    }

    static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
    }

    private static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1, int v, int v1, int v2) {
    }

    static long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, long[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
    }

    private static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1, int v, int v1, int v2) {
    }

    static short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
        }
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, arr_v1, v, v1, v2);
        return arr_v1;
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UByte[] arr_uByte) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UInt[] arr_uInt) {
    }

    public static final long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ULong[] arr_uLong) {
    }

    public static final short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UShort[] arr_uShort) {
    }

    public static final byte[] X(byte[] arr_b) {
    }

    public static final byte[] Y(byte[] arr_b) {
    }

    public static final List Z(byte[] arr_b) {
    }

    private static final byte[] aa(byte[] arr_b) {
    }

    private static final byte[] ab(byte[] arr_b) {
    }

    public static final int ac(byte[] arr_b) {
    }

    public static final int ad(byte[] arr_b) {
        if(arr_b == null) {
            arr_b = null;
        }
        return Arrays.hashCode(arr_b);
    }

    public static final String ae(byte[] arr_b) {
    }

    public static final String af(byte[] arr_b) {
    }

    private static final byte[] ag(byte[] arr_b) {
    }

    public static void ah(byte[] arr_b) {
    }

    public static final IntRange ai(byte[] arr_b) {
    }

    public static void aj(byte[] arr_b) {
    }

    public static final int ak(byte[] arr_b) {
    }

    public static final void al(byte[] arr_b) {
    }

    private static final byte[] am(byte[] arr_b) {
    }

    public static final UByte[] an(byte[] arr_b) {
    }

    private static final byte[] ao(byte[] arr_b) {
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b1, "java.util.Arrays.copyOf(this, size)");
        return UByteArray.Xxxxxxx(arr_b1);
    }

    public static final Iterable ap(byte[] arr_b) {
    }

    private static final boolean aq(byte[] arr_b) {
        return ArraysKt.p(arr_b);
    }

    public static final UByte ar(byte[] arr_b) {
    }

    public static final UByte as(byte[] arr_b) {
    }

    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final UByte at(byte[] arr_b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$min");
        return UArraysKt.au(arr_b);
    }

    public static final UByte au(byte[] arr_b) {
    }

    private static final boolean av(byte[] arr_b) {
        return UByteArray.Xxxxxxxx(arr_b);
    }

    private static final int aw(byte[] arr_b) {
    }
}

