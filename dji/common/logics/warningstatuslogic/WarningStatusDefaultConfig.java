package dji.common.logics.warningstatuslogic;

class WarningStatusDefaultConfig {
    private static int ORDER_ATTI_STATE;
    private static int ORDER_ATTI_STATE_IN_LIMIT_SPACE;
    private static int ORDER_ATTI_STATE_IN_THE_AIR;
    private static int ORDER_ATTI_STATE_IN_THE_AIR_SINGLE_BATTERY;
    private static int ORDER_BACK_VISION_CALI;
    private static int ORDER_BAROMETER_DEAD;
    private static int ORDER_BATTERY_BROKEN;
    private static int ORDER_BATTERY_CONN_EXCEPTION;
    private static int ORDER_BATTERY_LOW_TEMP;
    private static int ORDER_BATTERY_OVER_CURRENT;
    private static int ORDER_BATTERY_OVER_TEMP;
    private static int ORDER_BATTERY_POWER_MANAGEMENT_EXCEPTION;
    private static int ORDER_BATTERY_SELF_RELEASE;
    private static int ORDER_CAMERA_ENCRYPT_ERROR;
    private static int ORDER_CANT_TAKEOFF;
    private static int ORDER_CANT_TAKEOFF_BATTERY_NOT_IN_POSITION;
    private static int ORDER_CANT_TAKEOFF_IMU_INITING;
    private static int ORDER_CANT_TAKEOFF_NOVICE;
    private static int ORDER_CANT_TAKEOFF_NO_ATTI_DATA;
    private static int ORDER_CHL_STATUS_POOR;
    private static int ORDER_COMPASS_DISTURB;
    private static int ORDER_COMPASS_ERROR;
    private static int ORDER_COMPASS_STATUS_NORMAL;
    private static int ORDER_DEVICE_LOCK;
    private static int ORDER_DISCONNECT;
    private static int ORDER_DOWN_VISION_CALI;
    private static int ORDER_ESC_ERROR;
    private static int ORDER_ESC_ERROR_SKY;
    private static int ORDER_FAILSAFE;
    private static int ORDER_FAILSAFE_GO_HOME;
    private static int ORDER_FIRMWARE_NOT_MATCHING;
    private static int ORDER_FRONT_VISION_CALI;
    private static int ORDER_GALE_WARNING;
    private static int ORDER_GIMBAL_END_POINT_OVERLOAD;
    private static int ORDER_GIMBAL_END_POINT_STUCK;
    private static int ORDER_GIMBAL_MOTOR_OVERLOAD;
    private static int ORDER_GIMBAL_REACHED_MECHANICAL_LIMIT;
    private static int ORDER_GIMBAL_ROTATION_ERROR;
    private static int ORDER_GIMBAL_STATUS_NORMAL;
    private static int ORDER_GIMBAL_STUCK;
    private static int ORDER_GIMBAL_VIBRATION;
    private static int ORDER_GO_HOME;
    private static int ORDER_GO_HOME_ALIGN;
    private static int ORDER_GO_HOME_ASCENDING;
    private static int ORDER_GO_HOME_CRUISE;
    private static int ORDER_GO_HOME_FAILED;
    private static int ORDER_GO_HOME_PREASCENDING;
    private static int ORDER_HD_ERROR;
    private static int ORDER_IMU_CALI;
    private static int ORDER_IMU_COMPASS_ERROR;
    private static int ORDER_IMU_ERROR;
    private static int ORDER_IMU_HEATING;
    private static int ORDER_IMU_INITIALIZING;
    private static int ORDER_IMU_STATUS_NORMAL;
    private static int ORDER_LOW_POWER;
    private static int ORDER_LOW_POWER_GO_HOME;
    private static int ORDER_LOW_RADIO_SIGNAL;
    private static int ORDER_LOW_RC_POWER;
    private static int ORDER_LOW_RC_SIGNAL;
    private static int ORDER_LOW_VOLTAGE;
    private static int ORDER_MC_DATA_ERROR;
    private static int ORDER_NEED_UPDATE;
    private static int ORDER_NFZ_FLYING;
    private static int ORDER_NON_GPS_NON_VISION;
    private static int ORDER_NON_GPS_NON_VISION_IN_LIMIT_SPACE;
    private static int ORDER_NON_GPS_NON_VISION_IN_THE_AIR;
    private static int ORDER_NON_GPS_NON_VISION_IN_THE_AIR_SINGLE_BATTERY;
    private static int ORDER_NORMAL;
    private static int ORDER_NORMAL_IN_LIMIT_SPACE;
    private static int ORDER_NORMAL_IN_THE_AIR;
    private static int ORDER_NORMAL_IN_THE_AIR_SINGLE_BATTERY;
    private static int ORDER_NORMAL_RTK;
    private static int ORDER_NORMAL_RTK_IN_THE_AIR;
    private static int ORDER_NOT_ENOUGH_FORCE;
    private static int ORDER_NO_VIDEO_SIGNAL;
    private static int ORDER_RADIO_SIGNAL_DISTURB;
    private static int ORDER_RC_CONNECT_ERROR;
    private static int ORDER_RC_MAGNETIC_DISTURB_LOW;
    private static int ORDER_RC_MAGNETIC_DISTURB_MEDIUM;
    private static int ORDER_RC_MAGNETIC_DISTURB_STRONG;
    private static int ORDER_RC_NORMAL;
    private static int ORDER_RC_SIGNAL_DISTURB;
    private static int ORDER_REMOTE_DISCONNECT;
    private static int ORDER_SENSOR_ERROR;
    private static int ORDER_SERIOUS_LOW_POWER;
    private static int ORDER_SERIOUS_LOW_POWER_LANDING;
    private static int ORDER_SERIOUS_LOW_VOLTAGE;
    private static int ORDER_SERIOUS_LOW_VOLTAGE_LANDING;
    private static int ORDER_SMART_LOW_POWER;
    private static int ORDER_SMART_LOW_POWER_LANDING;
    private static int ORDER_SPECIAL_UNLOCK;
    private static int ORDER_USB_MODE;
    private static int ORDER_VISION;
    private static int ORDER_VISION_3D_TOF_ERROR;
    private static int ORDER_VISION_ERROR;
    private static int ORDER_VISION_IN_LIMIT_SPACE;
    private static int ORDER_VISION_IN_THE_AIR;
    private static int ORDER_VISION_IN_THE_AIR_SINGLE_BATTERY;
    private static int ORDER_VISION_STATUS_NORMAL;
    private static int ORDER_VISION_TOF_ERROR;
    private static int ORDER_VISION_ULTRASONIC_ERROR;
    private static WarningStatusItem[] warningItems;

    static {
    }

    protected WarningStatusDefaultConfig() {
        this.initialize();
    }

    private void configureOrder() {
        WarningStatusDefaultConfig.ORDER_NORMAL = 0;
        WarningStatusDefaultConfig.ORDER_NORMAL_RTK = 1;
        WarningStatusDefaultConfig.ORDER_DISCONNECT = 2;
        WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_BATTERY_NOT_IN_POSITION = 3;
        WarningStatusDefaultConfig.ORDER_RC_CONNECT_ERROR = 4;
        WarningStatusDefaultConfig.ORDER_REMOTE_DISCONNECT = 5;
        WarningStatusDefaultConfig.ORDER_USB_MODE = 6;
        WarningStatusDefaultConfig.ORDER_HD_ERROR = 7;
        WarningStatusDefaultConfig.ORDER_MC_DATA_ERROR = 8;
        WarningStatusDefaultConfig.ORDER_IMU_CALI = 9;
        WarningStatusDefaultConfig.ORDER_COMPASS_ERROR = 10;
        WarningStatusDefaultConfig.ORDER_ESC_ERROR_SKY = 11;
        WarningStatusDefaultConfig.ORDER_ESC_ERROR = 12;
        WarningStatusDefaultConfig.ORDER_COMPASS_DISTURB = 13;
        WarningStatusDefaultConfig.ORDER_BAROMETER_DEAD = 14;
        WarningStatusDefaultConfig.ORDER_FRONT_VISION_CALI = 15;
        WarningStatusDefaultConfig.ORDER_DOWN_VISION_CALI = 16;
        WarningStatusDefaultConfig.ORDER_BACK_VISION_CALI = 17;
        WarningStatusDefaultConfig.ORDER_VISION_ERROR = 18;
        WarningStatusDefaultConfig.ORDER_VISION_3D_TOF_ERROR = 19;
        WarningStatusDefaultConfig.ORDER_VISION_ULTRASONIC_ERROR = 20;
        WarningStatusDefaultConfig.ORDER_VISION_TOF_ERROR = 21;
        WarningStatusDefaultConfig.ORDER_BATTERY_CONN_EXCEPTION = 22;
        WarningStatusDefaultConfig.ORDER_BATTERY_POWER_MANAGEMENT_EXCEPTION = 23;
        WarningStatusDefaultConfig.ORDER_BATTERY_BROKEN = 24;
        WarningStatusDefaultConfig.ORDER_BATTERY_OVER_CURRENT = 25;
        WarningStatusDefaultConfig.ORDER_BATTERY_OVER_TEMP = 26;
        WarningStatusDefaultConfig.ORDER_BATTERY_LOW_TEMP = 27;
        WarningStatusDefaultConfig.ORDER_BATTERY_SELF_RELEASE = 28;
        WarningStatusDefaultConfig.ORDER_IMU_INITIALIZING = 29;
        WarningStatusDefaultConfig.ORDER_SENSOR_ERROR = 30;
        WarningStatusDefaultConfig.ORDER_IMU_ERROR = 0x1F;
        WarningStatusDefaultConfig.ORDER_IMU_COMPASS_ERROR = 0x20;
        WarningStatusDefaultConfig.ORDER_IMU_HEATING = 33;
        WarningStatusDefaultConfig.ORDER_DEVICE_LOCK = 34;
        WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_NOVICE = 35;
        WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF = 36;
        WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_IMU_INITING = 37;
        WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_NO_ATTI_DATA = 38;
        WarningStatusDefaultConfig.ORDER_SERIOUS_LOW_VOLTAGE_LANDING = 39;
        WarningStatusDefaultConfig.ORDER_SERIOUS_LOW_VOLTAGE = 40;
        WarningStatusDefaultConfig.ORDER_SERIOUS_LOW_POWER_LANDING = 41;
        WarningStatusDefaultConfig.ORDER_SERIOUS_LOW_POWER = 42;
        WarningStatusDefaultConfig.ORDER_SMART_LOW_POWER_LANDING = 43;
        WarningStatusDefaultConfig.ORDER_SMART_LOW_POWER = 44;
        WarningStatusDefaultConfig.ORDER_LOW_VOLTAGE = 45;
        WarningStatusDefaultConfig.ORDER_NFZ_FLYING = 46;
        WarningStatusDefaultConfig.ORDER_SPECIAL_UNLOCK = 0x2F;
        WarningStatusDefaultConfig.ORDER_NOT_ENOUGH_FORCE = 0x30;
        WarningStatusDefaultConfig.ORDER_NEED_UPDATE = 49;
        WarningStatusDefaultConfig.ORDER_GO_HOME_FAILED = 50;
        WarningStatusDefaultConfig.ORDER_FIRMWARE_NOT_MATCHING = 51;
        WarningStatusDefaultConfig.ORDER_FAILSAFE_GO_HOME = 52;
        WarningStatusDefaultConfig.ORDER_FAILSAFE = 53;
        WarningStatusDefaultConfig.ORDER_LOW_POWER_GO_HOME = 54;
        WarningStatusDefaultConfig.ORDER_LOW_POWER = 55;
        WarningStatusDefaultConfig.ORDER_LOW_RC_POWER = 56;
        WarningStatusDefaultConfig.ORDER_RC_MAGNETIC_DISTURB_STRONG = 57;
        WarningStatusDefaultConfig.ORDER_RC_MAGNETIC_DISTURB_MEDIUM = 58;
        WarningStatusDefaultConfig.ORDER_LOW_RC_SIGNAL = 59;
        WarningStatusDefaultConfig.ORDER_RC_SIGNAL_DISTURB = 60;
        WarningStatusDefaultConfig.ORDER_LOW_RADIO_SIGNAL = 61;
        WarningStatusDefaultConfig.ORDER_RADIO_SIGNAL_DISTURB = 62;
        WarningStatusDefaultConfig.ORDER_RC_MAGNETIC_DISTURB_LOW = 0x3F;
        WarningStatusDefaultConfig.ORDER_GALE_WARNING = 0x40;
        WarningStatusDefaultConfig.ORDER_GIMBAL_STUCK = 65;
        WarningStatusDefaultConfig.ORDER_GIMBAL_END_POINT_STUCK = 66;
        WarningStatusDefaultConfig.ORDER_GIMBAL_END_POINT_OVERLOAD = 67;
        WarningStatusDefaultConfig.ORDER_GIMBAL_ROTATION_ERROR = 68;
        WarningStatusDefaultConfig.ORDER_GIMBAL_REACHED_MECHANICAL_LIMIT = 69;
        WarningStatusDefaultConfig.ORDER_GIMBAL_MOTOR_OVERLOAD = 70;
        WarningStatusDefaultConfig.ORDER_GIMBAL_VIBRATION = 71;
        WarningStatusDefaultConfig.ORDER_VISION_IN_LIMIT_SPACE = 72;
        WarningStatusDefaultConfig.ORDER_VISION_IN_THE_AIR_SINGLE_BATTERY = 73;
        WarningStatusDefaultConfig.ORDER_VISION_IN_THE_AIR = 74;
        WarningStatusDefaultConfig.ORDER_VISION = 75;
        WarningStatusDefaultConfig.ORDER_ATTI_STATE_IN_LIMIT_SPACE = 76;
        WarningStatusDefaultConfig.ORDER_ATTI_STATE_IN_THE_AIR_SINGLE_BATTERY = 77;
        WarningStatusDefaultConfig.ORDER_ATTI_STATE_IN_THE_AIR = 78;
        WarningStatusDefaultConfig.ORDER_ATTI_STATE = 0x4F;
        WarningStatusDefaultConfig.ORDER_CHL_STATUS_POOR = 80;
        WarningStatusDefaultConfig.ORDER_GO_HOME_CRUISE = 81;
        WarningStatusDefaultConfig.ORDER_GO_HOME_ASCENDING = 82;
        WarningStatusDefaultConfig.ORDER_GO_HOME_ALIGN = 83;
        WarningStatusDefaultConfig.ORDER_GO_HOME_PREASCENDING = 84;
        WarningStatusDefaultConfig.ORDER_GO_HOME = 85;
        WarningStatusDefaultConfig.ORDER_NON_GPS_NON_VISION_IN_LIMIT_SPACE = 86;
        WarningStatusDefaultConfig.ORDER_NON_GPS_NON_VISION_IN_THE_AIR_SINGLE_BATTERY = 87;
        WarningStatusDefaultConfig.ORDER_NON_GPS_NON_VISION_IN_THE_AIR = 88;
        WarningStatusDefaultConfig.ORDER_NON_GPS_NON_VISION = 89;
        WarningStatusDefaultConfig.ORDER_NORMAL_IN_LIMIT_SPACE = 90;
        WarningStatusDefaultConfig.ORDER_NORMAL_IN_THE_AIR_SINGLE_BATTERY = 91;
        WarningStatusDefaultConfig.ORDER_NORMAL_IN_THE_AIR = 92;
        WarningStatusDefaultConfig.ORDER_NORMAL_RTK_IN_THE_AIR = 93;
        WarningStatusDefaultConfig.ORDER_NO_VIDEO_SIGNAL = 94;
        WarningStatusDefaultConfig.ORDER_CAMERA_ENCRYPT_ERROR = 0x5F;
        WarningStatusDefaultConfig.ORDER_VISION_STATUS_NORMAL = 0x60;
        WarningStatusDefaultConfig.ORDER_GIMBAL_STATUS_NORMAL = 97;
        WarningStatusDefaultConfig.ORDER_IMU_STATUS_NORMAL = 98;
        WarningStatusDefaultConfig.ORDER_COMPASS_STATUS_NORMAL = 99;
        WarningStatusDefaultConfig.ORDER_RC_NORMAL = 100;
    }

    private void configureWarningItems() {
    }

    protected int getOrderAttiState() {
    }

    protected int getOrderAttiStateInLimitSpace() {
    }

    protected int getOrderAttiStateInTheAir() {
    }

    protected int getOrderAttiStateInTheAirSingleBattery() {
    }

    protected int getOrderBackVisionCali() {
    }

    protected int getOrderBarometerDead() {
    }

    protected int getOrderBatteryBroken() {
    }

    protected int getOrderBatteryConnException() {
        return WarningStatusDefaultConfig.ORDER_BATTERY_CONN_EXCEPTION;
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderBatteryLowTemp() {
    }

    protected int getOrderBatteryOverCurrent() {
    }

    protected int getOrderBatteryOverTemp() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderBatteryPowerManagementException() {
    }

    protected int getOrderBatterySelfRelease() {
    }

    protected int getOrderCameraEncryptError() {
    }

    protected int getOrderCantTakeoff() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderCantTakeoffBatteryNotInPosition() {
        return WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_BATTERY_NOT_IN_POSITION;
    }

    protected int getOrderCantTakeoffImuIniting() {
        return WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_IMU_INITING;
    }

    protected int getOrderCantTakeoffNoAttiData() {
    }

    protected int getOrderCantTakeoffNovice() {
        return WarningStatusDefaultConfig.ORDER_CANT_TAKEOFF_NOVICE;
    }

    protected int getOrderChlStatusPoor() {
    }

    protected int getOrderCompassDisturb() {
    }

    protected int getOrderCompassError() {
    }

    protected int getOrderCompassStatusNormal() {
    }

    protected int getOrderDeviceLock() {
    }

    protected int getOrderDisconnect() {
        return WarningStatusDefaultConfig.ORDER_DISCONNECT;
    }

    protected int getOrderDownVisionCali() {
    }

    protected int getOrderEscError() {
    }

    protected int getOrderEscErrorSky() {
    }

    protected int getOrderFailsafe() {
        return WarningStatusDefaultConfig.ORDER_FAILSAFE;
    }

    protected int getOrderFailsafeGoHome() {
    }

    protected int getOrderFirmwareNotMatching() {
    }

    protected int getOrderFrontVisionCali() {
    }

    protected int getOrderGaleWarning() {
    }

    protected int getOrderGimbalEndPointOverload() {
    }

    protected int getOrderGimbalEndPointStuck() {
    }

    protected int getOrderGimbalMotorOverload() {
    }

    protected int getOrderGimbalReachedMechanicalLimit() {
    }

    protected int getOrderGimbalRotationError() {
    }

    protected int getOrderGimbalStatusNormal() {
    }

    protected int getOrderGimbalStuck() {
    }

    protected int getOrderGimbalVibration() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderGoHome() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderGoHomeAlign() {
    }

    protected int getOrderGoHomeAscending() {
    }

    protected int getOrderGoHomeCruise() {
        return WarningStatusDefaultConfig.ORDER_GO_HOME_CRUISE;
    }

    protected int getOrderGoHomeFailed() {
    }

    protected int getOrderGoHomePreascending() {
    }

    protected int getOrderHdError() {
    }

    protected int getOrderImuCali() {
    }

    protected int getOrderImuCompassError() {
    }

    protected int getOrderImuError() {
    }

    protected int getOrderImuHeating() {
    }

    protected int getOrderImuInitializing() {
    }

    protected int getOrderImuStatusNormal() {
    }

    protected int getOrderLowPower() {
    }

    protected int getOrderLowPowerGoHome() {
    }

    protected int getOrderLowRadioSignal() {
    }

    protected int getOrderLowRcPower() {
        return WarningStatusDefaultConfig.ORDER_LOW_RC_POWER;
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderLowRcSignal() {
    }

    protected int getOrderLowVoltage() {
    }

    protected int getOrderMcDataError() {
    }

    protected int getOrderNeedUpdate() {
    }

    protected int getOrderNfzFlying() {
    }

    protected int getOrderNoVideoSignal() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderNonGPSNonVision() {
    }

    protected int getOrderNonGPSNonVisionInLimitSpace() {
    }

    protected int getOrderNonGPSNonVisionInTheAir() {
        return WarningStatusDefaultConfig.ORDER_NON_GPS_NON_VISION_IN_THE_AIR;
    }

    protected int getOrderNonGPSNonVisionInTheAirSingleBattery() {
    }

    protected int getOrderNormal() {
    }

    protected int getOrderNormalInLimitSpace() {
    }

    protected int getOrderNormalInTheAir() {
    }

    protected int getOrderNormalInTheAirSingleBattery() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderNormalRTK() {
    }

    protected int getOrderNormalRTKInTheAir() {
        return WarningStatusDefaultConfig.ORDER_NORMAL_RTK_IN_THE_AIR;
    }

    protected int getOrderNotEnoughForce() {
    }

    protected int getOrderRCStatusNormal() {
        return WarningStatusDefaultConfig.ORDER_RC_NORMAL;
    }

    protected int getOrderRadioSignalDisturb() {
        return WarningStatusDefaultConfig.ORDER_RADIO_SIGNAL_DISTURB;
    }

    protected int getOrderRcConnectError() {
    }

    protected int getOrderRcMagneticDisturbLow() {
    }

    protected int getOrderRcMagneticDisturbMedium() {
    }

    protected int getOrderRcMagneticDisturbStrong() {
        return WarningStatusDefaultConfig.ORDER_RC_MAGNETIC_DISTURB_STRONG;
    }

    protected int getOrderRcSignalDisturb() {
    }

    protected int getOrderRemoteDisconnect() {
        return WarningStatusDefaultConfig.ORDER_REMOTE_DISCONNECT;
    }

    protected int getOrderSensorError() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderSeriousLowPower() {
    }

    protected int getOrderSeriousLowPowerLanding() {
    }

    protected int getOrderSeriousLowVoltage() {
        return WarningStatusDefaultConfig.ORDER_SERIOUS_LOW_VOLTAGE;
    }

    protected int getOrderSeriousLowVoltageLanding() {
        return WarningStatusDefaultConfig.ORDER_SERIOUS_LOW_VOLTAGE_LANDING;
    }

    protected int getOrderSmartLowPower() {
    }

    protected int getOrderSmartLowPowerLanding() {
        return WarningStatusDefaultConfig.ORDER_SMART_LOW_POWER_LANDING;
    }

    protected int getOrderSpecialUnlock() {
    }

    protected int getOrderUsbMode() {
    }

    protected int getOrderVision() {
    }

    protected int getOrderVision3dTofError() {
    }

    protected int getOrderVisionError() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderVisionInLimitSpace() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderVisionInTheAir() {
        return WarningStatusDefaultConfig.ORDER_VISION_IN_THE_AIR;
    }

    protected int getOrderVisionInTheAirSingleBattery() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected int getOrderVisionStatusNormal() {
    }

    protected int getOrderVisionTofError() {
    }

    protected int getOrderVisionUltrasonicError() {
        return WarningStatusDefaultConfig.ORDER_VISION_ULTRASONIC_ERROR;
    }

    private String getString(int v) {
    }

    protected WarningStatusItem getWarningItemWithOrder(int v) {
        return WarningStatusDefaultConfig.warningItems[v];
    }

    private void initialize() {
    }
}

