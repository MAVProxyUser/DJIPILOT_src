package dji.sdk.remotecontroller;

import dji.common.error.DJIError;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.Callback;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.KeyListener;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class ProfessionalRemoteController extends Inspire2RemoteController {
    private DJIKey lLq;
    private KeyListener lLr;

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void addButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.3 implements DJIActionCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.3(ProfessionalRemoteController professionalRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void customizeButton(CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.12 implements DJIActionCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.12(ProfessionalRemoteController professionalRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public void destroy() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void fetchCustomizedActionOfButton(CustomizableButton professionalRC$CustomizableButton0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.13 implements DJIActionCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.13(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                ProfessionalRemoteController.this = professionalRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((ButtonAction)object0));
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getButtonConfig(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.11 implements DJIGetCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.11(ProfessionalRemoteController professionalRemoteController0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getButtonProfileGroups(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("get_user_list_of_professional_rc", new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final ProfessionalRemoteController lLs;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSelectedButtonProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.9 implements DJIGetCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.9(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                ProfessionalRemoteController.this = professionalRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void getSelectedButtonProfileGroup(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.7 implements DJIGetCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallbackWith val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.7(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                ProfessionalRemoteController.this = professionalRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public boolean isCustomizableButtonSupported() {
    }

    @Override  // dji.sdk.remotecontroller.Inspire2RemoteController
    public boolean isSecondaryVideoOutputSupported() {
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void removeButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.4 implements DJIActionCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.4(ProfessionalRemoteController professionalRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void renameButtonProfileGroup(String s, String s1, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.5 implements DJIActionCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.5(ProfessionalRemoteController professionalRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void resetButtonConfig(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("reset_professional_rc", new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            {
                ProfessionalRemoteController.this = professionalRemoteController0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void selectButtonProfile(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.8 implements DJISetCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.8(ProfessionalRemoteController professionalRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void selectButtonProfileGroup(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww("current_user_of_professional_rc", s, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        });
    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setButtonConfig(ButtonConfiguration professionalRC$ButtonConfiguration0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.remotecontroller.ProfessionalRemoteController.10 implements DJISetCallback {
            final ProfessionalRemoteController lLs;
            final CompletionCallback val$callback;

            dji.sdk.remotecontroller.ProfessionalRemoteController.10(ProfessionalRemoteController professionalRemoteController0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.remotecontroller.RemoteController
    public void setProRCEventCallback(Callback professionalRC$Callback0) {
    }

    class dji.sdk.remotecontroller.ProfessionalRemoteController.1 implements KeyListener {
        final ProfessionalRemoteController lLs;

        dji.sdk.remotecontroller.ProfessionalRemoteController.1(ProfessionalRemoteController professionalRemoteController0) {
        }

        @Override  // dji.keysdk.callback.KeyListener
        public void onValueChange(Object object0, Object object1) {
        }
    }

}

