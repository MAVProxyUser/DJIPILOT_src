package com.dji.active.controller;

import android.content.Context;
import com.dji.active.ActivateUtils;
import com.dji.active.ActiveInjectManager;
import com.dji.active.model.DJIActiveFailType;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIActiveSnModel;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataEagleActiveStatus;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.List;
import java.util.Map;

public class EagleActiveDeviceController extends BaseActiveDeviceController {
    private Map bIY;
    private Map bIZ;
    private static final Object mLock;

    static {
    }

    public EagleActiveDeviceController(Context context0, DJIActiveDeviceListener baseActiveDeviceController$DJIActiveDeviceListener0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(List list0) {
    }

    @Override  // com.dji.active.controller.BaseActiveDeviceController
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
        DataEagleActiveStatus dataEagleActiveStatus0 = new DataEagleActiveStatus();
        dataEagleActiveStatus0.setType(TYPE.EagleSet);
        dataEagleActiveStatus0.setData(dJIActiveSnModel$DJISnModel0.data);
        dataEagleActiveStatus0.start(new DJIDataCallBack(DataEagleActiveStatus.getActiveDeviceType(dJIActiveSnModel$DJISnModel0.data), dJIActiveSnModel$DJISnModel0) {
            final DeviceType bGW;
            final DJISnModel bJa;
            final EagleActiveDeviceController bJb;

            {
                EagleActiveDeviceController.this = eagleActiveDeviceController0;
                this.bGW = deviceType0;
                this.bJa = dJIActiveSnModel$DJISnModel0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                ActivateUtils.log(("########## set to eagle failure result=" + ccode0 + ". DType=" + this.bGW + " sn=" + this.bJa.sn));
                if(ccode0 == Ccode.INVALID_PARAM) {
                    EagleActiveDeviceController.this.bGN = DJIActiveFailType.ErrorSN;
                }
                else if(ccode0 == Ccode.INVALID_CMD) {
                    EagleActiveDeviceController.this.bGN = DJIActiveFailType.ErrorSN;
                }
                else if(ccode0 == Ccode.TIMEOUT_REMOTE) {
                    EagleActiveDeviceController.this.bGN = DJIActiveFailType.NoConnectMc;
                }
                else {
                    EagleActiveDeviceController.this.bGN = DJIActiveFailType.LocalMcFail;
                }
                EagleActiveDeviceController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EagleActiveDeviceController.this, this.bGW, this.bJa.sn, false);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EagleActiveDeviceController eagleActiveDeviceController0, DeviceType deviceType0, String s, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, String s, boolean z) {
        ActivateUtils.log(("eagle finish type=" + deviceType0 + " sn=" + s + " result=" + z + " total=" + this.bGA));
        Object object0 = EagleActiveDeviceController.mLock;
        __monitor_enter(object0);
        if(z) {
            goto label_7;
        }
        else {
            try {
                if(DJIActiveLauncher.getInstance().eC(deviceType0.value())) {
                    this.bIZ.put(s, deviceType0);
                }
                else {
                label_7:
                    this.bIY.put(s, deviceType0);
                }
            label_8:
                if(this.bIY.size() + this.bIZ.size() >= this.bGA) {
                    if(this.bIY.size() == this.bGA) {
                        if(this.bGJ != null) {
                            this.bGJ.onSuccess();
                        }
                    }
                    else if(this.bGJ != null) {
                        this.bGJ.GU();
                    }
                }
                __monitor_exit(object0);
                return;
            label_18:
                __monitor_exit(object0);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_18;
            }
        }
        goto label_8;
    }

    private void aq(String s) {
        if(ActiveInjectManager.getInstance.getActiveInject().GJ()) {
            ActivateUtils.log(s);
        }
    }
}

