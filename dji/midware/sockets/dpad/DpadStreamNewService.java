package dji.midware.sockets.dpad;

import dji.midware.data.packages.P3.SendPack;
import dji.midware.sockets.pub.DJIStreamLocalSocket;
import dji.midware.util.save.StreamDataObserver;

public class DpadStreamNewService extends DJIStreamLocalSocket {
    private static final String lhW;
    private StreamDataObserver lib;
    private static DpadStreamNewService lij;

    @Override  // dji.midware.sockets.pub.DJIStreamLocalSocket
    public void destroy() {
    }

    public static DpadStreamNewService getInstance() {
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
    public void parse(byte[] arr_b, int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {
    }
}

