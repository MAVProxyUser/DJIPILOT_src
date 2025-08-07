package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.os.Handler;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.remotecontroller.RCMode;
import dji.common.util.CallbackUtils;
import dji.internal.RcProUsersConfigHelper;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcGetPushRcProCustomButtonsStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIRCProfessionalAbstraction extends DJIRCInspire2Abstraction {
    private static final String TAG;
    private static final int dfp;
    protected RcProUsersConfigHelper epU;
    private Handler handler;
    private int jzO;
    private int jzP;
    private static final int mcF;
    private static final int mcG;
    private static final long mcI;
    private String mcJ;
    private boolean mcK;
    private final boolean mcL;
    private int mcM;
    private final boolean mdO;
    private int mdP;
    private int mdQ;
    private RCMode rcMode;

    public void IIlllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("current_user_of_professional_rc")
    public void Wwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.mcK) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        if(TextUtils.isEmpty(s)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        String[] arr_s = this.epU.cVR();
        int v = 0;
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            if(s.equals(arr_s[v1])) {
                v = 1;
                break;
            }
        }
        if(v == 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        this.epU.vG(s);
        this.ek(dJISDKCacheHWAbstraction$InnerCallback0);
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomizableButton professionalRC$CustomizableButton0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.3 implements DJIDataCallBack {
            final DJIRCProfessionalAbstraction mdR;
            final CustomizableButton mdT;
            final ButtonAction mdU;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.3(CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCProfessionalAbstraction.this = dJIRCProfessionalAbstraction0;
                this.mdT = professionalRC$CustomizableButton0;
                this.mdU = professionalRC$ButtonAction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJILog.d("DJIRCProfessionalAbstraction", "DataRcSetCustomFuction " + this.mdT + " " + this.mdU + " success.", new Object[0]);
                DJIRCProfessionalAbstraction.this.ek(this.val$callback);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction
    protected String dVD() {
    }

    protected void dVO() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void destroy() {
    }

    private void eA(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.rcMode = (RCMode)CacheHelper.AT("Mode");
        if(this.rcMode == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_SYSTEM_BUSY);
            return;
        }
        if(!this.mcK) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        this.dVO();
        this.epU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCProfessionalAbstraction mdR;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    protected void eh(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.1 implements DJIDataCallBack {
            final DJIRCProfessionalAbstraction mdR;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.1(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIRCProfessionalAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdR, false);
                if(DJIRCProfessionalAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdR) <= 4) {
                    DJIRCProfessionalAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdR);
                    DJIRCProfessionalAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdR).postDelayed(new Runnable() {
                        final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.1 mdS;

                        @Override
                        public void run() {
                        }
                    }, ((long)DJIRCProfessionalAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdR)) * 500L);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("reset_professional_rc")
    public void ei(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.epU.cVP();
        DJILog.d("DJIRCProfessionalAbstraction", "restoring get data from json file data= " + this.epU.cVO().toString(), new Object[0]);
        this.mcJ = this.epU.getUsernameNow();
        this.dVO();
        this.epU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCProfessionalAbstraction mdR;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void ej(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ek(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.4 implements DJIDataCallBack {
            final DJIRCProfessionalAbstraction mdR;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction.4(DJIRCProfessionalAbstraction dJIRCProfessionalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                this.mdR.epU.cVy();
                String s = this.mdR.epU.getUsernameNow();
                DJIRCProfessionalAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdR, s);
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("current_user_of_professional_rc")
    public void el(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.mcK) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(this.mcJ);
    }

    public void en(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void eo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction
    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushRcProCustomButtonsStatus dataRcGetPushRcProCustomButtonsStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

