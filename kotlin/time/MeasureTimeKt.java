package kotlin.time;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class MeasureTimeKt {
    public static final TimedValue Kkkkkkkkkkkkkkkkkkkkkk(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "block");
        TimeMark timeMark0 = Monotonic.nDM.etO();
        return new TimedValue(function00.invoke(), timeMark0.etQ(), null);
    }

    public static final double Kkkkkkkkkkkkkkkkkkkkkkk(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "block");
        TimeMark timeMark0 = Monotonic.nDM.etO();
        function00.invoke();
        return timeMark0.etQ();
    }

    public static final TimedValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSource timeSource0, Function0 function00) {
    }

    public static final double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSource timeSource0, Function0 function00) {
    }
}

