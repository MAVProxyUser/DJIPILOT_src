package com.mapbox.mapboxsdk.geometry;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class LatLngBounds implements Parcelable {
    public static final class Builder {
        private final List iaS;

        public Builder Wwwwwwwwwwwwwwwww(LatLng latLng0) {
        }

        public LatLngBounds cqn() {
        }

        public Builder dK(List list0) {
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final double latitudeNorth;
    private final double latitudeSouth;
    private final double longitudeEast;
    private final double longitudeWest;

    static {
    }

    LatLngBounds(double f, double f1, double f2, double f3) {
    }

    static LatLngBounds Kk(Parcel parcel0) {
    }

    private static LatLngBounds Kkk(Parcel parcel0) {
    }

    private boolean Kkkkkkkkk(double f) {
    }

    public static LatLngBounds Kkkkkkkkkk(int v, int v1, int v2) {
    }

    private boolean Kkkkkkkkkk(double f) {
    }

    public boolean Wwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    public LatLngBounds Wwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        return new Builder().Wwwwwwwwwwwwwwwww(this.cqf()).Wwwwwwwwwwwwwwwww(this.cqe()).Wwwwwwwwwwwwwwwww(latLng0).cqn();
    }

    private LatLngBounds Wwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public LatLngBounds Wwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    private LatLngBounds Wwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
        return new LatLngBounds((this.latitudeNorth < f ? f : this.latitudeNorth), (this.longitudeEast < f1 ? f1 : this.longitudeEast), (this.latitudeSouth > f2 ? f2 : this.latitudeSouth), (this.longitudeWest > f3 ? f3 : this.longitudeWest));
    }

    public LatLngBounds Wwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public static LatLngBounds Wwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
        LatLngBounds.Wwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, f3);
        return new LatLngBounds(f, f1, f2, f3);
    }

    public LatLngBounds Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
    }

    public LatLngBounds Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
        return (this.Wwwwwwwwwwwwwwwwww(latLngBounds0.cqf())) && (this.Wwwwwwwwwwwwwwwwww(latLngBounds0.cqe()));
    }

    private static double aW(int v, int v1) {
    }

    private static double aX(int v, int v1) {
        return ((double)v1) / Math.pow(2.0, v) * 360.0 - 180.0;
    }

    public static LatLngBounds cpY() {
        return LatLngBounds.Wwwwwwwwwwwwwwwwwwwwwwwww(90.0, 180.0, -90.0, -180.0);
    }

    public LatLng cpZ() {
        return new LatLng((this.latitudeNorth + this.latitudeSouth) / 2.0, (this.longitudeEast + this.longitudeWest) / 2.0);
    }

    public double cqa() {
    }

    public double cqb() {
    }

    public double cqc() {
    }

    public double cqd() {
    }

    public LatLng cqe() {
    }

    public LatLng cqf() {
    }

    public LatLng cqg() {
    }

    public LatLng cqh() {
    }

    public LatLngSpan cqi() {
    }

    public double cqj() {
    }

    public double cqk() {
        return Math.abs(this.longitudeEast - this.longitudeWest);
    }

    public boolean cql() {
    }

    public LatLng[] cqm() {
    }

    static LatLngBounds dJ(List list0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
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

    final class com.mapbox.mapboxsdk.geometry.LatLngBounds.1 implements Parcelable.Creator {
        public LatLngBounds[] AP(int v) {
            return new LatLngBounds[v];
        }

        public LatLngBounds Illllllllllllllllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

