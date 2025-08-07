package dji.keysdk;

import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class BatteryKey extends DJIKey {
    @interface BatteryAggregationParamKey {
    }

    @interface BatteryParamKey {
    }

    public static final String AGGREGATION_STATE;
    public static final String BATTERY_EMBED_OK;
    public static final String BATTERY_LEDS_ENABLED;
    public static final String BATTERY_TYPE;
    public static final String CELL_VOLTAGES;
    public static final String CELL_VOLTAGE_LEVEL;
    public static final String CHARGE_REMAINING;
    public static final String CHARGE_REMAINING_IN_PERCENT;
    public static final String CONNECTION_STATE;
    public static final String CURRENT;
    public static final String DESIGN_CAPACITY;
    public static final String FIRMWARE_VERSION;
    public static final String FULL_CHARGE_CAPACITY;
    public static final String HIGHEST_TEMPERATURE;
    public static final String HISTORICAL_WARNING_RECORDS;
    public static final String IS_ANY_BATTERY_DISCONNECTED;
    public static final String IS_BATTERY_SELF_HEATING;
    public static final String IS_BEING_CHARGED;
    public static final String IS_BIG_BATTERY;
    public static final String IS_CELL_DAMAGED;
    public static final String IS_FIRMWARE_DIFFERENCE_DETECTED;
    public static final String IS_IN_SINGLE_BATTERY_MODE;
    public static final String IS_LOW_CELL_VOLTAGE_DETECTED;
    public static final String IS_SMART_BATTERY;
    public static final String IS_VOLTAGE_DIFFERENCE_DETECTED;
    public static final String LATEST_WARNING_RECORD;
    public static final String LEVEL_1_CELL_VOLTAGE_BEHAVIOR;
    public static final String LEVEL_1_CELL_VOLTAGE_THRESHOLD;
    public static final String LEVEL_2_CELL_VOLTAGE_BEHAVIOR;
    public static final String LEVEL_2_CELL_VOLTAGE_THRESHOLD;
    public static final String LIFETIME_REMAINING;
    public static final String MANUFACTURE_DATE;
    public static final String NUMBER_OF_CELLS;
    public static final String NUMBER_OF_CONNECTED_BATTERIES;
    public static final String NUMBER_OF_DISCHARGES;
    public static final String OVERVIEWS;
    public static final String PAIRING_STATE;
    public static final String PAIR_BATTERIES;
    public static final String SELF_DISCHARGE_IN_DAYS;
    public static final String SELF_HEATING_STATE;
    public static final String SERIAL_NUMBER;
    public static final String TEMPERATURE;
    public static final String VOLTAGE;

    private BatteryKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static BatteryKey create(String s) {
    }

    public static BatteryKey create(String s, int v) {
        return BatteryKey.createWithCacheKey(KeyHelper.get("Battery", v, s));
    }

    public static BatteryKey createBatteryAggregationKey(String s) {
    }

    private static BatteryKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

