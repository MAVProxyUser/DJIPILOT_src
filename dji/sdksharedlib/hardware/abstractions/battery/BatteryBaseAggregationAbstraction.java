package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.battery.BatteryUtils;
import dji.common.error.DJIBatteryError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetMultBatteryInfo;
import dji.midware.data.model.P3.DataSmartBatteryGetPushCellVoltage;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetDynamicData;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetGroupData;
import dji.sdksharedlib.keycatalog.BatteryKeys;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class BatteryBaseAggregationAbstraction extends DJISDKCacheHWAbstraction implements DJIParamAccessListener {
    private static String TAG;
    private int index;
    private M600MergeGetDynamicData lQa;
    private M600MergeGetGroupData lQb;

    static {
    }

    public void IIlllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.12 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.12(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void IIllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.11 implements DJIDataCallBack {
            final BatteryBaseAggregationAbstraction lQc;
            final DataSmartBatteryGetPushCellVoltage lQp;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.11(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSmartBatteryGetPushCellVoltage dataSmartBatteryGetPushCellVoltage0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void IIlllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.10 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.10(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatteryBaseAggregationAbstraction.this = batteryBaseAggregationAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Il(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.9 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.9(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Ill(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.8 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatteryBaseAggregationAbstraction.this = batteryBaseAggregationAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
                if(dataSmartBatteryGetPushDynamicData0 == null) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback1 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback1 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback1.onFails(DJIBatteryError.GET_SMART_BATTERY_INFO_FAILED);
                    }
                }
                else {
                    boolean z = BatteryUtils.isErrorBatteryStatus(dataSmartBatteryGetPushDynamicData0.getStatus(), 6);
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(Boolean.valueOf(z));
                        return;
                    }
                }
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Illl(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.7 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.7(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(ccode0));
                }
            }
        }

    }

    public void Illll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.6 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.6(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Getter("IsAnyBatteryDisconnected")
    public void Illlll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lQa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new M600DynamicDataCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        });
    }

    public void Illllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.4 implements M600GroupDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.4(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetMultBatteryInfo dataSmartBatteryGetMultBatteryInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Getter("NumberOfConnectedBatteries")
    public void Illlllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lQb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new M600GroupDataCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            {
                BatteryBaseAggregationAbstraction.this = batteryBaseAggregationAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetMultBatteryInfo dataSmartBatteryGetMultBatteryInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback
            public void onFailure(Ccode ccode0) {
            }
        });
    }

    public void Illllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.2 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.2(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Illlllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.1 implements M600DynamicDataCallback {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.1(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
                if(dataSmartBatteryGetPushDynamicData0 != null) {
                    int v = dataSmartBatteryGetPushDynamicData0.getVoltage();
                    int v1 = dataSmartBatteryGetPushDynamicData0.getCurrent();
                    int v2 = dataSmartBatteryGetPushDynamicData0.getFullCapacity();
                    int v3 = dataSmartBatteryGetPushDynamicData0.getRemainCapacity();
                    int v4 = dataSmartBatteryGetPushDynamicData0.getRelativeCapacityPercentage();
                    int v5 = (int)(((double)dataSmartBatteryGetPushDynamicData0.getTemperature()) / 10.0);
                    long v6 = dataSmartBatteryGetPushDynamicData0.getStatus();
                    BatteryBaseAggregationAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lQc).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new M600GroupDataCallback(v, v1, v3, v2, v4, v5, (BatteryUtils.isErrorBatteryStatus(v6, 4)) || (BatteryUtils.isErrorBatteryStatus(v6, 3)), BatteryUtils.isErrorBatteryStatus(v6, 5), BatteryUtils.isErrorBatteryStatus(v6, 6), (BatteryUtils.isErrorBatteryStatus(v6, 1)) || (BatteryUtils.isErrorBatteryStatus(v6, 2)), BatteryUtils.isErrorBatteryStatus(v6, 7)) {
                        final int lQd;
                        final int lQe;
                        final int lQf;
                        final int lQg;
                        final int lQh;
                        final int lQi;
                        final boolean lQj;
                        final boolean lQk;
                        final boolean lQl;
                        final boolean lQm;
                        final boolean lQn;
                        final dji.sdksharedlib.hardware.abstractions.battery.BatteryBaseAggregationAbstraction.1 lQo;

                        @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback
                        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetMultBatteryInfo dataSmartBatteryGetMultBatteryInfo0) {
                        }

                        @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600GroupDataCallback
                        public void onFailure(Ccode ccode0) {
                        }
                    });
                    return;
                }
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.GET_SMART_BATTERY_INFO_FAILED);
                }
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Getter("Current")
    public void Wwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lQa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new M600DynamicDataCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryBaseAggregationAbstraction lQc;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }
        });
    }

    static M600MergeGetGroupData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBaseAggregationAbstraction batteryBaseAggregationAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void dSQ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(BatteryKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    void registerListener() {
    }

    public void unregisterListener() {
    }
}

