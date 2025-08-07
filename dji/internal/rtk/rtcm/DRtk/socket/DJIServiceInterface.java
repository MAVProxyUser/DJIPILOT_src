package dji.internal.rtk.rtcm.DRtk.socket;

public interface DJIServiceInterface {
    void O000000(byte[] arg1);

    void destroy();

    boolean isConnected();

    void onConnect();

    void onDisconnect();
}

