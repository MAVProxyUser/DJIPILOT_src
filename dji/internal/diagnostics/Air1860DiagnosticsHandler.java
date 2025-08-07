package dji.internal.diagnostics;

import dji.midware.data.model.P3.Data1860GetPushCheckStatus;
import dji.midware.util.DJIEventBusUtil;
import java.util.List;

public class Air1860DiagnosticsHandler extends DiagnosticsBaseHandler {
    private boolean jtd;
    private boolean jte;
    private boolean jtf;
    private boolean jtg;
    private boolean jth;
    private boolean jti;

    public Air1860DiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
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

    public void onEvent3BackgroundThread(Data1860GetPushCheckStatus data1860GetPushCheckStatus0) {
    }
}

