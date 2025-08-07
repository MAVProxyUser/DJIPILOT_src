package kotlin.collections;

public final class AbstractIterator.WhenMappings {
    public static final int[] fWt;

    static {
        AbstractIterator.WhenMappings.fWt = new int[State.values().length];
        AbstractIterator.WhenMappings.fWt[State.nxm.ordinal()] = 1;
        AbstractIterator.WhenMappings.fWt[State.nxk.ordinal()] = 2;
    }
}

