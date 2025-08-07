package dji.sdksharedlib.hardware.abstractions.airlink.lb.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushConfig;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class MergeGetOsdConfig extends DJISDKMergeGet {
    public interface MergeGetCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushConfig arg1);

        void onFailure(Ccode arg1);
    }

    private DataOsdGetPushConfig lOw;

    static DataOsdGetPushConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MergeGetOsdConfig mergeGetOsdConfig0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MergeGetCallback mergeGetOsdConfig$MergeGetCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig.1 implements DJIDataCallBack {
            final MergeGetOsdConfig lOx;
            final List val$list;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig.1(List list0) {
                MergeGetOsdConfig.this = mergeGetOsdConfig0;
                this.val$list = list0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                for(Object object0: this.val$list) {
                    ((MergeGetCallback)object0).onFailure(ccode0);
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                for(Object object1: this.val$list) {
                    ((MergeGetCallback)object1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MergeGetOsdConfig.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MergeGetOsdConfig.this));
                }
            }
        }

    }
}

