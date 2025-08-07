package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIHMSError extends DJIError {
    public static final DJIError DO_NOT_HAVE_PERMISSION;
    public static final DJIError GET_PATH_FAIL;
    public static final DJIError PARAM_INVALID;

    static {
    }

    protected DJIHMSError(String s) {
    }

    protected DJIHMSError(String s, int v) {
        super(s, v);
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJIHMSError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
            dji.common.error.DJIHMSError.1.$SwitchMap$dji$midware$data$config$P3$Ccode = new int[Ccode.values().length];
            try {
                dji.common.error.DJIHMSError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.UPDATE_NOCONNECT_CAMERA.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIHMSError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.UNDEFINED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.error.DJIHMSError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.FLASH_FLUSHING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

