package dji.sdksharedlib.hardware.abstractions.battery.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetMultBatteryInfo;

public interface M600GroupDataCallback {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetMultBatteryInfo arg1);

    void onFailure(Ccode arg1);
}

