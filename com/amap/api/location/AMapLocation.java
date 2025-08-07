package com.amap.api.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import org.json.JSONObject;

public class AMapLocation extends Location implements Parcelable, Cloneable {
    private boolean A;
    private String B;
    private int C;
    public static final String COORD_TYPE_GCJ02;
    public static final String COORD_TYPE_WGS84;
    public static final Parcelable.Creator CREATOR;
    private int D;
    public static final int ERROR_CODE_AIRPLANEMODE_WIFIOFF;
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
    public static final int ERROR_CODE_NOCGI_WIFIOFF;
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
    public static final int LOCATION_TYPE_LAST_LOCATION_CACHE;
    public static final int LOCATION_TYPE_OFFLINE;
    public static final int LOCATION_TYPE_SAME_REQ;
    public static final int LOCATION_TYPE_WIFI;
    public static final int TRUSTED_LEVEL_BAD;
    public static final int TRUSTED_LEVEL_HIGH;
    public static final int TRUSTED_LEVEL_LOW;
    public static final int TRUSTED_LEVEL_NORMAL;
    protected String a;
    protected String b;
    AMapLocationQualityReport c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private boolean o;
    private int p;
    private String q;
    private String r;
    private int s;
    private double t;
    private double u;
    private int v;
    private String w;
    private int x;
    private boolean y;
    private String z;

    static {
        AMapLocation.CREATOR = new Parcelable.Creator() {
            @Override  // android.os.Parcelable$Creator
            public final Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public final Object[] newArray(int v) {
            }
        };
    }

    public AMapLocation(Location location0) {
    }

    public AMapLocation(String s) {
    }

    static double a(AMapLocation aMapLocation0, double f) {
    }

    static int a(AMapLocation aMapLocation0, int v) {
    }

    static String a(AMapLocation aMapLocation0, String s) {
    }

    static boolean a(AMapLocation aMapLocation0, boolean z) {
    }

    static double b(AMapLocation aMapLocation0, double f) {
    }

    static int b(AMapLocation aMapLocation0, int v) {
    }

    static String b(AMapLocation aMapLocation0, String s) {
    }

    static boolean b(AMapLocation aMapLocation0, boolean z) {
    }

    static int c(AMapLocation aMapLocation0, int v) {
    }

    static String c(AMapLocation aMapLocation0, String s) {
    }

    static boolean c(AMapLocation aMapLocation0, boolean z) {
    }

    public AMapLocation clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    static int d(AMapLocation aMapLocation0, int v) {
    }

    static String d(AMapLocation aMapLocation0, String s) {
        aMapLocation0.e = s;
        return s;
    }

    @Override  // android.location.Location, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    static int e(AMapLocation aMapLocation0, int v) {
        aMapLocation0.C = v;
        return v;
    }

    static String e(AMapLocation aMapLocation0, String s) {
    }

    static int f(AMapLocation aMapLocation0, int v) {
    }

    static String f(AMapLocation aMapLocation0, String s) {
    }

    static String g(AMapLocation aMapLocation0, String s) {
        aMapLocation0.f = s;
        return s;
    }

    @Override  // android.location.Location
    public float getAccuracy() {
    }

    public String getAdCode() {
    }

    public String getAddress() {
    }

    @Override  // android.location.Location
    public double getAltitude() {
    }

    public String getAoiName() {
    }

    @Override  // android.location.Location
    public float getBearing() {
    }

    public String getBuildingId() {
    }

    public String getCity() {
    }

    public String getCityCode() {
    }

    public int getConScenario() {
    }

    public String getCoordType() {
    }

    public String getCountry() {
        return this.k;
    }

    public String getDescription() {
    }

    public String getDistrict() {
        return this.f;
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
    }

    public AMapLocationQualityReport getLocationQualityReport() {
    }

    public int getLocationType() {
        return this.s;
    }

    @Override  // android.location.Location
    public double getLongitude() {
    }

    public String getPoiName() {
    }

    @Override  // android.location.Location
    public String getProvider() {
        return super.getProvider();
    }

    public String getProvince() {
        return this.d;
    }

    public String getRoad() {
    }

    public int getSatellites() {
    }

    @Override  // android.location.Location
    public float getSpeed() {
    }

    public String getStreet() {
    }

    public String getStreetNum() {
    }

    public int getTrustedLevel() {
    }

    static String h(AMapLocation aMapLocation0, String s) {
    }

    static String i(AMapLocation aMapLocation0, String s) {
    }

    public boolean isFixLastLocation() {
    }

    @Override  // android.location.Location
    public boolean isMock() {
    }

    public boolean isOffset() {
    }

    static String j(AMapLocation aMapLocation0, String s) {
    }

    static String k(AMapLocation aMapLocation0, String s) {
    }

    static String l(AMapLocation aMapLocation0, String s) {
    }

    static String m(AMapLocation aMapLocation0, String s) {
    }

    static String n(AMapLocation aMapLocation0, String s) {
    }

    static String o(AMapLocation aMapLocation0, String s) {
        aMapLocation0.z = s;
        return s;
    }

    static String p(AMapLocation aMapLocation0, String s) {
        aMapLocation0.B = s;
        return s;
    }

    public void setAdCode(String s) {
        this.h = s;
    }

    public void setAddress(String s) {
    }

    public void setAoiName(String s) {
        this.w = s;
    }

    public void setBuildingId(String s) {
        this.a = s;
    }

    public void setCity(String s) {
    }

    public void setCityCode(String s) {
    }

    public void setConScenario(int v) {
    }

    public void setCoordType(String s) {
    }

    public void setCountry(String s) {
        this.k = s;
    }

    public void setDescription(String s) {
    }

    public void setDistrict(String s) {
        this.f = s;
    }

    public void setErrorCode(int v) {
    }

    public void setErrorInfo(String s) {
    }

    public void setFixLastLocation(boolean z) {
    }

    public void setFloor(String s) {
    }

    public void setGpsAccuracyStatus(int v) {
    }

    @Override  // android.location.Location
    public void setLatitude(double f) {
    }

    public void setLocationDetail(String s) {
        this.r = s;
    }

    public void setLocationQualityReport(AMapLocationQualityReport aMapLocationQualityReport0) {
    }

    public void setLocationType(int v) {
    }

    @Override  // android.location.Location
    public void setLongitude(double f) {
        this.u = f;
    }

    @Override  // android.location.Location
    public void setMock(boolean z) {
    }

    public void setNumber(String s) {
        this.n = s;
    }

    public void setOffset(boolean z) {
    }

    public void setPoiName(String s) {
        this.j = s;
    }

    public void setProvince(String s) {
    }

    public void setRoad(String s) {
    }

    public void setSatellites(int v) {
        this.v = v;
    }

    public void setStreet(String s) {
    }

    public void setTrustedLevel(int v) {
    }

    public JSONObject toJson(int v) {
    }

    public String toStr() {
    }

    public String toStr(int v) {
    }

    @Override  // android.location.Location
    public String toString() {
        StringBuffer stringBuffer0 = new StringBuffer();
        try {
            stringBuffer0.append("latitude=" + this.t + "#");
            stringBuffer0.append("longitude=" + this.u + "#");
            stringBuffer0.append("province=" + this.d + "#");
            stringBuffer0.append("coordType=" + this.B + "#");
            stringBuffer0.append("city=" + this.e + "#");
            stringBuffer0.append("district=" + this.f + "#");
            stringBuffer0.append("cityCode=" + this.g + "#");
            stringBuffer0.append("adCode=" + this.h + "#");
            stringBuffer0.append("address=" + this.i + "#");
            stringBuffer0.append("country=" + this.k + "#");
            stringBuffer0.append("road=" + this.l + "#");
            stringBuffer0.append("poiName=" + this.j + "#");
            stringBuffer0.append("street=" + this.m + "#");
            stringBuffer0.append("streetNum=" + this.n + "#");
            stringBuffer0.append("aoiName=" + this.w + "#");
            stringBuffer0.append("poiid=" + this.a + "#");
            stringBuffer0.append("floor=" + this.b + "#");
            stringBuffer0.append("errorCode=" + this.p + "#");
            stringBuffer0.append("errorInfo=" + this.q + "#");
            stringBuffer0.append("locationDetail=" + this.r + "#");
            stringBuffer0.append("description=" + this.z + "#");
            stringBuffer0.append("locationType=" + this.s + "#");
            stringBuffer0.append("conScenario=" + this.D);
        }
        catch(Throwable unused_ex) {
        }
        return stringBuffer0.toString();
    }

    @Override  // android.location.Location, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

