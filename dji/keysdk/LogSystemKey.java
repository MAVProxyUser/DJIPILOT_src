package dji.keysdk;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class LogSystemKey extends DJIKey {
    @interface LogSystemParamKey {
    }

    public static final String CLOSE_FTP_PORT;
    public static final String EXPORT_PROGRESS;
    public static final String OPEN_FTP_PORT;
    public static final String PAUSE_FTP_TRANSPORT;
    public static final String PUSH_LOG_INFO_REQUEST;
    public static final String SET_LOG_EXPORT_SELECT;

    LogSystemKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static LogSystemKey create(String s) {
    }

    public static LogSystemKey create(String s, int v) {
    }

    private static LogSystemKey createWithCacheKey(DJISDKCacheKey dJISDKCacheKey0) {
    }
}

