package dji.internal.mock;

import dji.internal.mock.abstractions.MockGimbalAbstraction;
import dji.internal.mock.abstractions.MockLB1AirLinkAbstraction;
import dji.internal.mock.abstractions.MockWifiLinkFoldingDroneAbstraction;
import dji.log.DJILog;
import dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer;
import dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction;
import dji.sdksharedlib.hardware.extension.DJISDKCacheAutoGetterVerifier;
import dji.sdksharedlib.listener.DJISDKCacheListenerLayer;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.concurrent.ConcurrentHashMap;

public class MockDJISDKCacheHWAbstractionLayer extends DJISDKCacheHWAbstractionLayer {
    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
        DJILog.d(this.TAG, "init in MockDJISDKCacheHWAbstractionLayer", new Object[0]);
        this.storeLayer = dJISDKCacheStoreLayer0;
        this.lMM = new ConcurrentHashMap();
        this.ddR();
        this.lMN = new DJISDKCacheAutoGetterVerifier();
        this.lMN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, dJISDKCacheListenerLayer0);
    }

    public void ddP() {
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddR() {
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddS() {
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddT() {
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddU() {
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddV() {
        this.AX("Gimbal");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, "Gimbal", MockGimbalAbstraction.class);
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddW() {
        DJILog.d("Mock AirLink", "addAirLinkAbstraction", new Object[0]);
        this.AX("AirLink");
        try {
            MockLB1AirLinkAbstraction mockLB1AirLinkAbstraction0 = new MockLB1AirLinkAbstraction();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIAirLinkAbstraction(new MockWifiLinkFoldingDroneAbstraction(), mockLB1AirLinkAbstraction0));
            DJILog.d("Mock AirLink", "Done adding abstraction", new Object[0]);
        }
        catch(Exception exception0) {
            DJILog.d("Mock AirLink", "DJISDKCacheHWAbstractionLayer addAbstraction Exception  : AirLink" + DJILog.exceptionToString(exception0), new Object[0]);
        }
    }

    @Override  // dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer
    public void ddX() {
    }

    public void wf(String s) {
    }
}

