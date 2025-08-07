package dji.sdksharedlib.hardware.abstractions.airlink.lb;

import dji.common.error.DJIAirLinkError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.data.model.P3.DataSingleSetMainCameraBandwidthPercent;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DoubleCameraSupportUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class Lightbridge2M210Abstraction extends Lightbridge2Phantom4PAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(f >= 0.0f && f <= 1.0f) {
            int v = Math.round(f * 10.0f);
            new DataSingleSetMainCameraBandwidthPercent().PO(v).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, v) {
                final int lOe;
                final Lightbridge2M210Abstraction lOg;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_PARAM_ILLEGAL);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void dej() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOnboardGetPushMixInfo dataOnboardGetPushMixInfo0) {
        if(dataOnboardGetPushMixInfo0 != null && (dataOnboardGetPushMixInfo0.isGetted())) {
            int v = dataOnboardGetPushMixInfo0.getMainCameraPercentRelativeToWholeCameraBandwidth();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)v) / 10.0f), this.AY("BandwidthAllocationForLeftCamera"));
            DoubleCameraSupportUtil.Sk(v);
        }
    }
}

