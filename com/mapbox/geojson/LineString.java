package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import com.mapbox.geojson.utils.PolylineUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class LineString implements CoordinateContainer {
    static final class GsonTypeAdapter extends BaseGeometryTypeAdapter {
        GsonTypeAdapter(Gson gson0) {
        }

        @Override  // com.mapbox.geojson.BaseGeometryTypeAdapter
        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, Object object0) {
            return this.createCoordinateContainer(s, boundingBox0, ((List)object0));
        }

        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, List list0) {
            if(s == null) {
                s = "LineString";
            }
            return new LineString(s, boundingBox0, list0);
        }

        public LineString read(JsonReader jsonReader0) throws IOException {
            return (LineString)this.readCoordinateContainer(jsonReader0);
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, LineString lineString0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List coordinates;
    private final String type;

    LineString(String s, BoundingBox boundingBox0, List list0) {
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

    public static LineString fromJson(String s) {
    }

    public static LineString fromLngLats(MultiPoint multiPoint0) {
    }

    public static LineString fromLngLats(MultiPoint multiPoint0, BoundingBox boundingBox0) {
        return new LineString("LineString", boundingBox0, multiPoint0.coordinates());
    }

    public static LineString fromLngLats(List list0) {
    }

    public static LineString fromLngLats(List list0, BoundingBox boundingBox0) {
    }

    static LineString fromLngLats(double[][] arr2_f) {
        ArrayList arrayList0 = new ArrayList(arr2_f.length);
        for(int v = 0; v < arr2_f.length; ++v) {
            arrayList0.add(Point.fromLngLat(arr2_f[v]));
        }
        return LineString.fromLngLats(arrayList0);
    }

    public static LineString fromPolyline(String s, int v) {
        return LineString.fromLngLats(PolylineUtils.decode(s, v), null);
    }

    @Override
    public int hashCode() {
        int v = (this.type.hashCode() ^ 1000003) * 1000003;
        return this.bbox == null ? v * 1000003 ^ this.coordinates.hashCode() : (v ^ this.bbox.hashCode()) * 1000003 ^ this.coordinates.hashCode();
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder gsonBuilder0 = new GsonBuilder();
        gsonBuilder0.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return gsonBuilder0.create().toJson(this);
    }

    public String toPolyline(int v) {
    }

    @Override
    public String toString() {
        return "LineString{type=" + this.type + ", bbox=" + this.bbox + ", coordinates=" + this.coordinates + "}";
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
        return new GsonTypeAdapter(gson0);
    }
}

