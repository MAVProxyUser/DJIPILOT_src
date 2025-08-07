package com.mapzen.android.lost.api;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapzen.android.lost.internal.PidReader;

public final class LocationRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final int PRIORITY_BALANCED_POWER_ACCURACY;
    public static final int PRIORITY_HIGH_ACCURACY;
    public static final int PRIORITY_LOW_POWER;
    public static final int PRIORITY_NO_POWER;
    private long ict;
    private long interval;
    static final long iqG;
    static final long iqH;
    static final float iqI;
    private float iqJ;
    private PidReader iqK;
    long iqL;
    private int priority;

    static {
    }

    private LocationRequest() {
        this.interval = 3600000L;
        this.ict = 600000L;
        this.iqJ = 0.0f;
        this.priority = 102;
        this.iqK = new PidReader() {
            final LocationRequest iqM;

            @Override  // com.mapzen.android.lost.internal.PidReader
            public long cBO() {
            }
        };
        this.cBM();
    }

    protected LocationRequest(Parcel parcel0) {
    }

    public LocationRequest(LocationRequest locationRequest0) {
    }

    private LocationRequest(PidReader pidReader0) {
        this.interval = 3600000L;
        this.ict = 600000L;
        this.iqJ = 0.0f;
        this.priority = 102;
        this.iqK = new PidReader() {
            final LocationRequest iqM;

            @Override  // com.mapzen.android.lost.internal.PidReader
            public long cBO() {
            }
        };
        this.iqK = pidReader0;
        this.cBM();
    }

    public LocationRequest Cccccccc(long v) {
    }

    public LocationRequest Ccccccccc(long v) {
    }

    public LocationRequest Ct(int v) {
    }

    public static LocationRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PidReader pidReader0) {
    }

    public LocationRequest bC(float f) {
    }

    private void cBM() {
        this.iqL = this.iqK.cBO();
    }

    public static LocationRequest cBN() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public long getFastestInterval() {
    }

    public long getInterval() {
    }

    public int getPriority() {
    }

    public float getSmallestDisplacement() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapzen.android.lost.api.LocationRequest.2 implements Parcelable.Creator {
        public LocationRequest[] Cu(int v) {
        }

        public LocationRequest Illllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

