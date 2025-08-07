package com.dji.active.model;

public class DJIIndustryCareModel {
    public String cameraSn;
    public String craftSn;
    public int deviceType;
    public int insuranceClassification;
    public boolean isBuyCare;
    public String mc;

    public boolean isShowIndustryCareActivation() {
        return !this.isBuyCare && this.insuranceClassification == 1;
    }
}

