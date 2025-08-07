package dji.common.error;

public class DJIDataUpgradeError extends DJIError {
    public static final DJIDataUpgradeError CANNOT_UPGRADE_DATA_IN_CURRENT_STATE;
    public static final DJIDataUpgradeError CAN_NOT_UPGRADE_WITH_MOTOR_UP;
    public static final DJIDataUpgradeError COMMON_ERROR;
    public static final DJIDataUpgradeError DOWNLOAD_DATABASE_FIRST_BEFORE_UPGRADE;
    public static final DJIDataUpgradeError DOWNLOAD_DATABASE_UP_TO_DATE;
    public static final DJIDataUpgradeError IS_DOWNLOADING;
    public static final DJIDataUpgradeError NO_ERROR;

    static {
    }

    protected DJIDataUpgradeError(String s) {
    }

    private DJIDataUpgradeError(String s, int v) {
    }

    public static DJIError getDJIErrorByCode(int v) {
    }
}

