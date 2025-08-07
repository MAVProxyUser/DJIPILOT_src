package dji.sdksharedlib.hardware.abstractions.flightcontroller.merge;

import dji.common.error.DJIError;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeGetCommand;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class MergeGetNewFlyParamInfo extends DJISDKMergeGet {
    class NewFlyParamInfoMergeGetContainClass implements InnerCallback {
        private DJISDKCacheCommonMergeGetCommand[] lYn;
        final MergeGetNewFlyParamInfo lYo;

        public NewFlyParamInfoMergeGetContainClass(MergeGetNewFlyParamInfo mergeGetNewFlyParamInfo0, DJISDKCacheCommonMergeGetCommand[] arr_dJISDKCacheCommonMergeGetCommand) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {
        }
    }

    private static MergeGetNewFlyParamInfo lYm;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJISDKCacheCommonMergeCallback dJISDKCacheCommonMergeCallback0) {
    }

    public static MergeGetNewFlyParamInfo getInstance() {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {
    }
}

