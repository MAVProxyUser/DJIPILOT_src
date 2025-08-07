package dji.midware.data.config.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Ccode extends Enum {
    public static final enum Ccode BATTERY_NOT_READY;
    public static final enum Ccode CAMERA_CRITICAL_ERR;
    public static final enum Ccode CfgInvalid;
    public static final enum Ccode CfgNotExisted;
    public static final enum Ccode CfgVersionNotMatch;
    public static final enum Ccode DEVICE_LOW_POWER;
    public static final enum Ccode FIRM_MATCH_WRONG;
    public static final enum Ccode FLASH_C_WRONG;
    public static final enum Ccode FLASH_FLUSHING;
    public static final enum Ccode FLASH_W_WRONG;
    public static final enum Ccode FM_CRC_WRONG;
    public static final enum Ccode FM_LENGTH_WRONG;
    public static final enum Ccode FM_NONSEQUENCE;
    public static final enum Ccode GET_PARAM_FAILED;
    public static final enum Ccode INVALID_CMD;
    public static final enum Ccode INVALID_PARAM;
    public static final enum Ccode NOCONNECT;
    public static final enum Ccode NOGPS;
    public static final enum Ccode NORECEIVE_PUSHDATA;
    public static final enum Ccode NOT_SUPPORT_CURRENT_STATE;
    public static final enum Ccode NoPower;
    public static final enum Ccode OK;
    public static final enum Ccode OUT_OF_MEMORY;
    public static final enum Ccode PARAM_NOT_AVAILABLE;
    public static final enum Ccode RC_DATA_ERROR;
    public static final enum Ccode RC_NOT_DATA;
    public static final enum Ccode ResendMsg;
    public static final enum Ccode SDCARD_ERR;
    public static final enum Ccode SDCARD_FULL;
    public static final enum Ccode SDCARD_NOT_INSERTED;
    public static final enum Ccode SELECT_INVALID;
    public static final enum Ccode SELECT_NOMEM;
    public static final enum Ccode SELECT_OVERSIZE;
    public static final enum Ccode SENSOR_ERR;
    public static final enum Ccode SET_PARAM_FAILED;
    public static final enum Ccode SUCCEED;
    public static final enum Ccode SuccessAndWait;
    public static final enum Ccode TIMEOUT;
    public static final enum Ccode TIMEOUT_REMOTE;
    public static final enum Ccode TIME_NOT_SYNC;
    public static final enum Ccode UNDEFINED;
    public static final enum Ccode UPDATE_MOTOR_WORKING;
    public static final enum Ccode UPDATE_NOCONNECT_CAMERA;
    public static final enum Ccode UPDATE_WAIT_FINISH;
    public static final enum Ccode UPDATE_WRONG;
    public static final enum Ccode UPGRADE_SUCCESS_WAIT_STATUS;
    public static final enum Ccode USER_CANCEL;
    public static final enum Ccode WrongFwSize;
    private int data;
    private static final Ccode[] kcT;
    private int value;

    static {
    }

    private Ccode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static Ccode find(int v) {
    }

    public int relValue() {
    }

    public void relValue(int v) {
    }

    public int value() {
    }

    public static Ccode valueOf(String s) {
        return (Ccode)Enum.valueOf(Ccode.class, s);
    }

    public static Ccode[] values() {
    }
}

