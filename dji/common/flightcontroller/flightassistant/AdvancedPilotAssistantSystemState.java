package dji.common.flightcontroller.flightassistant;

public class AdvancedPilotAssistantSystemState {
    private final boolean isAPASOn;
    private final boolean isAPASWorking;
    private final boolean isBinocularDeepImageInvalid;
    private final boolean isFlightControllerSubModuleUnsatisfied;
    private final boolean isNotOnAir;
    private final boolean isOnLimitAreaBoundaries;
    private final boolean isPositionSpeedInvalid;
    private final boolean otherNavigationModulesWork;

    public AdvancedPilotAssistantSystemState(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.isAPASOn = z;
        this.isAPASWorking = z1;
        this.isNotOnAir = z2;
        this.isFlightControllerSubModuleUnsatisfied = z3;
        this.otherNavigationModulesWork = z4;
        this.isOnLimitAreaBoundaries = z5;
        this.isPositionSpeedInvalid = z6;
        this.isBinocularDeepImageInvalid = z7;
    }

    public boolean doesAPASHasTempError() {
        return (this.isNotOnAir) || (this.isFlightControllerSubModuleUnsatisfied) || (this.otherNavigationModulesWork) || (this.isPositionSpeedInvalid) || (this.isBinocularDeepImageInvalid);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAPASOn() {
        return this.isAPASOn;
    }

    public boolean isAPASWorking() {
    }

    public boolean isBinocularDeepImageInvalid() {
    }

    public boolean isFlightControllerSubModuleUnsatisfied() {
    }

    public boolean isNotOnAir() {
    }

    public boolean isOnLimitAreaBoundaries() {
    }

    public boolean isOtherNavigationModulesWork() {
    }

    public boolean isPositionSpeedInvalid() {
    }

    @Override
    public String toString() {
    }
}

