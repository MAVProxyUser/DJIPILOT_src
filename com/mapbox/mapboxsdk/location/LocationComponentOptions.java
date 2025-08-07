package com.mapbox.mapboxsdk.location;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.view.animation.Interpolator;
import com.mapbox.mapboxsdk.R.dimen;
import com.mapbox.mapboxsdk.R.styleable;

public class LocationComponentOptions implements Parcelable {
    public static class Builder {
        private int[] hZk;
        private String idY;
        private float ieB;
        private float ieC;
        private float ieD;
        private Interpolator ieE;
        private Float ieF;
        private Integer ieG;
        private Integer ieH;
        private Integer ieI;
        private Integer ieJ;
        private Integer ieK;
        private Integer ieL;
        private Integer ieM;
        private Float ieN;
        private Boolean ieO;
        private Long ieP;
        private Float ieQ;
        private Float ieR;
        private Boolean ieS;
        private Float ieT;
        private Float ieU;
        private Float ieV;
        private Boolean ieW;
        private Boolean ieX;
        private int ieY;
        private String iea;
        private String iec;
        private String iee;
        private String ief;
        private String ieh;
        private Integer iei;
        private Integer iej;
        private Integer iek;
        private Integer iel;
        private Integer iem;
        private RectF ieu;
        private String iev;
        private String iew;
        private Boolean iey;
        private Boolean iez;

        Builder() {
        }

        private Builder(LocationComponentOptions locationComponentOptions0) {
        }

        Builder(LocationComponentOptions locationComponentOptions0, com.mapbox.mapboxsdk.location.LocationComponentOptions.1 locationComponentOptions$10) {
        }

        public Builder Be(int v) {
        }

        public Builder Bf(int v) {
        }

        public Builder Bg(int v) {
            this.ieI = v;
            return this;
        }

        public Builder Bh(int v) {
        }

        public Builder Bi(int v) {
        }

        public Builder Bj(int v) {
        }

        public Builder Bk(int v) {
        }

        public Builder Bl(int v) {
        }

        public Builder Uuuu(Integer integer0) {
        }

        public Builder Uuuuu(Integer integer0) {
        }

        public Builder Uuuuuu(Integer integer0) {
            this.iek = integer0;
            return this;
        }

        public Builder Uuuuuuu(Integer integer0) {
            this.iej = integer0;
            return this;
        }

        public Builder Uuuuuuuu(Integer integer0) {
        }

        @Deprecated
        public Builder Wwwww(int[] arr_v) {
            if(arr_v != null) {
                this.hZk = arr_v;
                return this;
            }
            throw new NullPointerException("Null padding");
        }

        public Builder Wwwwwwwwwwwwwwwwwww(RectF rectF0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
            this.ieE = interpolator0;
            return this;
        }

        static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationComponentOptions$Builder0, Boolean boolean0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationComponentOptions$Builder0, float f) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationComponentOptions$Builder0, float f) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationComponentOptions$Builder0, float f) {
        }

        static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationComponentOptions$Builder0, Boolean boolean0) {
        }

        public Builder Zzzzzzzzz(long v) {
        }

        public Builder bh(float f) {
        }

        public Builder bi(float f) {
            this.ieN = f;
            return this;
        }

        public Builder bj(float f) {
        }

        public Builder bk(float f) {
        }

        public Builder bl(float f) {
        }

        public Builder bm(float f) {
        }

        public Builder bn(float f) {
        }

        public Builder bo(float f) {
        }

        public Builder bp(float f) {
            this.ieC = f;
            return this;
        }

        public Builder bq(float f) {
        }

        public LocationComponentOptions csx() {
            LocationComponentOptions locationComponentOptions0 = this.csy();
            if(locationComponentOptions0.crI() >= 0.0f && locationComponentOptions0.crI() <= 1.0f) {
                if(locationComponentOptions0.csb() >= 0.0f) {
                    if(locationComponentOptions0.csl() != null && locationComponentOptions0.csm() != null) {
                        throw new IllegalArgumentException("You cannot set both layerAbove and layerBelow options. Choose one or the other.");
                    }
                    if(locationComponentOptions0.csq() == null) {
                        String s = locationComponentOptions0.csr() == null ? "" : " pulseFadeEnabled";
                        if(locationComponentOptions0.css() != null) {
                            s = s + " pulseColor";
                        }
                        if((locationComponentOptions0.cst() > 0.0f)) {
                            s = s + " pulseSingleDuration";
                        }
                        if((locationComponentOptions0.csu() > 0.0f)) {
                            s = s + " pulseMaxRadius";
                        }
                        if(((locationComponentOptions0.csv() >= 0.0f)) && ((locationComponentOptions0.csv() <= 1.0f))) {
                            s = s + " pulseAlpha";
                        }
                        if(locationComponentOptions0.csw() != null) {
                            s = s + " pulseInterpolator";
                        }
                        if(s.isEmpty()) {
                            return locationComponentOptions0;
                        }
                        throw new IllegalStateException("You\'ve set up the following pulsing circle options but have not enabled the pulsing circle via the LocationComponentOptions builder:" + s + ". Enable the pulsing circle if you\'re going to set pulsing options.");
                    }
                    return locationComponentOptions0;
                }
                throw new IllegalArgumentException("Invalid shadow size " + locationComponentOptions0.csb() + ". Must be >= 0");
            }
            throw new IllegalArgumentException("Accuracy alpha value must be between 0.0 and 1.0.");
        }

        LocationComponentOptions csy() {
            String s = this.ieF == null ? " accuracyAlpha" : "";
            if(this.ieG == null) {
                s = s + " accuracyColor";
            }
            if(this.ieH == null) {
                s = s + " backgroundDrawableStale";
            }
            if(this.ieI == null) {
                s = s + " foregroundDrawableStale";
            }
            if(this.ieJ == null) {
                s = s + " gpsDrawable";
            }
            if(this.ieK == null) {
                s = s + " foregroundDrawable";
            }
            if(this.ieL == null) {
                s = s + " backgroundDrawable";
            }
            if(this.ieM == null) {
                s = s + " bearingDrawable";
            }
            if(this.ieN == null) {
                s = s + " elevation";
            }
            if(this.ieO == null) {
                s = s + " enableStaleState";
            }
            if(this.ieP == null) {
                s = s + " staleStateTimeout";
            }
            if(this.hZk == null) {
                s = s + " padding";
            }
            if(this.ieQ == null) {
                s = s + " maxZoomIconScale";
            }
            if(this.ieR == null) {
                s = s + " minZoomIconScale";
            }
            if(this.ieS == null) {
                s = s + " trackingGesturesManagement";
            }
            if(this.ieT == null) {
                s = s + " trackingInitialMoveThreshold";
            }
            if(this.ieU == null) {
                s = s + " trackingMultiFingerMoveThreshold";
            }
            if(this.ieV == null) {
                s = s + " trackingAnimationDurationMultiplier";
            }
            if(s.isEmpty()) {
                return new LocationComponentOptions(((float)this.ieF), ((int)this.ieG), ((int)this.ieH), this.idY, ((int)this.ieI), this.iea, ((int)this.ieJ), this.iec, ((int)this.ieK), this.iee, ((int)this.ieL), this.ief, ((int)this.ieM), this.ieh, this.iei, this.iej, this.iek, this.iel, this.iem, ((float)this.ieN), this.ieO.booleanValue(), ((long)this.ieP), this.hZk, ((float)this.ieQ), ((float)this.ieR), this.ieS.booleanValue(), ((float)this.ieT), ((float)this.ieU), this.ieu, this.iev, this.iew, ((float)this.ieV), this.ieW.booleanValue(), this.ieX.booleanValue(), this.iey, this.iez, ((int)this.ieY), this.ieB, this.ieC, this.ieD, this.ieE);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        public Builder dG(Boolean boolean0) {
            this.ieW = boolean0;
            return this;
        }

        public Builder nr(boolean z) {
            this.ieO = Boolean.valueOf(z);
            return this;
        }

        public Builder ns(boolean z) {
            this.ieS = Boolean.valueOf(z);
            return this;
        }

        public Builder nt(boolean z) {
        }

        public Builder nu(boolean z) {
        }

        public Builder nv(boolean z) {
        }

        public Builder pU(String s) {
        }

        public Builder pV(String s) {
        }

        public Builder pW(String s) {
        }

        public Builder pX(String s) {
            this.iee = s;
            return this;
        }

        public Builder pY(String s) {
        }

        public Builder pZ(String s) {
        }

        public Builder qa(String s) {
        }

        public Builder qb(String s) {
        }
    }

    public static final Parcelable.Creator CREATOR;
    private int backgroundDrawable;
    private float elevation;
    private int[] hZk;
    private boolean iby;
    private boolean ibz;
    private static final float idK;
    private static final float idL;
    private static final float idM;
    private static final int[] idN;
    private static final long idO;
    private static final float idP;
    private static final long idQ;
    private static final float idR;
    public static final float idS;
    private float idT;
    private int idW;
    private int idX;
    private String idY;
    private int idZ;
    private Integer ieA;
    private float ieB;
    private float ieC;
    private float ieD;
    private Interpolator ieE;
    private String iea;
    private int ieb;
    private String iec;
    private int ied;
    private String iee;
    private String ief;
    private int ieg;
    private String ieh;
    private Integer iei;
    private Integer iej;
    private Integer iek;
    private Integer iel;
    private Integer iem;
    private boolean ien;
    private long ieo;
    private float iep;
    private float ieq;
    private boolean ier;
    private float ies;
    private float iet;
    private RectF ieu;
    private String iev;
    private String iew;
    private float iex;
    private Boolean iey;
    private Boolean iez;

    static {
    }

    public LocationComponentOptions(float f, int v, int v1, String s, int v2, String s1, int v3, String s2, int v4, String s3, int v5, String s4, int v6, String s5, Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4, float f1, boolean z, long v7, int[] arr_v, float f2, float f3, boolean z1, float f4, float f5, RectF rectF0, String s6, String s7, float f6, boolean z2, boolean z3, Boolean boolean0, Boolean boolean1, Integer integer5, float f7, float f8, float f9, Interpolator interpolator0) {
    }

    protected LocationComponentOptions(Parcel parcel0) {
    }

    public static LocationComponentOptions Illllllllllllllllllllllllllll(Context context0, int v) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(v, styleable.mapbox_LocationComponent);
        Builder locationComponentOptions$Builder0 = new Builder().nr(true).Zzzzzzzzz(30000L).bj(1.0f).bk(0.6f).Wwwww(LocationComponentOptions.idN);
        locationComponentOptions$Builder0.Bi(typedArray0.getResourceId(styleable.mapbox_LocationComponent_mapbox_foregroundDrawable, -1));
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_foregroundTintColor)) {
            locationComponentOptions$Builder0.Uuuuuuu(Integer.valueOf(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_foregroundTintColor, -1)));
        }
        locationComponentOptions$Builder0.Bj(typedArray0.getResourceId(styleable.mapbox_LocationComponent_mapbox_backgroundDrawable, -1));
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_backgroundTintColor)) {
            locationComponentOptions$Builder0.Uuuuuu(Integer.valueOf(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_backgroundTintColor, -1)));
        }
        locationComponentOptions$Builder0.Bg(typedArray0.getResourceId(styleable.mapbox_LocationComponent_mapbox_foregroundDrawableStale, -1));
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_foregroundStaleTintColor)) {
            locationComponentOptions$Builder0.Uuuuu(Integer.valueOf(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_foregroundStaleTintColor, -1)));
        }
        locationComponentOptions$Builder0.Bf(typedArray0.getResourceId(styleable.mapbox_LocationComponent_mapbox_backgroundDrawableStale, -1));
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_backgroundStaleTintColor)) {
            locationComponentOptions$Builder0.Uuuu(Integer.valueOf(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_backgroundStaleTintColor, -1)));
        }
        locationComponentOptions$Builder0.Bk(typedArray0.getResourceId(styleable.mapbox_LocationComponent_mapbox_bearingDrawable, -1));
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_bearingTintColor)) {
            locationComponentOptions$Builder0.Uuuuuuuu(Integer.valueOf(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_bearingTintColor, -1)));
        }
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_enableStaleState)) {
            locationComponentOptions$Builder0.nr(typedArray0.getBoolean(styleable.mapbox_LocationComponent_mapbox_enableStaleState, true));
        }
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_staleStateTimeout)) {
            locationComponentOptions$Builder0.Zzzzzzzzz(((long)typedArray0.getInteger(styleable.mapbox_LocationComponent_mapbox_staleStateTimeout, 30000)));
        }
        locationComponentOptions$Builder0.Bh(typedArray0.getResourceId(styleable.mapbox_LocationComponent_mapbox_gpsDrawable, -1));
        float f = typedArray0.getDimension(styleable.mapbox_LocationComponent_mapbox_elevation, 0.0f);
        locationComponentOptions$Builder0.Be(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_accuracyColor, -1));
        locationComponentOptions$Builder0.bh(typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_accuracyAlpha, 0.15f));
        locationComponentOptions$Builder0.bi(f);
        locationComponentOptions$Builder0.ns(typedArray0.getBoolean(styleable.mapbox_LocationComponent_mapbox_trackingGesturesManagement, false));
        float f1 = context0.getResources().getDimension(dimen.mapbox_locationComponentTrackingInitialMoveThreshold);
        locationComponentOptions$Builder0.bl(typedArray0.getDimension(styleable.mapbox_LocationComponent_mapbox_trackingInitialMoveThreshold, f1));
        float f2 = context0.getResources().getDimension(dimen.mapbox_locationComponentTrackingMultiFingerMoveThreshold);
        locationComponentOptions$Builder0.bm(typedArray0.getDimension(styleable.mapbox_LocationComponent_mapbox_trackingMultiFingerMoveThreshold, f2));
        locationComponentOptions$Builder0.Wwwww(new int[]{typedArray0.getInt(styleable.mapbox_LocationComponent_mapbox_iconPaddingLeft, 0), typedArray0.getInt(styleable.mapbox_LocationComponent_mapbox_iconPaddingTop, 0), typedArray0.getInt(styleable.mapbox_LocationComponent_mapbox_iconPaddingRight, 0), typedArray0.getInt(styleable.mapbox_LocationComponent_mapbox_iconPaddingBottom, 0)});
        locationComponentOptions$Builder0.qa(typedArray0.getString(styleable.mapbox_LocationComponent_mapbox_layer_above));
        locationComponentOptions$Builder0.qb(typedArray0.getString(styleable.mapbox_LocationComponent_mapbox_layer_below));
        float f3 = typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_minZoomIconScale, 0.6f);
        float f4 = typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_maxZoomIconScale, 1.0f);
        locationComponentOptions$Builder0.bk(f3);
        locationComponentOptions$Builder0.bj(f4);
        locationComponentOptions$Builder0.bn(typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_trackingAnimationDurationMultiplier, 1.1f));
        Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions$Builder0, Boolean.valueOf(typedArray0.getBoolean(styleable.mapbox_LocationComponent_mapbox_compassAnimationEnabled, true)));
        locationComponentOptions$Builder0.ieX = Boolean.valueOf(typedArray0.getBoolean(styleable.mapbox_LocationComponent_mapbox_accuracyAnimationEnabled, true));
        locationComponentOptions$Builder0.iey = Boolean.valueOf(typedArray0.getBoolean(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleEnabled, false));
        Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions$Builder0, Boolean.valueOf(typedArray0.getBoolean(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleFadeEnabled, true)));
        if(typedArray0.hasValue(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleColor)) {
            locationComponentOptions$Builder0.Bl(typedArray0.getColor(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleColor, -1));
        }
        Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions$Builder0, typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleDuration, 2300.0f));
        Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions$Builder0, typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleRadius, 35.0f));
        Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions$Builder0, typedArray0.getFloat(styleable.mapbox_LocationComponent_mapbox_pulsingLocationCircleAlpha, 1.0f));
        typedArray0.recycle();
        return locationComponentOptions$Builder0.csx();
    }

    static Interpolator Wwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static Integer Wwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    public static Builder bH(Context context0) {
    }

    public Builder crH() {
        return new Builder(this, null);
    }

    public float crI() {
    }

    public int crJ() {
    }

    public int crK() {
    }

    public String crL() {
    }

    public int crM() {
    }

    public String crN() {
    }

    public int crO() {
    }

    public String crP() {
    }

    public int crQ() {
        return this.ied;
    }

    public String crR() {
    }

    public int crS() {
    }

    public String crT() {
    }

    public int crU() {
    }

    public String crV() {
    }

    public Integer crW() {
    }

    public Integer crX() {
    }

    public Integer crY() {
    }

    public Integer crZ() {
    }

    public Integer csa() {
    }

    public float csb() {
    }

    public boolean csc() {
    }

    public long csd() {
        return this.ieo;
    }

    public int[] cse() {
    }

    public float csf() {
    }

    public float csg() {
        return this.ieq;
    }

    public boolean csh() {
        return this.ier;
    }

    public float csi() {
    }

    public float csj() {
    }

    public RectF csk() {
    }

    public String csl() {
    }

    public String csm() {
    }

    public float csn() {
    }

    public boolean cso() {
        return this.iby;
    }

    public boolean csp() {
    }

    public Boolean csq() {
    }

    public Boolean csr() {
    }

    public Integer css() {
    }

    public float cst() {
    }

    public float csu() {
    }

    public float csv() {
    }

    public Interpolator csw() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.location.LocationComponentOptions.1 implements Parcelable.Creator {
        public LocationComponentOptions[] Bd(int v) {
        }

        public LocationComponentOptions Illlllllllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.Illlllllllllllllllllll(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

