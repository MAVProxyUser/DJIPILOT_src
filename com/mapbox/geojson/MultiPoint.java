package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

public final class MultiPoint implements CoordinateContainer {
    static final class GsonTypeAdapter extends BaseGeometryTypeAdapter {
        GsonTypeAdapter(Gson gson0) {
        }

        @Override  // com.mapbox.geojson.BaseGeometryTypeAdapter
        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, Object object0) {
        }

        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, List list0) {
        }

        public MultiPoint read(JsonReader jsonReader0) throws IOException {
            return (MultiPoint)this.readCoordinateContainer(jsonReader0);
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, MultiPoint multiPoint0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((MultiPoint)object0));
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List coordinates;
    private final String type;

    MultiPoint(String s, BoundingBox boundingBox0, List list0) {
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
        if((object0 instanceof MultiPoint)) {
            String s = ((MultiPoint)object0).type();
            if(this.type.equals(s)) {
                BoundingBox boundingBox0 = this.bbox;
                if(boundingBox0 == null) {
                    return ((MultiPoint)object0).bbox() != null ? false : this.coordinates.equals(((MultiPoint)object0).coordinates());
                }
                if(boundingBox0.equals(((MultiPoint)object0).bbox())) {
                    return this.coordinates.equals(((MultiPoint)object0).coordinates());
                }
            }
            return false;
        }
        return false;
    }

    public static MultiPoint fromJson(String s) {
    }

    public static MultiPoint fromLngLats(List list0) {
    }

    public static MultiPoint fromLngLats(List list0, BoundingBox boundingBox0) {
    }

    static MultiPoint fromLngLats(double[][] arr2_f) {
    }

    @Override
    public int hashCode() {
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

