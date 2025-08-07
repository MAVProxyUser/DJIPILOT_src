package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

public final class Point implements CoordinateContainer {
    static final class GsonTypeAdapter extends BaseGeometryTypeAdapter {
        GsonTypeAdapter(Gson gson0) {
        }

        @Override  // com.mapbox.geojson.BaseGeometryTypeAdapter
        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, Object object0) {
        }

        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, List list0) {
        }

        public Point read(JsonReader jsonReader0) throws IOException {
            return (Point)this.readCoordinateContainer(jsonReader0);
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public void write(JsonWriter jsonWriter0, Point point0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List coordinates;
    private final String type;

    Point(String s, BoundingBox boundingBox0, List list0) {
        if(s != null) {
            this.type = s;
            this.bbox = boundingBox0;
            if(list0 != null && list0.size() != 0) {
                this.coordinates = list0;
                return;
            }
            throw new NullPointerException("Null coordinates");
        }
        throw new NullPointerException("Null type");
    }

    public double altitude() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
    }

    @Override  // com.mapbox.geojson.CoordinateContainer
    public Object coordinates() {
    }

    public List coordinates() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Point fromJson(String s) {
    }

    public static Point fromLngLat(double f, double f1) {
    }

    public static Point fromLngLat(double f, double f1, double f2) {
    }

    public static Point fromLngLat(double f, double f1, double f2, BoundingBox boundingBox0) {
    }

    public static Point fromLngLat(double f, double f1, BoundingBox boundingBox0) {
    }

    static Point fromLngLat(double[] arr_f) {
    }

    public boolean hasAltitude() {
    }

    @Override
    public int hashCode() {
        int v = (this.type.hashCode() ^ 1000003) * 1000003;
        return this.bbox == null ? v * 1000003 ^ this.coordinates.hashCode() : (v ^ this.bbox.hashCode()) * 1000003 ^ this.coordinates.hashCode();
    }

    public double latitude() {
    }

    public double longitude() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
    }

    @Override
    public String toString() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String type() {
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
    }
}

