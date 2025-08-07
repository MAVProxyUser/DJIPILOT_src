package com.amap.api.services.help;

import com.amap.api.services.core.LatLonPoint;

public class InputtipsQuery implements Cloneable {
    private String a;
    private String b;
    private boolean c;
    private String d;
    private LatLonPoint e;

    public InputtipsQuery(String s, String s1) {
    }

    public String getCity() {
    }

    public boolean getCityLimit() {
        return this.c;
    }

    public String getKeyword() {
    }

    public LatLonPoint getLocation() {
        return this.e;
    }

    public String getType() {
        return this.d;
    }

    public void setCityLimit(boolean z) {
    }

    public void setLocation(LatLonPoint latLonPoint0) {
    }

    public void setType(String s) {
    }
}

