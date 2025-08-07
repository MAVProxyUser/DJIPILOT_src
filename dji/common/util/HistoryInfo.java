package dji.common.util;

import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon.ConnStatus;

public class HistoryInfo {
    private static final int FLAG_DISCHARGE;
    private static final long FLAG_DISCHARGE_NEW;
    private static final int FLAG_FIRSTLEVEL_CURRENT;
    private static final long FLAG_FIRSTLEVEL_CURRENT_NEW;
    private static final int FLAG_FIRSTLEVEL_LOWTEMP;
    private static final long FLAG_FIRSTLEVEL_LOWTEMP_NEW;
    private static final int FLAG_FIRSTLEVEL_OVERTEMP;
    private static final long FLAG_FIRSTLEVEL_OVERTEMP_NEW;
    private static final int FLAG_INVALID;
    private static final long FLAG_INVALID_NEW;
    private static final int FLAG_REPLACE;
    private static final int FLAG_SECONDLEVEL_CURRENT;
    private static final long FLAG_SECONDLEVEL_CURRENT_NEW;
    private static final int FLAG_SECONDLEVEL_LOWTEMP;
    private static final long FLAG_SECONDLEVEL_LOWTEMP_NEW;
    private static final int FLAG_SECONDLEVEL_OVERTEMP;
    private static final long FLAG_SECONDLEVEL_OVERTEMP_NEW;
    private static final int FLAG_SHORT_CIRCUIT;
    private static final long FLAG_SHORT_CIRCUIT_NEW;
    private static final int FLAG_UNDER_VOLTAGE;
    private static final long FLAG_UNDER_VOLTAGE_NEW;
    private static final int FLAG_WATCHDOG_RESET;
    private static final long FLAG_WATCHDOG_RESET_NEW;
    public static final byte VALUE_ALREADY_REPLACE;
    public static final byte VALUE_NO_REPLACE;
    private ConnStatus connStatus;
    private boolean dischargeFlag;
    private boolean firstLevelCurrent;
    private boolean firstLevelLowTemp;
    private boolean firstLevelOverTemp;
    private byte invalidNum;
    private int originalError;
    private long originalNewError;
    private byte replaceFlag;
    private boolean secondLevelCurrent;
    private boolean secondLevelLowTemp;
    private boolean secondLevelOverTemp;
    private boolean shortCircuit;
    private byte underVoltageNum;
    private boolean watchDogReset;

    public HistoryInfo() {
        this.originalError = 0;
        this.originalNewError = 0L;
        this.connStatus = ConnStatus.NORMAL;
        this.firstLevelCurrent = false;
        this.secondLevelCurrent = false;
        this.firstLevelOverTemp = false;
        this.secondLevelOverTemp = false;
        this.firstLevelLowTemp = false;
        this.secondLevelLowTemp = false;
        this.shortCircuit = false;
        this.underVoltageNum = 0;
        this.invalidNum = 0;
        this.replaceFlag = 0;
        this.watchDogReset = false;
        this.dischargeFlag = false;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ConnStatus getConnStatus() {
    }

    public byte getInvalidNum() {
    }

    public byte getReplaceFlag() {
    }

    public byte getUnderVoltageNum() {
    }

    public boolean hasConnError() {
        return this.connStatus != ConnStatus.NORMAL;
    }

    public boolean hasDischargeSelf() {
    }

    public boolean hasError() {
        return (this.hasFirstLevelCurrent()) || (this.hasSecondLevelCurrent()) || (this.hasFirstLevelOverTemp()) || (this.hasSecondLevelOverTemp()) || (this.hasFirstLevelLowTemp()) || (this.hasSecondLevelLowTemp()) || (this.hasShortCircuit()) || this.getUnderVoltageNum() != 0 || this.getInvalidNum() != 0 || (this.hasDischargeSelf()) || this.connStatus != ConnStatus.NORMAL;
    }

    public boolean hasFirstLevelCurrent() {
    }

    public boolean hasFirstLevelLowTemp() {
    }

    public boolean hasFirstLevelOverTemp() {
    }

    public boolean hasSecondLevelCurrent() {
        return this.secondLevelCurrent;
    }

    public boolean hasSecondLevelLowTemp() {
    }

    public boolean hasSecondLevelOverTemp() {
    }

    public boolean hasShortCircuit() {
    }

    public boolean hasWatchDogReset() {
    }

    @Override
    public int hashCode() {
    }

    public void parse(int v) {
    }

    public void parse(long v) {
    }

    public void parseSimple(int v) {
        this.resetSimple();
        this.originalError = v;
        this.underVoltageNum = (byte)((v & 0x380) >>> 7);
        this.invalidNum = (byte)((v & 0x1C00) >>> 10);
    }

    public void reset() {
    }

    public void resetSimple() {
    }

    @Override
    public String toString() {
    }

    public void updateConnStatus(ConnStatus dataCenterGetPushBatteryCommon$ConnStatus0) {
    }
}

