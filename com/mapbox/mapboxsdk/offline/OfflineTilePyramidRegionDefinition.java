package com.mapbox.mapboxsdk.offline;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds.Builder;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;

public class OfflineTilePyramidRegionDefinition implements OfflineRegionDefinition {
    public static final Parcelable.Creator CREATOR;
    private LatLngBounds bounds;
    private boolean includeIdeographs;
    private double maxZoom;
    private double minZoom;
    private float pixelRatio;
    private String styleURL;

    static {
        OfflineTilePyramidRegionDefinition.CREATOR = new Parcelable.Creator() {
            public OfflineTilePyramidRegionDefinition[] BP(int v) {
            }

            public OfflineTilePyramidRegionDefinition Illllllllllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Illllllllllllllllll(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public OfflineTilePyramidRegionDefinition(Parcel parcel0) {
        this.styleURL = parcel0.readString();
        this.bounds = new Builder().Wwwwwwwwwwwwwwwww(new LatLng(parcel0.readDouble(), parcel0.readDouble())).Wwwwwwwwwwwwwwwww(new LatLng(parcel0.readDouble(), parcel0.readDouble())).cqn();
        this.minZoom = parcel0.readDouble();
        this.maxZoom = parcel0.readDouble();
        this.pixelRatio = parcel0.readFloat();
        this.includeIdeographs = parcel0.readByte() != 0;
    }

    public OfflineTilePyramidRegionDefinition(String s, LatLngBounds latLngBounds0, double f, double f1, float f2) {
    }

    public OfflineTilePyramidRegionDefinition(String s, LatLngBounds latLngBounds0, double f, double f1, float f2, boolean z) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public LatLngBounds getBounds() {
        return this.bounds;
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public boolean getIncludeIdeographs() {
    }

    @Override  // com.mapbox.mapboxsdk.offline.OfflineRegionDefinition
    public double getMaxZoom() {
        return this.maxZoom;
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
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

