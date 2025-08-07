package dji.internal.mock.abstractions;

import dji.common.airlink.WifiDataRate;
import dji.common.error.DJIAirLinkError;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Func1;

public class MockWifiLinkFoldingDroneAbstraction extends DJIWifiLinkFoldingDroneAbstraction {
    private int channel;
    private int jFU;
    private WifiDataRate jFV;
    private boolean jFz;

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0) {
        int v = mockWifiLinkFoldingDroneAbstraction0.jFU;
        mockWifiLinkFoldingDroneAbstraction0.jFU = v + 1;
        return v;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0, Object object0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    @Setter("DataRate")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WifiDataRate wifiDataRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(wifiDataRate0 != null && !wifiDataRate0.equals(WifiDataRate.UNKNOWN)) {
            this.jFV = wifiDataRate0;
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
            }
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_PARAM_ILLEGAL);
        }
    }

    private void det() {

        class dji.internal.mock.abstractions.MockWifiLinkFoldingDroneAbstraction.1 implements Func1 {
            final MockWifiLinkFoldingDroneAbstraction jFW;

            dji.internal.mock.abstractions.MockWifiLinkFoldingDroneAbstraction.1(MockWifiLinkFoldingDroneAbstraction mockWifiLinkFoldingDroneAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}

