package dji.sdksharedlib.hardware.abstractions.healthmanager;

import dji.common.healthmanager.WarningLevel;
import dji.internal.healthmanager.HMSFaultCommand;
import dji.internal.healthmanager.HMSFaultInfoPack;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataHMSFaultPush;
import dji.midware.data.model.P3.DataHMSGetHistory;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.HealthManagerKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.Map;

public class HealthManagerAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;
    private static final int maT;
    private Map maU;
    private Map maV;

    static {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(Map map0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataHMSFaultPush dataHMSFaultPush0) {
        if(dataHMSFaultPush0.getPack() == null) {
            return -1;
        }
        Pack pack0 = dataHMSFaultPush0.getPack();
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append(pack0.senderType);
        stringBuffer0.append(pack0.senderId);
        stringBuffer0.append(pack0.cmdId);
        return stringBuffer0.length() <= 9 ? ((int)Integer.valueOf(stringBuffer0.toString())) : ((int)Integer.valueOf(stringBuffer0.substring(0, 9)));
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataHMSFaultPush dataHMSFaultPush0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSFaultInfoPack hMSFaultInfoPack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningLevel warningLevel0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.4 implements DJIDataCallBack {
            final HealthManagerAbstraction maW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.4(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                HealthManagerAbstraction.this = healthManagerAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSFaultCommand hMSFaultCommand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.3 implements DJIDataCallBack {
            final HealthManagerAbstraction maW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.3(HealthManagerAbstraction healthManagerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void cT(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.1 implements DJIDataCallBack {
            final HealthManagerAbstraction maW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.1(HealthManagerAbstraction healthManagerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void cU(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.2 implements DJIDataCallBack {
            final HealthManagerAbstraction maW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.2(HealthManagerAbstraction healthManagerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void cV(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.5 implements DJIDataCallBack {
            final HealthManagerAbstraction maW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.healthmanager.HealthManagerAbstraction.5(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                HealthManagerAbstraction.this = healthManagerAbstraction0;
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

    @Action("CloseErrorLogPath")
    public void cW(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataHMSGetHistory dataHMSGetHistory0 = DataHMSGetHistory.getInstance();
        dataHMSGetHistory0.preEnd();
        dataHMSGetHistory0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final HealthManagerAbstraction maW;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(HealthManagerKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataHMSFaultPush dataHMSFaultPush0) {
    }
}

