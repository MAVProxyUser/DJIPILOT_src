package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import java.io.Serializable;

public class BoundingBox implements Serializable {
    private final Point northeast;
    private final Point southwest;

    BoundingBox(Point point0, Point point1) {
    }

    public final double east() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Deprecated
    public static BoundingBox fromCoordinates(double f, double f1, double f2, double f3) {
        return BoundingBox.fromLngLats(f, f1, f2, f3);
    }

    @Deprecated
    public static BoundingBox fromCoordinates(double f, double f1, double f2, double f3, double f4, double f5) {
        return BoundingBox.fromLngLats(f, f1, f2, f3, f4, f5);
    }

    public static BoundingBox fromJson(String s) {
        GsonBuilder gsonBuilder0 = new GsonBuilder();
        BoundingBoxTypeAdapter boundingBoxTypeAdapter0 = new BoundingBoxTypeAdapter();
        return (BoundingBox)gsonBuilder0.registerTypeAdapter(BoundingBox.class, boundingBoxTypeAdapter0).create().fromJson(s, BoundingBox.class);
    }

    public static BoundingBox fromLngLats(double f, double f1, double f2, double f3) {
    }

    public static BoundingBox fromLngLats(double f, double f1, double f2, double f3, double f4, double f5) {
    }

    public static BoundingBox fromPoints(Point point0, Point point1) {
    }

    @Override
    public int hashCode() {
    }

    public final double north() {
    }

    public Point northeast() {
        return this.northeast;
    }

    public final double south() {
    }

    public Point southwest() {
        return this.southwest;
    }

    public final String toJson() {
    }

    @Override
    public String toString() {
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
    }

    public final double west() {
        return this.southwest().longitude();
    }
}

