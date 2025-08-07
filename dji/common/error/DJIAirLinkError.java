package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIAirLinkError extends DJIError {
    public static final DJIAirLinkError IMAGE_TRANSMITTER_CANNOT_SET_PARAMETERS_IN_THIS_STATE;
    public static final DJIAirLinkError IMAGE_TRANSMITTER_INVALID_PARAMETER;

    static {
    }

    private DJIAirLinkError(String s) {
        super(s);
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJIAirLinkError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
            dji.common.error.DJIAirLinkError.1.$SwitchMap$dji$midware$data$config$P3$Ccode = new int[Ccode.values().length];
            try {
                dji.common.error.DJIAirLinkError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.TIMEOUT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

