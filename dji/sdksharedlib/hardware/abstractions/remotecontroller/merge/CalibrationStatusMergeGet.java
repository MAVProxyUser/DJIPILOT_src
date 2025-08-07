package dji.sdksharedlib.hardware.abstractions.remotecontroller.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeGetCommand;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class CalibrationStatusMergeGet extends DJISDKMergeGet {
    class CalibrationStatusMergeGetContainClass implements DJIDataCallBack {
        private DJISDKCacheCommonMergeGetCommand[] mep;
        final CalibrationStatusMergeGet meq;

        public CalibrationStatusMergeGetContainClass(DJISDKCacheCommonMergeGetCommand[] arr_dJISDKCacheCommonMergeGetCommand) {
            this.mep = arr_dJISDKCacheCommonMergeGetCommand;
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJISDKCacheCommonMergeCallback dJISDKCacheCommonMergeCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {
    }
}

