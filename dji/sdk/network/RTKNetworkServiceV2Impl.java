package dji.sdk.network;

import android.content.Context;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.logics.CommonUtil;
import dji.internal.rtk.NetworkRTKParam;
import dji.internal.rtk.networkservice.RtkServiceManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

class RTKNetworkServiceV2Impl implements RTKNetworkService {
    protected static final String jKM;
    protected static final String jKN;
    DJISDKCacheKey lJA;
    protected static final String lJs;
    protected static final String lJt;
    protected static final String lJu;
    DJISDKCacheKey lJv;
    DJISDKCacheKey lJw;
    DJISDKCacheKey lJx;
    DJISDKCacheKey lJy;
    DJISDKCacheKey lJz;

    RTKNetworkServiceV2Impl() {
        this.lJv = new Builder().Bt("FlightController").TQ(0).Bu("RTK").TR(0).Bv("NetworkRtkDeviceBinding").dXB();
        this.lJw = new Builder().Bt("FlightController").TQ(0).Bu("RTK").TR(0).Bv("NetworkRtkRenewOrder").dXB();
        this.lJx = new Builder().Bt("RemoteController").TQ(0).Bv("NetworkRtkActivateA").dXB();
        this.lJy = new Builder().Bt("RemoteController").TQ(0).Bv("NetworkRtkActivateB").dXB();
        this.lJz = new Builder().Bt("AccessoryAggregation").TQ(0).Bu("RTKDongle").TR(0).Bv("NetworkRtkActivateA").dXB();
        this.lJA = new Builder().Bt("AccessoryAggregation").TQ(0).Bu("RTKDongle").TR(0).Bv("NetworkRtkActivateB").dXB();
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.network.RTKNetworkServiceV2Impl.2 implements DJIGetCallback {
            final RTKNetworkServiceV2Impl lJB;
            final CompletionCallback val$callback;
            final Context val$context;

            dji.sdk.network.RTKNetworkServiceV2Impl.2(RTKNetworkServiceV2Impl rTKNetworkServiceV2Impl0, Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.network.RTKNetworkServiceV2Impl.1 implements DJIGetCallback {
            final RTKNetworkServiceV2Impl lJB;
            final CompletionCallback val$callback;
            final Context val$context;

            dji.sdk.network.RTKNetworkServiceV2Impl.1(RTKNetworkServiceV2Impl rTKNetworkServiceV2Impl0, Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.network.RTKNetworkServiceV2Impl.3 implements DJIGetCallback {
            final RTKNetworkServiceV2Impl lJB;
            final CompletionCallback val$callback;

            dji.sdk.network.RTKNetworkServiceV2Impl.3(RTKNetworkServiceV2Impl rTKNetworkServiceV2Impl0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }


        class dji.sdk.network.RTKNetworkServiceV2Impl.4 implements DJIGetCallback {
            final RTKNetworkServiceV2Impl lJB;
            final CompletionCallback val$callback;

            dji.sdk.network.RTKNetworkServiceV2Impl.4(RTKNetworkServiceV2Impl rTKNetworkServiceV2Impl0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                NetworkRTKParam networkRTKParam0 = (NetworkRTKParam)dJISDKCacheParamValue0.getData();
                RtkServiceManager.getInstance().activateDJIPlanB(networkRTKParam0.getEncSn(), networkRTKParam0.getEncVersion(), networkRTKParam0.dfB(), this.val$callback);
            }
        }

    }

    private String dfP() {
        String s = (String)CacheHelper.AH("PreRTKUsedSerial_Number");
        if(!TextUtils.isEmpty(s) && !"0".equals(s)) {
            return s;
        }
        if(CommonUtil.isPM430Platform()) {
            return (String)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getRemoteControllerKey("RK3399SerialNumber"));
        }
        return CommonUtil.isWM247Platform() ? ((String)CacheHelper.AO("SerialNumber")) : ((String)CacheHelper.AT("SerialNumber"));
    }
}

