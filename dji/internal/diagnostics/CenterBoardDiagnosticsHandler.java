package dji.internal.diagnostics;

import dji.midware.data.model.P3.DataCenterGetPushCheckStatus;
import dji.midware.util.DJIEventBusUtil;
import java.util.List;

public class CenterBoardDiagnosticsHandler extends DiagnosticsBaseHandler {
    private boolean juk;
    private boolean jul;
    private boolean jum;
    private boolean jun;
    private boolean juo;
    private boolean jup;

    public CenterBoardDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
        super(diagnosticsHandlerUpdateObserver0);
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

    public void onEvent3BackgroundThread(DataCenterGetPushCheckStatus dataCenterGetPushCheckStatus0) {
    }
}

