package dji.sdk.remotecontroller;

import dji.common.error.DJIError;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.remotecontroller.RCMode;
import dji.common.remotecontroller.RCType;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus;
import dji.midware.data.model.P3.DataRcGetPushCustomData;
import dji.midware.data.params.P3.CustomDataInfo;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class SmartEnterpriseRemoteController extends RM500RemoteController {
    private static final int MAX_DATA_LENGTH;

    private static void Kkkkkkkk(DJIError dJIError0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void addButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void customizeButton(CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void fetchCustomizedActionOfButton(CustomizableButton professionalRC$CustomizableButton0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("get_single_config_of_professional_rc", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallbackWith0), new Object[]{professionalRC$CustomizableButton0});
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getButtonConfig(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getButtonProfileGroups(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getControllingGimbalIndex(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.SmartEnterpriseRemoteController.1 implements DJIGetCallback {
            final SmartEnterpriseRemoteController lLt;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.SmartEnterpriseRemoteController.1(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                SmartEnterpriseRemoteController.this = smartEnterpriseRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Integer)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSelectedButtonProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSelectedButtonProfileGroup(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.remotecontroller.NewBaseRemoteController
    public boolean isMasterSlaveModeSupported() {
    }

    public static void lambda$8VLn619eZBscnmDDtFzYSnPik74(DJIError dJIError0) {
    }

    public void onEvent3BackgroundThread(DataGetPushMultiRcAuthOwnerStatus dataGetPushMultiRcAuthOwnerStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushCustomData dataRcGetPushCustomData0) {
        if(this.mRcDataCallback != null) {
            CustomDataInfo customDataInfo0 = dataRcGetPushCustomData0.getCustomDataInfo();
            byte[] arr_b = customDataInfo0.getData();
            this.mRcDataCallback.onDataReceived(arr_b, RCType.mapValueToRcType(customDataInfo0.getFrom()), RCType.mapValueToRcTypes(customDataInfo0.getTo()));
        }
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void removeButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void renameButtonProfileGroup(String s, String s1, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("change_user_name_of_professional_rc", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[]{s, s1});
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void resetButtonConfig(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void selectButtonProfile(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void selectButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void sendData(byte[] arr_b, RCType[] arr_rCType, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setButtonConfig(ButtonConfiguration professionalRC$ButtonConfiguration0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setControllingGimbalIndex(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setRCAuthSurpass(ArrayList arrayList0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("MultiRcControlAuthoritySurpass", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[]{arrayList0});
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void shakeMotor(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void startModePairing(RCMode rCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("StartModePairing", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[]{rCMode0});
    }
}

