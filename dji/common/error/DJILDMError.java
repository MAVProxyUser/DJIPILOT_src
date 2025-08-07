package dji.common.error;

public class DJILDMError extends DJIError {
    public static final DJILDMError APP_NOT_FOUND;
    public static final DJILDMError AREA_CODE_RESTRICTED;
    public static final DJILDMError CLIENT_TIME_NOT_VALID;
    public static final DJILDMError LDM_LICENSE_NOT_VALID;
    public static final DJILDMError LDM_UNKNOWN_ERROR;
    public static final DJILDMError LICENSE_OUTDATED;
    public static final DJILDMError NETWORK_ACCESS_FAILED;
    public static final DJILDMError PRODUCT_NOT_CONNECTED;
    public static final DJILDMError SIGN_ERROR;

    static {
    }

    protected DJILDMError(String s) {
        super(s);
    }
}

