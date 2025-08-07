package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class PayloadKey extends DJIKey {
    @interface PayloadParamKey {
    }

    public static final String CONFIGURE_WIDGET_VALUE;
    public static final String CONFIG_INTERFACE_PAYLOAD_WIDGETS;
    public static final String CONNECTION;
    public static final String FIRMWARE_VERSION;
    public static final String GET_DATA_FROM_PAYLOAD;
    public static final String GET_INPUT_TEXT_PARAM;
    public static final String GET_UPSTREAM_BANDWIDTH;
    public static final String GET_WIDGET;
    public static final String HINT_MESSAGE;
    public static final String IS_ACCESSORY_CONNECT;
    public static final String IS_MA_VIDEO_CHANNEL_SUPPORTED;
    public static final String MAIN_INTERFACE_PAYLOAD_WIDGETS;
    public static final String PAYLOAD_DEVICE_TYPE;
    public static final String PAYLOAD_MODEL;
    public static final String PAYLOAD_PRODUCT_NAME;
    public static final String PAYLOAD_WIDGETS_LIST_INFO;
    public static final String SEND_DATA_TO_PAYLOAD;
    public static final String SERIAL_NUMBER;

    private PayloadKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static PayloadKey create(String s) {
        return PayloadKey.create(s, 0);
    }

    public static PayloadKey create(String s, int v) {
    }

    private static PayloadKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
        return new PayloadKey(dJISDKCacheKey0);
    }
}

