package dji.sdk.remotecontroller;

public class RM500RemoteController extends NewBaseRemoteController {
    @Override  // dji.sdk.remotecontroller.NewBaseRemoteController
    public boolean isCustomizableButtonSupported() {
        return true;
    }
}

