package dji.sdksharedlib.keycatalog;

public class HandheldControllerKeys extends DJISDKCacheKeys {
    public static final String COMPONENT_KEY;
    public static final String FULL_SERIAL_NUMBER_HASH;
    public static final String HANDHELD_NAME;
    public static final String IS_MODE_BUTTON_BEING_PRESSED;
    public static final String IS_TRIGGER_BEING_PRESSED;
    public static final String LED_COMMAND;
    public static final String MODE_BUTTON;
    public static final String POWER_MODE;
    public static final String RECORD_AND_SHUTTER_BUTTONS;
    public static final String STICK;
    public static final String STICK_GIMBAL_CONTROL_ENABLED;
    public static final String STICK_HORIZONTAL_DIRECTION;
    public static final String STICK_VERTICAL_DIRECTION;
    public static final String TRIGGER_BUTTON;
    public static final String jGa;
    public static final String mlv;

    public HandheldControllerKeys(String s) {
        super(s);
    }

    @Override  // dji.sdksharedlib.keycatalog.DJISDKCacheKeys
    protected String dXt() {
        return "handHeld";
    }
}

