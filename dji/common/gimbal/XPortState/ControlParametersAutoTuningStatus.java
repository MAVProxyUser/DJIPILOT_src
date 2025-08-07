package dji.common.gimbal.XPortState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ControlParametersAutoTuningStatus extends Enum {
    private static final ControlParametersAutoTuningStatus[] $VALUES;
    public static final enum ControlParametersAutoTuningStatus ERROR;
    public static final enum ControlParametersAutoTuningStatus FINISHED;
    public static final enum ControlParametersAutoTuningStatus IN_PROCESS;
    public static final enum ControlParametersAutoTuningStatus UNKNOWN;
    private final int data;

    static {
    }

    private ControlParametersAutoTuningStatus(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static ControlParametersAutoTuningStatus find(int v) {
        ControlParametersAutoTuningStatus controlParametersAutoTuningStatus0 = ControlParametersAutoTuningStatus.UNKNOWN;
        ControlParametersAutoTuningStatus[] arr_controlParametersAutoTuningStatus = ControlParametersAutoTuningStatus.values();
        for(int v1 = 0; v1 < arr_controlParametersAutoTuningStatus.length; ++v1) {
            ControlParametersAutoTuningStatus controlParametersAutoTuningStatus1 = arr_controlParametersAutoTuningStatus[v1];
            if(controlParametersAutoTuningStatus1._equals(v)) {
                return controlParametersAutoTuningStatus1;
            }
        }
        return controlParametersAutoTuningStatus0;
    }

    public int value() {
        return this.data;
    }

    public static ControlParametersAutoTuningStatus valueOf(String s) {
    }

    public static ControlParametersAutoTuningStatus[] values() {
    }
}

