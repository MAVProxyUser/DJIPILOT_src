package dji.sdksharedlib.hardware.abstractions.airlink.wifi;

import dji.common.airlink.WiFiFrequencyBand;
import dji.common.airlink.WifiDataRate;
import dji.common.error.DJIAirLinkError;
import dji.common.error.DJIError;
import dji.common.util.AirLinkUtils;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataWifiGetChannelList;
import dji.midware.data.model.P3.DataWifiGetPushSignal;
import dji.midware.data.model.P3.DataWifiGetPushSweepFrequency;
import dji.midware.data.model.P3.DataWifiGetWifiCurCodeRate;
import dji.midware.data.model.P3.DataWifiGetWifiFreqMode;
import dji.midware.data.model.P3.DataWifiSetModeChannel;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.subscription.WifiFoldingDroneRSSISubscription;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.keycatalog.airlink.WifiLinkKeys;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIWifiLinkFoldingDroneAbstraction extends DJIWifiLinkGroundAbstraction {
    public class RSSIEventHandler {
        final DJIWifiLinkFoldingDroneAbstraction lPy;

        public RSSIEventHandler(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0) {
        }

        public void onEvent3BackgroundThread(DataWifiGetPushSweepFrequency dataWifiGetPushSweepFrequency0) {
        }
    }

    protected WifiFoldingDroneRSSISubscription lPv;
    protected RSSIEventHandler lPw;
    protected boolean lPx;

    public void Illlllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.5 implements DJIDataCallBack {
            final DJIWifiLinkFoldingDroneAbstraction lPy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.5(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIWifiLinkFoldingDroneAbstraction.this = dJIWifiLinkFoldingDroneAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Integer integer0 = DataWifiGetChannelList.getInstance().getCurChannel();
                DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getWiFiAirLinkKey("ChannelNumber");
                DJIWifiLinkFoldingDroneAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction.this, integer0, dJISDKCacheKey0);
                Integer[] arr_integer = DJIWifiLinkFoldingDroneAbstraction.this.dSL();
                CallbackUtils.onSuccess(this.val$callback, arr_integer);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction
    public void Kkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.3 implements DJIDataCallBack {
            final DJIWifiLinkFoldingDroneAbstraction lPy;
            final DataWifiGetWifiFreqMode lPz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.3(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataWifiGetWifiFreqMode dataWifiGetWifiFreqMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.8 implements InnerCallback {
            final DJIWifiLinkFoldingDroneAbstraction lPy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.8(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("ChannelNumber")
    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            DataWifiGetChannelList.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIWifiLinkFoldingDroneAbstraction lPy;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    DJIError dJIError0 = DJIAirLinkError.getDJIError(ccode0);
                    this.val$callback.onFails(dJIError0);
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.7 implements DJIDataCallBack {
            final DataWifiGetWifiCurCodeRate lPA;
            final DJIWifiLinkFoldingDroneAbstraction lPy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataWifiGetWifiCurCodeRate dataWifiGetWifiCurCodeRate0) {
                DJIWifiLinkFoldingDroneAbstraction.this = dJIWifiLinkFoldingDroneAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lPA = dataWifiGetWifiCurCodeRate0;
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

    protected int Tg(int v) {
        if(this.lPx) {
            if(v <= 40) {
                return 0;
            }
            return v >= 0x88 ? 100 : v - 40;
        }
        return v;
    }

    private Integer[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        dJIWifiLinkFoldingDroneAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, String s) {
        return dJIWifiLinkFoldingDroneAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    @Setter("ChannelNumber")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getWiFiAirLinkKey("FrequencyBand"));
        WiFiFrequencyBand wiFiFrequencyBand0 = dJISDKCacheParamValue0 == null ? WiFiFrequencyBand.UNKNOWN : ((WiFiFrequencyBand)dJISDKCacheParamValue0.getData());
        if(wiFiFrequencyBand0 == WiFiFrequencyBand.UNKNOWN) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_EXECUTION_FAILED);
            }
            return;
        }
        if(!AirLinkUtils.getValidChannelsForFrequencyBand(wiFiFrequencyBand0).contains(Integer.valueOf(v))) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        WiFiFrequencyBand wiFiFrequencyBand1 = AirLinkUtils.getValidFrequencyBandForChannel(v);
        if(wiFiFrequencyBand1 == WiFiFrequencyBand.UNKNOWN) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        DataWifiSetModeChannel.getInstance().Qk(wiFiFrequencyBand1.value()).Ql(v).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIWifiLinkFoldingDroneAbstraction lPy;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiFrequencyBand wiFiFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.2 implements InnerCallback {
            final DJIWifiLinkFoldingDroneAbstraction lPy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.2(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WifiDataRate wifiDataRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.1 implements DJIParamAccessListener {
            final DJIWifiLinkFoldingDroneAbstraction lPy;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction.1(DJIWifiLinkFoldingDroneAbstraction dJIWifiLinkFoldingDroneAbstraction0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    protected Integer[] dSL() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(WifiLinkKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataWifiGetPushSignal dataWifiGetPushSignal0) {
        if(dataWifiGetPushSignal0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.Tg(dataWifiGetPushSignal0.getSignal())), this.AY("DownlinkSignalQuality"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.Tg(dataWifiGetPushSignal0.getSignal())), this.AY("UplinkSignalQuality"));
        }
    }
}

