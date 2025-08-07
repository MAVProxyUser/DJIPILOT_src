package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.error.DJIBatteryError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataSmartBatteryGetBarCode;
import dji.midware.data.model.P3.DataSmartBatteryGetHistory;
import dji.midware.data.model.P3.DataSmartBatteryGetPushCellVoltage;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.data.model.P3.DataSmartBatteryGetSetSelfDischargeDays;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData.SmartBatteryType;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetDynamicData;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600MergeGetSingleStaticData;
import dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;

public class BatterySmartAbstraction extends BatteryAbstraction {
    public final String TAG;
    protected M600MergeGetSingleStaticData lQF;
    private static final int lQG;
    private static final long lQH;
    private final DJIParamAccessListener lQI;
    protected M600MergeGetDynamicData lQa;

    public BatterySmartAbstraction() {
        this.TAG = "DJISDKCacheSmartBatteryAbstraction";
        this.lQI = new DJIParamAccessListener() {
            final BatterySmartAbstraction lQJ;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
    }

    public void IIl(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.5 implements M600SingleStaticDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.5(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void IIll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.3 implements M600SingleStaticDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.3(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0) {
                return dataSmartBatteryGetStaticData$SmartBatteryType0 == SmartBatteryType.PM430Battery;
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void IIllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.26 implements DJIDataCallBack {
            final BatterySmartAbstraction lQJ;
            final DataSmartBatteryGetPushCellVoltage lQp;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.26(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSmartBatteryGetPushCellVoltage dataSmartBatteryGetPushCellVoltage0) {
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
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(this.lQp);
                }
            }
        }

    }

    public void IIlllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.25 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.25(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    @Getter("CellVoltages")
    public void Illllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            DataSmartBatteryGetPushCellVoltage dataSmartBatteryGetPushCellVoltage0 = DataSmartBatteryGetPushCellVoltage.getInstance();
            dataSmartBatteryGetPushCellVoltage0.setIndex(this.index + 1).setRequestPush(false);
            dataSmartBatteryGetPushCellVoltage0.start(new DJIDataCallBack(dataSmartBatteryGetPushCellVoltage0, dJISDKCacheHWAbstraction$InnerCallback0) {
                final BatterySmartAbstraction lQJ;
                final DataSmartBatteryGetPushCellVoltage lQp;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                    int[] arr_v = this.lQp.getVoltages();
                    if(arr_v == null) {
                        InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(Ccode.INVALID_PARAM));
                        }
                        return;
                    }
                    for(int v1 = 0; v1 < arr_v.length; ++v1) {
                        if(arr_v[v1] != 0) {
                            ArrayList arrayList0 = new ArrayList();
                            for(int v = 0; v < arr_v.length; ++v) {
                                int v2 = arr_v[v];
                                if(v2 == 0) {
                                    break;
                                }
                                arrayList0.add(Integer.valueOf(v2));
                            }
                            this.val$callback.onSuccess(((Integer[])arrayList0.toArray(new Integer[arrayList0.size()])));
                            return;
                        }
                    }
                }
            });
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Illllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.6 implements M600SingleStaticDataCallback {
            final InnerCallback lPZ;
            final BatterySmartAbstraction lQJ;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.6(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Illlllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.17 implements DJIDataCallBack {
            final BatterySmartAbstraction lQJ;
            final DataSmartBatteryGetHistory lQK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.17(BatterySmartAbstraction batterySmartAbstraction0, DataSmartBatteryGetHistory dataSmartBatteryGetHistory0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Illllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.18 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.18(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Illlllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.21 implements DJIDataCallBack {
            final BatterySmartAbstraction lQJ;
            final DataSmartBatteryGetSetSelfDischargeDays lQL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.21(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSmartBatteryGetSetSelfDischargeDays dataSmartBatteryGetSetSelfDischargeDays0) {
                BatterySmartAbstraction.this = batterySmartAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lQL = dataSmartBatteryGetSetSelfDischargeDays0;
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

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    @Getter("FirmwareVersion")
    public void Illllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.BATTERY);
        dataCommonGetVersion0.setDeviceModel(this.index);
        dataCommonGetVersion0.startForce(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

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
        });
    }

    public void O00000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.24 implements DJIDataCallBack {
            final BatterySmartAbstraction lQJ;
            final DataSmartBatteryGetStaticData lQN;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.24(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void O000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.16 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.16(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void O0000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.11 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.11(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
                if(dataSmartBatteryGetPushDynamicData0 == null) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback1 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback1 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback1.onFails(DJIError.BATTERY_GET_SMART_BATTERY_INFO_FAILED);
                    }
                }
                else {
                    boolean z = dataSmartBatteryGetPushDynamicData0.getBatteryHeatState() > 0;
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

    public void O00000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.10 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.10(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void O000000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.9 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.9(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }
        }

    }

    public void O0000000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.8 implements M600SingleStaticDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.8(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
                if(dataSmartBatteryGetStaticData0 == null) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback1 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback1 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback1.onFails(DJIBatteryError.GET_SMART_BATTERY_INFO_FAILED);
                    }
                }
                else {
                    long v = dataSmartBatteryGetStaticData0.getDesignCapacity();
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(Integer.valueOf(((int)v)));
                        return;
                    }
                }
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(ccode0));
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.15 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.15(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
                    int v = dataSmartBatteryGetPushDynamicData0.getRelativeCapacityPercentage();
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(Integer.valueOf(v));
                        return;
                    }
                }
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

    public void Wwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.14 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.14(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.13 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.13(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.12 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.12(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.7 implements M600DynamicDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.7(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600DynamicDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.4 implements M600SingleStaticDataCallback {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.4(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatterySmartAbstraction.this = batterySmartAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
                if(dataSmartBatteryGetStaticData0 == null) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback1 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback1 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback1.onFails(DJIBatteryError.GET_SMART_BATTERY_INFO_FAILED);
                    }
                }
                else {
                    int v = dataSmartBatteryGetStaticData0.getCycleTimes();
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(Integer.valueOf(v));
                        return;
                    }
                }
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Getter("LifetimeRemaining")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lQF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new M600SingleStaticDataCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSmartBatteryGetStaticData dataSmartBatteryGetStaticData0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.battery.merge.M600SingleStaticDataCallback
            public void onFailure(Ccode ccode0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.20 implements DJIDataCallBack {
            final BatterySmartAbstraction lQJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.20(BatterySmartAbstraction batterySmartAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatterySmartAbstraction batterySmartAbstraction0) {
    }

    static DJIParamAccessListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatterySmartAbstraction batterySmartAbstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatterySmartAbstraction batterySmartAbstraction0, String s, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.23 implements DJIDataCallBack {
            final BatterySmartAbstraction lQJ;
            final DataSmartBatteryGetBarCode lQM;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction.23(BatterySmartAbstraction batterySmartAbstraction0, DataSmartBatteryGetBarCode dataSmartBatteryGetBarCode0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJILog.d("DJISDKCacheSmartBatteryAbstraction", "M600 get serial number fail. index " + BatterySmartAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lQJ), new Object[0]);
                DJIError dJIError0 = DJIBatteryError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    protected boolean dSN() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void dej() {
        super.dej();
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lQI, this.index, new String[]{"DesignCapacity"});
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void destroy() {
    }
}

