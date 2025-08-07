package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIGimbalBehaviorError extends DJIError {
    public static final DJIGimbalBehaviorError UPPER_GIMBAL_NOT_SUPPORT;
    private static final int UPPER_GIMBAL_NOT_SUPPORT_ERROR_CODE;

    static {
    }

    protected DJIGimbalBehaviorError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
        return ccode0.relValue() == 0xE0 ? DJIGimbalBehaviorError.UPPER_GIMBAL_NOT_SUPPORT : DJIError.getDJIError(ccode0);
    }
}

