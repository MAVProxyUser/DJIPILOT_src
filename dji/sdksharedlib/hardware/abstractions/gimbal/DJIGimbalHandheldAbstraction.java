package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.error.DJIError;
import dji.common.error.DJIGimbalError;
import dji.common.gimbal.MovementSettingsProfile;
import dji.common.handheldcontroller.ControllerMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataGimbalGetHandleParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJIGimbalHandheldAbstraction extends DJIGimbalX3Abstraction {
    public void Illll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.7 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final InnerCallback val$callback;
            final boolean val$enabled;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.7(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIGimbalHandheldAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lZT, "PitchInvertedControlEnabled", Boolean.class, Boolean.valueOf(this.val$enabled), this.val$callback);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illlll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.5 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final InnerCallback val$callback;
            final boolean val$enabled;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.5(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Illlllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Illllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, String s, int v) {
        return dJIGimbalHandheldAbstraction0.getHashSerialNum(s, v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, String s, Class class0, Object object0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJIGimbalHandheldAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, class0, object0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0, Object object0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCache.getInstance().getValue(new Builder().Bt("Gimbal").TQ(this.index).Bv(s).dXB(), new DJIGetCallback(object0, class0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalHandheldAbstraction lZT;
            final Object lZW;
            final Class lZX;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Setter("MovementSettingsProfile")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MovementSettingsProfile movementSettingsProfile0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(movementSettingsProfile0 == MovementSettingsProfile.UNKNOWN) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(movementSettingsProfile0.value(), SettingParamCmd.TABLE_CHOICE, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControllerMode controllerMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.1 implements DJIDataCallBack {
            final ControllerMode lZS;
            final DJIGimbalHandheldAbstraction lZT;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.1(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ControllerMode controllerMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bT(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.3 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.3(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bU(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.4 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.4(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Getter("MovementSettingsProfile")
    public void bV(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 == null) {
            return;
        }
        if(this.lGz == null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_TIMEOUT);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(MovementSettingsProfile.find(this.lGz.getPresetID(this.getExpectedSenderIdByIndex())));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void ck(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void cl(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.2 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final DataGimbalGetHandleParams lZV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataGimbalGetHandleParams dataGimbalGetHandleParams0) {
                DJIGimbalHandheldAbstraction.this = dJIGimbalHandheldAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lZV = dataGimbalGetHandleParams0;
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

    public void cx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.6 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final DataGimbalGetHandleParams lZV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.6(DJIGimbalHandheldAbstraction dJIGimbalHandheldAbstraction0, DataGimbalGetHandleParams dataGimbalGetHandleParams0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("PitchInvertedControlEnabled")
    public void cy(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataGimbalGetHandleParams dataGimbalGetHandleParams0 = new DataGimbalGetHandleParams();
        dataGimbalGetHandleParams0.start(new DJIDataCallBack(dataGimbalGetHandleParams0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalHandheldAbstraction lZT;
            final DataGimbalGetHandleParams lZV;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void cz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.10 implements DJIDataCallBack {
            final DJIGimbalHandheldAbstraction lZT;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.10(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIGimbalHandheldAbstraction.this = dJIGimbalHandheldAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.10.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.10 lZU;

                    dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.10.1(dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction.10 dJIGimbalHandheldAbstraction$100) {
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

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalX3Abstraction
    public void dVa() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalX3Abstraction
    public void deb() {
    }
}

