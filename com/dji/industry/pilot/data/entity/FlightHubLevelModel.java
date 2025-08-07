package com.dji.industry.pilot.data.entity;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.domain.model.FlightHubLevel;

public class FlightHubLevelModel {
    private FlightHubBasicModel basic;
    private Integer flag;
    private String msg;

    public FlightHubLevel fromModel() {
    }

    public FlightHubBasicModel getBasic() {
    }

    public Integer getFlag() {
    }

    public String getMsg() {
        return this.msg;
    }

    public void setBasic(FlightHubBasicModel flightHubBasicModel0) {
    }

    public void setFlag(Integer integer0) {
    }

    public void setMsg(String s) {
    }

    public static FlightHubLevelModel toModel(FlightHubLevel flightHubLevel0) {
        FlightHubLevelModel flightHubLevelModel0 = new FlightHubLevelModel();
        flightHubLevelModel0.setFlag(Integer.valueOf(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(flightHubLevel0.getFlag()))));
        flightHubLevelModel0.setMsg(flightHubLevel0.getMsg());
        flightHubLevelModel0.setBasic((flightHubLevel0.apG() == null ? null : FlightHubBasicModel.toModel(flightHubLevel0.apG())));
        return flightHubLevelModel0;
    }

    @Override
    public String toString() {
    }
}

