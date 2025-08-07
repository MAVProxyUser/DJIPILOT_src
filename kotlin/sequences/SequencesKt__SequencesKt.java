package kotlin.sequences;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

public class SequencesKt__SequencesKt extends SequencesKt__SequencesJVMKt {
    public static final Sequence Kkkkkkkkkkkkkkkkkkkkkkkkkk(Function0 function00) {
    }

    public static final Sequence O00(Object[] arr_object) {
    }

    private static final Sequence Www(Function0 function00) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$constrainOnce");
        return (sequence0 instanceof ConstrainedOnceSequence) ? ((ConstrainedOnceSequence)sequence0) : new ConstrainedOnceSequence(sequence0);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$unzip");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: sequence0) {
            arrayList0.add(((Pair)object0).getFirst());
            arrayList1.add(((Pair)object0).getSecond());
        }
        return TuplesKt.Kkk(arrayList0, arrayList1);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    private static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "seedFunction");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "nextFunction");
        return new GeneratorSequence(function00, function10);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function0 function00) {
    }

    private static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Random random0) {
    }

    public static final Sequence etj() {
        return EmptySequence.nAU;
    }
}

