package kotlin.collections;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

class ArraysKt__ArraysKt extends ArraysKt__ArraysJVMKt {
    public static final String Kkkkkkkkkkk(Object[] arr_object) {
    }

    private static final boolean Kkkkkkkkkkkk(Object[] arr_object) {
        return arr_object != null ? arr_object.length == 0 : true;
    }

    public static final Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_pair, "$this$unzip");
        ArrayList arrayList0 = new ArrayList(arr_pair.length);
        ArrayList arrayList1 = new ArrayList(arr_pair.length);
        for(int v = 0; v < arr_pair.length; ++v) {
            Pair pair0 = arr_pair[v];
            arrayList0.add(pair0.getFirst());
            arrayList1.add(pair0.getSecond());
        }
        return TuplesKt.Kkk(arrayList0, arrayList1);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object[] arr_object1) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Function0 function00) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[][] arr2_object) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, StringBuilder stringBuilder0, List list0) {
    }
}

