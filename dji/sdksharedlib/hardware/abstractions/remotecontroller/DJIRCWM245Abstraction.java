package dji.sdksharedlib.hardware.abstractions.remotecontroller;

public class DJIRCWM245Abstraction extends DJIRCWM240Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    protected String dVD() {
        return "Mavic 2 Enterprise Remote Controller";
    }
}

