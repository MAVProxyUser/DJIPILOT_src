package com.amazonaws.util;

import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class TimingInfoFullSupport extends TimingInfo {
    private final Map countersByName;
    private final Map subMeasurementsByName;

    TimingInfoFullSupport(Long long0, long v, Long long1) {
    }

    @Override  // com.amazonaws.util.TimingInfo
    public void addSubMeasurement(String s, TimingInfo timingInfo0) {
        List list0 = (List)this.subMeasurementsByName.get(s);
        if(list0 == null) {
            list0 = new ArrayList();
            this.subMeasurementsByName.put(s, list0);
        }
        if(timingInfo0.isEndTimeKnown()) {
            list0.add(timingInfo0);
            return;
        }
        LogFactory.getLog(this.getClass()).debug("Skip submeasurement timing info with no end time for " + s);
    }

    @Override  // com.amazonaws.util.TimingInfo
    public Map getAllCounters() {
    }

    @Override  // com.amazonaws.util.TimingInfo
    public List getAllSubMeasurements(String s) {
        return (List)this.subMeasurementsByName.get(s);
    }

    @Override  // com.amazonaws.util.TimingInfo
    public Number getCounter(String s) {
    }

    @Override  // com.amazonaws.util.TimingInfo
    public TimingInfo getLastSubMeasurement(String s) {
    }

    @Override  // com.amazonaws.util.TimingInfo
    public TimingInfo getSubMeasurement(String s) {
    }

    @Override  // com.amazonaws.util.TimingInfo
    public TimingInfo getSubMeasurement(String s, int v) {
        List list0 = (List)this.subMeasurementsByName.get(s);
        return v < 0 || list0 == null || list0.size() == 0 || v >= list0.size() ? null : ((TimingInfo)list0.get(v));
    }

    @Override  // com.amazonaws.util.TimingInfo
    public Map getSubMeasurementsByName() {
    }

    @Override  // com.amazonaws.util.TimingInfo
    public void incrementCounter(String s) {
        Number number0 = this.getCounter(s);
        this.setCounter(s, ((long)((number0 == null ? 0 : number0.intValue()) + 1)));
    }

    @Override  // com.amazonaws.util.TimingInfo
    public void setCounter(String s, long v) {
        this.countersByName.put(s, Long.valueOf(v));
    }
}

