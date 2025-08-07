package dji.sdk.network;

import android.content.Context;
import com.google.gson.Gson;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.flightcontroller.rtk.NetworkServiceSettings;
import dji.common.flightcontroller.rtk.NetworkServiceState.Callback;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdk.sdkmanager.DJISDKManager;

public class RTKNetworkServiceProvider implements RTKNetworkService {
    private static final String TAG;
    private static final String jKY;
    private static RTKNetworkServiceProvider lJg;
    public static final String lJh;
    private RTKNetworkServiceV1Impl lJi;
    private RTKNetworkServiceV2Impl lJj;

    static {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback networkServiceState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback networkServiceState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.network.RTKNetworkService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServiceSettings networkServiceSettings0) {
    }

    private RTKNetworkService dPA() {
    }

    public NetworkServiceSettings dPB() {
    }

    private NetworkServiceSettings dPC() {
        if(DJISDKManager.getInstance().getContext() == null) {
            return null;
        }
        String s = DjiSharedPreferencesManager.Wwwwwww(DJISDKManager.getInstance().getContext(), "user_rtk_network_service_settings", "");
        return s.isEmpty() ? null : ((NetworkServiceSettings)new Gson().fromJson(s, NetworkServiceSettings.class));
    }

    public static RTKNetworkServiceProvider getInstance() {
        RTKNetworkServiceProvider rTKNetworkServiceProvider0;
        Class class0 = RTKNetworkServiceProvider.class;
        synchronized(class0) {
            if(RTKNetworkServiceProvider.lJg == null) {
                RTKNetworkServiceProvider.lJg = new RTKNetworkServiceProvider();
            }
            rTKNetworkServiceProvider0 = RTKNetworkServiceProvider.lJg;
        }
        return rTKNetworkServiceProvider0;
    }

    private void init() {
    }
}

