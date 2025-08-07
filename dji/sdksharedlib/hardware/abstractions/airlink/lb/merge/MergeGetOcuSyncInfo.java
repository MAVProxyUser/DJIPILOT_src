package dji.sdksharedlib.hardware.abstractions.airlink.lb.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class MergeGetOcuSyncInfo extends DJISDKMergeGet {
    class OcuSyncCallbackContainerClass implements DJIDataCallBack {
        private OcuSyncConfigCommand[] lOs;
        final MergeGetOcuSyncInfo lOt;

        public OcuSyncCallbackContainerClass(MergeGetOcuSyncInfo mergeGetOcuSyncInfo0, OcuSyncConfigCommand[] arr_mergeGetOcuSyncInfo$OcuSyncConfigCommand) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

    public static class OcuSyncConfigCommand {
        public String lOu;
        public DJISDKCacheCommonMergeCallback lOv;

        public OcuSyncConfigCommand(String s, DJISDKCacheCommonMergeCallback dJISDKCacheCommonMergeCallback0) {
            this.lOu = s;
            this.lOv = dJISDKCacheCommonMergeCallback0;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJISDKCacheCommonMergeCallback dJISDKCacheCommonMergeCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {
    }
}

