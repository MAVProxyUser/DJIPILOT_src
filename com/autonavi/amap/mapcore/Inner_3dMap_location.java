package com.autonavi.amap.mapcore;

import android.location.Location;
import com.amap.api.mapcore.util.jz;
import org.json.JSONObject;

public class Inner_3dMap_location extends Location implements Cloneable {
    public static final int ERROR_CODE_FAILURE_AUTH;
    public static final int ERROR_CODE_FAILURE_CELL;
    public static final int ERROR_CODE_FAILURE_CONNECTION;
    public static final int ERROR_CODE_FAILURE_INIT;
    public static final int ERROR_CODE_FAILURE_LOCATION;
    public static final int ERROR_CODE_FAILURE_LOCATION_PARAMETER;
    public static final int ERROR_CODE_FAILURE_LOCATION_PERMISSION;
    public static final int ERROR_CODE_FAILURE_NOENOUGHSATELLITES;
    public static final int ERROR_CODE_FAILURE_NOWIFIANDAP;
    public static final int ERROR_CODE_FAILURE_PARSER;
    public static final int ERROR_CODE_FAILURE_SIMULATION_LOCATION;
    public static final int ERROR_CODE_FAILURE_WIFI_INFO;
    public static final int ERROR_CODE_INVALID_PARAMETER;
    public static final int ERROR_CODE_SERVICE_FAIL;
    public static final int ERROR_CODE_UNKNOWN;
    public static final int GPS_ACCURACY_BAD;
    public static final int GPS_ACCURACY_GOOD;
    public static final int GPS_ACCURACY_UNKNOWN;
    public static final int LOCATION_SUCCESS;
    public static final int LOCATION_TYPE_AMAP;
    public static final int LOCATION_TYPE_CELL;
    public static final int LOCATION_TYPE_FAST;
    public static final int LOCATION_TYPE_FIX_CACHE;
    public static final int LOCATION_TYPE_GPS;
    public static final int LOCATION_TYPE_OFFLINE;
    public static final int LOCATION_TYPE_SAME_REQ;
    public static final int LOCATION_TYPE_WIFI;
    private String adCode;
    private String address;
    private String aoiName;
    protected String buildingId;
    private String city;
    private String cityCode;
    private String country;
    protected String desc;
    private String district;
    private int errorCode;
    private String errorInfo;
    protected String floor;
    private boolean isOffset;
    private double latitude;
    private String locationDetail;
    private int locationType;
    private double longitude;
    private String number;
    private String poiName;
    private String province;
    private String road;
    private int satellites;
    private int signalIntensity;
    private String street;

    public Inner_3dMap_location(Location location0) {
    }

    public Inner_3dMap_location(String s) {
    }

    public Inner_3dMap_location clone() {
        try {
            super.clone();
        }
        catch(Throwable unused_ex) {
        }
        Inner_3dMap_location inner_3dMap_location0 = new Inner_3dMap_location(this);
        inner_3dMap_location0.setProvince(this.province);
        inner_3dMap_location0.setCity(this.city);
        inner_3dMap_location0.setDistrict(this.district);
        inner_3dMap_location0.setCityCode(this.cityCode);
        inner_3dMap_location0.setAdCode(this.adCode);
        inner_3dMap_location0.setAddress(this.address);
        inner_3dMap_location0.setPoiName(this.poiName);
        inner_3dMap_location0.setCountry(this.country);
        inner_3dMap_location0.setRoad(this.road);
        inner_3dMap_location0.setStreet(this.street);
        inner_3dMap_location0.setNumber(this.number);
        inner_3dMap_location0.setOffset(this.isOffset);
        inner_3dMap_location0.setErrorCode(this.errorCode);
        inner_3dMap_location0.setErrorInfo(this.errorInfo);
        inner_3dMap_location0.setLocationDetail(this.locationDetail);
        inner_3dMap_location0.setLocationType(this.locationType);
        inner_3dMap_location0.setLatitude(this.latitude);
        inner_3dMap_location0.setLongitude(this.longitude);
        inner_3dMap_location0.setSatellites(this.satellites);
        inner_3dMap_location0.setAoiName(this.aoiName);
        inner_3dMap_location0.setBuildingId(this.buildingId);
        inner_3dMap_location0.setFloor(this.floor);
        inner_3dMap_location0.setGpsAccuracyStatus(this.signalIntensity);
        inner_3dMap_location0.setExtras(this.getExtras());
        return inner_3dMap_location0;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.clone();
    }

    @Override  // android.location.Location
    public float getAccuracy() {
    }

    public String getAdCode() {
    }

    public String getAddress() {
        return this.address;
    }

    @Override  // android.location.Location
    public double getAltitude() {
        return super.getAltitude();
    }

    public String getAoiName() {
    }

    @Override  // android.location.Location
    public float getBearing() {
    }

    public String getBuildingId() {
        return this.buildingId;
    }

    public String getCity() {
    }

    public String getCityCode() {
    }

    public String getCountry() {
    }

    public String getDistrict() {
    }

    public int getErrorCode() {
    }

    public String getErrorInfo() {
    }

    public String getFloor() {
    }

    public int getGpsAccuracyStatus() {
    }

    @Override  // android.location.Location
    public double getLatitude() {
    }

    public String getLocationDetail() {
        return this.locationDetail;
    }

    public int getLocationType() {
    }

    @Override  // android.location.Location
    public double getLongitude() {
    }

    public String getPoiName() {
    }

    @Override  // android.location.Location
    public String getProvider() {
    }

    public String getProvince() {
    }

    public String getRoad() {
    }

    public int getSatellites() {
        return this.satellites;
    }

    @Override  // android.location.Location
    public float getSpeed() {
        return super.getSpeed();
    }

    public String getStreet() {
    }

    public String getStreetNum() {
    }

    public boolean isOffset() {
        return this.isOffset;
    }

    public void setAdCode(String s) {
    }

    public void setAddress(String s) {
    }

    public void setAoiName(String s) {
    }

    public void setBuildingId(String s) {
    }

    public void setCity(String s) {
    }

    public void setCityCode(String s) {
        this.cityCode = s;
    }

    public void setCountry(String s) {
        this.country = s;
    }

    public void setDistrict(String s) {
    }

    public void setErrorCode(int v) {
        if(this.errorCode != 0) {
            return;
        }
        this.errorInfo = jz.b(v);
        this.errorCode = v;
    }

    public void setErrorInfo(String s) {
    }

    public void setFloor(String s) {
        this.floor = s;
    }

    public void setGpsAccuracyStatus(int v) {
    }

    @Override  // android.location.Location
    public void setLatitude(double f) {
    }

    public void setLocationDetail(String s) {
    }

    public void setLocationType(int v) {
    }

    @Override  // android.location.Location
    public void setLongitude(double f) {
    }

    public void setNumber(String s) {
    }

    public void setOffset(boolean z) {
        this.isOffset = z;
    }

    public void setPoiName(String s) {
    }

    public void setProvince(String s) {
        this.province = s;
    }

    public void setRoad(String s) {
    }

    public void setSatellites(int v) {
    }

    public void setStreet(String s) {
    }

    protected JSONObject toJson(int v) {
    }

    public String toStr() {
    }

    public String toStr(int v) {
    }

    @Override  // android.location.Location
    public String toString() {
    }
}

