package dji.midware.sockets.dpad;

import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDataRecver;
import dji.midware.media.DJIVideoUtil.ExtraMemInvokePoint;
import dji.midware.media.DJIVideoUtil;
import dji.midware.natives.FPVController;
import dji.midware.sockets.pub.DJIUdpServerSocket;
import dji.midware.util.save.StreamDataObserver.ObservingContext;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamDataObserver;
import dji.midware.util.save.StreamSaver;

public class DPadStreamService extends DJIUdpServerSocket {
    private static final String lhY;
    private static final int lhZ;
    private static DPadStreamService lia;
    private StreamDataObserver lib;

    @Override  // dji.midware.sockets.pub.DJIUdpServerSocket
    public void destroy() {
    }

    public static DPadStreamService getInstance() {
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

    @Override  // dji.midware.sockets.pub.DJIUdpServerSocket
    public void parse(byte[] arr_b, int v, int v1) {
        if(!ServiceManager.getInstance().isNeedRawData() && ServiceManager.getInstance().dpM() == null || !ServiceManager.getInstance().isRemoteOK()) {
            return;
        }
        if(StreamSaver.lrH) {
            StreamSaver.getInstance("dji_video_wifi").write(arr_b, 0, v1);
        }
        if(ServiceManager.getInstance().dpU()) {
            if(this.lib == null) {
                this.lib = StreamDataObserver.getInstance(ObservingPoint.DPadUdpServiceParse);
            }
            this.lib.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.ByteRate, ((long)v1));
            if(ServiceManager.getInstance().isNeedRawData()) {
                DJIVideoDataRecver.getInstance().onVideoRecv(arr_b, v1, true);
                return;
            }
            FPVController.native_transferVideoData(DJIVideoUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtraMemInvokePoint.UsbHostRC, arr_b, 0, v1), v1);
            return;
        }
        if(ServiceManager.getInstance().dpM() != null) {
            DJIVideoDataRecver.getInstance().onVideoRecv(arr_b, v1, true);
        }
    }
}

