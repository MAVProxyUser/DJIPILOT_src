package dji.common.flightcontroller;

public class DJIMultiLEDControlMode {
    private boolean backLEDs;
    private boolean frontLEDs;
    private boolean navigationLED;
    private boolean statusLED;

    public DJIMultiLEDControlMode() {
    }

    public DJIMultiLEDControlMode(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public byte getDate() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isBackLEDs() {
    }

    public boolean isFrontLEDs() {
    }

    public boolean isNavigationLED() {
    }

    public boolean isStatusLED() {
    }

    public void setBackLEDs(boolean z) {
    }

    public void setFrontLEDs(boolean z) {
        this.frontLEDs = z;
    }

    public void setNavigationLED(boolean z) {
    }

    public void setStatusLED(boolean z) {
    }

    @Override
    public String toString() {
        return "frontLEDs=" + this.frontLEDs + " backLEDs=" + this.backLEDs + " navigationLED=" + this.navigationLED + " statusLED=" + this.statusLED;
    }
}

