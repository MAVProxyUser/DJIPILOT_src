package dji.common.flightcontroller;

import dji.common.error.DJIError;
import dji.midware.data.model.P3.DataFlycGetPushMassCenterCaliStatus.MassCenterCaliExitReason;

public final class GravityCenterState {
    public interface Callback {
        void onUpdate(GravityCenterState arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GravityCenterCalibrationState extends Enum {
        private static final GravityCenterCalibrationState[] $VALUES;
        public static final enum GravityCenterCalibrationState CALCULATING;
        public static final enum GravityCenterCalibrationState FAILED;
        public static final enum GravityCenterCalibrationState NONE;
        public static final enum GravityCenterCalibrationState SUCCESSFUL;
        public static final enum GravityCenterCalibrationState UNKNOWN;
        private int mValue;

        static {
        }

        private GravityCenterCalibrationState(String s, int v, int v1) {
        }

        public static GravityCenterCalibrationState find(int v) {
        }

        public static GravityCenterCalibrationState valueOf(String s) {
        }

        public static GravityCenterCalibrationState[] values() {
        }
    }

    private DJIError calibrationError;
    private GravityCenterCalibrationState calibrationState;

    public GravityCenterState(GravityCenterCalibrationState gravityCenterState$GravityCenterCalibrationState0) {
    }

    public GravityCenterState(GravityCenterCalibrationState gravityCenterState$GravityCenterCalibrationState0, MassCenterCaliExitReason dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason0) {
    }

    private DJIError convertToGravityCenterCalibrationError(MassCenterCaliExitReason dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public DJIError getCalibrationError() {
    }

    public GravityCenterCalibrationState getCalibrationState() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.flightcontroller.GravityCenterState.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason;

        static {
        }
    }

}

