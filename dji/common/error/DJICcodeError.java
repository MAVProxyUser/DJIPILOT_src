package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJICcodeError extends DJIError {
    private int errCode;

    public DJICcodeError(DJIError dJIError0, Ccode ccode0) {
    }

    private DJICcodeError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    @Override  // dji.common.error.DJIError
    public int getErrorCode() {
    }
}

