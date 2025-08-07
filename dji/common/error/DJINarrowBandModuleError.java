package dji.common.error;

import dji.midware.data.config.P3.Ccode;

public class DJINarrowBandModuleError extends DJIError {
    public static final DJINarrowBandModuleError NARROW_BAND_AUTHENTICATE_ERROR;
    public static final DJINarrowBandModuleError NARROW_BAND_EXCHANGED_DECLINED;
    public static final DJINarrowBandModuleError NARROW_BAND_INSERTED;
    public static final DJINarrowBandModuleError NARROW_BAND_MASTER_ID_NOT_FOUND;
    public static final DJINarrowBandModuleError NARROW_BAND_SLAVE_CHARACTER_OCCUPIED;

    static {
    }

    private DJINarrowBandModuleError(String s) {
    }

    @Override  // dji.common.error.DJIError
    public static DJIError getDJIError(Ccode ccode0) {
    }

    class dji.common.error.DJINarrowBandModuleError.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

