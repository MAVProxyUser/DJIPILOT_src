package dji.internal.diagnostics;

import dji.common.healthmanager.FaultInfoPack;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;

public class HealthManagerDiagnosticsHandler extends DiagnosticsBaseHandler {
    private FaultInfoPack jvR;
    private DJIParamAccessListener listener;

    public HealthManagerDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    static FaultInfoPack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HealthManagerDiagnosticsHandler healthManagerDiagnosticsHandler0, FaultInfoPack faultInfoPack0) {
        healthManagerDiagnosticsHandler0.jvR = faultInfoPack0;
        return faultInfoPack0;
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaultInfoPack faultInfoPack0) {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }

    class dji.internal.diagnostics.HealthManagerDiagnosticsHandler.1 implements DJIParamAccessListener {
        final HealthManagerDiagnosticsHandler jvS;

        dji.internal.diagnostics.HealthManagerDiagnosticsHandler.1() {
            HealthManagerDiagnosticsHandler.this = healthManagerDiagnosticsHandler0;
            super();
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

