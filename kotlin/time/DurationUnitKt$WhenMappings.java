package kotlin.time;

import java.util.concurrent.TimeUnit;

public final class DurationUnitKt.WhenMappings {
    public static final int[] fWt;

    static {
        DurationUnitKt.WhenMappings.fWt = new int[TimeUnit.values().length];
        DurationUnitKt.WhenMappings.fWt[TimeUnit.NANOSECONDS.ordinal()] = 1;
        DurationUnitKt.WhenMappings.fWt[TimeUnit.MICROSECONDS.ordinal()] = 2;
        DurationUnitKt.WhenMappings.fWt[TimeUnit.MILLISECONDS.ordinal()] = 3;
        DurationUnitKt.WhenMappings.fWt[TimeUnit.SECONDS.ordinal()] = 4;
        DurationUnitKt.WhenMappings.fWt[TimeUnit.MINUTES.ordinal()] = 5;
        DurationUnitKt.WhenMappings.fWt[TimeUnit.HOURS.ordinal()] = 6;
        DurationUnitKt.WhenMappings.fWt[TimeUnit.DAYS.ordinal()] = 7;
    }
}

