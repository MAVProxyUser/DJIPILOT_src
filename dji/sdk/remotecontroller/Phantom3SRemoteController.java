package dji.sdk.remotecontroller;

public class Phantom3SRemoteController extends BaseRemoteController {
    @Override  // dji.sdk.remotecontroller.BaseRemoteController
    public boolean isSecondaryVideoOutputSupported() {
        return false;
    }
}

