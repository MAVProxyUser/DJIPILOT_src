package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings.Global;
import android.text.TextUtils;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.CustomButtonTags;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcSetCustomFuction;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.ContextUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIRCRM500Abstraction extends DJIRCWM240Abstraction {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ReceiverState extends Enum {
        public static final enum ReceiverState mec;
        public static final enum ReceiverState med;
        public static final enum ReceiverState mee;
        public static final enum ReceiverState mef;
        private static final ReceiverState[] meg;

        static {
        }

        private ReceiverState(String s, int v) {
        }

        public static ReceiverState valueOf(String s) {
        }

        public static ReceiverState[] values() {
        }
    }

    private BroadcastReceiver gHC;
    private final int mdV;
    private int mdW;
    private int mdX;
    private static final String mdY;
    private static final String mdZ;
    private ReceiverState mea;

    private void Kkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCRM500Abstraction dJIRCRM500Abstraction0, Intent intent0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    protected RightDial Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataRcGetPushParams dataRcGetPushParams0) {
        int v = dataRcGetPushParams0.getRightGyroValueForRM500() - 0x400;
        boolean z = this.lKZ.getRightDial().isPresent();
        return v == 0 ? new RightDial(z, false, false, 0) : new RightDial(z, true, false, v);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    @Setter("CustomButtonTags")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomButtonTags customButtonTags0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.lKZ.getC1Button().isPresent() && !this.lKZ.getC2Button().isPresent() && !this.lKZ.getC3Button().isPresent()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.COMMON_UNSUPPORTED);
            return;
        }
        DataRcSetCustomFuction.getInstance().Pf(customButtonTags0.getC1ButtonTag()).Pg(customButtonTags0.getC2ButtonTag()).Ph(customButtonTags0.getC3ButtonTag()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCRM500Abstraction meb;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    protected String dVD() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected boolean dVF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected void dVG() {
    }

    protected int dVT() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCFoldingDroneAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCFoldingDroneAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction.3 implements DJIDataCallBack {
            final DJIRCRM500Abstraction meb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction.3(DJIRCRM500Abstraction dJIRCRM500Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    @Getter("RemainBufferSize")
    public void eB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.eE(dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Getter("HDMISystemSettingOutputEnabled")
    public void eC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Context context0 = ContextUtil.getContext();
        boolean z = false;
        if(context0 != null && context0.getContentResolver() != null) {
            String s = Settings.Global.getString(context0.getContentResolver(), "dji_hdmi_enabled");
            if(!TextUtils.isEmpty(s) && ("1".equals(s))) {
                z = true;
            }
            CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, Boolean.valueOf(z));
            return;
        }
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, Boolean.valueOf(false));
    }

    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction.1 extends BroadcastReceiver {
        final DJIRCRM500Abstraction meb;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction.1(DJIRCRM500Abstraction dJIRCRM500Abstraction0) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

}

