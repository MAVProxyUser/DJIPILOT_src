package dji.sdk.utmiss;

import dji.common.error.DJIError;

public class DJIUTMISSError extends DJIError {
    public static final DJIUTMISSError AREA_NOT_SUPPORTED;
    public static final DJIUTMISSError CACHE_FAILED;
    public static final DJIUTMISSError EMPTY_DB;
    public static final DJIUTMISSError EMPTY_NET_PROVIDER;
    public static final DJIUTMISSError INVALID_DB;
    public static final DJIUTMISSError ORDER_OF_FUNC;
    public static final DJIUTMISSError UNSUBSCRIBE_DATA;
    public static final DJIUTMISSError UPLOAD_FAILED;
    public static final DJIUTMISSError UTMISS_HAD_STARTED;

    static {
        DJIUTMISSError.ORDER_OF_FUNC = new DJIUTMISSError("You need to call start first!", -1);
        DJIUTMISSError.INVALID_DB = new DJIUTMISSError("Db create failed!", -2);
        DJIUTMISSError.CACHE_FAILED = new DJIUTMISSError("Db insert failed!", -3);
        DJIUTMISSError.EMPTY_DB = new DJIUTMISSError("Db is empty!", -4);
        DJIUTMISSError.UPLOAD_FAILED = new DJIUTMISSError("Upload failed!", -5);
        DJIUTMISSError.UNSUBSCRIBE_DATA = new DJIUTMISSError("Unsubscribe Data can\'t decoded!", -6);
        DJIUTMISSError.EMPTY_NET_PROVIDER = new DJIUTMISSError("Empty network handler, please contact MSDK developer!", -7);
        DJIUTMISSError.AREA_NOT_SUPPORTED = new DJIUTMISSError("Area is not supported!", 0xFFFFFF10);
        DJIUTMISSError.UTMISS_HAD_STARTED = new DJIUTMISSError("UTMISS had started!", 0xFFFFFF0F);
    }

    protected DJIUTMISSError(String s) {
    }

    protected DJIUTMISSError(String s, int v) {
        super(s, v);
    }

    public static DJIError getDJIError(int v) {
        if(v != 0xFFFFFF10) {
            switch(v) {
                case -7: {
                    return DJIUTMISSError.EMPTY_NET_PROVIDER;
                }
                case -6: {
                    return DJIUTMISSError.UNSUBSCRIBE_DATA;
                }
                case -5: {
                    return DJIUTMISSError.UPLOAD_FAILED;
                }
                case -4: {
                    return DJIUTMISSError.EMPTY_DB;
                }
                case -3: {
                    return DJIUTMISSError.CACHE_FAILED;
                }
                case -2: {
                    return DJIUTMISSError.INVALID_DB;
                }
                case -1: {
                    return DJIUTMISSError.ORDER_OF_FUNC;
                }
                case 0: {
                    return null;
                }
                default: {
                    return DJIUTMISSError.COMMON_UNDEFINED;
                }
            }
            return null;
        }
        return DJIUTMISSError.AREA_NOT_SUPPORTED;
    }
}

