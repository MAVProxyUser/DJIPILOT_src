package dji.internal.diagnostics;

import dji.internal.logics.CommonUtil;
import dji.internal.util.Util;
import dji.midware.data.model.P3.DataDm368GetPushCheckStatus;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.base.DJIDiagnostics;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LightbridgeDiagnosticsHandler extends DiagnosticsBaseHandler {
    private boolean jvT;
    private boolean jvU;
    private boolean jvV;
    private boolean jvW;

    public LightbridgeDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
        if(Util.getResouce() == null) {
            return null;
        }
        List list0 = new ArrayList();
        if(this.jvT) {
            String s = Util.getString("dji_check_video_decoder_encrypt_reason");
            String s1 = Util.getString("dji_check_video_decoder_encrypt_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.LIGHTBRIDGE, DJIDiagnosticsError.VIDEO_DECODER_ENCRYPTION_ERROR.value(), s, s1));
        }
        if(this.jvV) {
            String s2 = Util.getString("dji_check_video_decoder_deserializer_connection_reason");
            String s3 = Util.getString("dji_check_video_decoder_deserializer_connection_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.LIGHTBRIDGE, DJIDiagnosticsError.VIDEO_DECODER_CONNECT_TO_DESERIALIZER_ERROR.value(), s2, s3));
        }
        return list0;
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataDm368GetPushCheckStatus dataDm368GetPushCheckStatus0) {
        if(!dataDm368GetPushCheckStatus0.isGetted()) {
            return;
        }
        if(CommonUtil.isDM368Supported()) {
            this.jvV = dataDm368GetPushCheckStatus0.get68013ConnectStatus() ^ 1;
        }
        this.jvT = dataDm368GetPushCheckStatus0.getEncryptStatus() ^ 1;
        if(!DiagnosticsBaseHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new boolean[]{this.jvT, this.jvV}, new boolean[]{this.jvU, this.jvW})) {
            this.cZm();
            List list0 = this.cZh();
            if(list0 != null) {
                for(Object object0: list0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIDiagnostics)object0).getReason(), DataDm368GetPushCheckStatus.getInstance());
                }
            }
        }
        this.jvW = this.jvV;
        this.jvU = this.jvT;
    }
}

