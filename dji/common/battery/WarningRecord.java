package dji.common.battery;

public class WarningRecord {
    private boolean batteryAbnormalConnection;
    private boolean batteryLessTenPerc;
    private boolean batteryUnderVoltage;
    private boolean bigDiffPressureWithMove;
    private boolean bigDiffPressureWithoutMove;
    private boolean currentOverloaded;
    private boolean customDischargeEnabled;
    private short damagedCellIndex;
    private boolean exception;
    private boolean lowTemperature;
    private short lowVoltageCellIndex;
    private boolean overHeated;
    private boolean reRangement;
    private boolean shortCircuited;
    private boolean tooLittleBattery;

    public WarningRecord(int v) {
    }

    public WarningRecord(long v) {
    }

    public WarningRecord(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, short v, short v1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDamagedCellIndex() {
    }

    public boolean getException() {
    }

    public int getLowVoltageCellIndex() {
        return this.lowVoltageCellIndex;
    }

    public boolean getReRangement() {
    }

    public boolean hasError() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isBatteryAbnormalConnection() {
        return this.batteryAbnormalConnection;
    }

    public boolean isBatteryLessTenPerc() {
    }

    public boolean isBatteryUnderVoltage() {
    }

    public boolean isBigDiffPressureWithMove() {
    }

    public boolean isBigDiffPressureWithoutMove() {
        return this.bigDiffPressureWithoutMove;
    }

    public boolean isCurrentOverloaded() {
    }

    public boolean isCustomDischargeEnabled() {
    }

    public boolean isLowTemperature() {
    }

    public boolean isOverHeated() {
    }

    public boolean isShortCircuited() {
    }

    public boolean isTooLittleBattery() {
        return this.tooLittleBattery;
    }
}

