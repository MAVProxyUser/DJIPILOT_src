package com.mapbox.mapboxsdk.geometry;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class ProjectedMeters implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private double iaV;
    private double iaW;

    static {
        ProjectedMeters.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public ProjectedMeters[] AS(int v) {
            }

            public ProjectedMeters Illlllllllllllllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public ProjectedMeters(double f, double f1) {
    }

    private ProjectedMeters(Parcel parcel0) {
        this.iaV = parcel0.readDouble();
        this.iaW = parcel0.readDouble();
    }

    ProjectedMeters(Parcel parcel0, com.mapbox.mapboxsdk.geometry.ProjectedMeters.1 projectedMeters$10) {
    }

    public ProjectedMeters(ProjectedMeters projectedMeters0) {
    }

    public double cqs() {
    }

    public double cqt() {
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
        return "ProjectedMeters [northing=" + this.iaV + ", easting=" + this.iaW + "]";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

