package dji.sdksharedlib.hardware.abstractions.flightcontroller.merge;

import dji.common.error.DJIError;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeSetCommand;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class MergeSetFlyParamInfo extends DJISDKMergeGet {
    class NewFlyParamInfoMergeSetContainClass implements InnerCallback {
        private DJISDKCacheCommonMergeSetCommand[] lYt;
        final MergeSetFlyParamInfo lYu;

        public NewFlyParamInfoMergeSetContainClass(MergeSetFlyParamInfo mergeSetFlyParamInfo0, DJISDKCacheCommonMergeSetCommand[] arr_dJISDKCacheCommonMergeSetCommand) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {
            if(object0 != null) {
                DJISDKCacheCommonMergeSetCommand[] arr_dJISDKCacheCommonMergeSetCommand = this.lYt;
                for(int v = 0; v < arr_dJISDKCacheCommonMergeSetCommand.length; ++v) {
                    DJISDKCacheCommonMergeSetCommand dJISDKCacheCommonMergeSetCommand0 = arr_dJISDKCacheCommonMergeSetCommand[v];
                    if(dJISDKCacheCommonMergeSetCommand0.lOv != null) {
                        dJISDKCacheCommonMergeSetCommand0.lOv.onSuccess(null);
                    }
                }
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Number number0, DJISDKCacheCommonMergeCallback dJISDKCacheCommonMergeCallback0) {
        this.fq(new DJISDKCacheCommonMergeSetCommand(s, number0, dJISDKCacheCommonMergeCallback0));
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {
    }
}

