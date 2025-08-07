package dji.internal.rtk.rtcm.DRtk.socket;

import dji.common.error.DJIRTKNetworkServiceError;
import dji.internal.rtk.model.RtcmUserInfo;
import dji.internal.rtk.rtcm.RemoteServiceState;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl.DRtcmListener;
import dji.log.DJILog;

public class RtcmRemoteService extends SocketTcpClient {
    private static final String TAG;
    private long count;
    private boolean jKl;
    private RemoteServiceState jKm;
    private DJIRTKNetworkServiceError jKn;
    private static RtcmRemoteService jKo;
    private DRtcmListener jKp;
    private RtcmUserInfo jKq;
    private long lastT;

    private RtcmRemoteService(RtcmUserInfo rtcmUserInfo0) {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void LOGD(String s) {
        if(this.jKl) {
            DJILog.d("RtcmRemoteService", s + " - DJI_RTCM_SOCKET", new Object[0]);
        }
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void LOGE(String s) {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void LOGI(String s) {
    }

    public void O00000(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmUserInfo rtcmUserInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.SocketTcpClient
    public void destroy() {
    }

    private String dfD() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void dfK() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void dfL() {
    }

    public static RtcmRemoteService getInstance(RtcmUserInfo rtcmUserInfo0) {
    }

    private String getMountPoint() {
    }

    private long getTickCount() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public boolean isConnected() {
        return super.isConnected();
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJIServiceInterface
    public void onConnect() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJIServiceInterface
    public void onDisconnect() {
        this.LOGI("RtcmRemoteService::onDisconnect()");
        if(this.jKp != null) {
            this.jKm = RemoteServiceState.BROKEN;
            this.jKp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jKm, "DISCONNECT");
        }
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void parse(byte[] arr_b, int v, int v1) {
    }

    private void printRate(int v) {
    }
}

