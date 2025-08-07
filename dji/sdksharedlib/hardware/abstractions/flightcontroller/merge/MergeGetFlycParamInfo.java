package dji.sdksharedlib.hardware.abstractions.flightcontroller.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class MergeGetFlycParamInfo extends DJISDKMergeGet {
    class FcCallBack implements DJIDataCallBack {
        private FcCommand[] lYj;
        final MergeGetFlycParamInfo lYk;

        public FcCallBack(FcCommand[] arr_mergeGetFlycParamInfo$FcCommand) {
            this.lYj = arr_mergeGetFlycParamInfo$FcCommand;
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

    public static class FcCommand {
        public String lOu;
        public ParamInfoCallBack lYl;

        public FcCommand(String s, ParamInfoCallBack paramInfoCallBack0) {
        }
    }

    private static MergeGetFlycParamInfo lYi;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ParamInfoCallBack paramInfoCallBack0) {
        this.fq(new FcCommand(s, paramInfoCallBack0));
    }

    public static MergeGetFlycParamInfo getInstance() {
        MergeGetFlycParamInfo mergeGetFlycParamInfo0;
        Class class0 = MergeGetFlycParamInfo.class;
        synchronized(class0) {
            if(MergeGetFlycParamInfo.lYi == null) {
                MergeGetFlycParamInfo.lYi = new MergeGetFlycParamInfo();
            }
            mergeGetFlycParamInfo0 = MergeGetFlycParamInfo.lYi;
        }
        return mergeGetFlycParamInfo0;
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {
    }
}

