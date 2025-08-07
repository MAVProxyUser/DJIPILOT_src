package dji.sdksharedlib.hardware.abstractions.battery.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;

public interface M600DynamicDataCallback {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData arg1);

    void onFailure(Ccode arg1);
}

