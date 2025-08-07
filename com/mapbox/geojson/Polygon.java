package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

public final class Polygon implements CoordinateContainer {
    static final class GsonTypeAdapter extends BaseGeometryTypeAdapter {
        GsonTypeAdapter(Gson gson0) {
        }

        @Override  // com.mapbox.geojson.BaseGeometryTypeAdapter
        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, Object object0) {
        }

        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, List list0) {
        }

        public Polygon read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public void write(JsonWriter jsonWriter0, Polygon polygon0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((Polygon)object0));
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List coordinates;
    private final String type;

    Polygon(String s, BoundingBox boundingBox0, List list0) {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
    }

    @Override  // com.mapbox.geojson.CoordinateContainer
    public Object coordinates() {
        return this.coordinates();
    }

    public List coordinates() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Polygon fromJson(String s) {
    }

    public static Polygon fromLngLats(List list0) {
        return new Polygon("Polygon", null, list0);
    }

    public static Polygon fromLngLats(List list0, BoundingBox boundingBox0) {
    }

    static Polygon fromLngLats(double[][][] arr3_f) {
    }

    public static Polygon fromOuterInner(LineString lineString0, BoundingBox boundingBox0, List list0) {
    }

    public static Polygon fromOuterInner(LineString lineString0, BoundingBox boundingBox0, LineString[] arr_lineString) {
    }

    public static Polygon fromOuterInner(LineString lineString0, List list0) {
    }

    public static Polygon fromOuterInner(LineString lineString0, LineString[] arr_lineString) {
    }

    @Override
    public int hashCode() {
        int v = (this.type.hashCode() ^ 1000003) * 1000003;
        return this.bbox == null ? v * 1000003 ^ this.coordinates.hashCode() : (v ^ this.bbox.hashCode()) * 1000003 ^ this.coordinates.hashCode();
    }

    public List inner() {
    }

    private static boolean isLinearRing(LineString lineString0) {
    }

    public LineString outer() {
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

