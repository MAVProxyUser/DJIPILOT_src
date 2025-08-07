package dji.internal.diagnostics;

import dji.midware.data.model.P3.DataGimbalGetPushCheckStatus;
import dji.midware.util.DJIEventBusUtil;
import java.util.List;

public class GimbalDiagnosticsHandler extends DiagnosticsBaseHandler {
    private int gimbalIndex;
    private boolean jvD;
    private boolean jvJ;
    private boolean jvK;
    private boolean jvL;
    private boolean jvM;
    private boolean jvN;
    private boolean jvO;
    private boolean jvP;
    private boolean jvQ;
    private boolean jvt;

    public GimbalDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    public GimbalDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0, int v) {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
        DJIEventBusUtil.fj(this);
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushCheckStatus dataGimbalGetPushCheckStatus0) {
    }
}

