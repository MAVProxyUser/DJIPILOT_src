package dji.sdk.handheldcontroller;

import dji.common.handheld.HardwareState.Callback;
import dji.common.handheld.LEDCommand;
import dji.common.handheld.PowerMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataOsdGetPushPowerStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public abstract class HandheldController extends BaseComponent {
    protected static final String COMPONENT;
    protected static final int COMPONENT_INDEX;
    protected DJISDKCache cache;
    protected Callback hardwareStateCallback;
    protected dji.common.handheld.PowerMode.Callback powerModeCallback;

    public void Destroy() {
    }

    public abstract void controlLEDWithCommand(LEDCommand arg1, CompletionCallback arg2);

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.handheldcontroller.HandheldController.1 implements DJIDataCallBack {
            final CompletionCallbackWith val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdk.handheldcontroller.HandheldController.1(HandheldController handheldController0, DataCommonGetVersion dataCommonGetVersion0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public abstract void getStickGimbalControlEnabled(CompletionCallbackWith arg1);

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushPowerStatus dataOsdGetPushPowerStatus0) {
        if(this.powerModeCallback != null) {
            if(!dataOsdGetPushPowerStatus0.getIsPowerOff()) {
                this.powerModeCallback.onUpdate(PowerMode.find(dataOsdGetPushPowerStatus0.getPowerStatus()));
                return;
            }
            this.powerModeCallback.onUpdate(PowerMode.OFF);
        }
    }

    public void setHardwareStateCallback(Callback hardwareState$Callback0) {
    }

    public abstract void setPowerMode(PowerMode arg1, CompletionCallback arg2);

    public void setPowerModeCallback(dji.common.handheld.PowerMode.Callback powerMode$Callback0) {
    }

    public abstract void setStickGimbalControlEnabled(boolean arg1, CompletionCallback arg2);
}

