package dji.ui.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FunctionType extends Enum {
    public static final enum FunctionType INDEX_AFC;
    public static final enum FunctionType INDEX_ANTI_FLICKER;
    public static final enum FunctionType INDEX_CAMERA_PHOTO_STREAM;
    public static final enum FunctionType INDEX_CAMERA_PHOTO_STREAM_WM247;
    public static final enum FunctionType INDEX_CAMERA_PROFILE;
    public static final enum FunctionType INDEX_CAMERA_RESET;
    public static final enum FunctionType INDEX_CAMERA_THERMAL_PROTECT;
    public static final enum FunctionType INDEX_CAMERA_VIDEO_STREAM;
    public static final enum FunctionType INDEX_CREATE_FOLDER;
    public static final enum FunctionType INDEX_DEFOG;
    public static final enum FunctionType INDEX_DEWARPING;
    public static final enum FunctionType INDEX_EXTERNAL_PARAMETER;
    public static final enum FunctionType INDEX_FFC_MODE;
    public static final enum FunctionType INDEX_FILE_INDEX;
    public static final enum FunctionType INDEX_FILTER_LIST;
    public static final enum FunctionType INDEX_FORMAT_ROM;
    public static final enum FunctionType INDEX_FORMAT_SDCARD;
    public static final enum FunctionType INDEX_FORMAT_SDCARD1;
    public static final enum FunctionType INDEX_FORMAT_SDCARD2;
    public static final enum FunctionType INDEX_GAIN_MODE;
    public static final enum FunctionType INDEX_GRID_LIST;
    public static final enum FunctionType INDEX_HISTOGRAM;
    public static final enum FunctionType INDEX_IMAGE_FORMAT;
    public static final enum FunctionType INDEX_IMAGE_RATIO;
    public static final enum FunctionType INDEX_IR_CUT;
    public static final enum FunctionType INDEX_ISO_THERM_LIST;
    public static final enum FunctionType INDEX_ISO_THERM_UNITS;
    public static final enum FunctionType INDEX_ISO_THERM_UNITS_XT2;
    public static final enum FunctionType INDEX_LASER_SERVICE_MODE;
    public static final enum FunctionType INDEX_LOCK_GIMBAL;
    public static final enum FunctionType INDEX_MECHANICAL_SHUTTER;
    public static final enum FunctionType INDEX_MF_DEMARCATE;
    public static final enum FunctionType INDEX_MSX_OFFSET;
    public static final enum FunctionType INDEX_ONE_KEY_LOG_SWITCH;
    public static final enum FunctionType INDEX_ONE_KEY_STATE;
    public static final enum FunctionType INDEX_PALETTE_LIST;
    public static final enum FunctionType INDEX_PHOTO_MODE;
    public static final enum FunctionType INDEX_PIP_MODE;
    public static final enum FunctionType INDEX_ROI_LIST;
    public static final enum FunctionType INDEX_SCENE_LIST;
    public static final enum FunctionType INDEX_SCENE_SETTING;
    public static final enum FunctionType INDEX_SMART_LED;
    public static final enum FunctionType INDEX_SMART_LED_AUTO;
    public static final enum FunctionType INDEX_STORAGE_LOCATION;
    public static final enum FunctionType INDEX_STYLE_LIST;
    public static final enum FunctionType INDEX_TEMP_ALERT;
    public static final enum FunctionType INDEX_TRIGGER_FFC;
    public static final enum FunctionType INDEX_UNKNOW;
    public static final enum FunctionType INDEX_VIDEO_CAPTION;
    public static final enum FunctionType INDEX_VIDEO_ENCODE_FORMAT;
    public static final enum FunctionType INDEX_VIDEO_FORMAT;
    public static final enum FunctionType INDEX_VIDEO_SIZE;
    public static final enum FunctionType INDEX_VIDEO_STANDARD;
    public static final enum FunctionType INDEX_WATER_MARK;
    public static final enum FunctionType INDEX_WATER_MARK_CUSTOM;
    public static final enum FunctionType INDEX_WHITE_BALANCE;
    private static final FunctionType[] mLh;
    public final int value;

    static {
    }

    private FunctionType(String s, int v, int v1) {
    }

    public static FunctionType getType(String s) {
    }

    public int value() {
    }

    public static FunctionType valueOf(String s) {
    }

    public static FunctionType[] values() {
        return (FunctionType[])FunctionType.mLh.clone();
    }
}

