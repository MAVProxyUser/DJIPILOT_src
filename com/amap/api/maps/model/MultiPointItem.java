package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.IPoint;

public class MultiPointItem {
    private String customerId;
    private IPoint iPoint;
    private LatLng latLng;
    private Object object;
    private String snippet;
    private String title;

    public MultiPointItem(LatLng latLng0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomerId() {
    }

    public IPoint getIPoint() {
    }

    public LatLng getLatLng() {
        return this.latLng;
    }

    public Object getObject() {
        return this.object;
    }

    public String getSnippet() {
    }

    public String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
    }

    public void setCustomerId(String s) {
    }

    public void setIPoint(IPoint iPoint0) {
    }

    public void setLatLng(LatLng latLng0) {
    }

    public void setObject(Object object0) {
    }

    public void setSnippet(String s) {
    }

    public void setTitle(String s) {
    }
}

