package dji.midware.sockets.P3;

import dji.log.DJILogHelper;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDataRecver;
import dji.midware.media.DJIVideoUtil.ExtraMemInvokePoint;
import dji.midware.media.DJIVideoUtil;
import dji.midware.natives.FPVController;
import dji.midware.sockets.pub.IpPortConfig;
import dji.midware.sockets.pub.SocketSwUdpClient;
import dji.midware.util.save.StreamDataObserver.ObservingContext;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamDataObserver;
import dji.midware.util.save.StreamSaver;
import dji.midware.util.save.VideoFrameObserver;
import java.util.ArrayList;

public class SwUdpService extends SocketSwUdpClient {
    public interface SwUdpConnectListener {
        void onConnect();

        void onDisconnect();
    }

    private static final IpPortConfig CONFIG_DRONE;
    private static final IpPortConfig CONFIG_RC;
    private SwUdpConnectListener connectListener;
    private byte[] extraBufForParsing;
    private static SwUdpService instance;
    private boolean isConnected;
    private static final boolean isRcUseSw;
    private long lastRecvCmd;
    private StreamDataObserver needPackObserver;
    private StreamDataObserver noNeedPackObserver;
    private DJIPackManager packManager;
    private StreamDataObserver parseObserver;

    static {
    }

    public static void Destroy() {
        SwUdpService swUdpService0 = SwUdpService.instance;
        if(swUdpService0 != null) {
            swUdpService0.destroy();
        }
    }

    @Override  // dji.midware.sockets.pub.DJISwUdpSocket
    public void LOGD(String s) {
        DJILogHelper.getInstance().LOGD(this.TAG, s, false, false);
    }

    @Override  // dji.midware.sockets.pub.DJISwUdpSocket
    public void LOGE(String s) {
    }

    @Override  // dji.midware.sockets.pub.SocketSwUdpClient
    public void destroy() {
        super.destroy();
        SwUdpService.instance = null;
    }

    public int dnReverseSw() {
    }

    public int enReverseSw() {
    }

    private static ArrayList getConfig() {
    }

    public static SwUdpService getInstance() {
    }

    @Override  // dji.midware.sockets.pub.SocketSwUdpClient
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
        return false;
    }

    public boolean isRcConnect() {
    }

    public boolean isRcUseSw() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onDisconnect() {
    }

    private void onRecvCmd() {
    }

    private void onRecvVideo() {
    }

    @Override  // dji.midware.sockets.pub.SocketSwUdpClient
    public void parse(int v, byte[] arr_b, int v1) {
        ServiceManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WifiService.getInstance());
        if(v == 1) {
            this.onRecvCmd();
            this.packManager.parse(arr_b, 0, v1);
            return;
        }
        this.onRecvVideo();
        if(StreamSaver.lrH) {
            StreamSaver.getInstance("dji_video_wifi").write(arr_b, 0, v1);
        }
        if(StreamSaver.lrS) {
            StreamSaver.getInstance(StreamSaver.lrT).write(arr_b, 0, v1);
        }
        if(ServiceManager.getInstance().dpM() != null) {
            VideoFrameObserver.getInstance();
            if(ServiceManager.getInstance().dpU()) {
                if(this.needPackObserver == null) {
                    this.needPackObserver = StreamDataObserver.getInstance(ObservingPoint.SwUdpServiceParse);
                }
                this.needPackObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.ByteRate, ((long)v1));
                if(ServiceManager.getInstance().isNeedRawData()) {
                    DJIVideoDataRecver.getInstance().onVideoRecv(arr_b, v1, true);
                    return;
                }
                FPVController.native_transferVideoData(DJIVideoUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtraMemInvokePoint.SwUdpService, arr_b, 0, v1), v1);
                return;
            }
            if(ServiceManager.getInstance().dpM() != null || (ServiceManager.getInstance().isNeedRawData())) {
                DJIVideoDataRecver.getInstance().onVideoRecv(arr_b, v1, true);
            }
        }
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseService(boolean z) {
    }

    public void removeConnectListener() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeRecvThread() {
    }

    public void setConnectListener(SwUdpConnectListener swUdpService$SwUdpConnectListener0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }
}

