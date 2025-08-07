package com.mapbox.mapboxsdk.offline;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;

public class OfflineGeometryRegionDefinition implements OfflineRegionDefinition {
    public static final Parcelable.Creator CREATOR;
    private Geometry geometry;
    private boolean includeIdeographs;
    private double maxZoom;
    private double minZoom;
    private float pixelRatio;
    private String styleURL;

    static {
    }

    public OfflineGeometryRegionDefinition(Parcel parcel0) {
    }

    public OfflineGeometryRegionDefinition(String s, Geometry geometry0, double f, double f1, float f2) {
    }

    public OfflineGeometryRegionDefinition(String s, Geometry geometry0, double f, double f1, float f2, boolean z) {
        this.styleURL = s;
        this.geometry = geometry0;
        this.minZoom = f;
        this.maxZoom = f1;
        this.pixelRatio = f2;
        this.includeIdeographs = z;
    }

    public Geometry bVB() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public LatLngBounds getBounds() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public boolean getIncludeIdeographs() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public double getMaxZoom() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public double getMinZoom() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public float getPixelRatio() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public String getStyleURL() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public String getType() {
        return "shaperegion";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.styleURL);
        parcel0.writeString(Feature.fromGeometry(this.geometry).toJson());
        parcel0.writeDouble(this.minZoom);
        parcel0.writeDouble(this.maxZoom);
        parcel0.writeFloat(this.pixelRatio);
        parcel0.writeByte(((byte)this.includeIdeographs));
    }

    final class com.mapbox.mapboxsdk.offline.OfflineGeometryRegionDefinition.1 implements Parcelable.Creator {
        public OfflineGeometryRegionDefinition[] BN(int v) {
            return new OfflineGeometryRegionDefinition[v];
        }

        public OfflineGeometryRegionDefinition Illlllllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

