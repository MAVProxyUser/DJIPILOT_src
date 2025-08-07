package dji.common.error;

public class DJIInternalUpgradeError extends DJIUpgradeError {
    public static final DJIInternalUpgradeError AIRCRAFT_AND_RC_LOW_ELECTRICITY;
    public static final DJIInternalUpgradeError AIRCRAFT_LOW_ELECTRICITY;
    public static final DJIInternalUpgradeError AIRCRAFT_NEED_DIRECT_CONNECTED;
    public static final DJIInternalUpgradeError AIR_CONTROL_LINK_ERROR;
    public static final DJIInternalUpgradeError AIR_DATA_LINK_ERROR;
    public static final DJIInternalUpgradeError AIR_FIRMWARE_PACK_ERROR;
    public static final DJIInternalUpgradeError AIR_SDR_ERROR;
    public static final DJIInternalUpgradeError BATTERY_STATE_INVALID;
    public static final DJIInternalUpgradeError CANNOT_FETCH_DEVICE_VERSION;
    public static final DJIInternalUpgradeError CANNOT_FETCH_SERVER_VERSION;
    public static final DJIInternalUpgradeError CFG_FILE_ERROR;
    public static final DJIInternalUpgradeError CFG_NOT_DOWNLOADED_YET;
    public static final DJIInternalUpgradeError CFG_PARSE_FAILED;
    public static final DJIInternalUpgradeError CHECK_FAILED;
    public static final DJIInternalUpgradeError COMPONENT_NOT_FOUND;
    public static final DJIInternalUpgradeError COMPONENT_REMOVED;
    public static final DJIInternalUpgradeError CONSISTENT_UPGRADE_STATE_ERROR;
    public static final DJIInternalUpgradeError DOWNLOAD_FAILED;
    public static final DJIInternalUpgradeError ENTER_LOADER_FAILED;
    public static final DJIInternalUpgradeError EnterLoaderTimeout;
    public static final DJIInternalUpgradeError FAILED;
    public static final DJIInternalUpgradeError FETCH_DOWNLOAD_INFO_FAILED;
    public static final DJIInternalUpgradeError FIRMWARE_DATA_CHECK_FAILED;
    public static final DJIInternalUpgradeError FIRMWARE_DOWNLOADED;
    public static final DJIInternalUpgradeError FIRMWARE_DOWNLOAD_CANCELED;
    public static final DJIInternalUpgradeError FIRMWARE_ERROR;
    public static final DJIInternalUpgradeError FIRMWARE_NOT_DOWNLOADED;
    public static final DJIInternalUpgradeError FIRMWARE_NOT_MATCH;
    public static final DJIInternalUpgradeError FIRMWARE_PACK_EXTRACT_ERROR;
    public static final DJIInternalUpgradeError FIRMWARE_TRANSFER_FAILED;
    public static final DJIInternalUpgradeError FIRMWARE_TRANSFER_TIME_OUT;
    public static final DJIInternalUpgradeError GET_VERSION_ERROR;
    public static final DJIInternalUpgradeError GET_VERSION_PACK_SIZE_ERROR;
    public static final DJIInternalUpgradeError GLASS_FIMRWARE_PACK_ERROR;
    public static final DJIInternalUpgradeError GROUND_DISCON_GLASS_FIR_TIME;
    public static final DJIInternalUpgradeError GROUND_DISCON_GLASS_SEC_TIME;
    public static final DJIInternalUpgradeError GROUND_SDR_ERROR;
    public static final DJIInternalUpgradeError GROUND_TO_GLASS_ERROR;
    public static final DJIInternalUpgradeError INTERNAL_RC_LOW_ELECTRICITY;
    public static final DJIInternalUpgradeError INVALIDATE_ROLL_BACK;
    public static final DJIInternalUpgradeError INVALID_DOWNLOAD_INFO;
    public static final DJIInternalUpgradeError INVALID_PACK_RET_CODE;
    public static final DJIInternalUpgradeError INVALID_TOKEN;
    public static final DJIInternalUpgradeError INVALID_TRANSFER_STATE;
    public static final DJIInternalUpgradeError LAST_DOWNLOAD_NOT_END;
    public static final DJIInternalUpgradeError MOTOR_RUNNING;
    public static final DJIInternalUpgradeError MULTI_COMPONENTS_NO_COMPONENT;
    public static final DJIInternalUpgradeError MULTI_COMPONENT_CONFIG_FAILED;
    public static final DJIInternalUpgradeError NOT_FIND_CONFIG_FILE;
    public static final DJIInternalUpgradeError NO_CACHE_DEVICE_INFO_ERROR;
    public static final DJIInternalUpgradeError NO_NETWORK;
    public static final DJIInternalUpgradeError PROCESSER_START_FAILED;
    public static final DJIInternalUpgradeError PRODUCT_DISCONNECTED_WHEN_TRANSFERRING;
    public static final DJIInternalUpgradeError RC_LOW_ELECTRICITY;
    public static final DJIInternalUpgradeError RECEIVE_FIRMWARE_REQ_FAILED;
    public static final DJIInternalUpgradeError RECOGNISE_DEVICE_CONNECTION_ERROR;
    public static final DJIInternalUpgradeError ReceiveFirmwareReqTimeout;
    public static final DJIInternalUpgradeError SAME_VERSION;
    public static final DJIInternalUpgradeError SEND_PACK_TIMEOUT;
    public static final DJIInternalUpgradeError START_DATALINK_REVERSE_FAILED;
    public static final DJIInternalUpgradeError STOP_DATALINK_REVERSE_FAILED;
    public static final DJIInternalUpgradeError TIME_OUT;
    public static final DJIInternalUpgradeError TRANSFER_CANCELED;
    public static final DJIInternalUpgradeError TRANSFER_ERROR;
    public static final DJIInternalUpgradeError UNKNOWN_COMPONENT;
    public static final DJIInternalUpgradeError UNKNOWN_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_COMPONENT_NOT_RECOGNISED;
    public static final DJIInternalUpgradeError UPGRADE_NO_POWER;
    public static final DJIInternalUpgradeError UPGRADE_OVER_MEMORY;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_ACCESS_FILE_SYSTEM_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_CANNOT_CHECK;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_ENTER_UPGRADE_MODE_FAIL;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_EXTRACT_FIRMWARE_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_FIRMWARE_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_HARDWARE_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_LOAD_FIRMWARE_TO_MEMORY_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_REFRESH_FIRMWARE_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_REQ_RECEIVE_ERROR;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_TRANFER_ERROR_BY_FTP;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_TRANSFER_ERROR_BY_V1;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_VERSION_MATCH;
    public static final DJIInternalUpgradeError UPGRADE_SUB_MODULE_WRITE_FILE_ERROR;
    public static final DJIInternalUpgradeError USER_CANCEL;
    public static final DJIInternalUpgradeError VERIFY_FAILED;
    public static final DJIInternalUpgradeError VERSION_NOT_FETCHED_YET;

    static {
    }

    protected DJIInternalUpgradeError(String s) {
    }

    private DJIInternalUpgradeError(String s, int v) {
    }

    public static DJIInternalUpgradeError getDJIErrorByCode(int v) {
    }
}

