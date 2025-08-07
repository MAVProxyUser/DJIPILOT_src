package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.os.Handler;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.remotecontroller.RCMode;
import dji.common.util.CallbackUtils;
import dji.internal.RcC3SdrUsersConfigHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.data.model.P3.DataRcGetControlMode;
import dji.midware.data.model.P3.DataRcSlaveStickMode.StickMode;
import dji.midware.data.model.P3.DataRcSlaveStickMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIRCC3SDRAbstraction extends DJIRCProfessionalAbstraction {
    private static final String TAG;
    private static final int dfp;
    protected RcC3SdrUsersConfigHelper eox;
    private Handler handler;
    private static final int mcF;
    private static final int mcG;
    private static final String mcH;
    private static final long mcI;
    private String mcJ;
    private boolean mcK;
    private final boolean mcL;
    private int mcM;
    private DJISDKCacheKey mcN;
    private DJISDKCacheKey mcO;
    private DJISDKCacheKey mcP;

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void IIlllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0 = new DataCommonGetSNOfMavicRC();
        dataCommonGetSNOfMavicRC0.start(new DJIDataCallBack(dataCommonGetSNOfMavicRC0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCC3SDRAbstraction mcQ;
            final DataCommonGetSNOfMavicRC mcT;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMappingStyle aircraftMappingStyle0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickMode dataRcSlaveStickMode$StickMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomizableButton professionalRC$CustomizableButton0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        this.eox = RcC3SdrUsersConfigHelper.getInstance();
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.8 implements DJIDataCallBack {
            final DJIRCC3SDRAbstraction mcQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCC3SDRAbstraction.this = dJIRCC3SDRAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.2 implements DJIDataCallBack {
            final DJIRCC3SDRAbstraction mcQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.2(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIRemoteControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    protected String dVD() {
    }

    private void dVN() {
        boolean z = CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcN, Boolean.FALSE));
        String s = (String)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcO, "");
        boolean z1 = false;
        if(z) {
            String s1 = (String)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcP, "");
            if(!TextUtils.isEmpty(s) && !TextUtils.isEmpty(s1)) {
                if(s.compareTo("01.00.0300") > 0 && s1.compareTo("01.00.0300") > 0) {
                    z1 = true;
                }
                this.vT(z1);
            }
        }
        else if(!TextUtils.isEmpty(s)) {
            if(s.compareTo("01.00.0300") > 0) {
                z1 = true;
            }
            this.vT(z1);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z1), this.AY("IsMasterSlaveModeV3Supported"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    protected void dVO() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction
    public void dej() {
        super.dej();
        this.mcN = KeyHelper.getFlightControllerKey("Connection");
        this.mcP = KeyHelper.getProductKey("FirmwarePackageVersion");
        this.mcO = KeyHelper.getRemoteControllerKey("FirmwareVersion");
        CacheHelper.addListener(this, new DJISDKCacheKey[]{this.mcN, this.mcP, this.mcO});
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, KeyHelper.getRemoteControllerKey("Mode"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    @Getter("AircraftMappingStyle")
    public void dm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRcGetControlMode.getInstance().setReceiverType(DeviceType.RC).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCC3SDRAbstraction mcQ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    protected void eh(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.eox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCC3SDRAbstraction mcQ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {

                class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.1.1 implements Runnable {
                    final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.1 mcR;

                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.1.1() {
                        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.1.this = dJIRCC3SDRAbstraction$10;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void ei(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.eox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCC3SDRAbstraction mcQ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.mcQ.eox.cVx();
                String s = this.mcQ.eox.cVA();
                DJIRCC3SDRAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcQ, s);
                int v = TextUtils.isEmpty(DJIRCC3SDRAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcQ)) ^ 1;
                DJIRCC3SDRAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcQ, ((boolean)v));
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void ej(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void ek(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.5 implements DJIDataCallBack {
            final DJIRCC3SDRAbstraction mcQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.5(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                this.mcQ.eox.cVy();
                String s = this.mcQ.eox.cVA();
                this.mcQ.mcJ = s;
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void el(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void em(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.6 implements DJIDataCallBack {
            final DJIRCC3SDRAbstraction mcQ;
            final DataRcSlaveStickMode mcS;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCC3SDRAbstraction.6(DJIRCC3SDRAbstraction dJIRCC3SDRAbstraction0, DataRcSlaveStickMode dataRcSlaveStickMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void en(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    @Getter("get_user_list_of_professional_rc")
    public void eo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.mcK) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(this.eox.cVE());
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCProfessionalAbstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void vT(boolean z) {
        if(!z) {
            RCMode rCMode0 = (RCMode)CacheHelper.AT("Mode");
            if(rCMode0 == RCMode.SLAVE || rCMode0 == RCMode.SLAVE_SUB) {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww("Mode", RCMode.MASTER, null);
            }
        }
    }
}

