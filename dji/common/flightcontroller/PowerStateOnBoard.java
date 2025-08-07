package dji.common.flightcontroller;

public class PowerStateOnBoard {
    private int electricCurrent;
    private boolean overLoaded;
    private boolean powerOn;

    public PowerStateOnBoard() {
    }

    public PowerStateOnBoard(boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getElectricCurrent() {
    }

    @Override
    public int hashCode() {
        return (this.powerOn * 0x1F + this.overLoaded) * 0x1F + this.electricCurrent;
    }

    public boolean isOverLoaded() {
    }

    public boolean isPowerOn() {
    }

    public void setElectricCurrent(int v) {
    }

    public void setOverLoaded(boolean z) {
    }

    public void setPowerOn(boolean z) {
    }
}

