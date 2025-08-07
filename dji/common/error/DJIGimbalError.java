package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIGimbalError extends DJIError {
    public static final DJIGimbalError CANNOT_SET_PARAMETERS_IN_THIS_STATE;
    public static final DJIGimbalError RESULT_FAILED;

    static {
        DJIGimbalError.RESULT_FAILED = new DJIGimbalError("Failed");
        DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE = new DJIGimbalError("Cannot set the parameters in this state");
    }

    private DJIGimbalError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJIGimbalError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
            dji.common.error.DJIGimbalError.1.$SwitchMap$dji$midware$data$config$P3$Ccode = new int[Ccode.values().length];
            try {
                dji.common.error.DJIGimbalError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.TIMEOUT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

