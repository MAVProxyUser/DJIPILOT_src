package dji.sdksharedlib.hardware.abstractions.basestation;

import android.text.TextUtils;
import dji.common.basestation.BaseStationBatteryState.Builder;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.CallbackUtils;
import dji.internal.version.DJIVersionRTKBs;
import dji.internal.version.VersionController;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataGpsActiveStatus;
import dji.midware.data.model.P3.DataRTKGetMultiParam;
import dji.midware.data.model.P3.DataRTKGetPushBaseStationStateInfo;
import dji.midware.data.model.P3.DataRTKSetMultiParam;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.DJIActiveVersion;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIBaseStationAbstraction extends DJISDKCacheHWAbstraction {
    private static final int lPH;
    private static final String lPI;
    private static final int lPJ;
    private static final int lPK;
    private static final String lPL;

    static {
    }

    @Getter("FirmwareVersion")
    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJIVersionRTKBs dJIVersionRTKBs0 = VersionController.getInstance().dhq();
        String s = dJIVersionRTKBs0 == null ? null : dJIVersionRTKBs0.getVersion();
        if(!TextUtils.isEmpty(s)) {
            CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, s);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_TIMEOUT);
    }

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.4 implements DJIDataCallBack {
            final DataCommonActiveGetVer bGV;
            final DJIBaseStationAbstraction lPN;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.4(DJIBaseStationAbstraction dJIBaseStationAbstraction0, DataCommonActiveGetVer dataCommonActiveGetVer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJIActiveVersion dataAbstractGetPushActiveStatus$DJIActiveVersion0 = this.bGV.dxY();
                DataGpsActiveStatus.getInstance().setType(TYPE.GET).setVersion(dataAbstractGetPushActiveStatus$DJIActiveVersion0).start(new DJIDataCallBack() {
                    final dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.4 lPP;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        String s = DataGpsActiveStatus.getInstance().getPushSN();
                        CallbackUtils.onSuccess(this.lPP.val$callback, s);
                    }
                });
            }
        }

    }

    public void Illlllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.3 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final DJIBaseStationAbstraction lPN;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.3(DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIBaseStationAbstraction.this = dJIBaseStationAbstraction0;
                this.lPM = dataRTKSetMultiParam0;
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

    public void Illllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.2 implements DJIDataCallBack {
            final DJIBaseStationAbstraction lPN;
            final DataRTKGetMultiParam lPO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.2(DJIBaseStationAbstraction dJIBaseStationAbstraction0, DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected static String Sssss(double f) {
        DecimalFormat decimalFormat0 = new DecimalFormat();
        decimalFormat0.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.US));
        decimalFormat0.setMaximumFractionDigits(9);
        decimalFormat0.setGroupingSize(0);
        decimalFormat0.setRoundingMode(RoundingMode.FLOOR);
        return decimalFormat0.format(f);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.1 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final DJIBaseStationAbstraction lPN;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction.1(DJIBaseStationAbstraction dJIBaseStationAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        this.onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData.getInstance());
        this.onEvent3BackgroundThread(DataRTKGetPushBaseStationStateInfo.getInstance());
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataRTKGetPushBaseStationStateInfo dataRTKGetPushBaseStationStateInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
        if((dataSmartBatteryGetPushDynamicData0.isGetted()) && (dataSmartBatteryGetPushDynamicData0.isSentByBaseStation())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().voltage(dataSmartBatteryGetPushDynamicData0.getVoltage()).capacityPercent(dataSmartBatteryGetPushDynamicData0.getRelativeCapacityPercentage()).current(dataSmartBatteryGetPushDynamicData0.getCurrent()).temperature(((float)(((double)dataSmartBatteryGetPushDynamicData0.getTemperature()) / 10.0))).build(), this.AY("BaseStationBatteryState"));
        }
    }
}

