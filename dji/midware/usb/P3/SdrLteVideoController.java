package dji.midware.usb.P3;

import dji.midware.data.model.P3.CameraVideoStreamInfo;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataDm368CameraVideoStreams;
import dji.midware.data.model.P3.DataDm368PushLiveVideoStatus;

public class SdrLteVideoController {
    static class Holder {
        private static SdrLteVideoController low;

        static {
            Holder.low = new SdrLteVideoController();
        }

        static SdrLteVideoController dIB() {
        }
    }

    private static final String TAG;
    private volatile CameraType lok;
    private volatile int lol;
    private volatile CameraType lom;
    private volatile int lon;
    private volatile CameraType loo;
    private volatile int lop;
    private volatile CameraType loq;
    private volatile CameraType lor;
    private volatile CameraType los;
    private volatile CameraType lot;
    private volatile boolean lou;
    private volatile boolean lov;

    private void Kkkkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
        if(this.lok == null) {
            this.lok = dataCameraGetPushStateInfo$CameraType0;
            return;
        }
        if(this.lom == null) {
            this.lom = dataCameraGetPushStateInfo$CameraType0;
        }
    }

    private boolean Kkkkkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStreamInfo cameraVideoStreamInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStreamInfo cameraVideoStreamInfo0, CameraVideoStreamInfo cameraVideoStreamInfo1) {
        if(cameraVideoStreamInfo0 != null && cameraVideoStreamInfo0.getCameraType() == CameraType.DJIPayloadCamera && cameraVideoStreamInfo0.getDataType() == 22360) {
            this.Kkkkkkkkkkkkkkkkkkkk(cameraVideoStreamInfo0.getCameraType());
        }
        if(cameraVideoStreamInfo1 != null && cameraVideoStreamInfo1.getCameraType() == CameraType.DJIPayloadCamera && cameraVideoStreamInfo1.getDataType() == 22360) {
            this.Kkkkkkkkkkkkkkkkkkkk(cameraVideoStreamInfo1.getCameraType());
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStreamInfo cameraVideoStreamInfo0, CameraVideoStreamInfo cameraVideoStreamInfo1, CameraVideoStreamInfo cameraVideoStreamInfo2, CameraVideoStreamInfo cameraVideoStreamInfo3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataDm368CameraVideoStreams dataDm368CameraVideoStreams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataDm368PushLiveVideoStatus dataDm368PushLiveVideoStatus0) {
    }

    public VideoStreamSource dIA() {
    }

    public CameraType dIn() {
    }

    public CameraType dIo() {
    }

    public CameraType dIp() {
    }

    public int dIq() {
    }

    public CameraType dIr() {
    }

    public CameraType dIs() {
    }

    public CameraType dIt() {
    }

    public CameraType dIu() {
    }

    public boolean dIv() {
    }

    public boolean dIw() {
    }

    public boolean dIx() {
        return this.dIp() != null && this.dIp() != CameraType.OTHER && (this.dIz()) && (this.lov);
    }

    public void dIy() {
        this.lou = false;
    }

    private boolean dIz() {
    }

    public int dsI() {
    }

    public int dsJ() {
        return this.lon;
    }

    public static SdrLteVideoController getInstance() {
        return Holder.dIB();
    }

    public void vi(boolean z) {
    }

    public void vj(boolean z) {
    }
}

