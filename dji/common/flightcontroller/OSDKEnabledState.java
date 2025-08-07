package dji.common.flightcontroller;

public class OSDKEnabledState {
    private boolean powerOn;

    public OSDKEnabledState() {
    }

    public OSDKEnabledState(boolean z) {
        this.powerOn = false;
        this.powerOn = z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isPowerOn() {
        return this.powerOn;
    }

    public void setPowerOn(boolean z) {
    }
}

