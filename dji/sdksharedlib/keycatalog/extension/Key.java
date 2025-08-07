package dji.sdksharedlib.keycatalog.extension;

import dji.sdksharedlib.hardware.abstractions.DJISDKCacheUpdateType;

public @interface Key {
    int accessType();

    int autoGetInterval();

    Class[] excludedAbstractions();

    int expirationDuration();

    Class[] includedAbstractions();

    int protectDuration();

    Class type();

    Class[] types();

    DJISDKCacheUpdateType updateType();
}

