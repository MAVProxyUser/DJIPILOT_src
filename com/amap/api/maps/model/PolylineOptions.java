package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class PolylineOptions extends BaseOptions implements Parcelable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LineCapType extends Enum {
        private static final LineCapType[] $VALUES;
        public static final enum LineCapType LineCapArrow;
        public static final enum LineCapType LineCapButt;
        public static final enum LineCapType LineCapRound;
        public static final enum LineCapType LineCapSquare;
        private int type;

        static {
        }

        private LineCapType(String s, int v, int v1) {
        }

        public int getTypeValue() {
        }

        public static LineCapType valueOf(int v) {
            LineCapType[] arr_polylineOptions$LineCapType = LineCapType.values();
            return arr_polylineOptions$LineCapType[Math.max(0, Math.min(v, arr_polylineOptions$LineCapType.length))];
        }

        public static LineCapType valueOf(String s) {
        }

        public static LineCapType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LineJoinType extends Enum {
        private static final LineJoinType[] $VALUES;
        public static final enum LineJoinType LineJoinBevel;
        public static final enum LineJoinType LineJoinMiter;
        public static final enum LineJoinType LineJoinRound;
        private int type;

        static {
        }

        private LineJoinType(String s, int v, int v1) {
        }

        public int getTypeValue() {
        }

        public static LineJoinType valueOf(int v) {
        }

        public static LineJoinType valueOf(String s) {
            return (LineJoinType)Enum.valueOf(LineJoinType.class, s);
        }

        public static LineJoinType[] values() {
        }
    }

    public static final PolylineOptionsCreator CREATOR;
    public static final int DOTTEDLINE_TYPE_CIRCLE;
    public static final int DOTTEDLINE_TYPE_SQUARE;
    String a;
    private String bitmapSymbol;
    private List bitmapSymbolList;
    private int color;
    private List colorValues;
    private List customIndexs;
    private BitmapDescriptor customTexture;
    private List customTextureList;
    private int dottedLineType;
    private boolean isAboveMaskLayer;
    private boolean isColorValuesUpdated;
    private boolean isCustomIndexesUpdated;
    private boolean isCustomTextureListUpdated;
    private boolean isDottedLine;
    private boolean isGeodesic;
    private boolean isGradient;
    private boolean isPointsUpdated;
    private boolean isUseTexture;
    private boolean isVisible;
    private int[] jniColorValues;
    private int[] jniCustomIndexes;
    private LineCapType lineCapType;
    private LineJoinType lineJoinType;
    private int nLineCapType;
    private int nLineJoinType;
    private double[] pointList;
    private final List points;
    private float shownRangeBegin;
    private float shownRangeEnd;
    private float shownRatio;
    private float transparency;
    private final String type;
    private float width;
    private float zIndex;

    static {
    }

    public PolylineOptions aboveMaskLayer(boolean z) {
    }

    public PolylineOptions add(LatLng latLng0) {
    }

    public PolylineOptions add(LatLng[] arr_latLng) {
    }

    public PolylineOptions addAll(Iterable iterable0) {
    }

    public PolylineOptions color(int v) {
    }

    public PolylineOptions colorValues(List list0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public PolylineOptions geodesic(boolean z) {
    }

    public int getColor() {
    }

    public List getColorValues() {
    }

    public BitmapDescriptor getCustomTexture() {
    }

    public List getCustomTextureIndex() {
    }

    public List getCustomTextureList() {
    }

    public int getDottedLineType() {
    }

    public LineCapType getLineCapType() {
    }

    public LineJoinType getLineJoinType() {
        return this.lineJoinType;
    }

    public List getPoints() {
    }

    public float getShownRangeBegin() {
    }

    public float getShownRangeEnd() {
    }

    public float getShownRatio() {
    }

    public float getTransparency() {
    }

    public float getWidth() {
    }

    public float getZIndex() {
    }

    public boolean isAboveMaskLayer() {
    }

    public boolean isDottedLine() {
    }

    public boolean isGeodesic() {
    }

    public boolean isUseGradient() {
    }

    public boolean isUseTexture() {
        return this.isUseTexture;
    }

    public boolean isVisible() {
    }

    public PolylineOptions lineCapType(LineCapType polylineOptions$LineCapType0) {
    }

    public PolylineOptions lineJoinType(LineJoinType polylineOptions$LineJoinType0) {
    }

    public PolylineOptions setCustomTexture(BitmapDescriptor bitmapDescriptor0) {
        this.customTexture = bitmapDescriptor0;
        if(bitmapDescriptor0 != null) {
            this.bitmapSymbol = bitmapDescriptor0.getId();
        }
        return this;
    }

    public PolylineOptions setCustomTextureIndex(List list0) {
    }

    public PolylineOptions setCustomTextureList(List list0) {
    }

    public PolylineOptions setDottedLine(boolean z) {
        this.isDottedLine = z;
        return this;
    }

    public PolylineOptions setDottedLineType(int v) {
    }

    public void setPoints(List list0) {
        if(list0 != null) {
            List list1 = this.points;
            if(list1 != list0) {
                try {
                    list1.clear();
                    this.points.addAll(list0);
                    this.isPointsUpdated = true;
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
                return;
            }
        }
    }

    public PolylineOptions setShownRange(float f, float f1) {
    }

    public PolylineOptions setShownRatio(float f) {
        this.shownRatio = f;
        return this;
    }

    public PolylineOptions setUseTexture(boolean z) {
    }

    public PolylineOptions transparency(float f) {
    }

    public PolylineOptions useGradient(boolean z) {
    }

    public PolylineOptions visible(boolean z) {
    }

    public PolylineOptions width(float f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public PolylineOptions zIndex(float f) {
    }
}

