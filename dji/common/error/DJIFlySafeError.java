package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJIFlySafeError extends DJIError {
    public static final DJIFlySafeError ACCOUNT_NOT_LOGGED_IN_OR_NOT_AUTHORIZED;
    public static final DJIFlySafeError COULD_NOT_CONNECT_TO_INTERNET_FOR_PULLING_DATA;
    public static final DJIFlySafeError COULD_NOT_ENABLE_OR_DISABLE_GEO_SYSTEM_WHILE_AIRCRAFT_IS_IN_THE_SKY;
    public static final DJIFlySafeError COULD_NOT_FIND_UNLOCKED_RECORD_IN_THE_SERVER;
    public static final DJIFlySafeError FLIGHT_CONTROLLER_SERIAL_NUMBER_IS_NOT_READY;
    public static final DJIFlySafeError INVALID_SIMULATED_LOCATION;
    public static final DJIFlySafeError NOT_LOGGED_IN;
    public static final DJIFlySafeError NO_DATA_IN_DATABASE;
    public static final DJIFlySafeError UNLOCKED_RECORD_NOT_FIND_ON_AIRCRAFT;
    public static final DJIFlySafeError USER_MISMATCH;

    static {
    }

    private DJIFlySafeError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJIFlySafeError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
            dji.common.error.DJIFlySafeError.1.$SwitchMap$dji$midware$data$config$P3$Ccode = new int[Ccode.values().length];
            try {
                dji.common.error.DJIFlySafeError.1.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.TIMEOUT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

