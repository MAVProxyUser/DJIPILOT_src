package com.vividsolutions.jts.io;

import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.MultiLineString;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geom.PrecisionModel;
import java.io.IOException;

public class WKBReader {
    private int SRID;
    private GeometryFactory factory;
    private static final String iFK;
    private int iFL;
    private boolean iFM;
    private ByteOrderDataInStream iFN;
    private double[] iFO;
    private PrecisionModel precisionModel;

    public WKBReader() {
        this(new GeometryFactory());
    }

    public WKBReader(GeometryFactory geometryFactory0) {
    }

    private CoordinateSequence DV(int v) throws IOException {
    }

    public Geometry Illlllllll(byte[] arr_b) throws ParseException {
    }

    private Geometry Wwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InStream inStream0) throws IOException, ParseException {
        this.iFN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inStream0);
        Geometry geometry0 = this.cIc();
        this.Wwwwwwwwwwwwwwwww(geometry0);
        return geometry0;
    }

    private Geometry cIc() throws IOException, ParseException {
    }

    private Point cId() throws IOException {
        CoordinateSequence coordinateSequence0 = this.DV(1);
        return this.factory.createPoint(coordinateSequence0);
    }

    private LineString cIe() throws IOException {
    }

    private LinearRing cIf() throws IOException {
    }

    private Polygon cIg() throws IOException {
    }

    private MultiPoint cIh() throws IOException, ParseException {
    }

    private MultiLineString cIi() throws IOException, ParseException {
    }

    private MultiPolygon cIj() throws IOException, ParseException {
        int v = this.iFN.readInt();
        Polygon[] arr_polygon = new Polygon[v];
        int v1 = 0;
        while(v1 < v) {
            Geometry geometry0 = this.cIc();
            if((geometry0 instanceof Polygon)) {
                arr_polygon[v1] = (Polygon)geometry0;
                ++v1;
                continue;
            }
            throw new ParseException("Invalid geometry type encountered in MultiPolygon");
        }
        return this.factory.createMultiPolygon(arr_polygon);
    }

    private GeometryCollection cIk() throws IOException, ParseException {
        int v = this.iFN.readInt();
        Geometry[] arr_geometry = new Geometry[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_geometry[v1] = this.cIc();
        }
        return this.factory.createGeometryCollection(arr_geometry);
    }

    private void cIl() throws IOException {
        for(int v = 0; v < this.iFL; ++v) {
            if(v <= 1) {
                double[] arr_f = this.iFO;
                arr_f[v] = this.precisionModel.makePrecise(this.iFN.readDouble());
            }
            else {
                double[] arr_f1 = this.iFO;
                arr_f1[v] = this.iFN.readDouble();
            }
        }
    }

    public static byte[] sS(String s) {
    }
}

