package com.amap.api.fence;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import java.util.List;

public class GeoFence implements Parcelable {
    public static final int ADDGEOFENCE_SUCCESS;
    public static final String BUNDLE_KEY_CUSTOMID;
    public static final String BUNDLE_KEY_FENCE;
    public static final String BUNDLE_KEY_FENCEID;
    public static final String BUNDLE_KEY_FENCESTATUS;
    public static final String BUNDLE_KEY_LOCERRORCODE;
    public static final Parcelable.Creator CREATOR;
    public static final int ERROR_CODE_EXISTS;
    public static final int ERROR_CODE_FAILURE_AUTH;
    public static final int ERROR_CODE_FAILURE_CONNECTION;
    public static final int ERROR_CODE_FAILURE_PARSER;
    public static final int ERROR_CODE_INVALID_PARAMETER;
    public static final int ERROR_CODE_UNKNOWN;
    public static final int ERROR_NO_VALIDFENCE;
    public static final int STATUS_IN;
    public static final int STATUS_LOCFAIL;
    public static final int STATUS_OUT;
    public static final int STATUS_STAYED;
    public static final int STATUS_UNKNOWN;
    public static final int TYPE_AMAPPOI;
    public static final int TYPE_DISTRICT;
    public static final int TYPE_POLYGON;
    public static final int TYPE_ROUND;
    private String a;
    private String b;
    private String c;
    private PendingIntent d;
    private int e;
    private PoiItem f;
    private List g;
    private List h;
    private float i;
    private long j;
    private int k;
    private float l;
    private float m;
    private DPoint n;
    private int o;
    private long p;
    private boolean q;
    private AMapLocation r;

    static {
    }

    public GeoFence() {
    }

    protected GeoFence(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getActivatesAction() {
        return this.k;
    }

    public DPoint getCenter() {
    }

    public AMapLocation getCurrentLocation() {
        return this.r;
    }

    public String getCustomId() {
        return this.b;
    }

    public List getDistrictItemList() {
    }

    public long getEnterTime() {
    }

    public long getExpiration() {
    }

    public String getFenceId() {
    }

    public float getMaxDis2Center() {
    }

    public float getMinDis2Center() {
        return this.l;
    }

    public PendingIntent getPendingIntent() {
        return this.d;
    }

    public String getPendingIntentAction() {
    }

    public PoiItem getPoiItem() {
    }

    public List getPointList() {
    }

    public float getRadius() {
    }

    public int getStatus() {
    }

    public int getType() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAble() {
    }

    public void setAble(boolean z) {
    }

    public void setActivatesAction(int v) {
    }

    public void setCenter(DPoint dPoint0) {
    }

    public void setCurrentLocation(AMapLocation aMapLocation0) {
    }

    public void setCustomId(String s) {
    }

    public void setDistrictItemList(List list0) {
    }

    public void setEnterTime(long v) {
    }

    public void setExpiration(long v) {
    }

    public void setFenceId(String s) {
    }

    public void setMaxDis2Center(float f) {
    }

    public void setMinDis2Center(float f) {
        this.l = f;
    }

    public void setPendingIntent(PendingIntent pendingIntent0) {
    }

    public void setPendingIntentAction(String s) {
    }

    public void setPoiItem(PoiItem poiItem0) {
        this.f = poiItem0;
    }

    public void setPointList(List list0) {
    }

    public void setRadius(float f) {
    }

    public void setStatus(int v) {
    }

    public void setType(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.fence.GeoFence.1 implements Parcelable.Creator {
        com.amap.api.fence.GeoFence.1() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public final Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public final Object[] newArray(int v) {
        }
    }

}

