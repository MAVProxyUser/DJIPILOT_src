package dji.midware.sockets.dpad;

import dji.midware.data.manager.Dpad.DJISysPropManager;
import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.liveview.StreamDataParser;
import dji.midware.sockets.pub.DJIStreamLocalSocket;
import dji.midware.usb.P3.RecvBufferEvent;
import dji.midware.util.Affinity;
import dji.midware.util.ContextUtil;

public class DPadStreamDataService extends DJIStreamLocalSocket {
    private static final String lhW;
    private StreamDataParser lhX;

    public DPadStreamDataService() {
    }

    public DPadStreamDataService(String s) {
    }

    @Override  // dji.midware.sockets.pub.DJIStreamLocalSocket
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecvBufferEvent recvBufferEvent0, long v, boolean z) {
    }

    @Override  // dji.midware.sockets.pub.DJIStreamLocalSocket
    public void checkConneted() {
    }

    @Override  // dji.midware.sockets.pub.DJIStreamLocalSocket
    public void dGD() {
        super.dGD();
        Affinity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextUtil.getContext(), this.liy);
    }

    private boolean dGE() {
        return (DpadProductManager.getInstance().isPM430()) && (DJISysPropManager.isVideoSocketClosed());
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

    @Override  // dji.midware.sockets.pub.DJIStreamLocalSocket
    public void onEvent(Object object0, long v, boolean z) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RecvBufferEvent)object0), v, z);
    }

    @Override  // dji.midware.sockets.pub.DJIStreamLocalSocket
    public void parse(byte[] arr_b, int v, int v1) {
        this.lhX.parse(arr_b, v, v1);
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {
    }
}

