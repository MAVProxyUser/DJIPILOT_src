package com.dji.active.controller;

import android.content.Context;
import com.dji.active.ActivateUtils;
import com.dji.active.ActiveInjectManager;
import com.dji.active.model.DJIActiveFailType;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIActiveSnModel;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataBatteryActiveStatus;
import dji.midware.data.model.P3.DataBatteryBoxActiveStatus;
import dji.midware.data.model.P3.DataCameraActiveStatus;
import dji.midware.data.model.P3.DataFlycActiveStatus;
import dji.midware.data.model.P3.DataGimbalActiveStatus;
import dji.midware.data.model.P3.DataGlassActiveStatus;
import dji.midware.data.model.P3.DataGpsActiveStatus;
import dji.midware.data.model.P3.DataOsdActiveStatus;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.DJIActiveVersion;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.RepeatDataBase;
import java.util.Set;

public class BaseActiveDeviceController {
    public interface DJIActiveDeviceListener {
        void GU();

        void onSuccess();
    }

    private final String TAG;
    protected int bGA;
    protected int bGB;
    protected int bGC;
    protected boolean bGD;
    protected DataBatteryActiveStatus bGE;
    protected DataGlassActiveStatus bGF;
    protected DataGimbalActiveStatus bGG;
    protected DataGpsActiveStatus bGH;
    protected DJIMultiBatteryActiveManager bGI;
    protected DJIActiveDeviceListener bGJ;
    protected Set bGK;
    protected Set bGL;
    protected DJIActiveSnModel bGM;
    protected DJIActiveFailType bGN;
    protected DataCameraActiveStatus cameraActiveStatus;
    private int day;
    protected DataFlycActiveStatus flycActiveStatus;
    private int hour;
    protected boolean isOnline;
    private int min;
    private int month;
    protected DataOsdActiveStatus rcActiveStatus;
    private int second;
    private int year;

    public BaseActiveDeviceController(Context context0, DJIActiveDeviceListener baseActiveDeviceController$DJIActiveDeviceListener0) {
    }

    public DJIActiveFailType GV() {
    }

    private void GW() {
    }

    private void Wwwwwwwwwwwwwwwwww(String s, int v) {

        class com.dji.active.controller.BaseActiveDeviceController.4 implements DJIDataCallBack {
            final BaseActiveDeviceController bGO;

            com.dji.active.controller.BaseActiveDeviceController.4(BaseActiveDeviceController baseActiveDeviceController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwww(String s, int v) {

        class com.dji.active.controller.BaseActiveDeviceController.2 implements DJIDataCallBack {
            final BaseActiveDeviceController bGO;

            com.dji.active.controller.BaseActiveDeviceController.2(BaseActiveDeviceController baseActiveDeviceController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.bGO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.CAMERA);
                DJILogHelper.getInstance().LOGD(BaseActiveDeviceController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGO), "setactive camera success", false, true);
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
        return baseActiveDeviceController0.year;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
        this.bGM = dJIActiveSnModel0;
        this.bGA = dJIActiveSnModel0.item.size();
        this.bGB = 0;
        this.bGC = 0;
        if((ServiceManager.getInstance().isConnected()) && this.bGM.item != null) {
            for(Object object0: this.bGM.item) {
                DJISnModel dJIActiveSnModel$DJISnModel0 = (DJISnModel)object0;
                switch(dJIActiveSnModel$DJISnModel0.enabled) {
                    case 1: 
                    case 2: {
                        goto label_11;
                    }
                }
                continue;
            label_11:
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveSnModel$DJISnModel0.deviceType, dJIActiveSnModel$DJISnModel0.sn, dJIActiveSnModel$DJISnModel0.timestamp, dJIActiveSnModel$DJISnModel0.deviceIndex);
            }
            return;
        }
        this.bGN = DJIActiveFailType.NoConnectMc;
        DJIActiveDeviceListener baseActiveDeviceController$DJIActiveDeviceListener0 = this.bGJ;
        if(baseActiveDeviceController$DJIActiveDeviceListener0 != null) {
            baseActiveDeviceController$DJIActiveDeviceListener0.GU();
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0, DeviceType deviceType0) {
        baseActiveDeviceController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deviceType0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
        ++this.bGC;
        ActivateUtils.log(("activeFailOne activeFailNum:" + this.bGC));
        this.GW();
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveDeviceController baseActiveDeviceController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, long v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DataCommonActiveGetVer dataCommonActiveGetVer0 = new DataCommonActiveGetVer();
        dataCommonActiveGetVer0.Wwwwwww(deviceType0);
        dataCommonActiveGetVer0.start(new DJIDataCallBack(commonCallbacks$CompletionCallbackWith0, dataCommonActiveGetVer0, deviceType0) {
            final BaseActiveDeviceController bGO;
            final DataCommonActiveGetVer bGV;
            final DeviceType bGW;
            final CompletionCallbackWith val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(this.bGV.dxY());
            }
        });
    }

    private void af(String s) {

        class com.dji.active.controller.BaseActiveDeviceController.1 implements DJIDataCallBack {
            final BaseActiveDeviceController bGO;

            com.dji.active.controller.BaseActiveDeviceController.1(BaseActiveDeviceController baseActiveDeviceController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.bGO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.FLYC);
                DJILogHelper.getInstance().LOGD(BaseActiveDeviceController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGO), "setactive Flyc success", false, true);
            }
        }

    }

    private void ag(String s) {
        this.bGF.setType(TYPE.SET).setActiveStatus(true).setSN(s).setYear(this.year).setMonth(this.month).setDay(this.day).setHour(this.hour).setMin(this.min).setSecond(this.second).setAc(ActiveInjectManager.getInstance.getActiveInject().getCc());
        new RepeatDataBase(this.bGF, new DJIDataCallBack() {
            final BaseActiveDeviceController bGO;

            {
                BaseActiveDeviceController.this = baseActiveDeviceController0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {

                class com.dji.active.controller.BaseActiveDeviceController.3.1 implements DJIDataCallBack {
                    final com.dji.active.controller.BaseActiveDeviceController.3 bGP;

                    com.dji.active.controller.BaseActiveDeviceController.3.1(com.dji.active.controller.BaseActiveDeviceController.3 baseActiveDeviceController$30) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                BaseActiveDeviceController.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.GLASS);
                ActivateUtils.log("setactive glass success !!!!!!!!!!!!!!!!!");
            }
        }).start();
    }

    private void ah(String s) {

        class com.dji.active.controller.BaseActiveDeviceController.5 implements DJIDataCallBack {
            final BaseActiveDeviceController bGO;

            com.dji.active.controller.BaseActiveDeviceController.5(BaseActiveDeviceController baseActiveDeviceController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(ActiveInjectManager.getInstance.getActiveInject().Gx()) {
                    this.bGO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.OFDM);
                }
                else {
                    this.bGO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.OSD);
                }
                ActivateUtils.log("setactive rc success");
            }
        }

    }

    private void ai(String s) {

        class com.dji.active.controller.BaseActiveDeviceController.6 implements DJIDataCallBack {
            final BaseActiveDeviceController bGO;

            com.dji.active.controller.BaseActiveDeviceController.6(BaseActiveDeviceController baseActiveDeviceController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void aj(String s) {

        class com.dji.active.controller.BaseActiveDeviceController.7 implements DJIDataCallBack {
            final BaseActiveDeviceController bGO;

            com.dji.active.controller.BaseActiveDeviceController.7(BaseActiveDeviceController baseActiveDeviceController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                BaseActiveDeviceController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGO, DeviceType.GPS);
                ActivateUtils.log(("setactive rtk fail err: " + DJIError.getDJIError(ccode0)));
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void ak(String s) {

        class com.dji.active.controller.BaseActiveDeviceController.8 implements CompletionCallbackWith {
            final BaseActiveDeviceController bGO;
            final String bGQ;

            com.dji.active.controller.BaseActiveDeviceController.8(BaseActiveDeviceController baseActiveDeviceController0, String s) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveVersion dataAbstractGetPushActiveStatus$DJIActiveVersion0) {
                DataBatteryBoxActiveStatus dataBatteryBoxActiveStatus0 = new DataBatteryBoxActiveStatus();
                dataBatteryBoxActiveStatus0.setVersion(dataAbstractGetPushActiveStatus$DJIActiveVersion0);
                dataBatteryBoxActiveStatus0.setType(TYPE.GET);
                dataBatteryBoxActiveStatus0.start(new DJIDataCallBack(dataBatteryBoxActiveStatus0, dataAbstractGetPushActiveStatus$DJIActiveVersion0) {
                    final DataBatteryBoxActiveStatus bGR;
                    final DJIActiveVersion bGS;
                    final com.dji.active.controller.BaseActiveDeviceController.8 bGT;

                    {
                        com.dji.active.controller.BaseActiveDeviceController.8.this = baseActiveDeviceController$80;
                        this.bGR = dataBatteryBoxActiveStatus0;
                        this.bGS = dataAbstractGetPushActiveStatus$DJIActiveVersion0;
                        super();
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {

                        class com.dji.active.controller.BaseActiveDeviceController.8.1.1 implements DJIDataCallBack {
                            final com.dji.active.controller.BaseActiveDeviceController.8.1 bGU;

                            com.dji.active.controller.BaseActiveDeviceController.8.1.1(com.dji.active.controller.BaseActiveDeviceController.8.1 baseActiveDeviceController$8$10) {
                            }

                            @Override  // dji.midware.interfaces.DJIDataCallBack
                            public void onFailure(Ccode ccode0) {
                            }

                            @Override  // dji.midware.interfaces.DJIDataCallBack
                            public void onSuccess(Object object0) {
                            }
                        }

                    }
                });
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIActiveVersion)object0));
            }
        }

    }

    public void g(boolean z) {
    }

    class com.dji.active.controller.BaseActiveDeviceController.10 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;

        static {
        }
    }

}

