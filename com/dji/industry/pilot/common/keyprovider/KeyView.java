package com.dji.industry.pilot.common.keyprovider;

import dji.keysdk.DJIKey;

public interface KeyView {
    void transformValue(DJIKey arg1, Object arg2);

    void updateWidget(DJIKey arg1, Object arg2);
}

