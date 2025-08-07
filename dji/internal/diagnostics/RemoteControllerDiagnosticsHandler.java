package dji.internal.diagnostics;

import dji.midware.data.model.P3.DataRcGetPushCheckStatus;
import java.util.List;

public class RemoteControllerDiagnosticsHandler extends DiagnosticsBaseHandler {
    private int errorCode;
    private boolean jtT;
    private boolean jtX;
    private boolean jvX;
    private boolean jvY;
    private boolean jvZ;
    private boolean jwa;
    private boolean jwb;
    private boolean jwc;
    private boolean jwd;
    private boolean jwe;
    private boolean jwf;
    private boolean jwg;
    private boolean jwh;
    private boolean jwi;
    private boolean jwj;
    private boolean jwk;
    private boolean jwl;
    private boolean jwm;
    private boolean jwn;
    private boolean jwo;

    public RemoteControllerDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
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
    }

    public void onEvent3BackgroundThread(DataRcGetPushCheckStatus dataRcGetPushCheckStatus0) {
    }
}

