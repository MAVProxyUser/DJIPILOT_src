package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public class ComparisonsKt__ComparisonsKt {
    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
        return new ComparisonsKt__ComparisonsKt.compareBy.2(function10);
    }

    public static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0) {
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Function1[] arr_function1) {
        return ComparisonsKt__ComparisonsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, object1, arr_function1);
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Function1 function10) {
        return new ComparisonsKt__ComparisonsKt.thenBy.1(comparator0, function10);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable comparable0, Comparable comparable1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Function1[] arr_function1) {
        for(int v = 0; v < arr_function1.length; ++v) {
            Function1 function10 = arr_function1[v];
            int v1 = ComparisonsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Comparable)function10.invoke(object0)), ((Comparable)function10.invoke(object1)));
            if(v1 != 0) {
                return v1;
            }
        }
        return 0;
    }

    public static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Comparator comparator1) {
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Comparator comparator1, Function1 function10) {
        return new ComparisonsKt__ComparisonsKt.thenByDescending.2(comparator0, comparator1, function10);
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Function1 function10) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Comparator comparator0, Function1 function10) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Function1[] arr_function1) {
    }

    public static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Comparator comparator1) {
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Comparator comparator1, Function1 function10) {
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Function1 function10) {
    }

    private static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Function2 function20) {
    }

    public static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1[] arr_function1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_function1, "selectors");
        if(arr_function1.length > 0) {
            return new ComparisonsKt__ComparisonsKt.compareBy.1(arr_function1);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static final Comparator epH() {
        return ComparisonsKt.nullsFirst(ComparisonsKt.naturalOrder());
    }

    private static final Comparator epI() {
        return ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
    }

    public static final Comparator naturalOrder() {
    }

    public static final Comparator nullsFirst(Comparator comparator0) {
    }

    public static final Comparator nullsLast(Comparator comparator0) {
    }

    public static final Comparator reverseOrder() {
    }
}

