package kotlin;

public final class LazyKt.WhenMappings {
    public static final int[] fWt;

    static {
        LazyKt.WhenMappings.fWt = new int[LazyThreadSafetyMode.values().length];
        LazyKt.WhenMappings.fWt[LazyThreadSafetyMode.SYNCHRONIZED.ordinal()] = 1;
        LazyKt.WhenMappings.fWt[LazyThreadSafetyMode.PUBLICATION.ordinal()] = 2;
        LazyKt.WhenMappings.fWt[LazyThreadSafetyMode.NONE.ordinal()] = 3;
    }
}

