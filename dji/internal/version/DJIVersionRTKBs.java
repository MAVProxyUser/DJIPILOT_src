package dji.internal.version;

import android.content.Context;
import dji.common.flightcontroller.rtk.RTKConnectionStateWithBaseStationReferenceSource;
import dji.common.remotecontroller.MultiDeviceState;
import dji.internal.rtk.RTKConnectType;
import dji.internal.version.component.DJIVersionRtkBsComponent;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJIVersionRTKBs implements DJIParamAccessListener {
    private DJIVersionRtkBsComponent jOh;
    private RTKConnectType jOi;
    private MultiDeviceState jOj;
    private RTKConnectionStateWithBaseStationReferenceSource jOk;
    private DataCommonGetVersion jOl;
    private Runnable jOm;
    private PlatformType jyW;
    private Context mContext;

    private boolean aor() {
    }

    public void bPu() {
    }

    public void dhl() {
    }

    private boolean dhm() {
    }

    public String getVersion() {
    }

    public void init(Context context0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.internal.version.DJIVersionRTKBs.1 implements Runnable {
        final DJIVersionRTKBs jOn;

        dji.internal.version.DJIVersionRTKBs.1(DJIVersionRTKBs dJIVersionRTKBs0) {
        }

        @Override
        public void run() {
        }
    }

}

