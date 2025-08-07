package com.dji.industry.pilot.upgrade2.batterybox.models;

import dji.common.batterybox.ChargerChBatteryState;

public class BigBatteryInfo {
    private boolean dSY;
    private int gyA;
    private int gyB;
    private ChargerChBatteryState gyx;
    private float gyy;
    private String gyz;
    private int mIndex;
    private boolean mNeedUpgrade;

    public boolean Gi() {
    }

    public void W(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChargerChBatteryState chargerChBatteryState0) {
        this.gyx = chargerChBatteryState0;
    }

    public ChargerChBatteryState bJN() {
        return this.gyx;
    }

    public float bJO() {
        return this.gyy;
    }

    public int bJP() {
        return this.gyB;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.dSY != ((BigBatteryInfo)object0).dSY) {
                return false;
            }
            if(Float.compare(((BigBatteryInfo)object0).gyy, this.gyy) != 0) {
                return false;
            }
            if(this.gyA != ((BigBatteryInfo)object0).gyA) {
                return false;
            }
            if(this.gyB != ((BigBatteryInfo)object0).gyB) {
                return false;
            }
            if(this.mIndex != ((BigBatteryInfo)object0).mIndex) {
                return false;
            }
            if(this.mNeedUpgrade != ((BigBatteryInfo)object0).mNeedUpgrade) {
                return false;
            }
            if(this.gyx != ((BigBatteryInfo)object0).gyx) {
                return false;
            }
            String s = this.gyz;
            String s1 = ((BigBatteryInfo)object0).gyz;
            return s != null ? s.equals(s1) : s1 == null;
        }
        return false;
    }

    public int getCapacity() {
    }

    public String getFirmwareVersion() {
    }

    public int getIndex() {
        return this.mIndex;
    }

    public boolean hasError() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = ((this.gyx == null ? 0 : this.gyx.hashCode()) * 0x1F + this.dSY) * 0x1F;
        int v2 = this.gyy == 0.0f ? 0 : Float.floatToIntBits(this.gyy);
        String s = this.gyz;
        if(s != null) {
            v = s.hashCode();
        }
        return (((((v1 + v2) * 0x1F + v) * 0x1F + this.gyA) * 0x1F + this.gyB) * 0x1F + this.mIndex) * 0x1F + this.mNeedUpgrade;
    }

    public boolean isUpgrading() {
    }

    public void kG(boolean z) {
    }

    public void kT(boolean z) {
    }

    public void ly(String s) {
    }

    public void setCapacity(int v) {
    }

    public void setIndex(int v) {
        this.mIndex = v;
    }

    @Override
    public String toString() {
    }

    public void wy(int v) {
    }
}

