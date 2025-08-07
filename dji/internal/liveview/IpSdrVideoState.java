package dji.internal.liveview;

import android.os.Looper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import java.util.List;

public class IpSdrVideoState extends SdrVideoState {
    private static final String TAG;

    public IpSdrVideoState(Looper looper0) {
    }

    @Override  // dji.internal.liveview.SdrVideoState
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.internal.liveview.IpSdrVideoState.1 implements DJIDataCallBack {
            final IpSdrVideoState jza;
            final InnerCallback val$callback;

            dji.internal.liveview.IpSdrVideoState.1(IpSdrVideoState ipSdrVideoState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(object0);
                }
            }
        }

    }

    @Override  // dji.internal.liveview.SdrVideoState
    protected String daH() {
    }

    private List fv(List list0) {
    }
}

