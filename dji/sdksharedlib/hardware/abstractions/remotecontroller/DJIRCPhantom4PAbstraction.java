package dji.sdksharedlib.hardware.abstractions.remotecontroller;

public class DJIRCPhantom4PAbstraction extends DJIRCPhantom3Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom3Abstraction
    protected String dVD() {
        return "Phantom 4 Pro Remote Controller";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom3Abstraction
    protected boolean dVM() {
    }
}

