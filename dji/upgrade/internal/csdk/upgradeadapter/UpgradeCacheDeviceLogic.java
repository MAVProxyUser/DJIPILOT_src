package dji.upgrade.internal.csdk.upgradeadapter;

import android.content.Context;
import com.dji.frame.util.V_JsonUtil;
import dji.common.error.DJIInternalUpgradeError;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableEmitter;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.upgrade.internal.csdk.CSDKManager;
import dji.upgrade.internal.csdk.commonadapter.CommonAdapterManager;
import dji.upgrade.internal.csdk.upgradeadapter.model.CacheDeviceInfos;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentUpgradeStateCallback;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionCheckState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionFetchState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.NativeCommonCallbackWith;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeStatePushComponentType;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeCheckInformation.Builder;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeCheckInformation;

public class UpgradeCacheDeviceLogic {
    private static final int SUCCESS;
    private static final String TAG;
    private static final String exc;
    private Context mContext;
    private CacheDeviceInfos nfd;
    private CacheDeviceInfos nfe;
    private UpgradeLogicAdapter nff;
    private ComponentVersionFetchState nfg;
    private static final String nfh;
    private static final String nfi;

    public UpgradeCacheDeviceLogic(UpgradeLogicAdapter upgradeLogicAdapter0) {
    }

    private CacheDeviceInfos Cm(String s) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
        return nativeObjects$UpgradeComponentProductType0.value() >= UpgradeComponentProductType.AircraftMavicAir.value() && nativeObjects$UpgradeComponentProductType0.value() < UpgradeComponentProductType.RCMavicAir.value();
    }

    private UpgradeCheckInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {

        class dji.upgrade.internal.csdk.upgradeadapter.UpgradeCacheDeviceLogic.2 implements NativeCommonCallbackWith {
            final UpgradeCacheDeviceLogic nfj;

            dji.upgrade.internal.csdk.upgradeadapter.UpgradeCacheDeviceLogic.2() {
                UpgradeCacheDeviceLogic.this = upgradeCacheDeviceLogic0;
                super();
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onFailure(int v) {
                CacheDeviceInfos cacheDeviceInfos0 = UpgradeCacheDeviceLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCacheDeviceLogic.this);
                UpgradeCacheDeviceLogic.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cacheDeviceInfos0, "Upgrade_Rc_Info").subscribe();
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {

        class dji.upgrade.internal.csdk.upgradeadapter.UpgradeCacheDeviceLogic.1 implements NativeCommonCallbackWith {
            final UpgradeCacheDeviceLogic nfj;

            dji.upgrade.internal.csdk.upgradeadapter.UpgradeCacheDeviceLogic.1(UpgradeCacheDeviceLogic upgradeCacheDeviceLogic0) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {
                this.nfj.nfd.enforceString = s;
                CacheDeviceInfos cacheDeviceInfos0 = this.nfj.nfd;
                this.nfj.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cacheDeviceInfos0, "Upgrade_Drone_Info").subscribe();
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0);
            return;
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0);
            return;
        }
        CSDKManager.LOGE("UpgradeCacheDeviceLogic", "UpgradeComponentStateUpdate: the Upgrade component isn\'t RC Or Drone");
    }

    static CacheDeviceInfos Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCacheDeviceLogic upgradeCacheDeviceLogic0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDeviceInfos cacheDeviceInfos0, String s, ObservableEmitter observableEmitter0) throws Exception {
        CSDKManager.LOGD("saveUpgradeCacheInfos", "CacheDeviceInfos{firmwareVersion=\'null\', enforceString=\'null\', componentProductType=null, productModel=null, modelType=null}");
        String s1 = this.wT(V_JsonUtil.toJson(cacheDeviceInfos0));
        DjiSharedPreferencesManager.Wwwwwwww(this.mContext, s, s1);
        if(observableEmitter0.isDisposed()) {
            return;
        }
        observableEmitter0.onNext(Boolean.valueOf(true));
        observableEmitter0.onComplete();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Model model0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, int v, int v1, String s1, int v2) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheDeviceInfos cacheDeviceInfos0, String s) {
        return Observable.create(new -..Lambda.UpgradeCacheDeviceLogic.owZTdu6OmkLRTm1FCn7rBjjDd3I(this, cacheDeviceInfos0, s)).subscribeOn(Schedulers.io());
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, String s, String s1, int v3, int v4) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStatePushComponentType nativeObjects$UpgradeStatePushComponentType0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(!this.efp() && commonCallbacks$CompletionCallbackWith0 != null) {
            commonCallbacks$CompletionCallbackWith0.onFailure(DJIInternalUpgradeError.NO_CACHE_DEVICE_INFO_ERROR);
            return;
        }
        UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0 = UpgradeComponentProductType.Unknown;
        Model model0 = Model.UNKNOWN_AIRCRAFT;
        String s = "0";
        String s1 = "";
        if(nativeObjects$UpgradeStatePushComponentType0 == UpgradeStatePushComponentType.Aircraft) {
            if(this.nfd.firmwareVersion != null) {
                s1 = this.nfd.firmwareVersion;
            }
            if(this.nfd.enforceString != null) {
                s = this.nfd.enforceString;
            }
            nativeObjects$UpgradeComponentProductType0 = this.nfd.componentProductType;
            model0 = this.nfd.productModel;
        }
        else if(nativeObjects$UpgradeStatePushComponentType0 == UpgradeStatePushComponentType.RC) {
            if(this.nfe.firmwareVersion != null) {
                s1 = this.nfe.firmwareVersion;
            }
            if(this.nfe.enforceString != null) {
                s = this.nfe.enforceString;
            }
            nativeObjects$UpgradeComponentProductType0 = this.nfe.componentProductType;
            model0 = this.nfe.productModel;
        }
        else {
            CSDKManager.LOGE("UpgradeCacheDeviceLogic", "checkComponentUpgradeState: the Upgrade component isn\'t RC Or Drone");
        }
        if(this.nfg != ComponentVersionFetchState.Init && this.nfg != ComponentVersionFetchState.FetchingVersion) {
            this.checkComponentUpgradeState(CommonAdapterManager.getInstance().efj(), nativeObjects$UpgradeComponentProductType0.value(), 0, s1, s, new -..Lambda.UpgradeCacheDeviceLogic.gK6BfNkViJm-oLG9JRRJGOj9_yc(s1, model0, nativeObjects$UpgradeComponentProductType0, commonCallbacks$CompletionCallbackWith0));
            return;
        }
        UpgradeCheckInformation upgradeCheckInformation0 = new Builder().Cn(null).Co(s1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentVersionCheckState.UnKnown).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nfg).IIlllllllll(model0).Wwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0).efN();
        if(commonCallbacks$CompletionCallbackWith0 != null) {
            commonCallbacks$CompletionCallbackWith0.onSuccess(upgradeCheckInformation0);
        }
        CSDKManager.LOGD("handleProductDisconnectVersionCompareCallback", "component = " + nativeObjects$UpgradeComponentProductType0 + " " + upgradeCheckInformation0.toString());
    }

    private native void checkComponentUpgradeState(long arg1, int arg2, int arg3, String arg4, String arg5, ComponentUpgradeStateCallback arg6) {
    }

    public void destroy() {
    }

    private void efo() {
    }

    private boolean efp() {
    }

    private native void fetchFirmwareEnforceInfos(long arg1, int arg2, int arg3, NativeCommonCallbackWith arg4) {
    }

    public void init(Context context0) {
    }

    public static void lambda$gK6BfNkViJm-oLG9JRRJGOj9_yc(String s, Model model0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, int v, int v1, String s1, int v2) {
    }

    public static void lambda$owZTdu6OmkLRTm1FCn7rBjjDd3I(UpgradeCacheDeviceLogic upgradeCacheDeviceLogic0, CacheDeviceInfos cacheDeviceInfos0, String s, ObservableEmitter observableEmitter0) {
    }

    private String wS(String s) {
    }

    private String wT(String s) {
    }
}

