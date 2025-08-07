package com.dji.industry.pilot.missionflight.waypoint.setting.convertor;

import java.util.List;

public abstract class BaseOption implements Option {
    protected final List fUo;
    protected final List fUp;
    protected int mIndex;

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public List buN() {
    }

    public int buO() {
    }

    protected abstract List buP();

    protected abstract List buQ();

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public int ce(Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public int getIndex() {
    }

    public String getName() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public Object getValue() {
        return this.fUo.get(this.mIndex);
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public void setIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public void setValue(Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.Option
    public Object tV(int v) {
    }
}

