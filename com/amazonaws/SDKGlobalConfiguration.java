package com.amazonaws;

import java.util.concurrent.atomic.AtomicInteger;

public class SDKGlobalConfiguration {
    public static final String ACCESS_KEY_ENV_VAR;
    public static final String ACCESS_KEY_SYSTEM_PROPERTY;
    public static final String ALTERNATE_ACCESS_KEY_ENV_VAR;
    public static final String ALTERNATE_SECRET_KEY_ENV_VAR;
    public static final String AWS_SESSION_TOKEN_ENV_VAR;
    public static final String DEFAULT_METRICS_SYSTEM_PROPERTY;
    public static final String DEFAULT_S3_STREAM_BUFFER_SIZE;
    public static final String DISABLE_CERT_CHECKING_SYSTEM_PROPERTY;
    public static final String DISABLE_REMOTE_REGIONS_FILE_SYSTEM_PROPERTY;
    public static final String EC2_METADATA_SERVICE_OVERRIDE_SYSTEM_PROPERTY;
    private static final AtomicInteger GLOBAL_TIME_OFFSET;
    public static final String PROFILING_SYSTEM_PROPERTY;
    public static final String REGIONS_FILE_OVERRIDE_SYSTEM_PROPERTY;
    public static final String SECRET_KEY_ENV_VAR;
    public static final String SECRET_KEY_SYSTEM_PROPERTY;

    static {
        SDKGlobalConfiguration.GLOBAL_TIME_OFFSET = new AtomicInteger(0);
    }

    public static int getGlobalTimeOffset() {
    }

    public static void setGlobalTimeOffset(int v) {
    }
}

