package dji.sdksharedlib.hardware.abstractions.battery.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetMultBatteryInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class M600MergeGetGroupData extends DJISDKMergeGet {
    protected DataSmartBatteryGetMultBatteryInfo lRh;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M600GroupDataCallback m600GroupDataCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {

        class dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetGroupData.1 implements DJIDataCallBack {
            final M600MergeGetGroupData lRi;
            final List val$list;

            dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetGroupData.1(M600MergeGetGroupData m600MergeGetGroupData0, List list0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

