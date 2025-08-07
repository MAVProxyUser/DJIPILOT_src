package dji.sdksharedlib.hardware.abstractions.flightcontroller.merge;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeGetSmartCaptureStatisticsData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeGetCommand;
import dji.sdksharedlib.hardware.extension.DJISDKMergeGet;
import java.util.List;

public class MergeGetSmartCaptureStatistics extends DJISDKMergeGet {
    private static MergeGetSmartCaptureStatistics lYp;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJISDKCacheCommonMergeCallback dJISDKCacheCommonMergeCallback0) {
    }

    public static MergeGetSmartCaptureStatistics getInstance() {
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKMergeGet
    public void gj(List list0) {
        DataEyeGetSmartCaptureStatisticsData dataEyeGetSmartCaptureStatisticsData0 = new DataEyeGetSmartCaptureStatisticsData();
        dataEyeGetSmartCaptureStatisticsData0.setCmdTyp(0).start(new DJIDataCallBack(dataEyeGetSmartCaptureStatisticsData0, ((DJISDKCacheCommonMergeGetCommand[])list0.toArray(new DJISDKCacheCommonMergeGetCommand[list0.size()]))) {
            final DataEyeGetSmartCaptureStatisticsData lYq;
            final DJISDKCacheCommonMergeGetCommand[] lYr;
            final MergeGetSmartCaptureStatistics lYs;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }
}

