package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataBatteryGetPushCheckStatus extends DataBase {
    private static DataBatteryGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getCustomDischarge() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 17 & 1) == 1;
    }

    public short getDamagedBatteryCellIndex() {
    }

    public boolean getDischargeShortCircuit() {
    }

    public boolean getFirstDischargeStatus() {
    }

    public boolean getFirstLowheatStatus() {
    }

    public boolean getFirstOverheatStatus() {
    }

    public static DataBatteryGetPushCheckStatus getInstance() {
    }

    public boolean getSecondDischargeStatus() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 1 & 1) == 1;
    }

    public boolean getSecondLowheatStatus() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 5 & 1) == 1;
    }

    public boolean getSecondOverheatStatus() {
    }

    public short getUnderVoltageBatteryCellIndex() {
    }

    public boolean isOK() {
        return (this.getFirstDischargeStatus()) || (this.getSecondDischargeStatus()) || (this.getFirstOverheatStatus()) || (this.getSecondOverheatStatus()) || (this.getFirstLowheatStatus()) || (this.getSecondLowheatStatus());
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

