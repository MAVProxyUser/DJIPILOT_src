package dji.midware.data.manager.P3;

import dji.midware.data.packages.P3.SendPack;

public interface DJIServiceInterface {
    void destroy();

    boolean isConnected();

    boolean isOK();

    boolean isRemoteOK();

    void onConnect();

    void onDisconnect();

    void pauseParseThread();

    void pauseRecvThread();

    void pauseService(boolean arg1);

    void resumeParseThread();

    void resumeRecvThread();

    void sendmessage(SendPack arg1);

    void setDataMode(boolean arg1);

    void startStream();

    void stopStream();
}

