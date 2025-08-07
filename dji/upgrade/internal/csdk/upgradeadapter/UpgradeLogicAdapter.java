package dji.upgrade.internal.csdk.upgradeadapter;

import android.content.Context;
import android.text.TextUtils;
import dji.common.error.DJIInternalUpgradeError;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.midware.upgradeComponent.DJIUpgradeComponent;
import dji.midware.upgradeComponent.DJIUpgradeModelType;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.subjects.PublishSubject;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import dji.upgrade.internal.csdk.CSDKManager;
import dji.upgrade.internal.csdk.commonadapter.CommonAdapterManager;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionCheckHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.FetchReleaseNoteCallback;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.NativeCommonCallbackWith;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.NativeCompletionCallback;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeProcessState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeStatePushComponentType;
import dji.upgrade.internal.model.FirmwareSubModuleUpgradeInformationImpl.Builder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

public class UpgradeLogicAdapter implements DJIParamAccessListener {
    private static final int CONNECTION_UPDATE_DELAY_TIME;
    private static final int SUCCESS;
    private static final String TAG;
    private DJIUpgradeModelType llN;
    private DJIUpgradeModelType llO;
    private Context mContext;
    private boolean mYL;
    private boolean nfA;
    private boolean nfB;
    private HashMap nfC;
    private Runnable nfD;
    private PublishSubject nfk;
    private PublishSubject nfl;
    private PublishSubject nfm;
    private PublishSubject nfn;
    private PublishSubject nfo;
    private PublishSubject nfp;
    private Map nfq;
    private UpgradeComponentProductType nfr;
    private UpgradeComponentProductType nfs;
    private UpgradeComponentProductType nft;
    private UpgradeComponentProductType nfu;
    private UpgradeCacheDeviceLogic nfv;
    private DJISDKCacheKey nfw;
    private DJISDKCacheKey nfx;
    private DJISDKCacheKey nfy;
    private DJISDKCacheKey nfz;
    private Model productModel;

    void Il(Model model0) {
    }

    private NativeCompletionCallback Kkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean VH(int v) {
        return v >= UpgradeComponentProductType.AircraftMavicAir.value() && v < UpgradeComponentProductType.RCMavicAir.value();
    }

    private boolean VI(int v) {
    }

    private boolean VJ(int v) {
    }

    private boolean VK(int v) {
        return v >= UpgradeComponentProductType.BatteryBoxPM430.value() && v < UpgradeComponentProductType.GimbalGD620.value();
    }

    private boolean VL(int v) {
    }

    private NativeCommonCallbackWith Wwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.upgrade.internal.csdk.upgradeadapter.UpgradeLogicAdapter.3 implements NativeCommonCallbackWith {
            final UpgradeLogicAdapter nfE;
            final CompletionCallbackWith val$callback;

            dji.upgrade.internal.csdk.upgradeadapter.UpgradeLogicAdapter.3(UpgradeLogicAdapter upgradeLogicAdapter0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onSuccess(Object object0) {
                CompletionCallbackWith commonCallbacks$CompletionCallbackWith0 = this.val$callback;
                if(commonCallbacks$CompletionCallbackWith0 != null) {
                    commonCallbacks$CompletionCallbackWith0.onSuccess(object0);
                }
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeModelType dJIUpgradeModelType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.stopDownloadFirmware();
        if(commonCallbacks$CompletionCallback0 != null) {
            commonCallbacks$CompletionCallback0.onResult(null);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeModelType dJIUpgradeModelType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.upgrade.internal.csdk.upgradeadapter.UpgradeLogicAdapter.2 implements NativeCommonCallbackWith {
            final UpgradeLogicAdapter nfE;
            final UpgradeComponentProductType nfF;
            final CompletionCallbackWith val$callback;

            dji.upgrade.internal.csdk.upgradeadapter.UpgradeLogicAdapter.2(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
                UpgradeLogicAdapter.this = upgradeLogicAdapter0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                this.nfF = nativeObjects$UpgradeComponentProductType0;
                super();
            }

            public void Kkkk(String[] arr_s) {
                int v6;
                int v5;
                int v4;
                int v3;
                int v2;
                int v1;
                JSONObject jSONObject0;
                if(this.val$callback != null) {
                    ArrayList arrayList0 = new ArrayList();
                    int v = 0;
                    while(v < arr_s.length) {
                        String s = "";
                        try {
                            jSONObject0 = new JSONObject(arr_s[v]);
                            v1 = jSONObject0.getInt("progress");
                        }
                        catch(Exception exception0) {
                            v2 = 0;
                            v1 = 0;
                            v3 = 0;
                            v4 = 0;
                            v5 = 0;
                            v6 = 0;
                            goto label_50;
                        }
                        try {
                            v3 = jSONObject0.getInt("module_id");
                            v4 = jSONObject0.getInt("module_type");
                            v5 = jSONObject0.getInt("module_index");
                            s = jSONObject0.getString("version");
                            v6 = jSONObject0.getInt("error_code");
                            goto label_41;
                        }
                        catch(Exception exception0) {
                            v2 = 0;
                        }
                        v3 = 0;
                        v4 = 0;
                        v5 = 0;
                        v6 = 0;
                        goto label_50;
                        try {
                            v4 = jSONObject0.getInt("module_type");
                            v5 = jSONObject0.getInt("module_index");
                            s = jSONObject0.getString("version");
                            v6 = jSONObject0.getInt("error_code");
                            goto label_41;
                        }
                        catch(Exception exception0) {
                            v2 = 0;
                        }
                        v4 = 0;
                        v5 = 0;
                        v6 = 0;
                        goto label_50;
                        try {
                            v5 = jSONObject0.getInt("module_index");
                            s = jSONObject0.getString("version");
                            v6 = jSONObject0.getInt("error_code");
                            goto label_41;
                        }
                        catch(Exception exception0) {
                            v2 = 0;
                        }
                        v5 = 0;
                        v6 = 0;
                        goto label_50;
                        try {
                            s = jSONObject0.getString("version");
                            v6 = jSONObject0.getInt("error_code");
                            goto label_41;
                        }
                        catch(Exception exception0) {
                            v2 = 0;
                        }
                        v6 = 0;
                        goto label_50;
                        try {
                        label_41:
                            v2 = jSONObject0.getInt("process_state");
                        }
                        catch(Exception exception0) {
                            v2 = 0;
                            goto label_50;
                        }
                        try {
                            CSDKManager.LOGD("fetchSubModuleFirmwareInformation Callback", " TestJson :  , upgradeComponentProductType : " + this.nfF + " , progress :" + v1 + " , moduleId : " + v3 + " , moduleType : " + v4 + " , moduleIndex : " + v5 + " , version : " + s + " , errorCode : " + v6 + " , process_state : " + v2);
                            goto label_53;
                        }
                        catch(Exception exception0) {
                        }
                    label_50:
                        CSDKManager.LOGE("fetchSubModuleFirmwareInformation Callback", "json transfer Exception :" + exception0.getMessage());
                    label_53:
                        arrayList0.add(new Builder().VV(v3).VW(v4).VX(v5).Ct(s).dT(((float)(((double)v1) / 100.0))).Wwwwwwwwwwwwwwwwwwwww(this.nfF).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradingProcessState.getUpgradeFirmwareState(UpgradeProcessState.find(v2))).Kkkk(DJIInternalUpgradeError.getDJIErrorByCode(v6)).egf());
                        ++v;
                    }
                    this.val$callback.onSuccess(arrayList0);
                }
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, int v3) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, int v3, String s, String s1, int v4, int v5) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeModelType dJIUpgradeModelType0) {
        this.llN = dJIUpgradeModelType0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(TextUtils.isEmpty(s)) {
            if(commonCallbacks$CompletionCallbackWith0 != null) {
                commonCallbacks$CompletionCallbackWith0.onFailure(DJIInternalUpgradeError.FIRMWARE_ERROR);
            }
            return;
        }
        this.fetchUpgradeFirmwareSize(nativeObjects$UpgradeComponentProductType0.value(), s, new NativeCommonCallbackWith(commonCallbacks$CompletionCallbackWith0) {
            final UpgradeLogicAdapter nfE;
            final CompletionCallbackWith val$callback;

            public void Illllllllllllllllll(Long long0) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$NativeCommonCallbackWith
            public void onSuccess(Object object0) {
                this.Illllllllllllllllll(((Long)object0));
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStatePushComponentType nativeObjects$UpgradeStatePushComponentType0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(((this.nfA) || (this.nfB) || (this.mYL)) && commonCallbacks$CompletionCallbackWith0 != null) {
            commonCallbacks$CompletionCallbackWith0.onFailure(DJIInternalUpgradeError.RECOGNISE_DEVICE_CONNECTION_ERROR);
            return;
        }
        this.nfv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeStatePushComponentType0, commonCallbacks$CompletionCallbackWith0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, Integer integer0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, long v, int v1, int v2, int v3, String s, String s1, int v4, int v5) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Boolean boolean0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, String s, String s1, String s2, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeModelType dJIUpgradeModelType0, DJIUpgradeModelType dJIUpgradeModelType1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeModelType dJIUpgradeModelType0, DJIUpgradeModelType dJIUpgradeModelType1, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f, int v2) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, int v3, int v4, float f) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, float f, float f1, int v8) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, int v3, String s, String s1, int v4, int v5) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2, String[] arr_s) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeModelType dJIUpgradeModelType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.checkVersionState(CommonAdapterManager.getInstance().efj(), nativeObjects$UpgradeComponentProductType0.value(), v, new -..Lambda.UpgradeLogicAdapter.tVyimG7CIejbQUwkYk_Uf6eFBEU(commonCallbacks$CompletionCallbackWith0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, int[] arr_v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, String[] arr_s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, String s, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private native void addUpgradeComponent(long arg1, int arg2, int arg3) {
    }

    public Model bNK() {
    }

    private void bindData() {
        DJIEventBusUtil.register(this);
        this.nfw = KeyHelper.getProductKey("ModelName");
        this.nfx = KeyHelper.getRemoteControllerKey("Connection");
        this.nfy = KeyHelper.getFlightControllerKey("Connection");
        this.nfz = KeyHelper.getCameraKey(0, "Connection");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, false, new DJISDKCacheKey[]{this.nfw, this.nfx, this.nfy, this.nfz});
    }

    private native void checkVersionState(long arg1, int arg2, int arg3, ComponentVersionCheckHandle arg4) {
    }

    public void destroy() {
    }

    DJIUpgradeModelType efA() {
        return this.llN;
    }

    private void efB() {
    }

    private void efC() {
    }

    private void efD() {
    }

    private void efE() {
        if(this.llN == DJIUpgradeModelType.Unknown && this.llO == DJIUpgradeModelType.Unknown) {
            return;
        }
        if(this.llO != DJIUpgradeModelType.Unknown) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.llO);
        }
        if(this.llN != DJIUpgradeModelType.Unknown) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.llN, this.llO);
        }
    }

    private void efF() {
    }

    public Observable efq() {
        return this.nfk;
    }

    public Observable efr() {
    }

    public Observable efs() {
    }

    public Observable eft() {
    }

    public Observable efu() {
    }

    public Observable efv() {
        return this.nfp;
    }

    public Map efw() {
        return this.nfq;
    }

    public UpgradeComponentProductType efx() {
    }

    public UpgradeComponentProductType efy() {
    }

    DJIUpgradeModelType efz() {
        return this.llO;
    }

    private native void fetchDeviceUpgradeLog(long arg1, int arg2, int arg3, NativeCommonCallbackWith arg4) {
    }

    private native void fetchServerVersions(int arg1, NativeCommonCallbackWith arg2) {
    }

    private native void fetchSubModuleFirmwareInformation(int arg1, String arg2, NativeCommonCallbackWith arg3) {
    }

    private native void fetchUpgradeFirmwareSize(int arg1, String arg2, NativeCommonCallbackWith arg3) {
    }

    private native void fetchUpgradeReleaseNote(int arg1, String arg2, FetchReleaseNoteCallback arg3) {
    }

    public void init(Context context0) {
    }

    private native void isFirmwareDownloaded(int arg1, String arg2, NativeCompletionCallback arg3) {
    }

    public static void lambda$fSlqGVMrWOowrgVrrLYrhOaUM7o(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, String s, String s1, String s2, int v) {
    }

    public static void lambda$mL1VeEP1gqLuKyKYXpfQuh6J0oU(CompletionCallback commonCallbacks$CompletionCallback0, Integer integer0) {
        UpgradeLogicAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, integer0);
    }

    public static void lambda$tVyimG7CIejbQUwkYk_Uf6eFBEU(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, long v, int v1, int v2, int v3, String s, String s1, int v4, int v5) {
        UpgradeLogicAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, v, v1, v2, v3, s, s1, v4, v5);
    }

    public static void lambda$wWNewUAlM2olvxn3ZQfbtPW2E64(UpgradeLogicAdapter upgradeLogicAdapter0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJIUpgradeComponent dJIUpgradeComponent0) {
        CSDKManager.LOGD("updateConnectionCacheValue", "component changed!");
        this.efB();
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private native void removeUpgradeComponent(long arg1, int arg2, int arg3) {
    }

    private native void startDownloadFirmware(int arg1, NativeCompletionCallback arg2) {
    }

    private native void startDownloadFirmwareWithVersion(int arg1, String arg2, NativeCompletionCallback arg3) {
    }

    private native void startUpgrade(long arg1, int arg2, int arg3, NativeCompletionCallback arg4) {
    }

    private native void startUpgradeDatabase(long arg1, int arg2, int arg3, String arg4, NativeCompletionCallback arg5) {
    }

    private native void startUpgradeWithFilePaths(long arg1, int arg2, int arg3, String[] arg4, NativeCompletionCallback arg5) {
    }

    private native void startUpgradeWithVersion(long arg1, int arg2, int arg3, String arg4, NativeCompletionCallback arg5) {
    }

    private native void stopDownloadFirmware() {
    }

    private void unBindData() {
    }

    private native void updateDeviceVersionInfoReceivers(long arg1, int arg2, int arg3, int[] arg4, NativeCompletionCallback arg5) {
    }
}

