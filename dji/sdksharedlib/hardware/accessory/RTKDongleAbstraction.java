package dji.sdksharedlib.hardware.accessory;

import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.util.CallbackUtils;
import dji.internal.rtk.RequestType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataRTKGetActivateInfo;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.nfz.AccManager;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;

public class RTKDongleAbstraction extends DJISubComponentHWAbstraction {
    private static final String TAG;
    private DeviceType jlp;
    private InnerCallback mez;
    private int receiverId;

    public RTKDongleAbstraction() {
        this.jlp = DeviceType.OFDM;
        this.receiverId = 0;
        this.mez = new InnerCallback() {
            final RTKDongleAbstraction meA;

            {
                RTKDongleAbstraction.this = rTKDongleAbstraction0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
    }

    @Getter("FirmwareVersion")
    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.GPS);
        dataCommonGetVersion0.setDeviceModel(7);
        dataCommonGetVersion0.startForce(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCommonGetVersion lZE;
            final RTKDongleAbstraction meA;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.RTKDongleAbstraction.2 implements DJIDataCallBack {
            final RTKDongleAbstraction meA;
            final DataRTKGetActivateInfo meB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.RTKDongleAbstraction.2(RTKDongleAbstraction rTKDongleAbstraction0, DataRTKGetActivateInfo dataRTKGetActivateInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private DataRTKGetSecCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType requestType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleAbstraction rTKDongleAbstraction0, Object object0, String s) {
        rTKDongleAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    private DJIDataCallBack bG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.RTKDongleAbstraction.3 implements DJIDataCallBack {
            final RTKDongleAbstraction meA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.RTKDongleAbstraction.3(RTKDongleAbstraction rTKDongleAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        this.Illllllllllllllllllllll(this.mez);
    }

    private String dfP() {
    }

    @Getter("NetworkRtkActivateA")
    public void ev(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(TextUtils.isEmpty(AccManager.dKm())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.NOT_LOGGED_IN);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType.ACTIVATE_ACCOUNT).start(this.bG(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    @Getter("NetworkRtkActivateB")
    public void ew(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(TextUtils.isEmpty(AccManager.dKm())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.NOT_LOGGED_IN);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType.ACTIVATE_PLAN_B).start(this.bG(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    private String wD(String s) {
    }
}

