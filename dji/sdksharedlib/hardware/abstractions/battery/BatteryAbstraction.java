package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.battery.BatteryState.Builder;
import dji.common.battery.WarningRecord;
import dji.common.error.DJIBatteryError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBatteryGetPushCheckStatus;
import dji.midware.data.model.P3.DataCenterGetBatteryHistory;
import dji.midware.data.model.P3.DataCenterGetBatteryProductDate;
import dji.midware.data.model.P3.DataCenterGetBoardNumber;
import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon;
import dji.midware.data.model.P3.DataCenterGetSelfDischarge;
import dji.midware.data.model.P3.DataCenterSelfDischarge;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class BatteryAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;
    protected static final float gFh;
    protected boolean lPR;
    protected int lPS;
    protected DataSmartBatteryGetPushDynamicData lPT;
    protected DataSmartBatteryGetStaticData lPU;
    Integer[] lPV;
    private Builder stateBuilder;

    public void Illllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.9 implements Runnable {
            final BatteryAbstraction lPW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.9(BatteryAbstraction batteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void Illllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.7 implements DJIDataCallBack {
            final BatteryAbstraction lPW;
            final InnerCallback lPZ;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.7(BatteryAbstraction batteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.lPZ;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(DataCenterGetBatteryProductDate.getInstance().getProductionCDate());
                }
            }
        }

    }

    @Getter("HistoricalWarningRecords")
    public void Illlllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCenterGetBatteryHistory.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryAbstraction lPW;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("LatestWarningRecord")
    public void Illllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBatteryGetPushCheckStatus dataBatteryGetPushCheckStatus0 = DataBatteryGetPushCheckStatus.getInstance();
        if(dataBatteryGetPushCheckStatus0 == null && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(Ccode.GET_PARAM_FAILED));
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(new WarningRecord((dataBatteryGetPushCheckStatus0.getFirstDischargeStatus()) || (dataBatteryGetPushCheckStatus0.getSecondDischargeStatus()), (dataBatteryGetPushCheckStatus0.getFirstOverheatStatus()) || (dataBatteryGetPushCheckStatus0.getSecondOverheatStatus()), (dataBatteryGetPushCheckStatus0.getFirstLowheatStatus()) || (dataBatteryGetPushCheckStatus0.getSecondLowheatStatus()), dataBatteryGetPushCheckStatus0.getDischargeShortCircuit(), dataBatteryGetPushCheckStatus0.getCustomDischarge(), dataBatteryGetPushCheckStatus0.getUnderVoltageBatteryCellIndex(), dataBatteryGetPushCheckStatus0.getDamagedBatteryCellIndex()));
        }
    }

    public void Illlllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.4 implements DJIDataCallBack {
            final BatteryAbstraction lPW;
            final DataCenterGetSelfDischarge lPX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.4(BatteryAbstraction batteryAbstraction0, DataCenterGetSelfDischarge dataCenterGetSelfDischarge0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.5 implements DJIDataCallBack {
            final BatteryAbstraction lPW;
            final DataCenterSelfDischarge lPY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.5(DataCenterSelfDischarge dataCenterSelfDischarge0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatteryAbstraction.this = batteryAbstraction0;
                this.lPY = dataCenterSelfDischarge0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.1 implements DJIDataCallBack {
            final BatteryAbstraction lPW;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.1(DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatteryAbstraction.this = batteryAbstraction0;
                this.val$dcgv = dataCommonGetVersion0;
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

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected boolean Kkkkkkkkkkkkkkkkk(short v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.2 implements DJIDataCallBack {
            final BatteryAbstraction lPW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.2(BatteryAbstraction batteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.3 implements DJIDataCallBack {
            final BatteryAbstraction lPW;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction.3(BatteryAbstraction batteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryAbstraction batteryAbstraction0) {
        return batteryAbstraction0.index;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryAbstraction batteryAbstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryAbstraction batteryAbstraction0, String s, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
        DataCenterGetBoardNumber.getInstance().start(new DJIDataCallBack(v, dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryAbstraction lPW;
            final InnerCallback val$callback;
            final int val$state;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected Class dSM() {
    }

    protected boolean dSN() {
        return false;
    }

    protected boolean dSO() {
    }

    protected boolean dSP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dSh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    protected boolean isSmartBattery() {
    }

    public void onEvent3BackgroundThread(DataCenterGetPushBatteryCommon dataCenterGetPushBatteryCommon0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }
}

