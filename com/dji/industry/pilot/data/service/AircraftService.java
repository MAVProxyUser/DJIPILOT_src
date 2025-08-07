package com.dji.industry.pilot.data.service;

import android.content.Context;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.R.string;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.hwangjr.rxbus.RxBus;
import dji.common.error.DJIError;
import dji.common.error.DJISDKError;
import dji.common.product.Model;
import dji.sdk.base.BaseComponent;
import dji.sdk.base.BaseProduct.ComponentKey;
import dji.sdk.base.BaseProduct;
import dji.sdk.products.Aircraft;
import dji.sdk.sdkmanager.DJISDKInitEvent;
import dji.sdk.sdkmanager.DJISDKManager.SDKManagerCallback;
import dji.sdk.sdkmanager.DJISDKManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

public class AircraftService {
    static class DJISDKManagerCallback implements SDKManagerCallback {
        private SingleEmitter cTd;

        public DJISDKManagerCallback(SingleEmitter singleEmitter0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentKey baseProduct$ComponentKey0, int v, boolean z) {
        }

        public static void lambda$225I_JWp6b6QeyRM5U2nCWE4ogs(ComponentKey baseProduct$ComponentKey0, int v, boolean z) {
        }

        @Override  // dji.sdk.sdkmanager.DJISDKManager$SDKManagerCallback
        public void onComponentChange(ComponentKey baseProduct$ComponentKey0, BaseComponent baseComponent0, BaseComponent baseComponent1) {
        }

        @Override  // dji.sdk.sdkmanager.DJISDKManager$SDKManagerCallback
        public void onDatabaseDownloadProgress(long v, long v1) {
        }

        @Override  // dji.sdk.sdkmanager.DJISDKManager$SDKManagerCallback
        public void onInitProcess(DJISDKInitEvent dJISDKInitEvent0, int v) {
        }

        @Override  // dji.sdk.sdkmanager.DJISDKManager$SDKManagerCallback
        public void onProductConnect(BaseProduct baseProduct0) {
        }

        @Override  // dji.sdk.sdkmanager.DJISDKManager$SDKManagerCallback
        public void onProductDisconnect() {
        }

        @Override  // dji.sdk.sdkmanager.DJISDKManager$SDKManagerCallback
        public void onRegister(DJIError dJIError0) {
            Boolean boolean0 = Boolean.valueOf(false);
            if(dJIError0 == DJISDKError.REGISTRATION_SUCCESS) {
                DJISDKManager.getInstance().startConnectionToProduct();
                SingleEmitter singleEmitter0 = this.cTd;
                if(singleEmitter0 != null) {
                    singleEmitter0.onSuccess(Boolean.valueOf(true));
                }
            }
            else if(dJIError0 != DJISDKError.COULD_NOT_CONNECT_TO_INTERNET && (dJIError0 != DJISDKError.INVALID_METADATA || (ServiceConfig.isLDMEnabled()))) {
                ToastBox.showToast(dJIError0.getDescription());
                SingleEmitter singleEmitter1 = this.cTd;
                if(singleEmitter1 != null) {
                    singleEmitter1.onSuccess(boolean0);
                }
            }
            else {
                ToastBox.iT(string.tip_sdk_register_fail);
                SingleEmitter singleEmitter2 = this.cTd;
                if(singleEmitter2 != null) {
                    singleEmitter2.onSuccess(boolean0);
                }
            }
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_msdk_registered", Boolean.TRUE);
            LogUtil.e(dJIError0.getDescription(), new Object[0]);
            this.cTd = null;
        }
    }

    public static void Wwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) {
        Context context0 = Pandora.getContext();
        if(context0 == null) {
            singleEmitter0.onError(new IllegalStateException("Please call Pandora.init first."));
            return;
        }
        DJISDKManager.getInstance().registerApp(context0, new DJISDKManagerCallback(singleEmitter0));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
    }

    public static Single aiQ() {
        return DJISDKManager.getInstance().hasSDKRegistered() ? Single.fE(Boolean.valueOf(true)) : Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleOnSubscribe() {
            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        });
    }

    public static boolean aiR() {
    }

    public static Aircraft aiS() {
    }

    public static BaseProduct getProduct() {
        BaseProduct baseProduct0;
        Class class0 = AircraftService.class;
        synchronized(class0) {
            baseProduct0 = DJISDKManager.getInstance().getProduct();
        }
        return baseProduct0;
    }

    public static boolean hasSDKRegistered() {
    }

    public static boolean isPM420Platform() {
    }

    public static boolean isPM430Platform() {
        return (AircraftService.getProduct() == null ? null : AircraftService.getProduct().getModel()) == Model.MATRICE_300_RTK;
    }
}

