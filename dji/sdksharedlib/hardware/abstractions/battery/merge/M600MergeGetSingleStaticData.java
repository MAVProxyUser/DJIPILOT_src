package dji.sdksharedlib.hardware.abstractions.battery.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class M600MergeGetSingleStaticData extends DJISDKMergeGet {
    protected DataSmartBatteryGetStaticData lPU;
    private int lRf;

    public M600MergeGetSingleStaticData(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M600SingleStaticDataCallback m600SingleStaticDataCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {

        class dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetSingleStaticData.1 implements DJIDataCallBack {
            final M600MergeGetSingleStaticData lRj;
            final List val$list;

            dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetSingleStaticData.1(M600MergeGetSingleStaticData m600MergeGetSingleStaticData0, List list0) {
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

