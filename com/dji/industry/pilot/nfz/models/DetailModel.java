package com.dji.industry.pilot.nfz.models;

import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flysafe.UnlockZoneType;
import dji.common.model.LocationCoordinate2D;
import java.io.Serializable;
import java.util.List;

public class DetailModel implements Serializable {
    private LocationCoordinate2D mCenter;
    private String mCountry;
    private boolean mExpired;
    private int mHeight;
    private double mLatitude;
    private double mLongitude;
    private String mName;
    private List mPointsList;
    private double mRadius;
    private String mSn;
    private String mUnlockType;
    private UnlockZoneType mUnlockZoneType;
    private String mValidDateRange;
    private String mValidStatus;
    private static final long serialVersionUID;

    public DetailModel(CustomUnlockZone customUnlockZone0, String s) {
    }

    public DetailModel(FlyZoneInformation flyZoneInformation0, String s) {
    }

    public LocationCoordinate2D getCenter() {
    }

    public String getCountry() {
    }

    public int getHeight() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public String getName() {
        return this.mName;
    }

    public List getPointsList() {
    }

    public double getRadius() {
    }

    public String getSn() {
        return this.mSn;
    }

    private String getStatus() {
    }

    public String getUnlockType() {
    }

    public UnlockZoneType getUnlockZoneType() {
        return this.mUnlockZoneType;
    }

    public String getValidDateRange() {
    }

    public String getValidStatus() {
        return this.mValidStatus;
    }

    public void setCountry(String s) {
    }

    public void setHeight(int v) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setName(String s) {
    }

    public void setRadius(double f) {
    }

    public void setSn(String s) {
    }

    public void setUnlockType(String s) {
    }

    public void setUnlockZoneType(UnlockZoneType unlockZoneType0) {
        this.mUnlockZoneType = unlockZoneType0;
    }

    public void setValidDateRange(String s) {
    }

    public void setValidStatus(String s) {
    }
}

