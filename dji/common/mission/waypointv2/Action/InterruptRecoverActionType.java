package dji.common.mission.waypointv2.Action;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class InterruptRecoverActionType extends Enum {
    private static final InterruptRecoverActionType[] $VALUES;
    public static final enum InterruptRecoverActionType GoBackToCurrentProjectionPoint;
    public static final enum InterruptRecoverActionType GoBackToNextNextPoint;
    public static final enum InterruptRecoverActionType GoBackToNextNextProjectionPoint;
    public static final enum InterruptRecoverActionType GoBackToNextPoint;
    public static final enum InterruptRecoverActionType GoBackToNextProjectionPoint;
    public static final enum InterruptRecoverActionType GoBackToRecordPoint;
    public static final enum InterruptRecoverActionType Unknown;
    private int value;

    static {
    }

    private InterruptRecoverActionType(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static InterruptRecoverActionType find(int v) {
        InterruptRecoverActionType interruptRecoverActionType0 = InterruptRecoverActionType.GoBackToRecordPoint;
        for(int v1 = 0; v1 < InterruptRecoverActionType.values().length; ++v1) {
            if(InterruptRecoverActionType.values()[v1]._equals(v)) {
                return InterruptRecoverActionType.values()[v1];
            }
        }
        return interruptRecoverActionType0;
    }

    public int value() {
    }

    public static InterruptRecoverActionType valueOf(String s) {
        return (InterruptRecoverActionType)Enum.valueOf(InterruptRecoverActionType.class, s);
    }

    public static InterruptRecoverActionType[] values() {
    }
}

