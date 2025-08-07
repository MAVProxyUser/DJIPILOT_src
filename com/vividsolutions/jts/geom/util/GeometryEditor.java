package com.vividsolutions.jts.geom.util;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.Polygon;

public class GeometryEditor {
    public static abstract class CoordinateOperation implements GeometryEditorOperation {
        @Override  // com.vividsolutions.jts.geom.util.GeometryEditor$GeometryEditorOperation
        public final Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, GeometryFactory geometryFactory0) {
        }

        public abstract Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arg1, Geometry arg2);
    }

    public interface GeometryEditorOperation {
        Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry arg1, GeometryFactory arg2);
    }

    private GeometryFactory factory;
    static Class iCr;
    static Class iCu;
    static Class iCw;

    public GeometryEditor() {
    }

    public GeometryEditor(GeometryFactory geometryFactory0) {
        this.factory = null;
        this.factory = geometryFactory0;
    }

    private GeometryCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0, GeometryEditorOperation geometryEditor$GeometryEditorOperation0) {
    }

    private Polygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, GeometryEditorOperation geometryEditor$GeometryEditorOperation0) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, GeometryEditorOperation geometryEditor$GeometryEditorOperation0) {
    }

    static Class class$(String s) {
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new NoClassDefFoundError(classNotFoundException0.getMessage());
        }
    }
}

