package dji.sdk.products;

import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdk.base.BaseProduct.ComponentKey;
import dji.sdk.base.BaseProduct;
import dji.sdk.basestation.BaseStation;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.mobilerc.MobileRemoteController;
import dji.sdk.remotecontroller.RemoteController;
import dji.sdk.sdkmanager.DJISDKManager.SDKManagerCallback;
import java.util.List;

public class Aircraft extends BaseProduct {
    private static final String TAG;
    private List batteries;

    public Aircraft(SDKManagerCallback dJISDKManager$SDKManagerCallback0) {
    }

    public BaseStation getBaseStation() {
    }

    public FlightController getFlightController() {
    }

    public List getGimbals() {
    }

    public MobileRemoteController getMobileRemoteController() {
    }

    @Override  // dji.sdk.base.BaseProduct
    public void getName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.products.Aircraft.2 implements DJIDataCallBack {
            final CompletionCallbackWith val$callback;

            dji.sdk.products.Aircraft.2(Aircraft aircraft0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public RemoteController getRemoteController() {
        return (RemoteController)this.componentMap.get(ComponentKey.REMOTE_CONTROLLER);
    }

    @Override  // dji.sdk.base.BaseProduct
    public void setName(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.products.Aircraft.1 implements DJIDataCallBack {
            final CompletionCallback val$callback;

            dji.sdk.products.Aircraft.1(Aircraft aircraft0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

