package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class MultiLineString implements CoordinateContainer {
    static final class GsonTypeAdapter extends BaseGeometryTypeAdapter {
        GsonTypeAdapter(Gson gson0) {
        }

        @Override  // com.mapbox.geojson.BaseGeometryTypeAdapter
        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, Object object0) {
            return this.createCoordinateContainer(s, boundingBox0, ((List)object0));
        }

        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, List list0) {
        }

        public MultiLineString read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, MultiLineString multiLineString0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List coordinates;
    private final String type;

    MultiLineString(String s, BoundingBox boundingBox0, List list0) {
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
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof MultiLineString)) {
            String s = ((MultiLineString)object0).type();
            if(this.type.equals(s)) {
                BoundingBox boundingBox0 = this.bbox;
                if(boundingBox0 == null) {
                    if(((MultiLineString)object0).bbox() != null) {
                        return false;
                    }
                    goto label_10;
                }
                if(boundingBox0.equals(((MultiLineString)object0).bbox())) {
                label_10:
                    List list0 = ((MultiLineString)object0).coordinates();
                    return this.coordinates.equals(list0);
                }
            }
            return false;
        }
        return false;
    }

    public static MultiLineString fromJson(String s) {
    }

    public static MultiLineString fromLineString(LineString lineString0) {
    }

    public static MultiLineString fromLineString(LineString lineString0, BoundingBox boundingBox0) {
    }

    public static MultiLineString fromLineStrings(List list0) {
    }

    public static MultiLineString fromLineStrings(List list0, BoundingBox boundingBox0) {
    }

    public static MultiLineString fromLngLats(List list0) {
    }

    public static MultiLineString fromLngLats(List list0, BoundingBox boundingBox0) {
    }

    static MultiLineString fromLngLats(double[][][] arr3_f) {
    }

    @Override
    public int hashCode() {
    }

    public List lineStrings() {
        List list0 = this.coordinates();
        List list1 = new ArrayList(list0.size());
        for(Object object0: list0) {
            list1.add(LineString.fromLngLats(((List)object0)));
        }
        return list1;
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder gsonBuilder0 = new GsonBuilder();
        gsonBuilder0.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return gsonBuilder0.create().toJson(this);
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

