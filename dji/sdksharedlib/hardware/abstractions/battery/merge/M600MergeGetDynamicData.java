package dji.sdksharedlib.hardware.abstractions.battery.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class M600MergeGetDynamicData extends DJISDKMergeGet {
    protected DataSmartBatteryGetPushDynamicData lPT;
    private int lRf;

    public M600MergeGetDynamicData(int v) {
        this.lPT = null;
        this.lRf = 0;
        this.lRf = v;
        this.lPT = new DataSmartBatteryGetPushDynamicData();
        if(v == 0x7FFFFFFF) {
            this.lPT.setIndex(0).setRequestPush(false);
            return;
        }
        this.lPT.setIndex(v + 1).setRequestPush(false);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M600DynamicDataCallback m600DynamicDataCallback0) {
        this.fq(m600DynamicDataCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {

        class dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetDynamicData.1 implements DJIDataCallBack {
            final M600MergeGetDynamicData lRg;
            final List val$list;

            dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetDynamicData.1(M600MergeGetDynamicData m600MergeGetDynamicData0, List list0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                for(Object object1: this.val$list) {
                    ((M600DynamicDataCallback)object1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lRg.lPT);
                }
            }
        }

    }
}

