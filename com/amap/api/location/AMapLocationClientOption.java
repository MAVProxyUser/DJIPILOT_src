package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class AMapLocationClientOption implements Parcelable, Cloneable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AMapLocationMode extends Enum {
        public static final enum AMapLocationMode Battery_Saving;
        public static final enum AMapLocationMode Device_Sensors;
        public static final enum AMapLocationMode Hight_Accuracy;
        private static final AMapLocationMode[] a;

        static {
        }

        private AMapLocationMode(String s, int v) {
        }

        public static AMapLocationMode valueOf(String s) {
        }

        public static AMapLocationMode[] values() {
            return (AMapLocationMode[])AMapLocationMode.a.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AMapLocationProtocol extends Enum {
        public static final enum AMapLocationProtocol HTTP;
        public static final enum AMapLocationProtocol HTTPS;
        private int a;
        private static final AMapLocationProtocol[] b;

        static {
        }

        private AMapLocationProtocol(String s, int v, int v1) {
        }

        public final int getValue() {
        }

        public static AMapLocationProtocol valueOf(String s) {
        }

        public static AMapLocationProtocol[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AMapLocationPurpose extends Enum {
        public static final enum AMapLocationPurpose SignIn;
        public static final enum AMapLocationPurpose Sport;
        public static final enum AMapLocationPurpose Transport;
        private static final AMapLocationPurpose[] a;

        static {
        }

        private AMapLocationPurpose(String s, int v) {
        }

        public static AMapLocationPurpose valueOf(String s) {
        }

        public static AMapLocationPurpose[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GeoLanguage extends Enum {
        public static final enum GeoLanguage DEFAULT;
        public static final enum GeoLanguage EN;
        public static final enum GeoLanguage ZH;
        private static final GeoLanguage[] a;

        static {
        }

        private GeoLanguage(String s, int v) {
        }

        public static GeoLanguage valueOf(String s) {
        }

        public static GeoLanguage[] values() {
        }
    }

    private static boolean A;
    private float B;
    private AMapLocationPurpose C;
    public static final Parcelable.Creator CREATOR;
    public static boolean OPEN_ALWAYS_SCAN_WIFI;
    public static long SCAN_WIFI_INTERVAL;
    static String a;
    boolean b;
    String c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private long h;
    private long i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private AMapLocationMode o;
    private static AMapLocationProtocol p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private long x;
    private long y;
    private GeoLanguage z;

    static {
    }

    public AMapLocationClientOption() {
    }

    protected AMapLocationClientOption(Parcel parcel0) {
    }

    public AMapLocationClientOption clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static String getAPIKEY() {
    }

    public float getDeviceModeDistanceFilter() {
        return this.B;
    }

    public GeoLanguage getGeoLanguage() {
        return this.z;
    }

    public long getGpsFirstTimeout() {
    }

    public long getHttpTimeOut() {
        return this.i;
    }

    public long getInterval() {
    }

    public long getLastLocationLifeCycle() {
    }

    public AMapLocationMode getLocationMode() {
        return this.o;
    }

    public AMapLocationProtocol getLocationProtocol() {
    }

    public AMapLocationPurpose getLocationPurpose() {
        return this.C;
    }

    public long getScanWifiInterval() {
        return AMapLocationClientOption.SCAN_WIFI_INTERVAL;
    }

    public static boolean isDownloadCoordinateConvertLibrary() {
    }

    public boolean isGpsFirst() {
    }

    public boolean isKillProcess() {
        return this.q;
    }

    public boolean isLocationCacheEnable() {
    }

    public boolean isMockEnable() {
    }

    public boolean isNeedAddress() {
    }

    public boolean isOffset() {
    }

    public boolean isOnceLocation() {
    }

    public boolean isOnceLocationLatest() {
    }

    public static boolean isOpenAlwaysScanWifi() {
    }

    public boolean isSensorEnable() {
    }

    public boolean isWifiActiveScan() {
    }

    public boolean isWifiScan() {
    }

    public AMapLocationClientOption setDeviceModeDistanceFilter(float f) {
    }

    public static void setDownloadCoordinateConvertLibrary(boolean z) {
        AMapLocationClientOption.A = z;
    }

    public AMapLocationClientOption setGeoLanguage(GeoLanguage aMapLocationClientOption$GeoLanguage0) {
    }

    public AMapLocationClientOption setGpsFirst(boolean z) {
        this.r = z;
        return this;
    }

    public AMapLocationClientOption setGpsFirstTimeout(long v) {
    }

    public AMapLocationClientOption setHttpTimeOut(long v) {
        this.i = v;
        return this;
    }

    public AMapLocationClientOption setInterval(long v) {
    }

    public AMapLocationClientOption setKillProcess(boolean z) {
    }

    public AMapLocationClientOption setLastLocationLifeCycle(long v) {
        this.x = v;
        return this;
    }

    public AMapLocationClientOption setLocationCacheEnable(boolean z) {
    }

    public AMapLocationClientOption setLocationMode(AMapLocationMode aMapLocationClientOption$AMapLocationMode0) {
    }

    public static void setLocationProtocol(AMapLocationProtocol aMapLocationClientOption$AMapLocationProtocol0) {
    }

    public AMapLocationClientOption setLocationPurpose(AMapLocationPurpose aMapLocationClientOption$AMapLocationPurpose0) {
    }

    public AMapLocationClientOption setMockEnable(boolean z) {
    }

    public AMapLocationClientOption setNeedAddress(boolean z) {
    }

    public AMapLocationClientOption setOffset(boolean z) {
    }

    public AMapLocationClientOption setOnceLocation(boolean z) {
    }

    public AMapLocationClientOption setOnceLocationLatest(boolean z) {
        this.u = z;
        return this;
    }

    public static void setOpenAlwaysScanWifi(boolean z) {
    }

    public static void setScanWifiInterval(long v) {
    }

    public AMapLocationClientOption setSensorEnable(boolean z) {
    }

    public AMapLocationClientOption setWifiActiveScan(boolean z) {
    }

    public AMapLocationClientOption setWifiScan(boolean z) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeLong(this.h);
        parcel0.writeLong(this.i);
        parcel0.writeByte(((byte)this.j));
        parcel0.writeByte(((byte)this.k));
        parcel0.writeByte(((byte)this.l));
        parcel0.writeByte(((byte)this.m));
        parcel0.writeByte(((byte)this.n));
        int v1 = -1;
        parcel0.writeInt((this.o == null ? -1 : this.o.ordinal()));
        parcel0.writeByte(((byte)this.q));
        parcel0.writeByte(((byte)this.r));
        parcel0.writeByte(((byte)this.s));
        parcel0.writeByte(((byte)this.t));
        parcel0.writeByte(((byte)this.u));
        parcel0.writeByte(((byte)this.v));
        parcel0.writeByte(((byte)this.w));
        parcel0.writeLong(this.x);
        parcel0.writeInt((AMapLocationClientOption.p == null ? -1 : this.getLocationProtocol().ordinal()));
        parcel0.writeInt((this.z == null ? -1 : this.z.ordinal()));
        parcel0.writeByte(((byte)AMapLocationClientOption.A));
        parcel0.writeFloat(this.B);
        AMapLocationPurpose aMapLocationClientOption$AMapLocationPurpose0 = this.C;
        if(aMapLocationClientOption$AMapLocationPurpose0 != null) {
            v1 = aMapLocationClientOption$AMapLocationPurpose0.ordinal();
        }
        parcel0.writeInt(v1);
        parcel0.writeInt(((int)AMapLocationClientOption.OPEN_ALWAYS_SCAN_WIFI));
        parcel0.writeLong(this.y);
    }

    final class com.amap.api.location.AMapLocationClientOption.1 implements Parcelable.Creator {
        @Override  // android.os.Parcelable$Creator
        public final Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public final Object[] newArray(int v) {
        }
    }


    final class com.amap.api.location.AMapLocationClientOption.2 {
        static final int[] a;

        static {
        }
    }

}

