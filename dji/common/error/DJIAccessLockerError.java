package dji.common.error;

public class DJIAccessLockerError extends DJIError {
    public static final DJIAccessLockerError ALREADY_UNLOCKED;
    public static final DJIAccessLockerError FIRMWARE_READ_ERROR;
    public static final DJIAccessLockerError FIRMWARE_WRITE_ERROR;
    public static final DJIAccessLockerError INVALID_STATE;
    public static final DJIAccessLockerError NOT_SET_UP_ERROR;
    public static final DJIAccessLockerError SECURITY_CODE_FORMAT_INVALID;
    public static final DJIAccessLockerError SECURITY_CODE_INCORRECT;
    public static final DJIAccessLockerError SECURITY_CODE_INCORRECT_FIVE_TIMES;
    public static final DJIAccessLockerError SECURITY_CODE_INCORRECT_TWENTY_TIMES;
    public static final DJIAccessLockerError USERNAME_NOT_EXIST;

    static {
    }

    protected DJIAccessLockerError(String s) {
    }

    public static DJIError getDJIError(int v) {
    }
}

