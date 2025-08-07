package dji.internal.diagnostics;

import dji.midware.data.model.P3.Data2100GetPushCheckStatus;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.base.DJIDiagnostics;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class VisionDiagnosticsHandler extends DiagnosticsBaseHandler {
    private boolean jwA;
    private boolean jwB;
    private boolean jwC;
    private boolean jwD;
    private boolean jwE;
    private boolean jwF;
    private boolean jwG;
    private boolean jwH;
    private boolean jwI;
    private boolean jwJ;
    private boolean jwK;
    private boolean jwp;
    private boolean jwq;
    private boolean jwr;
    private boolean jws;
    private boolean jwt;
    private boolean jwu;
    private boolean jwv;
    private boolean jww;
    private boolean jwx;
    private boolean jwy;
    private boolean jwz;

    public VisionDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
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

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
        if(!data2100GetPushCheckStatus0.isGetted()) {
            return;
        }
        this.jwp = data2100GetPushCheckStatus0.isPropellerCover();
        this.jwq = data2100GetPushCheckStatus0.isDownSightLeftAbnormal();
        this.jwr = data2100GetPushCheckStatus0.isDownSightRightAbnormal();
        this.jws = data2100GetPushCheckStatus0.isForeSightLeftAbnormal();
        this.jwt = data2100GetPushCheckStatus0.isForeSightRightAbnormal();
        this.jwu = data2100GetPushCheckStatus0.isDownSightDemarkAbnormal();
        this.jwv = data2100GetPushCheckStatus0.isForeSightDemarkAbnormal();
        this.jww = (data2100GetPushCheckStatus0.is1860UsbAbnormal()) || (data2100GetPushCheckStatus0.isMCUARTAbnormal()) || (data2100GetPushCheckStatus0.isSwaveAbnormal()) || (data2100GetPushCheckStatus0.isCPLDConnAbnormal()) || (data2100GetPushCheckStatus0.isMCUARTSendAbnormal());
        this.jwx = (data2100GetPushCheckStatus0.isAutoExpAbnormal()) || (data2100GetPushCheckStatus0.isDepthImageAbnormal()) || (data2100GetPushCheckStatus0.isVOAbnormal()) || (data2100GetPushCheckStatus0.isAvoidanceAbnormal());
        this.jwy = (data2100GetPushCheckStatus0.isStoreAbnormal()) || (data2100GetPushCheckStatus0.isInnerAbnormal());
        this.jwz = data2100GetPushCheckStatus0.needPcCalibrate();
        if(!DiagnosticsBaseHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new boolean[]{this.jwp, this.jwq, this.jwr, this.jws, this.jwt, this.jwu, this.jwv, this.jww, this.jwx, this.jwy, this.jwz}, new boolean[]{this.jwA, this.jwB, this.jwC, this.jwD, this.jwE, this.jwF, this.jwG, this.jwH, this.jwI, this.jwJ, this.jwK})) {
            this.cZm();
            List list0 = this.cZh();
            if(list0 != null) {
                for(Object object0: list0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIDiagnostics)object0).getReason(), Data2100GetPushCheckStatus.getInstance());
                }
            }
        }
        this.jwA = this.jwp;
        this.jwB = this.jwq;
        this.jwC = this.jwr;
        this.jwD = this.jws;
        this.jwE = this.jwt;
        this.jwF = this.jwu;
        this.jwG = this.jwv;
        this.jwH = this.jww;
        this.jwI = this.jwx;
        this.jwJ = this.jwy;
        this.jwK = this.jwz;
    }
}

